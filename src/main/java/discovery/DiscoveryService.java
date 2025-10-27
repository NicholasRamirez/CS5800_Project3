package discovery;

import java.util.*;

public class DiscoveryService {

    private final List<UUID> candidateOrder;
    private final Map<UUID, String> summariesById;
    private final Map<UUID, Integer> cursorByUser = new HashMap<>();
    private final Map<UUID, Set<UUID>> passesByUser = new HashMap<>();

    public DiscoveryService(Map<UUID, String> candidateSummaries) {
        if (candidateSummaries == null ||  candidateSummaries.isEmpty()) {
            throw new IllegalArgumentException("candidateSummaries cannot be null or empty");
        }
        this.summariesById = new HashMap<>(candidateSummaries);
        this.candidateOrder = new ArrayList<>(candidateSummaries.keySet());
    }

    public CandidateProfile getCandidateProfile(UUID userId) {
        requireUser(userId);

        int start = cursorByUser.getOrDefault(userId, 0);
        int size = candidateOrder.size();
        Set<UUID> passed = passesByUser.getOrDefault(userId, Collections.emptySet());

        for (int step = 0; step < size; step++) {
            int index = (start + step) % size;
            UUID candidateId = candidateOrder.get(index);
            if (candidateId.equals(userId)) continue;
            if (passed.contains(candidateId)) continue;


            cursorByUser.put(userId, (index + 1) % size);

            String summary = summariesById.getOrDefault(candidateId, "");
            return new CandidateProfile(candidateId, summary);
        }

        throw new NoSuchElementException("No candidates available for user: " + userId);
    }

    public void recordPass(UUID userId, UUID candidateId) {
        requireUser(userId);
        if (candidateId == null)
            throw new IllegalArgumentException("candidateId cannot be null");
        passesByUser.computeIfAbsent(userId, k -> new HashSet<>()).add(candidateId);
    }

    private static void requireUser(UUID userId) {
        if (userId == null)
            throw new IllegalArgumentException("userId cannot be null");
    }
}
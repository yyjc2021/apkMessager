package p000X;

/* loaded from: classes7.dex */
public enum FOI implements AnonymousClass088 {
    BLOCKED_PEOPLE(0),
    CANONICAL_THREAD(1),
    EMPTY_THREAD(2),
    GROUP_THREAD(3),
    INCOMING_CALL(4),
    PAGE(5),
    STORY(6),
    /* JADX INFO: Fake field, exist only in values array */
    TINCAN_THREAD(7),
    USER(8),
    /* JADX INFO: Fake field, exist only in values array */
    CARRIER_THREAD(9),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE_REQUEST(10),
    SUPPORT_INBOX(11),
    DISAPPEARING_THREAD(12),
    OFFLINE_RETRIES(13),
    ONGOING_CALL(14),
    POST_CALL(15),
    CONTACT_MANAGER(16),
    SECURE_OVER_WA_CANONICAL(17),
    SECURE_OVER_WA_GROUP(18),
    GROUP_COMMUNITY_MESSAGING_THREAD(19),
    /* JADX INFO: Fake field, exist only in values array */
    GROUP_COMMUNITY_MEMBER_LIST(20),
    /* JADX INFO: Fake field, exist only in values array */
    DISCOVERABLE_PUBLIC_CHAT(21),
    /* JADX INFO: Fake field, exist only in values array */
    DISCOVERABLE_PUBLIC_BROADCAST_CHAT(22);

    public final long mValue;

    FOI(long j) {
        this.mValue = j;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}

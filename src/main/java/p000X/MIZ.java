package p000X;

/* loaded from: classes9.dex */
public enum MIZ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    INVALID_INPUT("INVALID_INPUT"),
    /* JADX INFO: Fake field, exist only in values array */
    KEY_DISTRIBUTION_FAILURE("KEY_DISTRIBUTION_FAILURE"),
    /* JADX INFO: Fake field, exist only in values array */
    OCCAM_THREAD_ID_NOT_FOUND("OCCAM_THREAD_ID_NOT_FOUND"),
    /* JADX INFO: Fake field, exist only in values array */
    OPERATION_NOT_SUPPORTED("OPERATION_NOT_SUPPORTED"),
    /* JADX INFO: Fake field, exist only in values array */
    RECIPIENT_MAILBOX_PUBLIC_KEYS_NOT_FOUND("RECIPIENT_MAILBOX_PUBLIC_KEYS_NOT_FOUND"),
    /* JADX INFO: Fake field, exist only in values array */
    SENDER_BACKUP_NOT_FOUND("SENDER_BACKUP_NOT_FOUND"),
    /* JADX INFO: Fake field, exist only in values array */
    SENDER_MAILBOX_PUBLIC_KEYS_NOT_FOUND("SENDER_MAILBOX_PUBLIC_KEYS_NOT_FOUND"),
    /* JADX INFO: Fake field, exist only in values array */
    SERVER_ERROR("SERVER_ERROR");

    public final String serverValue;

    MIZ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

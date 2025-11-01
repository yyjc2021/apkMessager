package p000X;

/* loaded from: classes6.dex */
public enum CMQ {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AUTOMATIC_EB("AUTOMATIC_EB"),
    /* JADX INFO: Fake field, exist only in values array */
    BLOCK_STORE("BLOCK_STORE"),
    /* JADX INFO: Fake field, exist only in values array */
    CLOUDKIT("CLOUDKIT"),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_DRIVE("GOOGLE_DRIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    GOOGLE_ONE_AUTO_BACKUP("GOOGLE_ONE_AUTO_BACKUP"),
    /* JADX INFO: Fake field, exist only in values array */
    HSM("HSM"),
    /* JADX INFO: Fake field, exist only in values array */
    ICLOUD_DRIVE("ICLOUD_DRIVE"),
    /* JADX INFO: Fake field, exist only in values array */
    ICLOUD_KEYCHAIN("ICLOUD_KEYCHAIN"),
    /* JADX INFO: Fake field, exist only in values array */
    ICLOUD_KVS("ICLOUD_KVS"),
    /* JADX INFO: Fake field, exist only in values array */
    KEYCHAIN("KEYCHAIN"),
    /* JADX INFO: Fake field, exist only in values array */
    META_OWNED("META_OWNED"),
    /* JADX INFO: Fake field, exist only in values array */
    OFFLINE("OFFLINE"),
    /* JADX INFO: Fake field, exist only in values array */
    PASSKEY("PASSKEY"),
    /* JADX INFO: Fake field, exist only in values array */
    SECURITY_QUESTION_HSM("SECURITY_QUESTION_HSM"),
    /* JADX INFO: Fake field, exist only in values array */
    TRUSTED_CONTACT("TRUSTED_CONTACT");

    public final String serverValue;

    CMQ(String str) {
        this.serverValue = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}

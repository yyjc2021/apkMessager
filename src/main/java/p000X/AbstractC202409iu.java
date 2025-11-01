package p000X;

/* renamed from: X.9iu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC202409iu {
    public static final int A00(String str) {
        if (str.equals(C8Y2.USER_EMAIL.dbValue) || str.equals(C8Y2.USER_BIRTHDAY.dbValue) || str.equals(C8Y2.USER_STATE.dbValue) || str.equals(C8Y2.USER_ZIP_CODE.dbValue)) {
            return 58;
        }
        if (str.equals(C8Y2.USER_PHONE_NUMBER.dbValue)) {
            return 139;
        }
        return str.equals(C8Y2.BIC_OPT_IN.dbValue) ? 140 : 38;
    }
}

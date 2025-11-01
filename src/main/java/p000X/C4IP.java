package p000X;

/* renamed from: X.4IP, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4IP {
    public static String A00(String str) {
        int i;
        if (str.startsWith("act_notification_id_reaction_notification_")) {
            return str.substring(42, str.indexOf(95, 42));
        }
        int iLastIndexOf = str.lastIndexOf(95);
        if (iLastIndexOf == -1 || (i = iLastIndexOf + 1) == str.length()) {
            return null;
        }
        return str.substring(i);
    }
}

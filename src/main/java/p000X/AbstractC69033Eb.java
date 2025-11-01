package p000X;

/* renamed from: X.3Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC69033Eb {
    public static Integer A00(String str) {
        if (str.equals("UNSET")) {
            return C0RG.A00;
        }
        if (str.equals("FRIENDS")) {
            return C0RG.A01;
        }
        if (str.equals("FOLLOWER")) {
            return C0RG.A0C;
        }
        if (str.equals("CONNECTION")) {
            return C0RG.A0N;
        }
        throw AnonymousClass001.A0L(str);
    }
}

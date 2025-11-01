package p000X;

/* renamed from: X.TJo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58495TJo {
    public static long A00;

    public static void A00(String str) throws NumberFormatException {
        try {
            long j = Long.parseLong(str.substring(0, 16), 16);
            synchronized (C58495TJo.class) {
                long j2 = A00;
                if (j <= j2) {
                    j = j2 + 1;
                }
                A00 = j;
            }
        } catch (Exception unused) {
        }
    }
}

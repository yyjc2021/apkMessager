package p000X;

/* renamed from: X.EFa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30251EFa {
    public static final C30252EFb A00(EFY efy, int i, long j, long j2) {
        if (j == -1) {
            j = 0;
        }
        if (j2 == -2) {
            j2 = (int) efy.A0D;
        }
        long j3 = j2 - j;
        return new C30252EFb((long) ((((efy.A08 > 0 ? r1 : 0) + i) / 8) * (j3 / 1000.0f)));
    }
}

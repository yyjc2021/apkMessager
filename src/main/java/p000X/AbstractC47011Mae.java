package p000X;

/* renamed from: X.Mae, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47011Mae {
    public static final C48198Mvn A00(C36624HaZ c36624HaZ, HTZ htz) {
        int i;
        C24750yX.A0G(htz, 0);
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A06 = htz;
        if (htz.A05 == 13647) {
            i = 43;
        } else {
            if (!LFN.A07(htz)) {
                throw AnonymousClass001.A0L("screen should be an instance of BloksScreenData or BloksScreenV2Data");
            }
            i = 38;
        }
        HTZ htzB0l = htz.B0l(i);
        if (htzB0l != null) {
            c48198Mvn.A04 = HYD.A00(c36624HaZ, htzB0l);
        }
        return c48198Mvn;
    }
}

package p000X;

/* renamed from: X.66v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1292066v {
    public static final C1292166w A00(C1290466e c1290466e) {
        C1291466p c1291466p = c1290466e.A04;
        Integer numValueOf = c1291466p != null ? Integer.valueOf(c1291466p.A03) : null;
        Integer num = C0RG.A0Y;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 4) {
                num = C0RG.A0N;
            } else if (numValueOf.intValue() == 2) {
                num = C0RG.A01;
            }
        }
        return new C1292166w(num, C0RG.A00, null, false);
    }
}

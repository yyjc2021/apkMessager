package p000X;

/* renamed from: X.MiC, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47442MiC {
    public static final MJA A00(String str) {
        for (MJA mja : MJA.A00) {
            if (C24750yX.areEqual(mja.toString(), str)) {
                return mja;
            }
        }
        C28901Gt.A01(C1HA.A03, LG4.A0d, AbstractC10760Rg.A0Z("Error finding BackgroundMode enum value for: ", str), null);
        return MJA.A07;
    }
}

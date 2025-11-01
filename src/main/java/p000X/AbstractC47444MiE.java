package p000X;

/* renamed from: X.MiE, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47444MiE {
    public static final MJ6 A00(String str) {
        for (MJ6 mj6 : MJ6.A00) {
            if (C24750yX.areEqual(mj6.toString(), str)) {
                return mj6;
            }
        }
        C28901Gt.A01(C1HA.A03, LG4.A0d, AbstractC10760Rg.A0Z("Error finding DimmedBackgroundTapToDismiss enum value for: ", str), null);
        return MJ6.A03;
    }
}

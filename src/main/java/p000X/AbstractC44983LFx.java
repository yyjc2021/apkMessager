package p000X;

/* renamed from: X.LFx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44983LFx {
    public static final EnumC44982LFw A00(String str) {
        C24750yX.A0G(str, 0);
        for (EnumC44982LFw enumC44982LFw : EnumC44982LFw.A00) {
            if (C24750yX.areEqual(enumC44982LFw.toString(), str)) {
                return enumC44982LFw;
            }
        }
        C28901Gt.A01(C1HA.A03, LG4.A0d, AbstractC10760Rg.A0Z("Error finding Mode enum value for ", str), null);
        return EnumC44982LFw.A08;
    }
}

package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.Qi7, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53891Qi7 {
    public static final C54080Qo7 A03 = new C54080Qo7();
    public ImmutableMap A00;
    public final C273418w A01 = C273518x.A00(148333);
    public final C273418w A02 = C273318u.A00(69333);

    public static final ImmutableMap A00(C53891Qi7 c53891Qi7) {
        ImmutableMap immutableMapA16 = c53891Qi7.A00;
        if (immutableMapA16 == null) {
            ImmutableMap.Builder builderA15 = ECF.A15();
            builderA15.put(EnumC52187Pes.A0A, PhW.A0c);
            builderA15.put(EnumC52187Pes.A05, PhW.A06);
            builderA15.put(EnumC52187Pes.A06, PhW.A0R);
            immutableMapA16 = ECF.A16(builderA15, EnumC52187Pes.A09, PhW.A0W);
            c53891Qi7.A00 = immutableMapA16;
            if (immutableMapA16 == null) {
                throw AnonymousClass001.A0O();
            }
        }
        return immutableMapA16;
    }

    public final boolean A01(InterfaceC55653RmG interfaceC55653RmG) {
        C24750yX.A0G(interfaceC55653RmG, 0);
        QMP qmp = (QMP) C273418w.A0D(this.A01);
        EnumC52187Pes enumC52187PesA01 = interfaceC55653RmG.AtX().A01();
        C24750yX.A0C(enumC52187PesA01);
        return qmp.A00(enumC52187PesA01).A09;
    }
}

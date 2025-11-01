package p000X;

import com.facebook.video.heroplayer.service.ServiceEventCallbackImpl;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import com.google.common.base.Supplier;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qyp */
/* loaded from: classes10.dex */
public final class C54237Qyp implements InterfaceC55596RlJ {
    public final InterfaceC56114RwE A00;
    public final InterfaceC56114RwE A01;
    public final C115915ck A02;
    public final R4C A03;
    public final EnumC132956Mw A04;
    public final C132016Je A05;
    public final C6NL A06;
    public final Supplier A07;
    public final AtomicBoolean A08;
    public final AtomicBoolean A09;
    public final /* synthetic */ C6K5 A0A;

    public C54237Qyp(InterfaceC56114RwE interfaceC56114RwE, InterfaceC56114RwE interfaceC56114RwE2, C115915ck c115915ck, R4C r4c, EnumC132956Mw enumC132956Mw, C132016Je c132016Je, C6K5 c6k5, C6NL c6nl, Supplier supplier, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2) {
        this.A0A = c6k5;
        this.A05 = c132016Je;
        this.A07 = supplier;
        this.A02 = c115915ck;
        this.A00 = interfaceC56114RwE;
        this.A01 = interfaceC56114RwE2;
        this.A04 = enumC132956Mw;
        this.A06 = c6nl;
        this.A08 = atomicBoolean;
        this.A09 = atomicBoolean2;
        this.A03 = r4c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55596RlJ
    public InterfaceC56106Rw6 AJw() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        InterfaceC161377h1 interfaceC161377h1;
        C139576g7 c139576g7;
        InterfaceC56106Rw6 interfaceC56106Rw6;
        InterfaceC56114RwE interfaceC56114RwE = this.A00;
        boolean z5 = interfaceC56114RwE instanceof C116035cz;
        C6NL c6nl = this.A06;
        String str = c6nl != null ? c6nl.A0I : null;
        C132016Je c132016Je = this.A05;
        C131986Jb c131986Jb = c132016Je.A0R;
        String str2 = c131986Jb.A0K;
        String str3 = c131986Jb.A0C;
        String str4 = c131986Jb.A0D;
        EnumC115975cr enumC115975cr = c132016Je.A0P;
        EnumC115985cs enumC115985cs = c131986Jb.A07;
        boolean z6 = c131986Jb.A0R;
        boolean z7 = c132016Je.A0v;
        C139526g2 c139526g2 = new C139526g2(enumC115975cr, enumC115985cs, str2, str3, str4, str, z6, z7);
        Supplier supplier = this.A07;
        String str5 = c132016Je.A0X;
        int i = c132016Je.A0D;
        C6K5 c6k5 = this.A0A;
        ServiceEventCallbackImpl serviceEventCallbackImpl = c6k5.A04;
        AtomicBoolean atomicBoolean = this.A08;
        AtomicBoolean atomicBoolean2 = this.A09;
        String strA02 = AbstractC152207Ac.A00.A02();
        InterfaceC56114RwE interfaceC56114RwE2 = this.A01;
        EnumC132956Mw enumC132956Mw = this.A04;
        boolean z8 = c131986Jb.A0T;
        boolean z9 = c131986Jb.A0U;
        if (c6nl != null) {
            z = c6nl.A0R;
            z2 = c6nl.A0U;
            z3 = c6nl.A0V;
            z4 = c6nl.A0Q;
        } else {
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        HeroPlayerSetting heroPlayerSetting = c6k5.A05;
        boolean z10 = heroPlayerSetting.shouldLogInbandTelemetryBweDebugString;
        boolean z11 = heroPlayerSetting.enableVrlQplLoggingEvents;
        InterfaceC165427nw interfaceC165427nw = c6k5.A06;
        String str6 = (c6nl == null || c6nl.A0P.size() <= 0) ? null : AbstractC54000QlN.A00(QXX.A00(c6nl), 0).A0W;
        C139576g7 c139576g72 = new C139576g7(interfaceC56114RwE, interfaceC56114RwE2, serviceEventCallbackImpl, enumC132956Mw, c6k5.A02, c139526g2, interfaceC165427nw, supplier, str5, "", strA02, str6, c132016Je.A0Z, atomicBoolean, atomicBoolean2, i, heroPlayerSetting.forceOneSemanticsWaveHandling, false, z8, z9, z, z2, z3, z4, z10, z11);
        c139576g72.A0r = heroPlayerSetting.showDebugStats;
        if (z5 || this.A03 != null) {
            C139536g3 c139536g3 = new C139536g3(heroPlayerSetting.enableTransferListenerCallbackPerfFix);
            interfaceC161377h1 = c139536g3.A01;
            ArrayList arrayListA15 = ECG.A15(c139576g72);
            if (z5 && interfaceC56114RwE != null) {
                arrayListA15.add(((C116035cz) interfaceC56114RwE).A02);
                if (interfaceC56114RwE2 != null) {
                    arrayListA15.add(((C139566g6) interfaceC56114RwE2).A06);
                }
            }
            R4C r4c = this.A03;
            if (r4c != null) {
                arrayListA15.add(r4c);
            }
            c139536g3.A00(arrayListA15);
            c139576g7 = c139536g3;
        } else {
            interfaceC161377h1 = null;
            c139576g7 = c139576g72;
        }
        InterfaceC55596RlJ interfaceC55596RlJ = c132016Je.A0L;
        if (interfaceC55596RlJ != null) {
            InterfaceC56106Rw6 interfaceC56106Rw6AJw = interfaceC55596RlJ.AJw();
            interfaceC56106Rw6AJw.A7p(c139576g7);
            interfaceC56106Rw6 = interfaceC56106Rw6AJw;
        } else {
            C52864Puk c52864Puk = C54243Qyv.A0B;
            C139526g2 c139526g22 = new C139526g2(c132016Je.A0P, enumC115985cs, str2, str3, str4, str, z6, z7);
            String str7 = heroPlayerSetting.userAgent;
            C115915ck c115915ck = this.A02;
            AbstractC152207Ac abstractC152207Ac = AbstractC152207Ac.A00;
            boolean z12 = heroPlayerSetting.cancelOngoingRequest;
            int i2 = heroPlayerSetting.predictiveDashReadTimeoutMs;
            C24750yX.A0J(str7, c115915ck);
            C54243Qyv c54243Qyv = new C54243Qyv();
            c54243Qyv.A00 = -1;
            c54243Qyv.A06 = c139526g22;
            c54243Qyv.A07 = str7;
            c54243Qyv.A02 = c115915ck;
            c54243Qyv.A04 = c139576g7;
            c54243Qyv.A05 = interfaceC161377h1;
            c54243Qyv.A03 = abstractC152207Ac;
            c54243Qyv.A0A = null;
            c54243Qyv.A08 = z12;
            c54243Qyv.A01 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC56106Rw6 = c54243Qyv;
        }
        return new C133116Nm(interfaceC56106Rw6, false);
    }
}

package p000X;

import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.5dR */
/* loaded from: classes4.dex */
public final class C116295dR implements InterfaceC165517o7 {
    public static final C116305dS A04 = new C116305dS();
    public final String A00;
    public final C116225dK A01;
    public final HeroPlayerSetting A02;
    public final InterfaceC165517o7 A03;

    public C116295dR(C116225dK c116225dK, HeroPlayerSetting heroPlayerSetting, InterfaceC165517o7 interfaceC165517o7, String str) {
        this.A03 = interfaceC165517o7;
        this.A02 = heroPlayerSetting;
        this.A00 = str;
        this.A01 = c116225dK;
    }

    @Override // p000X.InterfaceC165517o7
    public void C3Q(String str, String str2, int i, int i2) {
        C24750yX.A0I(str, str2);
        this.A03.C3Q(str, str2, i, i2);
        if (this.A01 != null) {
            EnumEntries enumEntries = EnumC52203Pfl.A01;
            AbstractC116855eM.A00(str2);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC103564sq.A02("ServiceEventCallbackImpl", "skipping log because listener is null for event type: ", C18N.A1Z());
        }
    }

    @Override // p000X.InterfaceC164547mM
    public void CVN(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(c116825eJ, 1);
        this.A03.CVN(interfaceC165007nB, c116825eJ);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVO(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(c116825eJ, 1);
        this.A03.CVO(interfaceC165007nB, c116825eJ);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVP(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2) {
        AbstractC93764aE.A13(interfaceC165007nB, c116825eJ, c116825eJ2);
        this.A03.CVQ(interfaceC165007nB, c116825eJ, c116825eJ2, C0RG.A0C);
    }

    @Override // p000X.InterfaceC164547mM
    public void CVQ(InterfaceC165007nB interfaceC165007nB, C116825eJ c116825eJ, C116825eJ c116825eJ2, Integer num) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(c116825eJ, 1);
        C24750yX.A0G(c116825eJ2, 2);
        C24750yX.A0G(num, 3);
        this.A03.CVQ(interfaceC165007nB, c116825eJ, c116825eJ2, num);
    }

    @Override // p000X.InterfaceC165517o7
    public void CVv(InterfaceC165007nB interfaceC165007nB, String str, long j, long j2) {
        C24750yX.A0G(interfaceC165007nB, 0);
        C24750yX.A0G(str, 1);
        this.A03.CVv(interfaceC165007nB, str, j, j2);
    }
}

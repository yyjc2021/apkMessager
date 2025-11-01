package p000X;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A9A implements InterfaceC22297AjK {
    public final /* synthetic */ AAU A00;

    public A9A(AAU aau) {
        this.A00 = aau;
    }

    @Override // p000X.InterfaceC22158Agm
    public void C9y() {
    }

    @Override // p000X.InterfaceC22158Agm
    public void onError(Throwable th) {
        this.A00.A07(th);
    }

    @Override // p000X.InterfaceC22158Agm
    public void onSuccess() {
        AAU aau = this.A00;
        C175338Gh c175338Gh = (C175338Gh) C1C7.A04(aau.A0R, 66073);
        InterfaceC22263Aij interfaceC22263Aij = aau.A08;
        c175338Gh.A00(interfaceC22263Aij == null ? null : interfaceC22263Aij.Adb());
        if (aau.A08 == null) {
            C18960nH.A03(AAU.class, "onCameraOpened but camera device is null.");
            return;
        }
        AAU.A01(aau);
        if (aau.A0A == null) {
            aau.A07(AnonymousClass001.A0L("mCameraSettings null"));
            return;
        }
        Integer numA03 = null;
        Map mapEmptyMap = Collections.emptyMap();
        C177158Rg c177158Rg = aau.A0N;
        boolean z = C177158Rg.A00(c177158Rg).A03;
        if (c177158Rg.A03() != null && ((numA03 = c177158Rg.A03()) == null || numA03.intValue() <= 0)) {
            numA03 = null;
        }
        aau.A07 = new C53568QOk(null, null, null, null, null, null, null, null, null, numA03, null, mapEmptyMap, 1.0f, z, false);
        if (aau.A0P != null) {
            AAU.A03(aau);
            C9CD c9cd = aau.A0P;
            int i = c9cd.A07;
            int iA05 = aau.A05();
            if (i != iA05 || c9cd.A06 != aau.A04() || c9cd.A03 != aau.A01 || c9cd.A02 != aau.A00) {
                int iA04 = aau.A04();
                c9cd.A0D = Integer.valueOf(iA05);
                c9cd.A0C = Integer.valueOf(iA04);
                int i2 = aau.A01;
                int i3 = aau.A00;
                c9cd.A03 = i2;
                c9cd.A02 = i3;
            }
        } else if (aau.A05() > 0) {
            C0NH c0nhA0I = C18N.A0I(aau.A0T);
            InterfaceC22235AiE interfaceC22235AiEA04 = C8BY.A04(aau.A0O);
            int iA052 = aau.A05();
            int iA042 = aau.A04();
            C0Js c0Js = aau.A0E;
            int iA00 = aau.A0G.A00();
            boolean zBXU = aau.A0C.A01.BXU(80);
            int i4 = aau.A01;
            int i5 = aau.A00;
            AbstractC93764aE.A0i();
            aau.A0P = new C9CD(c0nhA0I, c0Js, interfaceC22235AiEA04, interfaceC22235AiEA04 != null ? C0RG.A01 : C0RG.A00, iA052, iA042, iA00, i4, i5, true, zBXU, C18N.A1X(C1CO.A08(), 36312522558608648L));
            AAU.A03(aau);
        }
        AAU.A02(aau);
        C9CD c9cd2 = aau.A0P;
        if (c9cd2 != null) {
            c9cd2.A0G = C18O.A1W(aau.A09, EnumC174368Cd.FRONT);
        }
        if (aau.A0I != null) {
            AAU.A00(aau);
        }
    }
}

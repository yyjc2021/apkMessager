package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27960DGi implements ViewModelProvider.Factory {
    public C2ON A00;
    public FbUserSession A01;
    public AiThreadIdentifier A02;
    public C34781ei A03;
    public EnumC28021Bz A04;
    public C23154Ay6 A05;
    public boolean A06;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23156Ay8.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        C23154Ay6 c23154Ay6 = this.A05;
        FbUserSession fbUserSession = this.A01;
        C34781ei c34781ei = this.A03;
        AiThreadIdentifier aiThreadIdentifier = this.A02;
        EnumC28021Bz enumC28021Bz = this.A04;
        C2ON c2on = this.A00;
        boolean z = this.A06;
        int iA04 = AbstractC93754aD.A04(c23154Ay6, fbUserSession, 1);
        AbstractC22361AkM.A0y(3, c34781ei, aiThreadIdentifier, enumC28021Bz);
        C24750yX.A0G(c2on, 6);
        C23156Ay8 c23156Ay8 = new C23156Ay8();
        c23156Ay8.A0B = c23154Ay6;
        c23156Ay8.A01 = fbUserSession;
        c23156Ay8.A08 = c34781ei;
        c23156Ay8.A07 = aiThreadIdentifier;
        c23156Ay8.A09 = enumC28021Bz;
        c23156Ay8.A00 = c2on;
        c23156Ay8.A04 = AbstractC29061Hl.A02(fbUserSession, 82609);
        c23156Ay8.A02 = AbstractC29061Hl.A02(fbUserSession, 82591);
        c23156Ay8.A05 = AbstractC29061Hl.A02(fbUserSession, 82614);
        c23156Ay8.A06 = AbstractC29061Hl.A02(fbUserSession, 82613);
        ThreadKey threadKey = aiThreadIdentifier.A00;
        COC coc = COC.A03;
        boolean z2 = !z;
        C27512CwT c27512CwT = (C27512CwT) C273418w.A0D(c23156Ay8.A02);
        boolean z3 = !C18N.A1W(C273418w.A0B(c27512CwT.A01), AbstractC22356AkH.A0a(C28061Ce.A01, C27512CwT.A02, c27512CwT.A00));
        C25867CHn c25867CHn = C25867CHn.A00;
        Integer num = C0RG.A01;
        CK0 ck0 = CK0.A04;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        D5S d5s = new D5S(C25879CHz.A00, C17700kr.A00);
        AbstractC22357AkI.A1R(c25867CHn, 6, num);
        C22606AoP c22606AoP = new C22606AoP();
        c22606AoP.A0H = null;
        c22606AoP.A0I = null;
        c22606AoP.A0G = null;
        c22606AoP.A0J = null;
        c22606AoP.A0E = null;
        c22606AoP.A08 = c25867CHn;
        c22606AoP.A0Z = false;
        c22606AoP.A0U = false;
        c22606AoP.A0Q = z3;
        c22606AoP.A0c = false;
        c22606AoP.A0b = false;
        c22606AoP.A0R = false;
        c22606AoP.A0O = false;
        c22606AoP.A0W = true;
        c22606AoP.A01 = null;
        c22606AoP.A0F = num;
        c22606AoP.A0A = null;
        c22606AoP.A0T = false;
        c22606AoP.A0K = null;
        C22606AoP.A0B(c22606AoP, ck0, linkedHashMapA10, linkedHashMapA102);
        c22606AoP.A07 = null;
        c22606AoP.A0D = d5s;
        c22606AoP.A05 = null;
        c22606AoP.A06 = null;
        c22606AoP.A09 = null;
        c22606AoP.A0Y = false;
        c22606AoP.A0C = null;
        c22606AoP.A03 = null;
        c22606AoP.A04 = null;
        C22606AoP.A0A(c22606AoP);
        DKE dke = DKE.A00;
        C24750yX.A0G(threadKey, 1);
        C24750yX.A0G(dke, iA04);
        BQS bqs = new BQS();
        bqs.A03 = threadKey;
        bqs.A02 = dke;
        bqs.A01 = null;
        bqs.A00 = coc;
        bqs.A07 = false;
        bqs.A04 = c22606AoP;
        bqs.A05 = null;
        bqs.A08 = z2;
        bqs.A06 = false;
        C0VW c0vwA11 = AbstractC22355AkG.A11(bqs);
        c23156Ay8.A0E = c0vwA11;
        c23156Ay8.A0K = AbstractC22352AkD.A0z(c0vwA11);
        Integer num2 = C0RG.A00;
        C43121ut c43121utA00 = AbstractC43111us.A00(num2, Integer.MAX_VALUE);
        c23156Ay8.A0C = c43121utA00;
        c23156Ay8.A0D = AbstractC07450Ay.A03(c43121utA00);
        c23156Ay8.A0A = new SurfaceKey(SurfaceKey.A01.incrementAndGet());
        c23156Ay8.A0F = AbstractC22352AkD.A10(new BTP((E6D) null, (List) null, 7));
        c23156Ay8.A0H = AbstractC22352AkD.A10(z ? COB.A03 : COB.A02);
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        c23156Ay8.A0G = c0vwA00;
        c23156Ay8.A03 = AbstractC29061Hl.A02(fbUserSession, 82618);
        c23156Ay8.A0I = AbstractC07350Aj.A02(((BQS) c0vwA11.getValue()).A00, ViewModelKt.getViewModelScope(c23156Ay8), new C22479AmJ(c0vwA11, 3), new C07410As(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
        c23156Ay8.A0J = AbstractC22352AkD.A0z(c0vwA00);
        c23156Ay8.A0M = z2;
        AbstractC42681u7.A02(null, null, new C29038Dm0(c23156Ay8, null, 34), ViewModelKt.getViewModelScope(c23156Ay8), 3);
        if (((C34801ek) C272118f.A01(66034)).A05(fbUserSession, C23156Ay8.A03(c23156Ay8))) {
            while (!AbstractC22355AkG.A1a(new BTS(num2, iA04), c23156Ay8.A0G)) {
            }
        }
        c23156Ay8.A0A(C23156Ay8.A01(c23156Ay8).A03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23156Ay8;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }
}

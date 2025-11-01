package p000X;

import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import java.util.LinkedHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27958DGg implements ViewModelProvider.Factory {
    public C2ON A00;
    public FbUserSession A01;
    public AiThreadIdentifier A02;
    public C34781ei A03;
    public EnumC28021Bz A04;
    public C23154Ay6 A05;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(Class cls) {
        throw AbstractC22363AkO.A0q();
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* synthetic */ ViewModel create(InterfaceC09800Mt interfaceC09800Mt, AbstractC63202tV abstractC63202tV) {
        return ViewModelProvider.Factory.CC.$default$create(this, interfaceC09800Mt, abstractC63202tV);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls, AbstractC63202tV abstractC63202tV) {
        String strA15;
        String str;
        boolean zA0V = C24750yX.A0V(cls, abstractC63202tV);
        if (cls.isAssignableFrom(C23143Axu.class)) {
            C23154Ay6 c23154Ay6 = this.A05;
            FbUserSession fbUserSession = this.A01;
            AiThreadIdentifier aiThreadIdentifier = this.A02;
            C34781ei c34781ei = this.A03;
            C2ON c2on = this.A00;
            EnumC28021Bz enumC28021Bz = this.A04;
            SavedStateHandle savedStateHandleCreateSavedStateHandle = SavedStateHandleSupport.createSavedStateHandle(abstractC63202tV);
            int iA04 = AbstractC93754aD.A04(c23154Ay6, fbUserSession, zA0V ? 1 : 0);
            AbstractC22361AkM.A0y(3, aiThreadIdentifier, c34781ei, c2on);
            C24750yX.A0G(enumC28021Bz, 6);
            C23143Axu c23143Axu = new C23143Axu();
            c23143Axu.A0A = c23154Ay6;
            c23143Axu.A03 = fbUserSession;
            c23143Axu.A07 = aiThreadIdentifier;
            c23143Axu.A08 = c34781ei;
            c23143Axu.A02 = c2on;
            c23143Axu.A09 = enumC28021Bz;
            c23143Axu.A01 = savedStateHandleCreateSavedStateHandle;
            c23143Axu.A05 = AbstractC29061Hl.A02(fbUserSession, 82609);
            c23143Axu.A06 = AbstractC29061Hl.A02(fbUserSession, 82614);
            c23143Axu.A04 = AbstractC29061Hl.A02(fbUserSession, 82591);
            AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) C273418w.A0D(c23143Axu.A05);
            if (aiThreadIdentifier.A00()) {
                strA15 = String.valueOf(aiThreadIdentifier.A01);
            } else {
                strA15 = AbstractC93734aB.A15(aiThreadIdentifier.A00);
            }
            C23924BRb c23924BRbA00 = aiBotImmersiveRepository.A04.A00(strA15);
            if (c23924BRbA00 != null) {
                C25867CHn c25867CHn = C25867CHn.A00;
                Integer num = C0RG.A01;
                CK0 ck0 = CK0.A04;
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                D5S d5s = new D5S(C25879CHz.A00, C17700kr.A00);
                AbstractC22357AkI.A1R(c25867CHn, 6, num);
                C22606AoP c22606AoP = new C22606AoP();
                C22606AoP.A09(c25867CHn, c22606AoP, zA0V);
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
                D5Y d5y = new D5Y(null, null, 255, false, false, false);
                BQV bqv = new BQV();
                bqv.A01 = c23924BRbA00;
                bqv.A05 = c22606AoP;
                bqv.A02 = d5y;
                bqv.A03 = null;
                bqv.A07 = false;
                bqv.A04 = null;
                bqv.A09 = false;
                bqv.A00 = null;
                bqv.A08 = false;
                bqv.A06 = false;
                C0VW c0vwA11 = AbstractC22355AkG.A11(bqv);
                c23143Axu.A0D = c0vwA11;
                c23143Axu.A0F = AbstractC22352AkD.A0z(c0vwA11);
                Integer num2 = C0RG.A00;
                C43121ut c43121utA00 = AbstractC43111us.A00(num2, Integer.MAX_VALUE);
                c23143Axu.A0B = c43121utA00;
                InterfaceC17500kW[] interfaceC17500kWArr = {AbstractC07450Ay.A03(c43121utA00), new C22479AmJ(c23154Ay6.A0S, zA0V ? 1 : 0)};
                int i = AbstractC07300Ae.A00;
                C16X c16x = new C16X(interfaceC17500kWArr);
                C0UN c0un = new C0UN(num2, C0AR.A00, -2);
                c0un.A00 = c16x;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c23143Axu.A0C = c0un;
                c23143Axu.A0E = AbstractC22352AkD.A10(new C23956BSt((EnumC25995CMp) null, (CMG) null, (String) null, (String) null, (String) null, 63, iA04));
                c23143Axu.A00 = ProcessLifecycleOwner.newInstance;
                if (C18N.A1X(C1CO.A08(), 36325471886006803L) && (str = C23143Axu.A00(c23143Axu).A0I) != null && str.length() != 0) {
                    AbstractC42681u7.A02(null, null, new C22550AnU(c23143Axu, str, null, 8), ViewModelKt.getViewModelScope(c23143Axu), 3);
                }
                AbstractC42681u7.A02(null, null, new C29037Dlz(c23143Axu, null, 21), ViewModelKt.getViewModelScope(c23143Axu), 3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c23143Axu;
            }
            throw AnonymousClass001.A0O();
        }
        throw AbstractC22363AkO.A0h(cls);
    }
}

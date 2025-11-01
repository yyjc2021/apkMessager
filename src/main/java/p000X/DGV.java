package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGV implements ViewModelProvider.Factory {
    public FbUserSession A00;
    public Integer A01;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        Object value;
        BSU bsu;
        Integer num;
        List list;
        C24750yX.A0G(cls, 0);
        if (!cls.isAssignableFrom(C23137Axo.class)) {
            throw AbstractC22363AkO.A0h(cls);
        }
        FbUserSession fbUserSession = this.A00;
        Integer num2 = this.A01;
        C18P.A1I(fbUserSession, num2);
        C23137Axo c23137Axo = new C23137Axo();
        c23137Axo.A01 = num2;
        Integer num3 = C0RG.A01;
        C18170lm c18170lm = C18170lm.A00;
        C17700kr c17700kr = C17700kr.A00;
        AbstractC22361AkM.A0y(3, num3, c18170lm, c17700kr);
        BSU bsu2 = new BSU();
        bsu2.A01 = null;
        bsu2.A06 = false;
        bsu2.A00 = num3;
        bsu2.A05 = c18170lm;
        bsu2.A04 = c17700kr;
        bsu2.A02 = c17700kr;
        bsu2.A03 = c17700kr;
        C0VW c0vwA11 = AbstractC22355AkG.A11(bsu2);
        c23137Axo.A02 = c0vwA11;
        C0VW c0vwA00 = AbstractC07270Ab.A00(DKR.A00);
        c23137Axo.A03 = c0vwA00;
        AbstractC272018e.A05(147671);
        CTB ctb = new CTB();
        ctb.A00 = fbUserSession;
        ctb.A01 = C273318u.A00(82567);
        ctb.A02 = c17700kr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c23137Axo.A00 = ctb;
        c23137Axo.A05 = c0vwA11;
        c23137Axo.A04 = AbstractC22352AkD.A0z(c0vwA00);
        do {
            value = c0vwA11.getValue();
            bsu = (BSU) value;
            num = c23137Axo.A01;
            list = c23137Axo.A00.A02;
        } while (!c0vwA11.AH4(value, BSU.A01(num, bsu.A01, list, bsu.A02, bsu.A03, bsu.A05, false)));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23137Axo;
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

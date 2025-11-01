package p000X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.C$StoreFenceHelper;

/* renamed from: X.DGw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27974DGw implements ViewModelProvider.Factory {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C42261tN A01;
    public final /* synthetic */ Integer A02;

    public C27974DGw(FbUserSession fbUserSession, C42261tN c42261tN, Integer num) {
        this.A00 = fbUserSession;
        this.A02 = num;
        this.A01 = c42261tN;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public ViewModel create(Class cls) {
        FbUserSession fbUserSession = this.A00;
        Integer num = this.A02;
        C42261tN c42261tN = this.A01;
        C23155Ay7 c23155Ay7 = new C23155Ay7();
        c23155Ay7.A00 = fbUserSession;
        c23155Ay7.A0A = num;
        c23155Ay7.A08 = c42261tN;
        c23155Ay7.A01 = C273518x.A00(66942);
        C0VW c0vwA10 = AbstractC22352AkD.A10(new BTN((DefaultConstructorMarker) null, (InterfaceC60216UDy) null, 2, 5, false));
        c23155Ay7.A0C = c0vwA10;
        c23155Ay7.A0F = AbstractC22352AkD.A0z(c0vwA10);
        C0VW c0vwA102 = AbstractC22352AkD.A10(new BTN((DefaultConstructorMarker) null, (InterfaceC60216UDy) null, 2, 6, false));
        c23155Ay7.A0E = c0vwA102;
        c23155Ay7.A0H = AbstractC22352AkD.A0z(c0vwA102);
        C42271tO c42271tO = C42271tO.A02;
        C0VW c0vwA00 = AbstractC07270Ab.A00(c42271tO);
        c23155Ay7.A0D = c0vwA00;
        c23155Ay7.A0G = AbstractC22352AkD.A0z(c0vwA00);
        DNG dng = new DNG(c23155Ay7, 1);
        c23155Ay7.A09 = dng;
        c23155Ay7.A06 = new DNN(c23155Ay7, 1);
        DNL dnl = new DNL(c23155Ay7, 1);
        c23155Ay7.A05 = dnl;
        DNF dnf = new DNF(c23155Ay7);
        c23155Ay7.A03 = dnf;
        C477828k c477828k = (C477828k) C1C7.A02(null, fbUserSession, 82499);
        c23155Ay7.A04 = c477828k;
        C21D c21d = (C21D) C1C7.A02(null, fbUserSession, 82500);
        c23155Ay7.A07 = c21d;
        c23155Ay7.A02 = (D0X) AbstractC272018e.A05(82508);
        c23155Ay7.A0B = C22832AsQ.A00(C0RG.A0C, c23155Ay7, 38);
        c477828k.A09.add(dng);
        c477828k.A08.add(dnf);
        c21d.A08(dnl);
        if (c42261tN != null) {
            c42261tN.A04(fbUserSession, (C4FL) c23155Ay7.A0B.getValue());
            c42271tO = ((C4C0) c42261tN).A00;
        }
        c0vwA00.D60(c42271tO);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23155Ay7;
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

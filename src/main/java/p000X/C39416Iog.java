package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.LithoView;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iog, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39416Iog extends AbstractC37438Hqe {
    public static final String __redex_internal_original_name = "UnifiedResponseDemoFragment";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        List listA01;
        String str;
        C1H4 c38580IQw;
        int iA02 = C0DX.A02(441926069);
        InterfaceC44493Kxa interfaceC44493Kxa = ((KL2) A07()).A00;
        InterfaceC44493Kxa interfaceC44493Kxa2 = interfaceC44493Kxa;
        if (interfaceC44493Kxa == null) {
            Context contextRequireContext = requireContext();
            AnonymousClass473 anonymousClass473A09 = A09();
            C21483AOl c21483AOl = new C21483AOl();
            c21483AOl.A00 = contextRequireContext;
            c21483AOl.A03 = anonymousClass473A09;
            c21483AOl.A01 = this;
            c21483AOl.A02 = AbstractC93754aD.A0Y(contextRequireContext);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC44493Kxa2 = c21483AOl;
        }
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        InterfaceC44164Ks8 interfaceC44164Ks8A08 = A08();
        C24750yX.A0K(interfaceC44164Ks8A08, "null cannot be cast to non-null type com.meta.foa.cds.bottomsheet.FoaGenericContainer");
        KKK kkk = (KKK) interfaceC44164Ks8A08;
        C03R[] c03rArr = {C18N.A17(InterfaceC44222Kt4.class, new IFY(EnumC36988Hgc.A0E, kkk.A05)), C18N.A17(KKK.class, kkk)};
        C26u c26uA01 = C26D.A01(c41681s6A0I, null, 0);
        AnonymousClass473 anonymousClass473A092 = A09();
        Integer num = ((KL2) A07()).A01;
        boolean zA00 = JGK.A00(requireContext());
        C24750yX.A0H(num, 1, interfaceC44493Kxa2);
        switch (num.intValue()) {
            case 0:
                IOV iov = new IOV();
                iov.A00 = interfaceC44493Kxa2;
                iov.A01 = zA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38580IQw = iov;
                LithoView lithoViewA04 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA04;
            case 1:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A04);
                str = ConstantsKt.CAMERA_ID_BACK;
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA042 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA042;
            case 2:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A02);
                str = "2";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA0422 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA0422;
            case 3:
                listA01 = AbstractC41950JsK.A0D;
                str = "3";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA04222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA04222;
            case 4:
                listA01 = AbstractC41950JsK.A0C;
                str = "3l";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA042222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA042222;
            case 5:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A07);
                str = "4";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA0422222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA0422222;
            case 6:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A06);
                str = "5";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA04222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA04222222;
            case 7:
                listA01 = C41901JrM.A01(new C42861KOj(AbstractC16250gj.A1H(new C41901JrM(AbstractC41950JsK.A09), new C41901JrM(AbstractC41950JsK.A0A))));
                str = "6";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA042222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA042222222;
            case 8:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A03);
                str = "7";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA0422222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA0422222222;
            case 9:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A05);
                str = "8";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA04222222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA04222222222;
            case 10:
                listA01 = C41901JrM.A01(new C42861KOj(AbstractC16250gj.A1H(new C41901JrM(AbstractC41950JsK.A09), new C41901JrM(AbstractC41950JsK.A07), new C41901JrM(AbstractC41950JsK.A03))));
                str = "9";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA042222222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA042222222222;
            case 11:
                C24750yX.A0G(AbstractC41950JsK.A03, 1);
                listA01 = C41901JrM.A01(new C42862KOk(AbstractC16250gj.A1H(new C41901JrM(AbstractC41950JsK.A09), new C41901JrM(AbstractC41950JsK.A07))));
                str = "10";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA0422222222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA0422222222222;
            case 12:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A08);
                str = "11";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA04222222222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA04222222222222;
            case 13:
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7("11", C17700kr.A00, C24750yX.A07(new C41901JrM(AbstractC41950JsK.A0B)), null));
                LithoView lithoViewA042222222222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA042222222222222;
            case 14:
                listA01 = C41901JrM.A01(AbstractC41950JsK.A00);
                str = "12";
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7(str, listA01, null, null));
                LithoView lithoViewA0422222222222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA0422222222222222;
            case 15:
                c38580IQw = new C38580IQw(anonymousClass473A092, interfaceC44493Kxa2, null, null, C41691Jls.A06.A00(anonymousClass473A092), new C40977Ja7("13", C41901JrM.A01(AbstractC41950JsK.A01), null, null));
                LithoView lithoViewA04222222222222222 = LithoView.A04(AbstractC36437HSs.A0j(this), AbstractC41194Jdi.A00(this, AbstractC22352AkD.A0V(AbstractC165607oQ.A0X(c26uA01, c38580IQw), c03rArr, null), c41681s6A0I));
                C0DX.A08(-762005357, iA02);
                return lithoViewA04222222222222222;
            default:
                throw C18N.A16();
        }
    }
}

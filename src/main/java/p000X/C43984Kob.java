package p000X;

import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kob */
/* loaded from: classes8.dex */
public final class C43984Kob extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2602$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43984Kob(Object obj, int i) {
        super(1);
        this.f2602$t = i;
        this.A00 = obj;
    }

    public static C43984Kob A00(Object obj, int i) {
        return new C43984Kob(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x01f3 A[PHI: r0
      0x01f3: PHI (r0v119 kotlin.jvm.functions.Function0) = 
      (r0v60 kotlin.jvm.functions.Function0)
      (r0v66 kotlin.jvm.functions.Function0)
      (r0v69 kotlin.jvm.functions.Function0)
      (r0v118 kotlin.jvm.functions.Function0)
      (r0v120 kotlin.jvm.functions.Function0)
     binds: [B:180:0x01d0, B:169:0x0194, B:168:0x018d, B:134:0x0031, B:184:0x01f1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int length;
        Object objInvoke;
        C37463HrA c37463HrA;
        String str;
        InterfaceC44492KxZ interfaceC44492KxZ;
        Object objA02;
        Function0 function0;
        KKK kkk;
        KP3 kp3;
        Integer num;
        C49412Fr c49412FrA0g;
        Object[] objArr;
        Function2 function2A00;
        SpannableStringBuilder spannableStringBuilder;
        CharSequence charSequenceA08;
        C2JG c2jg;
        boolean z;
        int i;
        C38591IRi c38591IRi;
        switch (this.f2602$t) {
            case 0:
                throw AnonymousClass001.A0R("showBadOptionsAsInitialScreen");
            case 1:
                throw AbstractC36436HSr.A0o();
            case 2:
                throw AbstractC36436HSr.A0o();
            case 3:
                throw AnonymousClass001.A0R("feedbackOptionsProvider");
            case 4:
                c37463HrA = (C37463HrA) this.A00;
                str = "WriteWithAIFeedbackBottomSheet";
                c37463HrA.A06(str);
                return C0Es.A00;
            case 5:
                c37463HrA = (C37463HrA) this.A00;
                str = "WriteWithAIBadReasonBottomSheet";
                c37463HrA.A06(str);
                return C0Es.A00;
            case 6:
                ((InterfaceC44248KtU) this.A00).cancel();
                return C0Es.A00;
            case 7:
                JV2 jv2 = (JV2) obj;
                C24750yX.A0G(jv2, 0);
                interfaceC44492KxZ = (InterfaceC44492KxZ) this.A00;
                if (interfaceC44492KxZ != null) {
                    if (jv2 instanceof C25875CHv) {
                        objA02 = jv2.A02();
                        if (objA02 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        interfaceC44492KxZ.onSuccess(objA02);
                    } else {
                        interfaceC44492KxZ.onFailure(AbstractC36441HSw.A0G(jv2));
                    }
                }
                return C0Es.A00;
            case 8:
                JV2 jv22 = (JV2) obj;
                C24750yX.A0G(jv22, 0);
                boolean z2 = jv22 instanceof C25875CHv;
                interfaceC44492KxZ = (InterfaceC44492KxZ) this.A00;
                if (z2) {
                    if (interfaceC44492KxZ != null) {
                        objA02 = jv22.A02();
                        if (objA02 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        interfaceC44492KxZ.onSuccess(objA02);
                    }
                } else if (interfaceC44492KxZ != null) {
                    interfaceC44492KxZ.onFailure(AbstractC36441HSw.A0G(jv22));
                }
                return C0Es.A00;
            case 9:
                function0 = ((IR8) this.A00).A03;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 10:
                function0 = ((IR4) this.A00).A0C;
                if (function0 != null) {
                }
                return C0Es.A00;
            case 11:
                C24750yX.A0G(obj, 0);
                ((IR5) this.A00).A03.invoke(obj);
                return C0Es.A00;
            case 12:
            case 20:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 13:
                kkk = (KKK) obj;
                C24750yX.A0G(kkk, 0);
                kp3 = (KP3) this.A00;
                if (!C24750yX.areEqual(kp3.A00, kkk)) {
                    kp3.A00 = kkk;
                    function0 = kp3.A05;
                    function0.invoke();
                }
                return C0Es.A00;
            case 14:
                kkk = (KKK) obj;
                C24750yX.A0G(kkk, 0);
                kp3 = ((C41969Jsg) this.A00).A03;
                if (kp3 != null) {
                    if (!C24750yX.areEqual(kp3.A00, kkk)) {
                    }
                }
                return C0Es.A00;
            case 15:
                num = C0RG.A04;
                AbstractC41144Jct.A01(AbstractC41826JoJ.A02(num, false), this.A00);
                return C0Es.A00;
            case 16:
                num = IPL.A06;
                AbstractC41144Jct.A01(AbstractC41826JoJ.A02(num, false), this.A00);
                return C0Es.A00;
            case 17:
                num = IPM.A06;
                AbstractC41144Jct.A01(AbstractC41826JoJ.A02(num, false), this.A00);
                return C0Es.A00;
            case 18:
                function0 = ((C38504INx) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
            case 19:
                function0 = ((C38504INx) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case 21:
                AbstractC22352AkD.A1P(obj);
                length = ((CharSequence) this.A00).length();
                return Integer.valueOf(length);
            case 22:
            case 23:
            case 24:
                ((C1075453g) this.A00).A01(Integer.valueOf(AnonymousClass001.A01(obj)));
                return C0Es.A00;
            case 25:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C38587IRd c38587IRd = (C38587IRd) this.A00;
                c49412FrA0g.A02(C36628Had.A00(c38587IRd, 48), new Object[]{Float.valueOf(c38587IRd.A03), Float.valueOf(c38587IRd.A01), Integer.valueOf(c38587IRd.A04), Integer.valueOf(c38587IRd.A05), Float.valueOf(c38587IRd.A02), c38587IRd.A07});
                objArr = new Object[]{Float.valueOf(c38587IRd.A00)};
                function2A00 = C36628Had.A00(c38587IRd, 49);
                c49412FrA0g.A02(function2A00, objArr);
                return C0Es.A00;
            case 26:
                spannableStringBuilder = (SpannableStringBuilder) obj;
                C24750yX.A0G(spannableStringBuilder, 0);
                charSequenceA08 = ((C40939JYt) this.A00).A01;
                spannableStringBuilder.append(charSequenceA08);
                return C0Es.A00;
            case 27:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C38572IQo c38572IQo = (C38572IQo) this.A00;
                View viewA00 = c4b5.A00();
                InterfaceC44640Kzz interfaceC44640Kzz = c38572IQo.A01;
                if (interfaceC44640Kzz != null) {
                    interfaceC44640Kzz.CEE(viewA00, c38572IQo.A00, C24750yX.A07(c38572IQo.A02), 0, false);
                }
                return C0Es.A00;
            case 28:
                ((C2JG) this.A00).A05(new C22397Akx(AnonymousClass001.A01(obj), 29));
                return C0Es.A00;
            case 29:
                c2jg = (C2JG) this.A00;
                z = false;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 30:
                num = IOA.A00;
                AbstractC41144Jct.A01(AbstractC41826JoJ.A02(num, false), this.A00);
                return C0Es.A00;
            case 31:
                C2KF c2kf = (C2KF) obj;
                C24750yX.A0G(c2kf, 0);
                Object obj2 = c2kf.A00;
                if ((obj2 instanceof NestedScrollView) && obj2 != null) {
                    AbstractC22352AkD.A1V(this.A00, obj2);
                }
                return C0Es.A00;
            case 32:
                View view = (View) obj;
                C24750yX.A0G(view, 0);
                z = true;
                if (!view.canScrollVertically(1) && !AbstractC22354AkF.A1Z(view)) {
                    z = false;
                }
                c2jg = (C2JG) this.A00;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CharSequence charSequence = (CharSequence) obj;
                C24750yX.A0G(charSequence, 0);
                return IR3.A05(null, (IR3) this.A00, charSequence);
            case 34:
                spannableStringBuilder = (SpannableStringBuilder) obj;
                C24750yX.A0G(spannableStringBuilder, 0);
                charSequenceA08 = AbstractC480029j.A08((C2H4) this.A00, 2132026586);
                spannableStringBuilder.append(charSequenceA08);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InterfaceC44585Kz5 interfaceC44585Kz5 = ((C39419Ioj) this.A00).A00;
                if (interfaceC44585Kz5 != null) {
                    interfaceC44585Kz5.BvN();
                }
                return C0Es.A00;
            case 36:
                InterfaceC44585Kz5 interfaceC44585Kz52 = ((C39419Ioj) this.A00).A00;
                if (interfaceC44585Kz52 != null) {
                    interfaceC44585Kz52.BvJ();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C38591IRi c38591IRi2 = (C38591IRi) this.A00;
                objArr = new Object[]{c38591IRi2.A03, c38591IRi2.A02, c38591IRi2.A01, c38591IRi2.A00};
                i = 7;
                c38591IRi = c38591IRi2;
                function2A00 = new C36488HVg(c38591IRi, i);
                c49412FrA0g.A02(function2A00, objArr);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C38593IRk c38593IRk = (C38593IRk) this.A00;
                objArr = new Object[]{c38593IRk.A00};
                i = 8;
                c38591IRi = c38593IRk;
                function2A00 = new C36488HVg(c38591IRi, i);
                c49412FrA0g.A02(function2A00, objArr);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C38589IRf c38589IRf = (C38589IRf) this.A00;
                objArr = new Object[]{c38589IRf.A00};
                i = 9;
                c38591IRi = c38589IRf;
                function2A00 = new C36488HVg(c38591IRi, i);
                c49412FrA0g.A02(function2A00, objArr);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                BtU btU = (BtU) this.A00;
                objArr = new Object[]{btU.A03, btU.A02};
                i = 10;
                c38591IRi = btU;
                function2A00 = new C36488HVg(c38591IRi, i);
                c49412FrA0g.A02(function2A00, objArr);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                function0 = ((IO1) this.A00).A07;
                if (function0 != null) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((Function1) this.A00).invoke(C18N.A0l(AnonymousClass001.A01(obj)));
                return C0Es.A00;
            case 44:
                int iA01 = AnonymousClass001.A01(obj);
                int i2 = ((C24451Bg0) this.A00).A00;
                if (iA01 == i2) {
                    length = i2;
                } else {
                    length = i2 + 1;
                    if (iA01 < i2) {
                        length = i2 - 1;
                    }
                }
                return Integer.valueOf(length);
            case 45:
                Function1 function1 = ((C38494INn) this.A00).A06;
                if (function1 == null || (objInvoke = function1.invoke(obj)) == null) {
                    return Integer.valueOf(obj != null ? obj.hashCode() : 0);
                }
                return objInvoke;
            case 46:
                C39655Isj c39655Isj = (C39655Isj) this.A00;
                boolean z3 = c39655Isj.A02.A07;
                AnonymousClass473 anonymousClass473 = ((AbstractC41978Jt9) c39655Isj).A01;
                C37465HrF c37465HrF = c39655Isj.A03;
                if (z3) {
                    if (c37465HrF != null) {
                        C41782JnS c41782JnS = c39655Isj.A01;
                        C24750yX.A0G(c41782JnS, 3);
                        IM6 im6 = new IM6();
                        im6.A00 = anonymousClass473;
                        im6.A02 = c37465HrF;
                        im6.A01 = c41782JnS;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return im6;
                    }
                } else if (c37465HrF != null) {
                    return new C38528IOv(anonymousClass473, c39655Isj.A01, c37465HrF);
                }
                C24750yX.A0O("nuxViewModel");
                throw C0RU.createAndThrow();
            default:
                spannableStringBuilder = (SpannableStringBuilder) obj;
                C24750yX.A0G(spannableStringBuilder, 0);
                charSequenceA08 = (CharSequence) ((C03R) this.A00).first;
                spannableStringBuilder.append(charSequenceA08);
                return C0Es.A00;
        }
    }
}

package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hx1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37761Hx1 extends C62082rd {
    public static final String __redex_internal_original_name = "MsgConsentFlowBottomSheetFragment";
    public C47965MrG A00;
    public C38281IEq A01;
    public C40186J4a A02;
    public C118825ig A03;
    public String A04;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String strA0G;
        Integer numA00;
        Integer numA002;
        InterfaceC44543KyP interfaceC44543KyPA0B;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        InterfaceC44543KyP interfaceC44543KyPAnO2;
        HTZ htzB0l;
        String string = requireArguments().getString("prompt_id");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        this.A04 = string;
        C40186J4a c40186J4a = (C40186J4a) D2U.A01.get(string);
        if (c40186J4a == null) {
            String str = this.A04;
            if (str == null) {
                C24750yX.A0O("promptId");
                throw C0RU.createAndThrow();
            }
            AbstractC47338MgR.A00(this, str);
            return;
        }
        this.A02 = c40186J4a;
        HTZ htz = c40186J4a.A02;
        if (htz == null || (strA0G = htz.A0G()) == null) {
            strA0G = "default";
        }
        Integer numA003 = null;
        if (htz != null) {
            numA003 = JF3.A00(htz, 38);
            numA00 = JF3.A00(htz, 43);
            numA002 = JF3.A00(htz, 42);
            interfaceC44543KyPA0B = htz.A0B();
            interfaceC44543KyPAnO = htz.AnO(41);
            interfaceC44543KyPAnO2 = htz.AnO(40);
            htzB0l = htz.B0l(140);
        } else {
            numA00 = null;
            numA002 = null;
            interfaceC44543KyPA0B = null;
            interfaceC44543KyPAnO = null;
            interfaceC44543KyPAnO2 = null;
            htzB0l = null;
        }
        C38281IEq c38281IEq = new C38281IEq();
        c38281IEq.A07 = strA0G;
        c38281IEq.A06 = numA003;
        c38281IEq.A05 = numA00;
        c38281IEq.A04 = numA002;
        c38281IEq.A03 = interfaceC44543KyPA0B;
        c38281IEq.A02 = interfaceC44543KyPAnO;
        c38281IEq.A01 = interfaceC44543KyPAnO2;
        c38281IEq.A00 = htzB0l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c38281IEq;
        this.A03 = c40186J4a.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        InterfaceC44543KyP interfaceC44543KyP;
        InterfaceC44543KyP interfaceC44543KyP2;
        InterfaceC44543KyP interfaceC44543KyP3;
        C03G c03gA0x;
        int i;
        LithoView lithoViewA01;
        View viewOnCreateView;
        int i2;
        int iA02 = C0DX.A02(-1216010706);
        C24750yX.A0G(layoutInflater, 0);
        if (this.A02 != null) {
            MigColorScheme migColorSchemeA0k = AbstractC22362AkN.A0k(this);
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            LD7 ld7A00 = LGQ.A00(this, (C47653Mly) AbstractC272018e.A05(66311), migColorSchemeA0k, null, null, 24);
            C38281IEq c38281IEq = this.A01;
            String str = "options";
            if (c38281IEq != null) {
                int iA00 = JF2.A00(fragmentActivityRequireActivity, c38281IEq.A00);
                boolean zA01 = C0BV.A01(iA00);
                C40186J4a c40186J4a = this.A02;
                if (c40186J4a == null) {
                    str = "promptDisplayParameter";
                } else {
                    HYD hyd = c40186J4a.A01;
                    if (hyd == null) {
                        IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                        C0DX.A08(957309833, iA02);
                        throw illegalStateExceptionA0O;
                    }
                    AbstractC272018e.A05(115549);
                    C38281IEq c38281IEq2 = this.A01;
                    if (c38281IEq2 != null) {
                        C118825ig c118825ig = this.A03;
                        boolean zAreEqual = C24750yX.areEqual(c38281IEq2.A07, "cds");
                        Integer num = c38281IEq2.A06;
                        Integer num2 = c38281IEq2.A05;
                        if (zAreEqual) {
                            Integer num3 = c38281IEq2.A04;
                            interfaceC44543KyP = c38281IEq2.A03;
                            interfaceC44543KyP2 = c38281IEq2.A01;
                            interfaceC44543KyP3 = c38281IEq2.A02;
                            Context contextRequireContext = requireContext();
                            int iA002 = C36830Hdz.A00(zA01, true);
                            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                            gradientDrawableA0c.setColor(iA002);
                            Integer num4 = C0RG.A0C;
                            float fA00 = AbstractC41124JcZ.A00(contextRequireContext, AbstractC36439HSu.A0N(num4).AIi(num4));
                            float[] fArr = new float[8];
                            AbstractC22353AkE.A1W(fArr, fA00, 0, 1, 2);
                            fArr[3] = fA00;
                            AbstractC165637oT.A1U(fArr, 0.0f);
                            gradientDrawableA0c.setCornerRadii(fArr);
                            C36830Hdz c36830Hdz = new C36830Hdz(contextRequireContext, AbstractC36863HeY.A00(fA00), 0.08f, C36830Hdz.A00(zA01, true));
                            c03gA0x = AbstractC22352AkD.A0x();
                            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                            C29976E3r c29976E3r = new C29976E3r(c03gA0x, 17);
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(fragmentActivityRequireActivity2);
                            C26u c26uA01 = C26D.A01(c41681s6A0L, null, 0);
                            c26uA01.A0T();
                            c26uA01.A1Q(AbstractC22352AkD.A06(0));
                            C26u c26uA012 = C26D.A01(c41681s6A0L, null, 0);
                            c26uA012.A0G();
                            C29Y c29y = C29X.A02;
                            AbstractC22355AkG.A1C(c26uA012, c26uA01, new HYK(null, C61682qx.A00(C61682qx.A00(null, C0RG.A0u, 0, (num2 != null ? num2.intValue() : 0L) | 9221401712017801216L), C0RG.A15, 0, num3 != null ? 9221401712017801216L | num3.intValue() : 9221401714165284863L), hyd, ld7A00, new C42747KJu(c29976E3r, 2), null));
                            LithoView lithoViewA04 = LithoView.A04(AbstractC22352AkD.A0L(fragmentActivityRequireActivity2), AbstractC36440HSv.A0O(c26uA01.A00, AbstractC22352AkD.A0L(fragmentActivityRequireActivity2)));
                            C24750yX.A0F(lithoViewA04);
                            C37396HpZ c37396HpZ = new C37396HpZ(fragmentActivityRequireActivity2);
                            c37396HpZ.A01 = lithoViewA04;
                            c37396HpZ.A00 = c36830Hdz;
                            AbstractC36436HSr.A17(c36830Hdz);
                            AbstractC36436HSr.A17(lithoViewA04);
                            C125605vf c125605vf = new C125605vf(-1, -2);
                            c125605vf.A0u = lithoViewA04.getId();
                            c125605vf.A0F = lithoViewA04.getId();
                            c36830Hdz.setLayoutParams(c125605vf);
                            c37396HpZ.addView(c36830Hdz);
                            c37396HpZ.addView(lithoViewA04);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (num != null) {
                                int iIntValue = num.intValue();
                                c26uA01.A19(iIntValue);
                                if (iIntValue != ((ConstraintLayout) c37396HpZ).A01) {
                                    ((ConstraintLayout) c37396HpZ).A01 = iIntValue;
                                    c37396HpZ.requestLayout();
                                }
                                if (iIntValue != c37396HpZ.A03) {
                                    c37396HpZ.A03 = iIntValue;
                                    c37396HpZ.requestLayout();
                                }
                                ECG.A1A(c37396HpZ, -1, -2);
                                c37396HpZ.setBackground(gradientDrawableA0c);
                                i = 13;
                                lithoViewA01 = c37396HpZ;
                            } else {
                                int iIntValue2 = num3 != null ? num3.intValue() : Integer.MAX_VALUE;
                                if (iIntValue2 != ((ConstraintLayout) c37396HpZ).A01) {
                                    ((ConstraintLayout) c37396HpZ).A01 = iIntValue2;
                                    c37396HpZ.requestLayout();
                                }
                                int iIntValue3 = num2 != null ? num2.intValue() : 0;
                                if (iIntValue3 != c37396HpZ.A03) {
                                    c37396HpZ.A03 = iIntValue3;
                                    c37396HpZ.requestLayout();
                                }
                                ECG.A1A(c37396HpZ, -1, -2);
                                c37396HpZ.setBackground(gradientDrawableA0c);
                                i = 13;
                                lithoViewA01 = c37396HpZ;
                            }
                        } else {
                            Integer num5 = c38281IEq2.A04;
                            interfaceC44543KyP = c38281IEq2.A03;
                            interfaceC44543KyP2 = c38281IEq2.A01;
                            interfaceC44543KyP3 = c38281IEq2.A02;
                            c03gA0x = AbstractC22352AkD.A0x();
                            GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
                            gradientDrawableA0c2.setColor(iA00);
                            float fA002 = AbstractC41124JcZ.A00(requireActivity(), 16.0f);
                            float[] fArr2 = new float[8];
                            AbstractC22353AkE.A1W(fArr2, fA002, 0, 1, 2);
                            fArr2[3] = fA002;
                            AbstractC165637oT.A1U(fArr2, 0.0f);
                            gradientDrawableA0c2.setCornerRadii(fArr2);
                            FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
                            C29976E3r c29976E3r2 = new C29976E3r(c03gA0x, 18);
                            C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(fragmentActivityRequireActivity3);
                            C26u c26uA013 = C26D.A01(c41681s6A0L2, null, 0);
                            if (num != null) {
                                c26uA013.A19(num.intValue());
                            }
                            c26uA013.A0T();
                            c26uA013.A1Q(AbstractC22352AkD.A06(0));
                            C26u c26uA014 = C26D.A01(c41681s6A0L2, null, 0);
                            c26uA014.A0G();
                            C29Y c29y2 = C29X.A02;
                            AbstractC22355AkG.A1C(c26uA014, c26uA013, new HYK(null, C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A0u, 0, (num2 != null ? num2.intValue() : 0L) | 9221401712017801216L), C0RG.A15, 0, num5 != null ? 9221401712017801216L | num5.intValue() : 9221401714165284863L), C0RG.A00, gradientDrawableA0c2, 2), hyd, ld7A00, new C42747KJu(c29976E3r2, 1), null));
                            i = 14;
                            lithoViewA01 = LithoView.A01(fragmentActivityRequireActivity3, c26uA013.A00);
                        }
                        C47965MrG c47965MrG = new C47965MrG(lithoViewA01, this, hyd, interfaceC44543KyP, interfaceC44543KyP3, interfaceC44543KyP2, num, new C22688Apo(i, c03gA0x, c118825ig));
                        this.A00 = c47965MrG;
                        Window window = c47965MrG.A00.getWindow();
                        if (window != null) {
                            C43411vV.A02(window, iA00);
                            C43411vV.A03(window, zA01);
                        }
                        viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
                        i2 = -119351958;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        i2 = 1046817427;
        C0DX.A08(i2, iA02);
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-1042907762);
        super.onStart();
        C47965MrG c47965MrG = this.A00;
        if (c47965MrG != null) {
            c47965MrG.A00.show();
        }
        C0DX.A08(-745491653, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        FragmentActivity activity;
        int iA02 = C0DX.A02(1407474426);
        if (this.mRemoving && this.A00 != null && (activity = getActivity()) != null && !activity.isDestroyed()) {
            C47965MrG c47965MrG = this.A00;
            if (c47965MrG == null) {
                C24750yX.A0O("bottomSheetDialogDelegate");
                throw C0RU.createAndThrow();
            }
            LEK lek = c47965MrG.A00;
            if (lek.isShowing()) {
                lek.dismiss();
            }
        }
        super.onStop();
        C0DX.A08(1960943590, iA02);
    }
}

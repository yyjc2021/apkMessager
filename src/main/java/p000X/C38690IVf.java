package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.forked.viewer.model.ViewerInfo;
import com.facebook.messaging.montage.forked.viewer.overlays.slider.model.FbSliderVoteModel;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.AbstractMap;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.IVf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38690IVf extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EH0 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36408HRi A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33194FlV A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EKN A05;

    public C38690IVf() {
        super("FbSliderStickerComponent");
    }

    public static final FbSliderVoteModel A05(User user, float f) {
        String str = user.A17;
        C2N6.A07(str, "id");
        String strA06 = user.A06();
        ViewerInfo viewerInfo = new ViewerInfo();
        C2N6.A07(str, "id");
        viewerInfo.A00 = str;
        viewerInfo.A01 = strA06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbSliderVoteModel fbSliderVoteModel = new FbSliderVoteModel();
        fbSliderVoteModel.A00 = f;
        fbSliderVoteModel.A01 = viewerInfo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fbSliderVoteModel;
    }

    public static IHN A06(C41681s6 c41681s6) {
        C38690IVf c38690IVf = new C38690IVf();
        IHN ihn = new IHN(c38690IVf, c41681s6, 0, 0);
        ihn.A03 = new String[]{"bucket", "bucketType", "currentCard", "delegate", "fbUserSession", "loggingDelegate"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        ihn.A02 = bitSetA1D;
        ihn.A01 = c38690IVf;
        ihn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ihn;
    }

    public static HashMap A07(Object obj, AbstractMap abstractMap, int i, int i2) {
        abstractMap.put(obj, new C40764JRj(i, i2));
        HashMap map = J1P.A00;
        C24750yX.A0F(map);
        return map;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW0();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C24750yX.A0G(c44301x5, 4);
        c44301x5.A00 = View.MeasureSpec.getSize(i2);
        c44301x5.A01 = View.MeasureSpec.getSize(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x047c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        int i;
        int i2;
        C40764JRj c40764JRj;
        C40291J8m c40291J8m;
        String str;
        C37097HiU c37097HiU;
        SpannableString spannableStringA0d;
        Spannable spannable;
        int i3;
        int iRgb;
        String str2;
        IW0 iw0 = (IW0) AbstractC165617oR.A0K(c41681s6);
        ViewGroup viewGroup = (ViewGroup) obj;
        FbUserSession fbUserSession = this.A01;
        InterfaceC36408HRi interfaceC36408HRi = this.A03;
        EKN ekn = this.A05;
        C33194FlV c33194FlV = this.A04;
        EH0 eh0 = this.A02;
        ViewOnTouchListenerC37114Hil viewOnTouchListenerC37114Hil = iw0.A00;
        C24750yX.A0G(viewGroup, 1);
        AbstractC93764aE.A0k(2, fbUserSession, interfaceC36408HRi, ekn);
        C18O.A1P(c33194FlV, 5, eh0);
        C24750yX.A0G(viewOnTouchListenerC37114Hil, 8);
        Context context = c41681s6.A0C;
        EKY eky = (EKY) AbstractC165607oQ.A13(context, 101161);
        Executor executorA17 = ECI.A17();
        C40762JRh c40762JRh = (C40762JRh) C1C7.A02(null, fbUserSession, 114933);
        View childAt = viewGroup.getChildAt(0);
        C24750yX.A0K(childAt, ECE.A00(0));
        ImageView imageView = (ImageView) childAt;
        View childAt2 = viewGroup.getChildAt(1);
        C24750yX.A0K(childAt2, ECE.A00(186));
        ViewGroup viewGroup2 = (ViewGroup) childAt2;
        View childAt3 = viewGroup.getChildAt(2);
        ImmutableList immutableListAoa = interfaceC36408HRi.Aoa();
        C24750yX.A0C(immutableListAoa);
        EJK ejk = (EJK) AbstractC12100Xa.A0Y(AbstractC33169Fl6.A00(immutableListAoa, ECE.A00(387)));
        C24750yX.A0G(ejk, 0);
        C58462jc c58462jcA0K = C18N.A0K(ejk, -57918371, 864418276);
        if (c58462jcA0K == null) {
            throw AnonymousClass001.A0O();
        }
        Map map = c40762JRh.A01;
        String strA0m = c58462jcA0K.A0m();
        if (map.containsKey(strA0m)) {
            int intValue = c58462jcA0K.getIntValue(-1085479528);
            Object obj2 = map.get(strA0m);
            C24750yX.A0F(obj2);
            if (intValue > ((C40291J8m) obj2).A04) {
                String strA0m2 = c58462jcA0K.A0m();
                c40762JRh.A00.put(strA0m2, ejk.BOS());
                String strA0t = ejk.A0t(2036780306);
                int color = strA0t == null ? 0 : Color.parseColor(AbstractC10760Rg.A0N(strA0t, '#'));
                boolean booleanValue = c58462jcA0K.getBooleanValue(-282985720);
                String strA0t2 = ejk.A0t(96632902);
                C58462jc c58462jcA0K2 = C18N.A0K(ejk, -1030340122, -1672642741);
                String strA0k = c58462jcA0K2 != null ? c58462jcA0K2.A0k() : null;
                String strA0t3 = ejk.A0t(-1648472118);
                int color2 = strA0t3 != null ? Color.parseColor(AbstractC10760Rg.A0N(strA0t3, '#')) : 0;
                float doubleValue = ((float) c58462jcA0K.getDoubleValue(1124422903)) / 100.0f;
                float doubleValue2 = ((float) c58462jcA0K.getDoubleValue(-1058048922)) / 100.0f;
                int intValue2 = c58462jcA0K.getIntValue(-1085479528);
                C40291J8m c40291J8m2 = new C40291J8m();
                c40291J8m2.A02 = color;
                c40291J8m2.A08 = booleanValue;
                c40291J8m2.A05 = strA0t2;
                c40291J8m2.A06 = strA0m2;
                c40291J8m2.A07 = strA0k;
                c40291J8m2.A03 = color2;
                c40291J8m2.A00 = doubleValue;
                c40291J8m2.A01 = doubleValue2;
                c40291J8m2.A04 = intValue2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(strA0m2, c40291J8m2);
            }
        }
        String strA0m3 = c58462jcA0K.A0m();
        if (strA0m3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Object obj3 = map.get(strA0m3);
        if (obj3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C40291J8m c40291J8m3 = (C40291J8m) obj3;
        View rootView = viewGroup.getRootView();
        C24750yX.A0C(rootView);
        Object obj4 = c40762JRh.A00.get(strA0m3);
        if (obj4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C58462jc c58462jc = (C58462jc) obj4;
        C18O.A1L(c58462jc, 2, eky);
        EIM eimAyG = interfaceC36408HRi.AyG();
        if (eimAyG == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        int i4 = eimAyG.A02;
        EIM eimAyG2 = interfaceC36408HRi.AyG();
        if (eimAyG2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        EKZ ekzA02 = eky.A02(rootView, fbUserSession, c58462jc, new IFC(i4, eimAyG2.A01, 0), rootView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f) * 2);
        GJQ gjq = EKY.A01;
        gjq.A01(imageView, ekzA02);
        gjq.A01(viewGroup2, ekzA02);
        Context contextA0B = AbstractC93734aB.A0B(imageView);
        ChoreographerFrameCallbackC37124Hiv choreographerFrameCallbackC37124Hiv = new ChoreographerFrameCallbackC37124Hiv();
        choreographerFrameCallbackC37124Hiv.A0B = AnonymousClass001.A0t();
        choreographerFrameCallbackC37124Hiv.A0A = AnonymousClass001.A0t();
        choreographerFrameCallbackC37124Hiv.A06 = AbstractC36435HSq.A0Y();
        choreographerFrameCallbackC37124Hiv.A07 = new TextPaint(1);
        choreographerFrameCallbackC37124Hiv.A09 = "\u1f60d";
        Resources resources = contextA0B.getResources();
        choreographerFrameCallbackC37124Hiv.A03 = resources.getDimensionPixelSize(2132344901);
        choreographerFrameCallbackC37124Hiv.A05 = resources.getDimensionPixelSize(2132344901);
        choreographerFrameCallbackC37124Hiv.A04 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str3 = c40291J8m3.A05;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        choreographerFrameCallbackC37124Hiv.A09 = str3;
        User user = (User) AbstractC272018e.A05(66265);
        viewOnTouchListenerC37114Hil.A0D = c40291J8m3;
        FbUserSession fbUserSessionA0A = ECJ.A0A(viewOnTouchListenerC37114Hil.A0C);
        C40291J8m c40291J8m4 = viewOnTouchListenerC37114Hil.A0D;
        if (c40291J8m4 == null) {
            i = -1;
            i2 = -16777216;
        } else {
            i = c40291J8m4.A02;
            i2 = c40291J8m4.A03;
        }
        if (J1P.A00 == null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            J1P.A00 = mapA0w;
            HashMap mapA07 = A07(-21888, A07(-10824391, A07(-19712, A07(-357922, A07(-15090945, A07(-1212201, mapA0w, -1212201, -15127041), -15090945, -10450957), -357922, -52962), -19712, -36777), -10824391, -16721024), -21888, -688018);
            C40764JRj c40764JRj2 = new C40764JRj();
            c40764JRj2.A01 = -13421773;
            c40764JRj2.A00 = -16777216;
            c40764JRj2.A02 = 536870911;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            mapA07.put(-13421773, c40764JRj2);
        }
        HashMap map2 = J1P.A00;
        Boolean boolValueOf = map2 != null ? Boolean.valueOf(map2.containsKey(Integer.valueOf(i))) : null;
        C24750yX.A0F(boolValueOf);
        if (boolValueOf.booleanValue()) {
            HashMap map3 = J1P.A00;
            if (map3 == null || (c40764JRj = (C40764JRj) map3.get(Integer.valueOf(i))) == null) {
                AbstractC165617oR.A10(PorterDuff.Mode.SRC, viewOnTouchListenerC37114Hil.A0A.mutate(), i);
            }
            C37109Hig c37109Hig = viewOnTouchListenerC37114Hil.A0G;
            c40291J8m = viewOnTouchListenerC37114Hil.A0D;
            if (c40291J8m != null || (str = c40291J8m.A07) == null) {
                str = "";
            }
            FbUserSession fbUserSessionA04 = C273418w.A04(c37109Hig.A00);
            c37097HiU = c37109Hig.A01;
            C24750yX.A0G(fbUserSessionA04, 0);
            spannableStringA0d = AbstractC36435HSq.A0d(str);
            spannable = c37097HiU.A03;
            if (spannable != null || !spannable.equals(spannableStringA0d)) {
                c37097HiU.A03 = spannableStringA0d;
                C37097HiU.A00(c37097HiU);
                c37097HiU.invalidateSelf();
            }
            c37109Hig.invalidateSelf();
            c37109Hig.A01.A03(i2);
            c37109Hig.invalidateSelf();
            ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him = viewOnTouchListenerC37114Hil.A0F;
            C37084HiH c37084HiH = viewOnTouchListenerC37115Him.A0G;
            c37084HiH.A01 = i;
            c37084HiH.invalidateSelf();
            i3 = viewOnTouchListenerC37115Him.A08;
            iRgb = viewOnTouchListenerC37115Him.A04;
            if (i3 == iRgb) {
                if (i != -1) {
                    iRgb = ((double) (((((((float) Color.red(i)) / 255.0f) * 299.0f) + ((((float) Color.green(i)) / 255.0f) * 587.0f)) + ((((float) Color.blue(i)) / 255.0f) * 114.0f)) / 1000.0f)) < 0.25d ? 16777215 | (((int) (0.25f * 255.0f)) << 24) : Color.rgb(Math.max(Color.red(i) - 30, 0), Math.max(Color.green(i) - 30, 0), Math.max(Color.blue(i) - 30, 0));
                }
                viewOnTouchListenerC37115Him.A08 = iRgb;
                i3 = iRgb;
            }
            viewOnTouchListenerC37115Him.A0B.setColor(i3);
            viewOnTouchListenerC37115Him.A0A = i2 != -1 ? -1 : viewOnTouchListenerC37115Him.A06;
            if (i2 != -1) {
                i2 = viewOnTouchListenerC37115Him.A05;
            }
            viewOnTouchListenerC37115Him.A09 = i2;
            ViewOnTouchListenerC37115Him.A01(AbstractC36436HSr.A0J(viewOnTouchListenerC37115Him), viewOnTouchListenerC37115Him);
            viewOnTouchListenerC37115Him.invalidateSelf();
            ViewOnTouchListenerC37114Hil.A00(fbUserSessionA0A, viewOnTouchListenerC37114Hil);
            str2 = c40291J8m3.A06;
            if (str2 != null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (c40291J8m3.A08) {
                FbSliderVoteModel fbSliderVoteModel = (FbSliderVoteModel) c40762JRh.A02.get(str2);
                viewOnTouchListenerC37114Hil.A0F.A0L = fbSliderVoteModel == null;
                if (fbSliderVoteModel != null) {
                    viewOnTouchListenerC37114Hil.A0E = fbSliderVoteModel;
                    ViewOnTouchListenerC37114Hil.A00(fbUserSession, viewOnTouchListenerC37114Hil);
                }
            } else {
                viewOnTouchListenerC37114Hil.A0F.A0L = false;
                FbSliderVoteModel fbSliderVoteModelA05 = A05(user, c40291J8m3.A00);
                C24750yX.A0G(fbSliderVoteModelA05, 1);
                viewOnTouchListenerC37114Hil.A0E = fbSliderVoteModelA05;
                ViewOnTouchListenerC37114Hil.A00(fbUserSession, viewOnTouchListenerC37114Hil);
                C24750yX.A0G(str2, 0);
                c40762JRh.A02.remove(str2);
            }
            int iHeight = (int) ekzA02.A01.height();
            viewOnTouchListenerC37114Hil.A01 = 0;
            viewOnTouchListenerC37114Hil.A00 = iHeight / viewOnTouchListenerC37114Hil.getIntrinsicHeight();
            viewOnTouchListenerC37114Hil.A01 = iHeight;
            viewOnTouchListenerC37114Hil.invalidateSelf();
            View viewA0L = AbstractC36436HSr.A0L(0, viewGroup2);
            String str4 = ((EIG) interfaceC36408HRi).A01.A0G;
            if (str4 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            viewOnTouchListenerC37114Hil.A0F.A0H = new C41640Jkw(context, viewA0L, imageView, fbUserSession, c40762JRh, choreographerFrameCallbackC37124Hiv, viewOnTouchListenerC37114Hil, eh0, c33194FlV, ekn, user, str4, executorA17);
            ViewOnTouchListenerC42255K0m.A00(imageView, viewOnTouchListenerC37114Hil, 8);
            imageView.setImageDrawable(viewOnTouchListenerC37114Hil);
            childAt3.setBackground(choreographerFrameCallbackC37124Hiv);
            return;
        }
        c40764JRj = new C40764JRj();
        c40764JRj.A01 = -4652876;
        c40764JRj.A00 = -720896;
        c40764JRj.A02 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i5 = c40764JRj.A02;
        if (i5 != 0) {
            viewOnTouchListenerC37114Hil.A0F.A08 = i5;
            DisplayMetrics displayMetricsA08 = C18O.A08(viewOnTouchListenerC37114Hil.A09);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{c40764JRj.A01, c40764JRj.A00});
            gradientDrawable.setCornerRadius((displayMetricsA08.densityDpi / 160.0f) * 10.0f);
            viewOnTouchListenerC37114Hil.A0A = gradientDrawable;
        }
        C37109Hig c37109Hig2 = viewOnTouchListenerC37114Hil.A0G;
        c40291J8m = viewOnTouchListenerC37114Hil.A0D;
        if (c40291J8m != null) {
            str = "";
        }
        FbUserSession fbUserSessionA042 = C273418w.A04(c37109Hig2.A00);
        c37097HiU = c37109Hig2.A01;
        C24750yX.A0G(fbUserSessionA042, 0);
        spannableStringA0d = AbstractC36435HSq.A0d(str);
        spannable = c37097HiU.A03;
        if (spannable != null) {
            c37097HiU.A03 = spannableStringA0d;
            C37097HiU.A00(c37097HiU);
            c37097HiU.invalidateSelf();
        }
        c37109Hig2.invalidateSelf();
        c37109Hig2.A01.A03(i2);
        c37109Hig2.invalidateSelf();
        ViewOnTouchListenerC37115Him viewOnTouchListenerC37115Him2 = viewOnTouchListenerC37114Hil.A0F;
        C37084HiH c37084HiH2 = viewOnTouchListenerC37115Him2.A0G;
        c37084HiH2.A01 = i;
        c37084HiH2.invalidateSelf();
        i3 = viewOnTouchListenerC37115Him2.A08;
        iRgb = viewOnTouchListenerC37115Him2.A04;
        if (i3 == iRgb) {
        }
        viewOnTouchListenerC37115Him2.A0B.setColor(i3);
        viewOnTouchListenerC37115Him2.A0A = i2 != -1 ? -1 : viewOnTouchListenerC37115Him2.A06;
        if (i2 != -1) {
        }
        viewOnTouchListenerC37115Him2.A09 = i2;
        ViewOnTouchListenerC37115Him.A01(AbstractC36436HSr.A0J(viewOnTouchListenerC37115Him2), viewOnTouchListenerC37115Him2);
        viewOnTouchListenerC37115Him2.invalidateSelf();
        ViewOnTouchListenerC37114Hil.A00(fbUserSessionA0A, viewOnTouchListenerC37114Hil);
        str2 = c40291J8m3.A06;
        if (str2 != null) {
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IW0 iw0 = (IW0) abstractC64162vT;
        C24750yX.A0G(c41681s6, 0);
        Object objA13 = AbstractC165607oQ.A13(c41681s6.A0C, 114931);
        if (objA13 != null) {
            iw0.A00 = (ViewOnTouchListenerC37114Hil) objA13;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38690IVf c38690IVf = (C38690IVf) c1gb;
                EH0 eh0 = this.A02;
                EH0 eh02 = c38690IVf.A02;
                if (eh0 != null) {
                    if (eh0.equals(eh02)) {
                    }
                } else if (eh02 != null) {
                    return false;
                }
                if (this.A00 == c38690IVf.A00) {
                    InterfaceC36408HRi interfaceC36408HRi = this.A03;
                    InterfaceC36408HRi interfaceC36408HRi2 = c38690IVf.A03;
                    if (interfaceC36408HRi != null) {
                        if (!interfaceC36408HRi.equals(interfaceC36408HRi2)) {
                            return false;
                        }
                    } else if (interfaceC36408HRi2 != null) {
                        return false;
                    }
                    EKN ekn = this.A05;
                    EKN ekn2 = c38690IVf.A05;
                    if (ekn != null) {
                        if (!ekn.equals(ekn2)) {
                            return false;
                        }
                    } else if (ekn2 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession = this.A01;
                    FbUserSession fbUserSession2 = c38690IVf.A01;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    C33194FlV c33194FlV = this.A04;
                    C33194FlV c33194FlV2 = c38690IVf.A04;
                    if (c33194FlV != null) {
                        if (!c33194FlV.equals(c33194FlV2)) {
                            return false;
                        }
                    } else if (c33194FlV2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        int iA09 = AbstractC36438HSt.A09(context);
        FbFrameLayout fbFrameLayout = new FbFrameLayout(context);
        fbFrameLayout.setClipChildren(false);
        fbFrameLayout.setClipToPadding(false);
        AbstractC22355AkG.A15(fbFrameLayout, -1);
        ImageView imageView = new ImageView(context);
        AbstractC22355AkG.A15(imageView, -2);
        imageView.setContentDescription(AbstractC36437HSs.A0w(imageView, 2132017792));
        fbFrameLayout.addView(imageView);
        FbFrameLayout fbFrameLayout2 = new FbFrameLayout(context);
        AbstractC22355AkG.A15(fbFrameLayout2, -1);
        View view = new View(context);
        AbstractC22356AkH.A15(view, iA09);
        fbFrameLayout2.addView(view);
        fbFrameLayout.addView(fbFrameLayout2);
        View view2 = new View(context);
        AbstractC22355AkG.A15(view2, -1);
        fbFrameLayout.addView(view2);
        return fbFrameLayout;
    }
}

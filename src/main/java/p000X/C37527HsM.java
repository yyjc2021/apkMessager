package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.RoundedCornersFrameLayout;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsM */
/* loaded from: classes8.dex */
public final class C37527HsM extends C4K7 implements CallerContextable {
    public static final String __redex_internal_original_name = "LmsMirrorViewItemAdapter";
    public Context A00;
    public FbUserSession A01;
    public JOU A02;
    public String A03;
    public List A04;

    public final void A0J(List list) {
        C24750yX.A0G(list, 0);
        List list2 = this.A04;
        this.A04 = list;
        if (list2.size() != list.size()) {
            A07();
            return;
        }
        List list3 = this.A04;
        C24750yX.A0G(list3, 2);
        C37482Hra c37482Hra = new C37482Hra();
        c37482Hra.A01 = list2;
        c37482Hra.A00 = list3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2QF.A00(c37482Hra, true).A02(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01e5  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        Context context;
        C24750yX.A0G(c44c, 0);
        int iIntValue = ((C38289IEz) this.A04.get(i)).A04.intValue();
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            Uri uri = ((C38289IEz) this.A04.get(i)).A03;
            if (uri != null) {
                Function1 function1 = AbstractC79973nY.A02(this.A03).A00;
                C185428nm c185428nm = new C185428nm();
                c185428nm.A00 = uri;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c185428nm);
                return;
            }
            return;
        }
        View view = c44c.A0I;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.rtc.localmediashare.ui.LmsMediaView");
        C38289IEz c38289IEz = (C38289IEz) this.A04.get(i);
        int size = this.A04.size();
        C39003Ieb c39003Ieb = (C39003Ieb) ((AbstractC39237Ik9) view);
        C24750yX.A0G(c38289IEz, 0);
        c39003Ieb.A04 = c38289IEz;
        Uri uri2 = c38289IEz.A03;
        Bitmap bitmap = c38289IEz.A02;
        if (uri2 != null) {
            if (bitmap == null) {
                ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = c39003Ieb.A03;
                if (zoomablePhotoMessageVitoView != null) {
                    zoomablePhotoMessageVitoView.A01.A04.A07 = true;
                    c39003Ieb.A0D.setVisibility(8);
                    InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri2, null);
                    C53G c53g = c39003Ieb.A01;
                    ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView2 = c39003Ieb.A03;
                    if (zoomablePhotoMessageVitoView2 != null) {
                        C53F c53fA01 = HTG.A01(zoomablePhotoMessageVitoView2.A01, c53g);
                        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView3 = c39003Ieb.A03;
                        if (zoomablePhotoMessageVitoView3 != null) {
                            C1076553s c1076553sA03 = C1075053c.A03();
                            context = c39003Ieb.getContext();
                            C1075753k c1075753kA04 = c1076553sA03.A04(C18N.A0F(context), c53fA01, interfaceC162197iLA01);
                            CallerContext callerContext = c39003Ieb.A00;
                            C24750yX.A0B(callerContext);
                            zoomablePhotoMessageVitoView3.A00(callerContext, c1075753kA04, new AnonymousClass547(new HzD(null, 1)));
                        }
                    }
                }
            }
            C24750yX.A0O("imageView");
            throw C0RU.createAndThrow();
        }
        if (bitmap != null) {
            ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView4 = c39003Ieb.A03;
            if (zoomablePhotoMessageVitoView4 != null) {
                zoomablePhotoMessageVitoView4.A01.A04.A07 = true;
                c39003Ieb.A0D.setVisibility(8);
                C53G c53g2 = c39003Ieb.A01;
                ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView5 = c39003Ieb.A03;
                if (zoomablePhotoMessageVitoView5 != null) {
                    C53F c53fA012 = HTG.A01(zoomablePhotoMessageVitoView5.A01, c53g2);
                    context = c39003Ieb.getContext();
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                    C5M2 c5m2 = new C5M2(bitmapDrawable);
                    ((AbstractC39237Ik9) c39003Ieb).A03 = bitmapDrawable.getBitmap().getHeight();
                    ((AbstractC39237Ik9) c39003Ieb).A04 = bitmapDrawable.getBitmap().getWidth();
                    ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView6 = c39003Ieb.A03;
                    if (zoomablePhotoMessageVitoView6 != null) {
                        C1075753k c1075753kA042 = C1075053c.A03().A04(C18N.A0F(context), c53fA012, c5m2);
                        CallerContext callerContext2 = c39003Ieb.A00;
                        C24750yX.A0B(callerContext2);
                        zoomablePhotoMessageVitoView6.A00(callerContext2, c1075753kA042, new AnonymousClass547(new HzD(null, 1)));
                        c39003Ieb.A04();
                    }
                }
            }
            C24750yX.A0O("imageView");
            throw C0RU.createAndThrow();
        }
        C78333kU.A00.A04("LmsPhotoView", "uri && bitmap is null, showing loading spinner", null);
        C53G c53g3 = c39003Ieb.A01;
        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView7 = c39003Ieb.A03;
        if (zoomablePhotoMessageVitoView7 != null) {
            c53g3.A01(zoomablePhotoMessageVitoView7.A01);
            c53g3.A03(-7829368);
            C53F c53fA0G = AbstractC22352AkD.A0G(c53g3);
            ((AbstractC39237Ik9) c39003Ieb).A03 = 800;
            ((AbstractC39237Ik9) c39003Ieb).A04 = 600;
            ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView8 = c39003Ieb.A03;
            if (zoomablePhotoMessageVitoView8 != null) {
                C42027Ju7 c42027Ju7 = zoomablePhotoMessageVitoView8.A01.A04;
                c42027Ju7.A07 = false;
                C42027Ju7.A04(c42027Ju7);
                c42027Ju7.A0B.reset();
                C41887Jr8 c41887Jr8 = c42027Ju7.A0F;
                int i2 = 0;
                c41887Jr8.A02 = false;
                c41887Jr8.A00 = 0;
                do {
                    c41887Jr8.A07[i2] = -1;
                    i2++;
                } while (i2 < 2);
                c42027Ju7.A0A.reset();
                Matrix matrix = c42027Ju7.A08;
                matrix.reset();
                matrix.getValues(c42027Ju7.A0I);
                matrix.getValues(c42027Ju7.A0J);
                matrix.getValues(c42027Ju7.A0G);
                Matrix matrix2 = c42027Ju7.A09;
                matrix2.reset();
                matrix2.getValues(c42027Ju7.A0H);
                c42027Ju7.A0E.setEmpty();
                c42027Ju7.A0C.setEmpty();
                C42027Ju7.A03(c42027Ju7);
                ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView9 = c39003Ieb.A03;
                if (zoomablePhotoMessageVitoView9 != null) {
                    C1076553s c1076553sA032 = C1075053c.A03();
                    context = c39003Ieb.getContext();
                    C1075753k c1075753kA043 = c1076553sA032.A04(C18N.A0F(context), c53fA0G, (InterfaceC162197iL) c39003Ieb.A05.getValue());
                    CallerContext callerContext3 = c39003Ieb.A00;
                    C24750yX.A0B(callerContext3);
                    zoomablePhotoMessageVitoView9.A00(callerContext3, c1075753kA043, new AnonymousClass547(new HzD(null, 1)));
                    c39003Ieb.A0D.setVisibility(0);
                    c39003Ieb.A04();
                }
            }
        }
        C24750yX.A0O("imageView");
        throw C0RU.createAndThrow();
        Resources resources = c39003Ieb.getResources();
        String strA0l = AbstractC93744aC.A0l(resources, c38289IEz.A05, 2132024778);
        C24750yX.A0C(strA0l);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(strA0l);
        spannableStringBuilderA0A.setSpan(new StyleSpan(1), 4, strA0l.length(), 33);
        c39003Ieb.A0F.setText(spannableStringBuilderA0A);
        String str = c38289IEz.A07;
        C53V c53v = C53V.A05;
        C53G c53gA0Q = AbstractC165627oS.A0Q();
        ((HTF) c53gA0Q).A05 = c53v;
        c53gA0Q.A0H = -65536;
        c53gA0Q.A00 = 0;
        c53gA0Q.A09 = null;
        C1075753k c1075753kA044 = C1075053c.A03().A04(C18N.A0F(context), AbstractC22352AkD.A0G(c53gA0Q), C5LL.A02(str, null));
        AnonymousClass547 anonymousClass547 = new AnonymousClass547(new HzD(null, 1));
        CallerContext callerContext4 = c39003Ieb.A00;
        ImageView imageView = c39003Ieb.A0C;
        C24750yX.A0G(imageView, 3);
        AbstractC33491c8.A01(imageView, c1075753kA044, anonymousClass547, callerContext4);
        String string = resources.getString(2132024779, AnonymousClass001.A1a(Integer.valueOf(i + 1), size));
        C24750yX.A0C(string);
        c39003Ieb.A0E.setText(string);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        Integer num;
        C24750yX.A0G(viewGroup, 0);
        if (i == 0) {
            num = C0RG.A00;
        } else {
            if (i != 1) {
                throw new InternalError(AbstractC10760Rg.A0V("unknown value ", i));
            }
            num = C0RG.A01;
        }
        if (num.intValue() != 0) {
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e03a1, viewGroup, false);
            List list = C44C.A0J;
            C24750yX.A0F(viewInflate);
            C24750yX.A0G(viewInflate, 1);
            return new C39005Ied(viewInflate);
        }
        Context context = this.A00;
        FbUserSession fbUserSession = this.A01;
        JOU jou = this.A02;
        C18Q.A0W(context, fbUserSession, jou);
        C39003Ieb c39003Ieb = new C39003Ieb(context);
        c39003Ieb.A0G = fbUserSession;
        c39003Ieb.A0M = jou;
        c39003Ieb.setContentView(C01932._name_removed__res_0x7f1e0396);
        View viewA0G = AbstractC22353AkE.A0G(c39003Ieb, R.id._name_removed__res_0x7f0b0cb0);
        c39003Ieb.A08 = viewA0G;
        RoundedCornersFrameLayout roundedCornersFrameLayout = (RoundedCornersFrameLayout) AbstractC22353AkE.A0G(c39003Ieb, R.id._name_removed__res_0x7f0b1355);
        c39003Ieb.A0N = roundedCornersFrameLayout;
        c39003Ieb.A0A = (FrameLayout) AbstractC22353AkE.A0G(c39003Ieb, R.id._name_removed__res_0x7f0b1052);
        c39003Ieb.A0I = AbstractC165607oQ.A0M();
        ImageView imageView = (ImageView) AbstractC07540Bh.A02(c39003Ieb, R.id._name_removed__res_0x7f0b031d);
        c39003Ieb.A0B = imageView;
        c39003Ieb.A0E = AbstractC36435HSq.A0l(c39003Ieb, R.id._name_removed__res_0x7f0b0409);
        c39003Ieb.A0F = AbstractC36435HSq.A0l(c39003Ieb, R.id._name_removed__res_0x7f0b0f3b);
        c39003Ieb.A0C = (ImageView) AbstractC07540Bh.A02(c39003Ieb, R.id._name_removed__res_0x7f0b121e);
        Resources resources = c39003Ieb.getResources();
        ((AbstractC39237Ik9) c39003Ieb).A01 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
        c39003Ieb.A0O = true;
        int iA0A = AbstractC36436HSr.A0A(resources);
        ((AbstractC39237Ik9) c39003Ieb).A02 = iA0A;
        ((AbstractC39237Ik9) c39003Ieb).A05 = iA0A;
        ProgressBar progressBar = new ProgressBar(context);
        c39003Ieb.A0D = progressBar;
        c39003Ieb.A0H = C27791Ba.A00(context, 67472);
        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView = new ZoomablePhotoMessageVitoView(AbstractC93734aB.A0B(c39003Ieb));
        c39003Ieb.A03 = zoomablePhotoMessageVitoView;
        zoomablePhotoMessageVitoView.A00 = new C37216HkY(c39003Ieb, 12);
        ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView2 = c39003Ieb.A03;
        if (zoomablePhotoMessageVitoView2 != null) {
            AbstractC22355AkG.A15(zoomablePhotoMessageVitoView2, -1);
            ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView3 = c39003Ieb.A03;
            if (zoomablePhotoMessageVitoView3 != null) {
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
                C24750yX.A0D(interfaceC84623wX);
                zoomablePhotoMessageVitoView3.A01.A02 = interfaceC84623wX;
                ZoomablePhotoMessageVitoView zoomablePhotoMessageVitoView4 = c39003Ieb.A03;
                if (zoomablePhotoMessageVitoView4 != null) {
                    C42027Ju7 c42027Ju7 = zoomablePhotoMessageVitoView4.A01.A04;
                    c42027Ju7.A02 = 10.0f;
                    c42027Ju7.A03 = 0.5f;
                    c42027Ju7.A06 = c39003Ieb.A0O;
                    c39003Ieb.A09 = zoomablePhotoMessageVitoView4;
                    roundedCornersFrameLayout.addView(zoomablePhotoMessageVitoView4, 0);
                    progressBar.setIndeterminate(true);
                    FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
                    layoutParamsA0a.gravity = 17;
                    progressBar.setLayoutParams(layoutParamsA0a);
                    progressBar.setVisibility(8);
                    roundedCornersFrameLayout.addView(progressBar);
                    AbstractC36436HSr.A1H(imageView, EnumC34131dQ.A2J, AbstractC165617oR.A0D(c39003Ieb.A0I), C41601rw.A02.A01(context));
                    K0A.A02(imageView, c39003Ieb, context, 70);
                    K0K.A00(viewA0G, c39003Ieb, 10);
                    ViewOnTouchListenerC42255K0m viewOnTouchListenerC42255K0m = new ViewOnTouchListenerC42255K0m(c39003Ieb, 9);
                    c39003Ieb.A07 = viewOnTouchListenerC42255K0m;
                    c39003Ieb.A09.setOnTouchListener(viewOnTouchListenerC42255K0m);
                    c39003Ieb.A0L = (C8J7) C1C7.A05(fbUserSession, 66071);
                    c39003Ieb.A0J = (InterfaceC22289Aj9) C1C7.A05(fbUserSession, 68165);
                    c39003Ieb.A0K = new C38807IaM(c39003Ieb, 1);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c39003Ieb.A01 = AbstractC165607oQ.A0E();
                    c39003Ieb.A00 = CallerContext.A06(C37527HsM.class);
                    c39003Ieb.A02 = C273318u.A01(context, 66204);
                    c39003Ieb.A06 = AnonymousClass016.A01(new C191228zL(c39003Ieb, 48));
                    c39003Ieb.A05 = AnonymousClass016.A01(new C191228zL(c39003Ieb, 47));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22355AkG.A15(c39003Ieb, -1);
                    return new C39004Iec(c39003Ieb);
                }
            }
        }
        C24750yX.A0O("imageView");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A04.size();
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return ((C38289IEz) this.A04.get(i)).A01;
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return AbstractC41111JcK.A00(((C38289IEz) this.A04.get(i)).A04);
    }
}

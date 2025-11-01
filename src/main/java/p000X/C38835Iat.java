package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.Iat */
/* loaded from: classes8.dex */
public final class C38835Iat extends AEU {
    public Context A00;
    public C1Ae A01;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        C38844Ib2 c38844Ib2 = new C38844Ib2(context, null);
        c38844Ib2.A03 = C273318u.A00(98361);
        c38844Ib2.A0E(C01932._name_removed__res_0x7f1e0375);
        c38844Ib2.A02 = (ImageBlockLayout) AbstractC07540Bh.A02(c38844Ib2, R.id._name_removed__res_0x7f0b0de8);
        c38844Ib2.A00 = (LinearLayout) AbstractC07540Bh.A02(c38844Ib2, R.id._name_removed__res_0x7f0b020e);
        c38844Ib2.A01 = (LinearLayout) AbstractC07540Bh.A02(c38844Ib2, R.id._name_removed__res_0x7f0b1862);
        return new C38829Ian(c38844Ib2);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0185  */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) throws Resources.NotFoundException {
        Context context;
        int i;
        String strA0t;
        LinearLayout linearLayout;
        int i2;
        LinearLayout linearLayout2;
        Enum enumA0h;
        HT4 ht4;
        Enum enumA0h2;
        String str;
        String str2;
        AbstractC93764aE.A13(fbUserSession, jo0, interfaceC22304AjR);
        View view = jo0.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.jobs.application.JobApplicationAttachmentView");
        C38844Ib2 c38844Ib2 = (C38844Ib2) view;
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null) {
            str = "JobApplicationAttachmentView";
            str2 = "xma.getStoryAttachment is null, so message bubble can not render";
        } else {
            I8V i8vBHs = c118265hNBG0.BHs();
            if (i8vBHs != null) {
                ImageBlockLayout imageBlockLayout = c38844Ib2.A02;
                if (imageBlockLayout != null) {
                    View viewFindViewById = imageBlockLayout.findViewById(R.id._name_removed__res_0x7f0b0c17);
                    C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type com.facebook.drawee.fbpipeline.FbDraweeView");
                    ImageBlockLayout imageBlockLayout2 = c38844Ib2.A02;
                    if (imageBlockLayout2 != null) {
                        View viewFindViewById2 = imageBlockLayout2.findViewById(R.id._name_removed__res_0x7f0b0c19);
                        C24750yX.A0K(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
                        TextView textView = (TextView) viewFindViewById2;
                        ImageBlockLayout imageBlockLayout3 = c38844Ib2.A02;
                        if (imageBlockLayout3 != null) {
                            View viewFindViewById3 = imageBlockLayout3.findViewById(R.id._name_removed__res_0x7f0b0c18);
                            C24750yX.A0K(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
                            TextView textView2 = (TextView) viewFindViewById3;
                            HT4 ht4A0J = C18N.A0J(i8vBHs, C58462jc.class, -1778283818, 1526082198);
                            if (ht4A0J == null || (enumA0h2 = ht4A0J.A0h(EnumC52233Pgw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1605858595)) == null || EnumC52233Pgw.USER != enumA0h2) {
                                context = c38844Ib2.getContext();
                                i = 2132024520;
                            } else {
                                context = c38844Ib2.getContext();
                                i = 2132035075;
                            }
                            AbstractC36436HSr.A0z(context, textView, i);
                            textView2.setText((ht4A0J == null || (ht4 = (HT4) ht4A0J.A0Q(C58462jc.class, -1597769368)) == null) ? "" : ht4.A0k());
                            ImageBlockLayout imageBlockLayout4 = c38844Ib2.A02;
                            if (imageBlockLayout4 != null) {
                                C18Q.A0L(context, imageBlockLayout4, C01872._name_removed__res_0x7f180281);
                                Drawable drawable = context.getResources().getDrawable(C01903.job_application_header_icon);
                                C24750yX.A0K(drawable, AbstractC165597oP.A00(210));
                                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                                Drawable drawableMutate = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b0a79).mutate();
                                C24750yX.A0C(drawableMutate);
                                if (!layerDrawable.setDrawableByLayerId(R.id._name_removed__res_0x7f0b0a79, C45801zo.A03.A03(AbstractC165607oQ.A08(c38844Ib2), drawableMutate, context.getColor(C01872._name_removed__res_0x7f18002a)))) {
                                    throw C18N.A0k();
                                }
                                Drawable drawableMutate2 = layerDrawable.findDrawableByLayerId(R.id._name_removed__res_0x7f0b1031).mutate();
                                C24750yX.A0K(drawableMutate2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                                GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate2;
                                gradientDrawable.setStroke(AbstractC36438HSt.A09(context), context.getColor(C01872._name_removed__res_0x7f18002a));
                                gradientDrawable.invalidateSelf();
                                viewFindViewById.setBackground(layerDrawable);
                                String strA0l = i8vBHs.A0l();
                                String str3 = "basicInformationContainer";
                                if (strA0l == null) {
                                    strA0t = i8vBHs.A0t(-1106393889);
                                    if (strA0t == null) {
                                        linearLayout = c38844Ib2.A01;
                                        if (linearLayout != null) {
                                            View viewFindViewById4 = linearLayout.findViewById(R.id._name_removed__res_0x7f0b1863);
                                            C24750yX.A0K(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
                                            TextView textView3 = (TextView) viewFindViewById4;
                                            if (ht4A0J == null || (enumA0h = ht4A0J.A0h(EnumC52233Pgw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1605858595)) == null) {
                                                i2 = 2132035259;
                                                AbstractC36436HSr.A0z(context, textView3, i2);
                                                K08 k08 = new K08(7, i8vBHs, c38844Ib2, fbUserSession);
                                                linearLayout2 = c38844Ib2.A01;
                                                if (linearLayout2 != null) {
                                                    linearLayout2.findViewById(R.id._name_removed__res_0x7f0b1863).setOnClickListener(k08);
                                                    return;
                                                }
                                            } else {
                                                i2 = 2132035320;
                                                if (EnumC52233Pgw.USER != enumA0h) {
                                                }
                                                AbstractC36436HSr.A0z(context, textView3, i2);
                                                K08 k082 = new K08(7, i8vBHs, c38844Ib2, fbUserSession);
                                                linearLayout2 = c38844Ib2.A01;
                                                if (linearLayout2 != null) {
                                                }
                                            }
                                        }
                                        str3 = "viewApplicationButtonContainer";
                                        C24750yX.A0O(str3);
                                    } else {
                                        LinearLayout linearLayout3 = c38844Ib2.A00;
                                        if (linearLayout3 != null) {
                                            View viewFindViewById5 = linearLayout3.findViewById(R.id._name_removed__res_0x7f0b0c15);
                                            C24750yX.A0K(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
                                            ((TextView) viewFindViewById5).setText(strA0t);
                                            linearLayout = c38844Ib2.A01;
                                            if (linearLayout != null) {
                                            }
                                            str3 = "viewApplicationButtonContainer";
                                        }
                                        C24750yX.A0O(str3);
                                    }
                                } else {
                                    LinearLayout linearLayout4 = c38844Ib2.A00;
                                    if (linearLayout4 != null) {
                                        View viewFindViewById6 = linearLayout4.findViewById(R.id._name_removed__res_0x7f0b0c1a);
                                        C24750yX.A0K(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
                                        ((TextView) viewFindViewById6).setText(strA0l);
                                        strA0t = i8vBHs.A0t(-1106393889);
                                        if (strA0t == null) {
                                        }
                                    }
                                    C24750yX.A0O(str3);
                                }
                            } else {
                                C24750yX.A0O("headerContainer");
                            }
                        }
                    }
                }
                throw C0RU.createAndThrow();
            }
            str = "JobApplicationAttachmentView";
            str2 = "xma.getStoryAttachment().getTarget is null, so message bubble can not render";
        }
        C18960nH.A0E(str, str2);
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.view.SimplePaymentMethodView;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nwt implements OUR {
    public final Nwr A01 = (Nwr) AbstractC272018e.A05(132230);
    public final C0M4 A00 = C271918d.A00(68409);

    /* JADX WARN: Removed duplicated region for block: B:84:0x03e7  */
    @Override // p000X.OUR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View BNs(View view, ViewGroup viewGroup, FbUserSession fbUserSession, OUU ouu, AbstractC48678NGv abstractC48678NGv) throws Resources.NotFoundException {
        C46375Lyt c46375Lyt;
        C46377Lyv c46377Lyv;
        Intent intent;
        int i;
        MJW mjw;
        Lz8 lz8;
        C46380Lyy c46380Lyy;
        Context context;
        int i2;
        long j;
        String str;
        Context context2;
        int i3;
        String strA0l;
        Lz7 lz7;
        C46379Lyx c46379Lyx;
        SimplePaymentMethodView simplePaymentMethodView;
        int iA05;
        boolean zA1V = C18N.A1V(C1DO.A0A, AbstractC36439HSu.A0X(this.A00), 36312651413067142L);
        switch (ouu.BBP().ordinal()) {
            case 0:
                NxG nxG = (NxG) ouu;
                if (view == null) {
                    c46375Lyt = new C46375Lyt(viewGroup.getContext());
                    c46375Lyt.A01 = AbstractC36435HSq.A0s(643);
                    AbstractC44814L6t.A1L(c46375Lyt, C01932._name_removed__res_0x7f1e0700);
                    Context context3 = c46375Lyt.getContext();
                    AbstractC165617oR.A11(c46375Lyt, C41601rw.A02.A00(context3));
                    Resources resources = c46375Lyt.getResources();
                    int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19015d);
                    int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
                    c46375Lyt.setPadding(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                    c46375Lyt.A00 = ECG.A08(c46375Lyt, R.id._name_removed__res_0x7f0b0225);
                    HTL htl = c46375Lyt.A01;
                    Preconditions.checkNotNull(htl);
                    c46375Lyt.A03 = htl.A1W(context3, null, false);
                } else {
                    c46375Lyt = (C46375Lyt) view;
                }
                c46375Lyt.A0F(abstractC48678NGv);
                c46375Lyt.A02 = nxG;
                c46375Lyt.A00.setText(nxG.A00.A00.getDisplayCountry());
                c46375Lyt.A03.A06 = new C49841O0t(c46375Lyt, new C48054Mso(this, nxG, abstractC48678NGv), 1);
                c46375Lyt.setOnClickListener(ViewOnClickListenerC48815NbS.A00(c46375Lyt, 38));
                return c46375Lyt;
            case 2:
                NxM nxM = (NxM) ouu;
                if (view == null) {
                    c46379Lyx = new C46379Lyx(viewGroup.getContext());
                    c46379Lyx.A03 = AbstractC44814L6t.A0X();
                    c46379Lyx.A02 = AbstractC44814L6t.A0H();
                    AbstractC44814L6t.A1K(c46379Lyx, C01932._name_removed__res_0x7f1e05fe);
                    C48719NNc.A01(c46379Lyx.getContext(), c46379Lyx, (HTL) ECG.A0t(c46379Lyx.A02));
                    int dimensionPixelSize3 = c46379Lyx.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19015d);
                    c46379Lyx.setPadding(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
                    c46379Lyx.A05 = (SimplePaymentMethodView) AbstractC07540Bh.A02(c46379Lyx, R.id._name_removed__res_0x7f0b10e0);
                    c46379Lyx.A01 = (GlyphView) AbstractC07540Bh.A02(c46379Lyx, R.id._name_removed__res_0x7f0b1339);
                    c46379Lyx.A00 = ECG.A08(c46379Lyx, R.id._name_removed__res_0x7f0b17d9);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    c46379Lyx = (C46379Lyx) view;
                }
                c46379Lyx.A0F(abstractC48678NGv);
                c46379Lyx.A04 = nxM;
                c46379Lyx.A05.A01(nxM.A03);
                boolean z = c46379Lyx.A04.A05;
                SimplePaymentMethodView simplePaymentMethodView2 = c46379Lyx.A05;
                HTL htl2 = (HTL) ECG.A0t(c46379Lyx.A02);
                Context context4 = c46379Lyx.getContext();
                C48719NNc c48719NNcA1C = htl2.A1C(context4);
                if (z) {
                    simplePaymentMethodView2.A01.setTextColor(c48719NNcA1C.A05());
                    simplePaymentMethodView = c46379Lyx.A05;
                    iA05 = AbstractC44815L6u.A0O(context4, c46379Lyx.A02).A05();
                } else {
                    simplePaymentMethodView2.A01.setTextColor(c48719NNcA1C.A08());
                    simplePaymentMethodView = c46379Lyx.A05;
                    iA05 = AbstractC44815L6u.A0O(context4, c46379Lyx.A02).A09();
                }
                simplePaymentMethodView.A00.setTextColor(iA05);
                c46379Lyx.A01.setVisibility(8);
                c46379Lyx.A00.setVisibility(8);
                if (c46379Lyx.A04.A04 != null) {
                    Preconditions.checkArgument(!r1.A06);
                    c46379Lyx.A00.setText(c46379Lyx.A04.A04);
                    c46379Lyx.A00.setVisibility(0);
                    c46379Lyx.A05.A00.setTextColor(AbstractC44815L6u.A0O(context4, c46379Lyx.A02).A06());
                    c46379Lyx.A01.setImageResource(C01903.fb_ic_chevron_right_16);
                    GlyphView glyphView = c46379Lyx.A01;
                    C48719NNc c48719NNcA0O = AbstractC44815L6u.A0O(context4, c46379Lyx.A02);
                    glyphView.A00(C48719NNc.A03(c48719NNcA0O) ? C48719NNc.A00(c48719NNcA0O).BIN() : AbstractC22353AkE.A03(c48719NNcA0O.A00, EnumC41571rt.A2G));
                    c46379Lyx.A01.setVisibility(0);
                }
                NxM nxM2 = c46379Lyx.A04;
                if (!nxM2.A06) {
                    return c46379Lyx;
                }
                Preconditions.checkArgument(nxM2.A04 == null);
                c46379Lyx.A01.setImageResource(C01903.fb_ic_checkmark_24);
                GlyphView glyphView2 = c46379Lyx.A01;
                C48719NNc c48719NNcA0O2 = AbstractC44815L6u.A0O(context4, c46379Lyx.A02);
                glyphView2.A00(C48719NNc.A03(c48719NNcA0O2) ? C48719NNc.A00(c48719NNcA0O2).AjM() : AbstractC22353AkE.A03(c48719NNcA0O2.A00, EnumC41571rt.A01));
                c46379Lyx.A01.setVisibility(0);
                return c46379Lyx;
            case 6:
                NxK nxK = (NxK) ouu;
                if (!zA1V) {
                    if (view == null) {
                        c46377Lyv = new C46377Lyv(viewGroup.getContext());
                        c46377Lyv.A02 = (C5EU) AbstractC272018e.A05(67704);
                        c46377Lyv.A03 = AbstractC44814L6t.A0H();
                        AbstractC44814L6t.A1K(c46377Lyv, C01932._name_removed__res_0x7f1e004b);
                        C48719NNc c48719NNcA0P = AbstractC44815L6u.A0P(c46377Lyv, c46377Lyv.A03);
                        AbstractC165617oR.A11(c46377Lyv, c48719NNcA0P.A0A());
                        c46377Lyv.A01 = ECG.A08(c46377Lyv, R.id._name_removed__res_0x7f0b009d);
                        c46377Lyv.A00 = ECG.A08(c46377Lyv, R.id._name_removed__res_0x7f0b009e);
                        AbstractC165617oR.A11(c46377Lyv.A01, c48719NNcA0P.A0A());
                        c46377Lyv.A01.setTextColor(c48719NNcA0P.A04());
                        C2KC.A01(c46377Lyv, C0RG.A01);
                    } else {
                        c46377Lyv = (C46377Lyv) view;
                    }
                    c46377Lyv.A0F(abstractC48678NGv);
                    c46377Lyv.A04 = nxK;
                    String str2 = nxK.A03;
                    boolean zA0A = AbstractC29281Ij.A0A(str2);
                    TextView textView = c46377Lyv.A01;
                    if (zA0A) {
                        textView.setText(2132030250);
                    } else {
                        C5EU c5eu = c46377Lyv.A02;
                        Preconditions.checkNotNull(c5eu);
                        textView.setTransformationMethod(c5eu);
                        c46377Lyv.A01.setText(str2);
                    }
                    ImmutableList immutableList = nxK.A02;
                    Context context5 = c46377Lyv.getContext();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it = immutableList.iterator();
                    while (it.hasNext()) {
                        arrayListA0t.add(context5.getDrawable(((FbPaymentCardType) it.next()).mRectangularDrawableResourceIdModern));
                    }
                    Collections.reverse(arrayListA0t);
                    LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) arrayListA0t.toArray(new Drawable[arrayListA0t.size()]));
                    int dimension = (int) context5.getResources().getDimension(2132344832);
                    int intrinsicWidth = 0;
                    for (int i4 = 0; i4 < layerDrawable.getNumberOfLayers(); i4++) {
                        layerDrawable.setLayerInset(i4, -intrinsicWidth, 0, intrinsicWidth, 0);
                        intrinsicWidth += layerDrawable.getDrawable(i4).getIntrinsicWidth() + dimension;
                    }
                    Integer numValueOf = Integer.valueOf(intrinsicWidth);
                    ViewGroup.LayoutParams layoutParams = c46377Lyv.A00.getLayoutParams();
                    layoutParams.width = numValueOf.intValue();
                    c46377Lyv.A00.setLayoutParams(layoutParams);
                    c46377Lyv.A00.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, layerDrawable, (Drawable) null);
                    return c46377Lyv;
                }
                intent = nxK.A01;
                i = nxK.A00;
                mjw = MJW.ADD_CARD;
                break;
            case 7:
                NxL nxL = (NxL) ouu;
                if (!zA1V) {
                    if (view == null) {
                        lz8 = new Lz8(viewGroup.getContext());
                        lz8.A03 = AbstractC44814L6t.A0X();
                        lz8.A01 = (C5EU) AbstractC272018e.A05(67704);
                        lz8.A02 = AbstractC44814L6t.A0H();
                        lz8.setContentView(C01932._name_removed__res_0x7f1e004d);
                        lz8.A00 = ECG.A08(lz8, R.id._name_removed__res_0x7f0b00a7);
                        C48719NNc c48719NNcA0P2 = AbstractC44815L6u.A0P(lz8, lz8.A02);
                        AbstractC165617oR.A11(lz8.A00, c48719NNcA0P2.A0A());
                        lz8.A00.setTextColor(c48719NNcA0P2.A04());
                        C2KC.A01(lz8, C0RG.A01);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        lz8 = (Lz8) view;
                    }
                    ((PaymentsComponentViewGroup) lz8).A00 = abstractC48678NGv;
                    lz8.A04 = nxL;
                    if (!AbstractC29281Ij.A0A(nxL.A04)) {
                        TextView textView2 = lz8.A00;
                        C5EU c5eu2 = lz8.A01;
                        Preconditions.checkNotNull(c5eu2);
                        textView2.setTransformationMethod(c5eu2);
                        lz8.A00.setText(lz8.A04.A04);
                    }
                    TextView textView3 = lz8.A00;
                    textView3.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, textView3.getContext().getDrawable(C01892.payment_paypal_hub), (Drawable) null);
                    return lz8;
                }
                intent = nxL.A01;
                i = nxL.A00;
                mjw = MJW.ADD_PAYPAL;
                break;
            case 8:
                if (view == null) {
                    lz7 = new Lz7(viewGroup.getContext());
                    lz7.A01 = (C5EU) AbstractC272018e.A05(67704);
                    lz7.setContentView(C01932._name_removed__res_0x7f1e072a);
                    lz7.A00 = ECG.A08(lz7, R.id._name_removed__res_0x7f0b149f);
                    C2KC.A01(lz7, C0RG.A01);
                } else {
                    lz7 = (Lz7) view;
                }
                ((PaymentsComponentViewGroup) lz7).A00 = abstractC48678NGv;
                TextView textView4 = lz7.A00;
                C5EU c5eu3 = lz7.A01;
                Preconditions.checkNotNull(c5eu3);
                textView4.setTransformationMethod(c5eu3);
                throw AnonymousClass001.A0R("title");
            case 25:
                NxJ nxJ = (NxJ) ouu;
                intent = nxJ.A01;
                i = nxJ.A00;
                mjw = MJW.ADD_PREPAID_CARD;
                break;
            default:
                return this.A01.BNs(view, viewGroup, fbUserSession, ouu, abstractC48678NGv);
        }
        NxI nxI = new NxI();
        nxI.A01 = intent;
        nxI.A00 = i;
        nxI.A02 = mjw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (view == null) {
            Context context6 = viewGroup.getContext();
            c46380Lyy = new C46380Lyy(context6);
            c46380Lyy.A00 = context6;
            c46380Lyy.A04 = AbstractC44814L6t.A0H();
            c46380Lyy.A03 = C271918d.A00(68409);
            AbstractC44814L6t.A1K(c46380Lyy, C01932._name_removed__res_0x7f1e05fe);
            C48719NNc.A01(c46380Lyy.getContext(), c46380Lyy, (HTL) ECG.A0t(c46380Lyy.A04));
            int dimensionPixelSize4 = c46380Lyy.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19015d);
            c46380Lyy.setPadding(dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4);
            c46380Lyy.A06 = (SimplePaymentMethodView) AbstractC07540Bh.A02(c46380Lyy, R.id._name_removed__res_0x7f0b10e0);
            c46380Lyy.A02 = (GlyphView) AbstractC07540Bh.A02(c46380Lyy, R.id._name_removed__res_0x7f0b1339);
            c46380Lyy.A01 = ECG.A08(c46380Lyy, R.id._name_removed__res_0x7f0b17d9);
        } else {
            c46380Lyy = (C46380Lyy) view;
        }
        c46380Lyy.A0F(abstractC48678NGv);
        c46380Lyy.A05 = nxI;
        MJW mjw2 = nxI.A02;
        c46380Lyy.A07 = mjw2;
        SimplePaymentMethodView simplePaymentMethodView3 = c46380Lyy.A06;
        MJW mjw3 = MJW.ADD_CARD;
        if (mjw2 == mjw3) {
            context = c46380Lyy.A00;
            i2 = 2132029989;
        } else if (mjw2 == MJW.ADD_PAYPAL) {
            context = c46380Lyy.A00;
            i2 = 2132029991;
        } else {
            if (mjw2 != MJW.ADD_PREPAID_CARD) {
                throw AnonymousClass001.A0T("unsupported credential type attempting to be rendered for P2P");
            }
            context = c46380Lyy.A00;
            i2 = 2132029993;
        }
        simplePaymentMethodView3.A01.setText(context.getString(i2));
        SimplePaymentMethodView simplePaymentMethodView4 = c46380Lyy.A06;
        MJW mjw4 = c46380Lyy.A07;
        if (mjw4 == mjw3) {
            C0M4 c0m4 = c46380Lyy.A03;
            Preconditions.checkNotNull(c0m4);
            j = 36875601366549065L;
            str = "";
            if (C18O.A0l(AbstractC36439HSu.A0X(c0m4), "", 36875601366549065L).length() == 0) {
                context2 = c46380Lyy.A00;
                i3 = 2132029988;
                strA0l = context2.getString(i3);
            }
            C0M4 c0m42 = c46380Lyy.A03;
            Preconditions.checkNotNull(c0m42);
            strA0l = C18O.A0l(AbstractC36439HSu.A0X(c0m42), str, j);
            if (strA0l.length() == 0) {
                strA0l = null;
            }
        } else if (mjw4 == MJW.ADD_PAYPAL) {
            C0M4 c0m43 = c46380Lyy.A03;
            Preconditions.checkNotNull(c0m43);
            j = 36875601366680139L;
            str = "";
            if (C18O.A0l(AbstractC36439HSu.A0X(c0m43), "", 36875601366680139L).length() == 0) {
                context2 = c46380Lyy.A00;
                i3 = 2132029990;
                strA0l = context2.getString(i3);
            }
            C0M4 c0m422 = c46380Lyy.A03;
            Preconditions.checkNotNull(c0m422);
            strA0l = C18O.A0l(AbstractC36439HSu.A0X(c0m422), str, j);
            if (strA0l.length() == 0) {
            }
        } else {
            if (mjw4 != MJW.ADD_PREPAID_CARD) {
                throw AnonymousClass001.A0T("unsupported credential type attempting to be rendered for P2P");
            }
            C0M4 c0m44 = c46380Lyy.A03;
            Preconditions.checkNotNull(c0m44);
            j = 36875601366614602L;
            str = "";
            if (C18O.A0l(AbstractC36439HSu.A0X(c0m44), "", 36875601366614602L).length() == 0) {
                context2 = c46380Lyy.A00;
                i3 = 2132029992;
                strA0l = context2.getString(i3);
            }
            C0M4 c0m4222 = c46380Lyy.A03;
            Preconditions.checkNotNull(c0m4222);
            strA0l = C18O.A0l(AbstractC36439HSu.A0X(c0m4222), str, j);
            if (strA0l.length() == 0) {
            }
        }
        simplePaymentMethodView4.A02(strA0l);
        SimplePaymentMethodView simplePaymentMethodView5 = c46380Lyy.A06;
        HTL htl3 = (HTL) ECG.A0t(c46380Lyy.A04);
        Context context7 = c46380Lyy.getContext();
        simplePaymentMethodView5.A01.setTextColor(htl3.A1C(context7).A08());
        c46380Lyy.A06.A00.setTextColor(AbstractC44815L6u.A0O(context7, c46380Lyy.A04).A09());
        SimplePaymentMethodView simplePaymentMethodView6 = c46380Lyy.A06;
        FbFrameLayout fbFrameLayout = simplePaymentMethodView6.A04;
        if (fbFrameLayout != null) {
            fbFrameLayout.setVisibility(8);
        }
        FbDraweeView fbDraweeView = simplePaymentMethodView6.A03;
        if (fbDraweeView != null) {
            fbDraweeView.setVisibility(8);
        }
        c46380Lyy.A02.setVisibility(8);
        c46380Lyy.A01.setVisibility(8);
        c46380Lyy.A02.setImageResource(C01903.fb_ic_chevron_right_16);
        c46380Lyy.A02.A00(AbstractC44815L6u.A0O(context7, c46380Lyy.A04).A09());
        c46380Lyy.A02.setVisibility(0);
        return c46380Lyy;
    }
}

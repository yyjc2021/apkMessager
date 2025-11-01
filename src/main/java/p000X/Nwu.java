package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.FloatingLabelTextView;
import com.facebook.payments.p093ui.PaymentsComponentViewGroup;
import com.facebook.payments.shipping.model.ShippingSource;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nwu implements OUR {
    public final Nwr A01 = (Nwr) AbstractC272018e.A05(132230);
    public final C0M4 A00 = AbstractC44814L6t.A0I();

    @Override // p000X.OUR
    public View BNs(View view, ViewGroup viewGroup, FbUserSession fbUserSession, OUU ouu, AbstractC48678NGv abstractC48678NGv) throws Resources.NotFoundException {
        C46376Lyu c46376Lyu;
        BetterTextView betterTextView;
        C46378Lyw c46378Lyw;
        Lz0 lz0;
        MJW mjwBBP = ouu.BBP();
        int iOrdinal = mjwBBP.ordinal();
        if (iOrdinal != 13) {
            if (iOrdinal != 9) {
                if (iOrdinal == 3 || iOrdinal == 20) {
                    return this.A01.BNs(view, viewGroup, fbUserSession, ouu, abstractC48678NGv);
                }
                throw AnonymousClass002.A05(mjwBBP, "Illegal row type ", AnonymousClass001.A0k());
            }
            NxF nxF = (NxF) ouu;
            if (view == null) {
                Lz0 lz02 = new Lz0(viewGroup.getContext());
                boolean zA04 = NOr.A04(AbstractC44814L6t.A0I());
                int i = C01932._name_removed__res_0x7f1e072a;
                if (zA04) {
                    i = C01932._name_removed__res_0x7f1e0288;
                }
                lz02.setContentView(i);
                ECG.A08(lz02, R.id._name_removed__res_0x7f0b149f).setText(lz02.getContext().getString(2132033112));
                C2KC.A01(lz02, C0RG.A01);
                lz0 = lz02;
            } else {
                lz0 = (Lz0) view;
            }
            ((PaymentsComponentViewGroup) lz0).A00 = abstractC48678NGv;
            lz0.A00 = nxF;
            lz0.setOnClickListener(lz0);
            return lz0;
        }
        NxN nxN = (NxN) ouu;
        if (NOr.A04(this.A00)) {
            if (view == null) {
                c46378Lyw = new C46378Lyw(viewGroup.getContext());
                c46378Lyw.A00 = C271818c.A00(132002);
                c46378Lyw.A0E(C01932._name_removed__res_0x7f1e0292);
                c46378Lyw.A03 = AbstractC36436HSr.A0j(c46378Lyw, R.id._name_removed__res_0x7f0b00bb);
                c46378Lyw.A02 = AbstractC36436HSr.A0j(c46378Lyw, R.id._name_removed__res_0x7f0b00b8);
                c46378Lyw.A04 = AbstractC36436HSr.A0j(c46378Lyw, R.id._name_removed__res_0x7f0b067f);
                Resources resources = c46378Lyw.getResources();
                c46378Lyw.setPadding(0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f1900e5), 0, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f1900e4));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c46378Lyw = (C46378Lyw) view;
            }
            c46378Lyw.A0F(abstractC48678NGv);
            c46378Lyw.A01 = nxN;
            c46378Lyw.A03.setText(nxN.A06);
            c46378Lyw.A02.setText(c46378Lyw.A01.A05);
            c46378Lyw.A04.setVisibility(((SimpleMailingAddress) nxN.A03).mIsDefault ? 0 : 4);
            return c46378Lyw;
        }
        if (view == null) {
            c46376Lyu = new C46376Lyu(viewGroup.getContext());
            c46376Lyu.A01 = AbstractC44814L6t.A0X();
            AbstractC44814L6t.A1K(c46376Lyu, C01932._name_removed__res_0x7f1e071f);
            AbstractC165617oR.A11(c46376Lyu, C41601rw.A02.A00(c46376Lyu.getContext()));
            int dimensionPixelSize = c46376Lyu.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
            c46376Lyu.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            c46376Lyu.A03 = (FloatingLabelTextView) AbstractC07540Bh.A02(c46376Lyu, R.id._name_removed__res_0x7f0b147a);
            c46376Lyu.A00 = (GlyphView) AbstractC07540Bh.A02(c46376Lyu, R.id._name_removed__res_0x7f0b0448);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c46376Lyu = (C46376Lyu) view;
        }
        c46376Lyu.A0F(abstractC48678NGv);
        c46376Lyu.A02 = nxN;
        String str = nxN.A06;
        String str2 = nxN.A05;
        ShippingSource shippingSource = nxN.A04;
        int iOrdinal2 = shippingSource.ordinal();
        if (iOrdinal2 == 0) {
            c46376Lyu.A00.setVisibility(nxN.A07 ? 0 : 8);
            FloatingLabelTextView floatingLabelTextView = c46376Lyu.A03;
            floatingLabelTextView.A00.setVisibility(0);
            floatingLabelTextView.A00.setText(str);
            FloatingLabelTextView floatingLabelTextView2 = c46376Lyu.A03;
            floatingLabelTextView2.A01.setVisibility(0);
            betterTextView = floatingLabelTextView2.A01;
        } else {
            if (iOrdinal2 != 1) {
                throw AnonymousClass002.A05(shippingSource, "Unhandled ", AnonymousClass001.A0k());
            }
            c46376Lyu.A00.setVisibility(8);
            FloatingLabelTextView floatingLabelTextView3 = c46376Lyu.A03;
            floatingLabelTextView3.removeView(floatingLabelTextView3.A00);
            floatingLabelTextView3.addView(floatingLabelTextView3.A00, floatingLabelTextView3.indexOfChild(floatingLabelTextView3.A01) + 1);
            Resources resources2 = floatingLabelTextView3.getResources();
            floatingLabelTextView3.A01.setTextSize(C0CS.A06(resources2, C01882._name_removed__res_0x7f1900c6));
            floatingLabelTextView3.A00.setTextSize(C0CS.A06(resources2, C01882._name_removed__res_0x7f190017));
            FloatingLabelTextView floatingLabelTextView4 = c46376Lyu.A03;
            floatingLabelTextView4.A01.setVisibility(0);
            floatingLabelTextView4.A01.setText(str);
            FloatingLabelTextView floatingLabelTextView5 = c46376Lyu.A03;
            floatingLabelTextView5.A00.setVisibility(0);
            betterTextView = floatingLabelTextView5.A00;
        }
        betterTextView.setText(str2);
        return c46376Lyu;
    }
}

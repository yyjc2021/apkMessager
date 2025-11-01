package p000X;

import android.net.Uri;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p093ui.PaymentsSecurityInfoView;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;

/* loaded from: classes9.dex */
public final class Nwr implements OUR {
    public final C0M4 A00 = AbstractC44814L6t.A0I();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OUR
    public View BNs(View view, ViewGroup viewGroup, FbUserSession fbUserSession, OUU ouu, AbstractC48678NGv abstractC48678NGv) {
        M2O m2o;
        LayoutInflater layoutInflaterA06;
        int i;
        C46383Lz5 c46383Lz5;
        C46383Lz5 c46383Lz52;
        C46384Lz6 c46384Lz6;
        MJW mjwBBP = ouu.BBP();
        int iOrdinal = mjwBBP.ordinal();
        if (iOrdinal == 20) {
            NxH nxH = (NxH) ouu;
            boolean zA04 = NOr.A04(this.A00);
            if (view == null) {
                m2o = new M2O(viewGroup.getContext());
                m2o.A02 = false;
                PaymentsSecurityInfoView paymentsSecurityInfoView = (PaymentsSecurityInfoView) ECH.A06(m2o).inflate(C01932._name_removed__res_0x7f1e080d, (ViewGroup) m2o, false);
                m2o.A00 = paymentsSecurityInfoView;
                m2o.addView(paymentsSecurityInfoView);
            } else {
                m2o = (M2O) view;
            }
            m2o.A01 = abstractC48678NGv;
            if (zA04) {
                m2o.A02 = true;
            }
            PaymentsSecurityInfoView paymentsSecurityInfoView2 = m2o.A00;
            paymentsSecurityInfoView2.A0F(abstractC48678NGv);
            paymentsSecurityInfoView2.A01.setText(nxH.A01);
            int iIntValue = nxH.A00.intValue();
            boolean z = m2o.A02;
            if (iIntValue != 1) {
                PaymentsSecurityInfoView paymentsSecurityInfoView3 = m2o.A00;
                LruCache lruCache = C0C4.A00;
                paymentsSecurityInfoView3.A0G(z ? Uri.parse("https://www.facebook.com/help/pay?ref=learn_more") : Uri.parse("https://m.facebook.com/payer_protection"), Uri.parse("https://m.facebook.com/payments_terms"));
                return m2o;
            }
            PaymentsSecurityInfoView paymentsSecurityInfoView4 = m2o.A00;
            LruCache lruCache2 = C0C4.A00;
            Uri uri = z ? Uri.parse("https://www.facebook.com/help/pay?ref=learn_more") : Uri.parse("https://m.facebook.com/payer_protection");
            BetterTextView betterTextView = paymentsSecurityInfoView4.A00;
            Preconditions.checkNotNull(uri);
            betterTextView.setVisibility(0);
            ViewOnClickListenerC48816NbT.A00(betterTextView, paymentsSecurityInfoView4, uri, 37);
            return m2o;
        }
        if (iOrdinal == 3 || iOrdinal == 5) {
            if (view == null) {
                if (mjwBBP == MJW.SINGLE_ROW_DIVIDER) {
                    layoutInflaterA06 = ECH.A06(viewGroup);
                    i = C01932._name_removed__res_0x7f1e0738;
                } else {
                    if (mjwBBP != MJW.SPACED_DOUBLE_ROW_DIVIDER) {
                        throw AnonymousClass002.A05(mjwBBP, "Invalid rowType provided for divider: ", AnonymousClass001.A0k());
                    }
                    layoutInflaterA06 = ECH.A06(viewGroup);
                    i = C01932._name_removed__res_0x7f1e0740;
                }
                return layoutInflaterA06.inflate(i, viewGroup, false);
            }
        } else {
            if (iOrdinal == 1) {
                NxE nxE = (NxE) ouu;
                if (NOr.A04(this.A00)) {
                    if (view == null) {
                        C46384Lz6 c46384Lz62 = new C46384Lz6(viewGroup.getContext());
                        c46384Lz62.setContentView(C01932._name_removed__res_0x7f1e07d2);
                        c46384Lz62.A00 = AbstractC36436HSr.A0j(c46384Lz62, R.id._name_removed__res_0x7f0b09bc);
                        c46384Lz6 = c46384Lz62;
                    } else {
                        c46384Lz6 = (C46384Lz6) view;
                    }
                    String str = nxE.A00;
                    c46383Lz52 = c46384Lz6;
                    if (!AbstractC29281Ij.A0A(str)) {
                        c46384Lz6.A00.setText(str);
                        return c46384Lz6;
                    }
                } else {
                    if (view == null) {
                        C46383Lz5 c46383Lz53 = new C46383Lz5(viewGroup.getContext());
                        c46383Lz53.setContentView(C01932._name_removed__res_0x7f1e027b);
                        c46383Lz53.A00 = ECG.A08(c46383Lz53, R.id._name_removed__res_0x7f0b09ca);
                        c46383Lz5 = c46383Lz53;
                    } else {
                        c46383Lz5 = (C46383Lz5) view;
                    }
                    String str2 = nxE.A00;
                    c46383Lz52 = c46383Lz5;
                    if (!AbstractC29281Ij.A0A(str2)) {
                        c46383Lz5.A00.setText(str2);
                        return c46383Lz5;
                    }
                }
                return c46383Lz52;
            }
            if (iOrdinal != 21) {
                throw AnonymousClass002.A05(mjwBBP, "Illegal row type ", AnonymousClass001.A0k());
            }
            if (view == null) {
                return ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e0646);
            }
        }
        return view;
    }
}

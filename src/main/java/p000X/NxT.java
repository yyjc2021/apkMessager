package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p093ui.DollarIconEditText;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.logging.P2pPaymentsLoggingExtraData;
import com.facebook.user.model.User;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class NxT implements InterfaceC50520OWo {
    public C0NH A00;
    public C1D3 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public InterfaceC50841OfB A06;
    public MY2 A07;
    public P2pPaymentData A08;
    public NEc A09;
    public NxU A0A;
    public String A0B;
    public Executor A0C;

    @Override // p000X.InterfaceC50520OWo
    public ImmutableList ApA(FbUserSession fbUserSession, InterfaceC50840OfA interfaceC50840OfA, ImmutableList immutableList) {
        return this.A0A.ApA(fbUserSession, interfaceC50840OfA, immutableList);
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0188  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1, types: [X.Ixe, com.facebook.pages.app.message.p2p.markaspaid.model.PagesMarkAsPaidP2pPaymentData, com.facebook.payments.currency.CurrencyAmount] */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r20v1, types: [com.facebook.payments.currency.CurrencyAmount, com.facebook.payments.p2p.model.P2pThemeOrGiftWrap, com.google.common.collect.ImmutableList] */
    /* JADX WARN: Type inference failed for: r21v1, types: [com.facebook.payments.currency.CurrencyAmount, com.facebook.payments.paymentmethods.model.PaymentMethod, java.lang.Long] */
    /* JADX WARN: Type inference failed for: r22v1, types: [com.facebook.payments.decorator.PaymentsDecoratorAnimation, com.facebook.ui.media.attachments.model.MediaResource, java.lang.String] */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.lang.Long, java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v0, types: [com.facebook.payments.p2p.datamodel.P2pPaymentMemoViewConfig, java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.facebook.payments.p2p.interfaces.P2pPaymentCustomConfig, java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v0, types: [com.facebook.payments.p2p.model.MarketplaceTransactionDisclaimerScreenDataParcelable, java.lang.String] */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.google.common.collect.ImmutableList, java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.google.common.collect.ImmutableList, java.lang.String] */
    /* JADX WARN: Type inference failed for: r31v0, types: [java.lang.Boolean, java.lang.String] */
    @Override // p000X.InterfaceC50520OWo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View BNt(View view, ViewGroup viewGroup, C62082rd c62082rd, InterfaceC50840OfA interfaceC50840OfA, OUX oux) throws Resources.NotFoundException {
        C0M4 c0m4;
        String str;
        String str2;
        MJV mjvB8x = oux.B8x();
        if (mjvB8x != MJV.AMOUNT_EXTENSION) {
            if (mjvB8x != MJV.SUPPORT_ACTION) {
                return this.A0A.BNt(view, viewGroup, c62082rd, interfaceC50840OfA, oux);
            }
            NxY nxY = (NxY) oux;
            ImmutableList immutableListCopyOf = nxY.A01;
            NxS nxS = (NxS) interfaceC50840OfA;
            if (immutableListCopyOf == null) {
                immutableListCopyOf = ImmutableList.copyOf((Collection) AnonymousClass001.A0t());
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            C4GG it = immutableListCopyOf.iterator();
            while (it.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(it);
                if (ht4A0V != null) {
                    String strA0o = ht4A0V.A0o();
                    String strA0t = ht4A0V.A0t(-1637153045);
                    String strA0t2 = ht4A0V.A0t(1010584092);
                    if (strA0o != null && strA0t != null && strA0t2 != null) {
                        mapA0w.put(strA0o, new C10230Ou(strA0t, strA0t2));
                    }
                }
            }
            TextWithEntitiesView textWithEntitiesViewA01 = NxU.A01(view, viewGroup, nxY.A00, new C49847O0z(AbstractC22358AkJ.A0N(nxS.A05), nxS, nxS, mapA0w), C01932._name_removed__res_0x7f1e004f);
            textWithEntitiesViewA01.A01();
            return textWithEntitiesViewA01;
        }
        FbUserSession fbUserSessionA0F = ECI.A0F(this.A05);
        Nxa nxa = (Nxa) oux;
        Context context = viewGroup.getContext();
        Lyb lyb = (Lyb) nxa.A00;
        C46373Lyq c46373Lyq = view == null ? new C46373Lyq(context) : (C46373Lyq) view;
        c46373Lyq.A0H(fbUserSessionA0F, interfaceC50840OfA, nxa);
        View viewA0G = c46373Lyq.A0G(C01932._name_removed__res_0x7f1e06b4);
        ImageViewWithAspectRatio imageViewWithAspectRatio = (ImageViewWithAspectRatio) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b12ad);
        imageViewWithAspectRatio.setVisibility(0);
        if (lyb != null) {
            String str3 = lyb.A07;
            if (TextUtils.isEmpty(str3)) {
                float fA0A = AbstractC36436HSr.A0A(imageViewWithAspectRatio.getResources());
                c0m4 = this.A02;
                str = 0;
                AbstractC40456JEz.A00(null, imageViewWithAspectRatio, CallerContext.A0B("P2pReceiptViewFactory"), fA0A, r8.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), ECF.A0v(c0m4).BHB(), imageViewWithAspectRatio.getContext().getColor(C01872._name_removed__res_0x7f1800d5));
            } else {
                Resources resources = imageViewWithAspectRatio.getResources();
                Uri uri = Uri.parse(str3);
                float fA0A2 = AbstractC36436HSr.A0A(resources);
                c0m4 = this.A02;
                str = 0;
                AbstractC40456JEz.A00(uri, imageViewWithAspectRatio, CallerContext.A0B("P2pReceiptViewFactory"), fA0A2, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), ECF.A0v(c0m4).BHB(), imageViewWithAspectRatio.getContext().getColor(C01872._name_removed__res_0x7f1800d5));
                imageViewWithAspectRatio.A00(1.0f);
            }
        }
        AbstractC46369Lyd abstractC46369Lyd = (AbstractC46369Lyd) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b10bc);
        AbstractC46369Lyd abstractC46369Lyd2 = (AbstractC46369Lyd) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b0674);
        LithoView lithoView = (LithoView) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b0e62);
        abstractC46369Lyd.A0V(abstractC46369Lyd.getResources().getString(2132031661));
        abstractC46369Lyd2.A0V(abstractC46369Lyd2.getResources().getString(2132031660));
        DollarIconEditText dollarIconEditText = (DollarIconEditText) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b0103);
        dollarIconEditText.setVisibility(0);
        ViewGroup viewGroup2 = (ViewGroup) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b154b);
        ViewGroup viewGroup3 = (ViewGroup) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b105f);
        P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraDataA01 = this.A09.A01(lyb.A03);
        NxS nxS2 = (NxS) this.A03.get();
        ?? r20 = str;
        ?? r21 = str;
        ?? r22 = str;
        ?? r24 = str;
        ?? r25 = str;
        ?? r26 = str;
        ?? r27 = str;
        ?? r29 = str;
        nxS2.A03 = new N2Z(str, MLA.A0Q, p2pPaymentsLoggingExtraDataA01, r20, r21, r22, str, r24, r25, r26, r27, str, r29);
        AbstractC44812L6r.A1G(nxS2.A05);
        nxS2.A0B.A06(NEc.A00(nxS2.A03, "init"));
        CurrencyAmount currencyAmount = lyb.A00;
        String str4 = currencyAmount.A00;
        dollarIconEditText.A04(str4);
        dollarIconEditText.A03(currencyAmount.A03(C0RG.A0N, this.A01.A04()));
        C18P.A11(dollarIconEditText, ECF.A0v(c0m4));
        dollarIconEditText.setColor(ECF.A0v(c0m4).B7S());
        TextView textView = (TextView) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b0dc1);
        if (lyb.A08) {
            viewGroup2.setVisibility(8);
            String str5 = lyb.A04;
            if (TextUtils.isEmpty(str5)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                AbstractC22355AkG.A16(textView, ECF.A0v(c0m4));
                textView.setText(str5);
            }
        } else {
            viewGroup2.setVisibility(0);
            textView.setVisibility(8);
            viewGroup2.removeAllViews();
            C4GG it2 = lyb.A01.iterator();
            while (it2.hasNext()) {
                C38021I4o c38021I4o = (C38021I4o) it2.next();
                int iBCT = ECF.A0v(c0m4).BCT();
                C39240IkD c39240IkD = new C39240IkD(context);
                C39240IkD.A00(c38021I4o, c39240IkD, iBCT);
                viewGroup2.addView(c39240IkD);
            }
        }
        String str6 = this.A0B;
        String str7 = lyb.A06;
        if (!str6.equals(str7) && (str2 = lyb.A05) != null && str7 != null) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList.m410of();
            C1CP c1cp = new C1CP();
            c1cp.A04(str7);
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) new User(c1cp));
            C2N6.A07(immutableListM411of, "targetUsers");
            ?? r30 = str;
            ?? r31 = str;
            this.A08 = new P2pPaymentData(str, currencyAmount, str, r20, r21, r22, immutableListM411of, r24, r25, r26, r27, lyb.A04, r29, r30, r31, AbstractC93764aE.A0e("amount", hashSetA0x, hashSetA0x));
            this.A04.get();
            String strA0j = AbstractC93744aC.A0j();
            HashSet hashSetA0x2 = AnonymousClass001.A0x();
            C2N6.A07(str4, "currencyCode");
            LBG lbg = LBG.A0M;
            MGg mGg = MGg.A09;
            String str8 = lyb.A02;
            ThreadKey threadKeyA0A = str8 != null ? ThreadKey.A0A(Long.parseLong(str8)) : ThreadKey.A0N(Long.parseLong(str7), Long.parseLong(str6));
            C2N6.A07(strA0j, "sessionId");
            P2pPaymentConfig p2pPaymentConfig = new P2pPaymentConfig(str, str, threadKeyA0A, r20, r21, r22, mGg, lbg, r25, r26, r27, str, r29, r30, r31, str4, str, str, str2, str, str, str2, str7, strA0j, hashSetA0x2, false, false);
            C1E6.A0E(new O50(context, viewGroup3, fbUserSessionA0F, c62082rd, lithoView, p2pPaymentConfig, this, c46373Lyq), this.A06.C6L(context, fbUserSessionA0F, p2pPaymentConfig, this.A08), this.A0C);
        }
        return c46373Lyq;
    }
}

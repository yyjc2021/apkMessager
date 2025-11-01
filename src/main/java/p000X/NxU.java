package p000X;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.text.BadgeTextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p093ui.DollarIconEditText;
import com.facebook.payments.p093ui.ImageDetailView;
import com.facebook.payments.p093ui.PriceTableRowView;
import com.facebook.payments.p093ui.ProgressLayout;
import com.facebook.payments.receipt.components.ReceiptFacepileExtensionView;
import com.facebook.payments.receipt.components.RedeemableVoucherReceiptComponentView;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.text.textwithentitiesview.TextWithEntitiesView;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class NxU implements InterfaceC50520OWo {
    public ClipboardManager A00;
    public Context A01;
    public C1D3 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static C46373Lyq A00(View view, Object obj, Object obj2) {
        return obj == null ? new C46373Lyq(view.getContext()) : (C46373Lyq) obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TextWithEntitiesView A01(View view, ViewGroup viewGroup, InterfaceC50589Ob5 interfaceC50589Ob5, InterfaceC44354KvH interfaceC44354KvH, int i) {
        if (view == null) {
            view = ECF.A0C(ECH.A06(viewGroup), viewGroup, i);
        }
        TextWithEntitiesView textWithEntitiesView = (TextWithEntitiesView) view;
        if (((HT4) interfaceC50589Ob5).A0k() != null) {
            textWithEntitiesView.A03(interfaceC50589Ob5, interfaceC44354KvH);
        }
        return textWithEntitiesView;
    }

    @Override // p000X.InterfaceC50520OWo
    public ImmutableList ApA(FbUserSession fbUserSession, InterfaceC50840OfA interfaceC50840OfA, ImmutableList immutableList) throws Resources.NotFoundException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            OUX oux = (OUX) it.next();
            if (oux instanceof Nxa) {
                C46373Lyq c46373Lyq = new C46373Lyq(C0DE.A06(this.A01, R.attr._name_removed__res_0x7f040a90, C01942._name_removed__res_0x7f1f036f));
                c46373Lyq.A0H(fbUserSession, interfaceC50840OfA, (Nxa) oux);
                arrayListA0t.add(c46373Lyq);
            }
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC50520OWo
    public View BNt(View view, ViewGroup viewGroup, C62082rd c62082rd, InterfaceC50840OfA interfaceC50840OfA, OUX oux) throws Resources.NotFoundException {
        Nxa nxa;
        C46373Lyq c46373LyqA00;
        String str;
        Nxa nxa2;
        C46373Lyq c46373LyqA002;
        String str2;
        C46373Lyq c46373Lyq;
        ImageView imageView;
        BetterTextView betterTextView;
        int i;
        UserKey userKey;
        EnumC51172Oe enumC51172Oe;
        View viewA0C = view;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(C0DE.A06(this.A01, R.attr._name_removed__res_0x7f040a90, C01942._name_removed__res_0x7f1f036f));
        MJV mjvB8x = oux.B8x();
        switch (mjvB8x) {
            case ADDITIONAL_INSTRUCTION:
                TextWithEntitiesView textWithEntitiesViewA01 = A01(viewA0C, viewGroup, ((NxX) oux).A00, new C49845O0x(interfaceC50840OfA, 2), C01932._name_removed__res_0x7f1e004f);
                textWithEntitiesViewA01.A01();
                return textWithEntitiesViewA01;
            case IMAGE_VIEW_EXTENSION:
                nxa = (Nxa) oux;
                c46373LyqA00 = A00(viewGroup, viewA0C, viewA0C);
                LyT lyT = (LyT) nxa.A00;
                FbDraweeView fbDraweeView = (FbDraweeView) c46373LyqA00.A0G(C01932._name_removed__res_0x7f1e0295);
                MSo mSo = lyT.A00;
                if (mSo == null || (str = mSo.A02) == null) {
                    fbDraweeView.setVisibility(8);
                } else {
                    fbDraweeView.setVisibility(0);
                    fbDraweeView.A08(C0C4.A04(str), CallerContext.A06(C46373Lyq.class));
                    fbDraweeView.A03(mSo.A01 / mSo.A00);
                }
                c46373LyqA00.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa);
                return c46373LyqA00;
            case IMAGE_WITH_TEXT_VIEW_EXTENSION:
                nxa2 = (Nxa) oux;
                c46373LyqA002 = A00(viewGroup, viewA0C, viewA0C);
                LyZ lyZ = (LyZ) nxa2.A00;
                ImageDetailView imageDetailView = (ImageDetailView) c46373LyqA002.A0G(C01932._name_removed__res_0x7f1e029c);
                MSo mSo2 = lyZ.A00;
                if (mSo2 != null && (str2 = mSo2.A02) != null) {
                    imageDetailView.setVisibility(0);
                    imageDetailView.A01(C0C4.A04(str2));
                    int i2 = mSo2.A00;
                    int i3 = mSo2.A01;
                    ViewGroup.LayoutParams layoutParams = imageDetailView.A00.getLayoutParams();
                    layoutParams.width = i3;
                    layoutParams.height = i2;
                    imageDetailView.A00.setLayoutParams(layoutParams);
                }
                imageDetailView.A03(lyZ.A02);
                imageDetailView.A02(lyZ.A01);
                imageDetailView.setFocusable(true);
                c46373LyqA002.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa2);
                return c46373LyqA002;
            case FBPAY_IMAGE_WITH_TEXT_VIEW_EXTENSION:
                ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(this.A01, R.attr._name_removed__res_0x7f040a90, C01942._name_removed__res_0x7f1f036f);
                LKA lka = new LKA(contextThemeWrapperA06);
                View.inflate(contextThemeWrapperA06, C01932._name_removed__res_0x7f1e07cd, lka);
                lka.A01 = AbstractC36435HSq.A0k(lka, R.id._name_removed__res_0x7f0b0a1d);
                lka.A02 = AbstractC36435HSq.A0z(lka, R.id._name_removed__res_0x7f0b0c6d);
                lka.A03 = AbstractC36435HSq.A0z(lka, R.id._name_removed__res_0x7f0b0c6e);
                lka.A04 = AbstractC36435HSq.A0z(lka, R.id._name_removed__res_0x7f0b0c6f);
                lka.A05 = AbstractC36435HSq.A0z(lka, R.id._name_removed__res_0x7f0b1324);
                lka.A06 = AbstractC36435HSq.A0z(lka, R.id._name_removed__res_0x7f0b1325);
                lka.A07 = AbstractC36435HSq.A0z(lka, R.id._name_removed__res_0x7f0b1326);
                lka.A00 = lka.findViewById(R.id._name_removed__res_0x7f0b06e5);
                AbstractC48278MyV abstractC48278MyV = ((Nxa) oux).A00;
                c46373Lyq = lka;
                if (abstractC48278MyV != null) {
                    c46373Lyq = lka;
                    if (abstractC48278MyV.A00() == MJV.FBPAY_IMAGE_WITH_TEXT_VIEW_EXTENSION) {
                        LyY lyY = (LyY) abstractC48278MyV;
                        String str3 = lyY.A02;
                        String str4 = lyY.A01;
                        FbTextView fbTextView = lka.A02;
                        if (str3 != null) {
                            fbTextView.setText(str3);
                            lka.A02.setVisibility(0);
                        } else {
                            fbTextView.setText("");
                            lka.A02.setVisibility(4);
                        }
                        FbTextView fbTextView2 = lka.A03;
                        if (str4 != null) {
                            fbTextView2.setText(str4);
                            lka.A03.setVisibility(0);
                        } else {
                            fbTextView2.setText("");
                            lka.A03.setVisibility(4);
                        }
                        lka.A04.setText("");
                        int i4 = 8;
                        lka.A04.setVisibility(8);
                        String str5 = lyY.A00;
                        c46373Lyq = lka;
                        if (!TextUtils.isEmpty(str5)) {
                            Uri uriA04 = C0C4.A04(str5);
                            if (uriA04 == null) {
                                imageView = lka.A01;
                            } else {
                                C53G c53gA0Q = AbstractC165627oS.A0Q();
                                ((HTF) c53gA0Q).A05 = C53V.A05;
                                c53gA0Q.A09(InterfaceC84623wX.A01, R.attr._name_removed__res_0x7f0404e4);
                                AbstractC1286864n.A05(lka.A01, new C53F(c53gA0Q), C5LL.A01(uriA04, null), CallerContext.A06(LKA.class));
                                imageView = lka.A01;
                                i4 = 0;
                            }
                            imageView.setVisibility(i4);
                            return lka;
                        }
                    }
                }
                return c46373Lyq;
            case NO_EXTENSION_COMPONENT:
                nxa2 = (Nxa) oux;
                c46373LyqA002 = A00(viewGroup, viewA0C, viewA0C);
                c46373LyqA002.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa2);
                return c46373LyqA002;
            case PRICE_LIST_EXTENSION:
                nxa = (Nxa) oux;
                c46373LyqA00 = A00(viewGroup, viewA0C, viewA0C);
                ViewGroup viewGroup2 = (ViewGroup) c46373LyqA00.A0G(C01932._name_removed__res_0x7f1e0670);
                ImmutableList immutableList = ((LyV) nxa.A00).A00;
                viewGroup2.removeAllViews();
                LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup2);
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    C46873MTx c46873MTx = (C46873MTx) it.next();
                    PriceTableRowView priceTableRowView = (PriceTableRowView) layoutInflaterA06.inflate(C01932._name_removed__res_0x7f1e080f, viewGroup2, false);
                    priceTableRowView.A0F(interfaceC50840OfA, c46873MTx);
                    Resources resources = viewGroup2.getResources();
                    priceTableRowView.setPadding(resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f19001f), 0, 0, resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190004));
                    viewGroup2.addView(priceTableRowView);
                }
                c46373LyqA00.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa);
                return c46373LyqA00;
            case PROGRESS_EXTENSION:
                nxa = (Nxa) oux;
                c46373LyqA00 = A00(viewGroup, viewA0C, viewA0C);
                ProgressLayout progressLayout = (ProgressLayout) c46373LyqA00.A0G(C01932._name_removed__res_0x7f1e067c);
                progressLayout.removeAllViews();
                LyX lyX = (LyX) nxa.A00;
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    ImmutableList immutableList2 = lyX.A01;
                    if (i5 >= immutableList2.size()) {
                        progressLayout.setProgress(i6);
                        c46373LyqA00.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa);
                        return c46373LyqA00;
                    }
                    MRA mra = (MRA) immutableList2.get(i5);
                    Context context = viewGroup.getContext();
                    BadgeTextView badgeTextView = (BadgeTextView) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e067d, viewGroup, false);
                    MRA mra2 = lyX.A00;
                    if (mra2 != null && mra.A01.equals(mra2.A01)) {
                        AbstractC44814L6t.A0z(context, badgeTextView);
                        i6 = i5 + 1;
                    }
                    badgeTextView.setText(mra.A01);
                    badgeTextView.A03(mra.A00);
                    progressLayout.addView(badgeTextView);
                    i5++;
                }
                break;
            case ORDER_SUMMARY_EXTENSION:
                nxa = (Nxa) oux;
                c46373LyqA00 = A00(viewGroup, viewA0C, viewA0C);
                ViewGroup viewGroup3 = (ViewGroup) c46373LyqA00.A0G(C01932._name_removed__res_0x7f1e05cc);
                viewGroup3.removeAllViews();
                C4GG it2 = ((LyU) nxa.A00).A00.iterator();
                while (it2.hasNext()) {
                    C46845MSp c46845MSp = (C46845MSp) it2.next();
                    ImageDetailView imageDetailView2 = (ImageDetailView) ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e06b8);
                    imageDetailView2.A03(c46845MSp.A02);
                    Integer num = C0RG.A00;
                    Integer num2 = C0RG.A01;
                    BetterTextView betterTextView2 = imageDetailView2.A03;
                    C43911wQ.A02(betterTextView2.getTypeface(), betterTextView2, num, num2);
                    AbstractC88604Ay abstractC88604AyA01 = AbstractC88604Ay.A01(c46845MSp.A00);
                    Iterator it3 = ((Iterable) abstractC88604AyA01.A00.mo10or(abstractC88604AyA01)).iterator();
                    imageDetailView2.A02((CharSequence) (it3.hasNext() ? Optional.m407of(it3.next()) : Absent.INSTANCE).orNull());
                    String str6 = c46845MSp.A01;
                    if (str6 == null || str6.toString().isEmpty()) {
                        betterTextView = imageDetailView2.A02;
                        i = 8;
                    } else {
                        imageDetailView2.A02.setText(str6);
                        BetterTextView betterTextView3 = imageDetailView2.A02;
                        C48719NNc c48719NNcA0P = AbstractC44815L6u.A0P(imageDetailView2, imageDetailView2.A01);
                        betterTextView3.setTextColor(C48719NNc.A03(c48719NNcA0P) ? C48719NNc.A00(c48719NNcA0P).BCT() : AbstractC22353AkE.A03(c48719NNcA0P.A00, EnumC41571rt.A2H));
                        betterTextView = imageDetailView2.A02;
                        i = 0;
                    }
                    betterTextView.setVisibility(i);
                    viewGroup3.addView(imageDetailView2);
                }
                c46373LyqA00.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa);
                return c46373LyqA00;
            case OTHER_PARTICIPANT:
                NxZ nxZ = (NxZ) oux;
                if (view == null) {
                    viewA0C = ECF.A0C(ECH.A06(viewGroup), viewGroup, C01932._name_removed__res_0x7f1e029c);
                }
                ImageDetailView imageDetailView3 = (ImageDetailView) viewA0C;
                imageDetailView3.A03(nxZ.A02);
                imageDetailView3.A02(nxZ.A01);
                String str7 = nxZ.A00;
                imageDetailView3.A01(str7 == null ? null : C0C4.A04(str7));
                return imageDetailView3;
            case SINGLE_DIVIDER:
            case SPACED_DOUBLE_DIVIDER:
                return new View(this.A01);
            case AMOUNT_EXTENSION:
                nxa2 = (Nxa) oux;
                Lyb lyb = (Lyb) nxa2.A00;
                if (lyb == null) {
                    throw AnonymousClass001.A0R("AmountReceiptExtension is null");
                }
                c46373LyqA002 = A00(viewGroup, viewA0C, viewA0C);
                View viewA0G = c46373LyqA002.A0G(C01932._name_removed__res_0x7f1e0064);
                DollarIconEditText dollarIconEditText = (DollarIconEditText) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b0102);
                C18P.A11(dollarIconEditText, ECF.A0v(this.A03));
                CurrencyAmount currencyAmount = lyb.A00;
                dollarIconEditText.A04(currencyAmount.A00);
                dollarIconEditText.A03(currencyAmount.A03(C0RG.A0N, this.A02.A04()));
                dollarIconEditText.setColor(C41962JsX.A00(dollarIconEditText.getContext()));
                RecyclerView recyclerView = (RecyclerView) AbstractC07540Bh.A02(viewA0G, R.id._name_removed__res_0x7f0b154a);
                ImmutableList immutableList3 = lyb.A01;
                C37497Hrs c37497Hrs = new C37497Hrs();
                c37497Hrs.A00 = immutableList3;
                recyclerView.A19(c37497Hrs);
                recyclerView.A1G(new LM4(viewGroup.getContext(), this));
                c46373LyqA002.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa2);
                return c46373LyqA002;
            case FOOTER_EXTENSION:
                nxa = (Nxa) oux;
                c46373LyqA00 = A00(viewGroup, viewA0C, viewA0C);
                ViewGroup viewGroup4 = (ViewGroup) c46373LyqA00.A0G(C01932._name_removed__res_0x7f1e022f);
                viewGroup4.removeAllViews();
                LyW lyW = (LyW) nxa.A00;
                InterfaceC50589Ob5 interfaceC50589Ob5 = lyW.A00;
                if (interfaceC50589Ob5 != null) {
                    viewGroup4.addView(A01(null, viewGroup, interfaceC50589Ob5, new C49845O0x(interfaceC50840OfA, 2), C01932._name_removed__res_0x7f1e0230));
                }
                ImmutableList immutableList4 = lyW.A01;
                if (immutableList4 != null) {
                    C4GG it4 = immutableList4.iterator();
                    while (it4.hasNext()) {
                        viewGroup4.addView(A01(null, viewGroup, (InterfaceC50589Ob5) it4.next(), new C49845O0x(interfaceC50840OfA, 2), C01932._name_removed__res_0x7f1e0230));
                    }
                }
                c46373LyqA00.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa);
                return c46373LyqA00;
            case REDEEMABLE_VOUCHER_EXTENSION:
                nxa2 = (Nxa) oux;
                c46373LyqA002 = A00(viewGroup, viewA0C, viewA0C);
                Lya lya = (Lya) nxa2.A00;
                c46373Lyq = c46373LyqA002;
                if (lya != null) {
                    RedeemableVoucherReceiptComponentView redeemableVoucherReceiptComponentView = (RedeemableVoucherReceiptComponentView) c46373LyqA002.A0G(C01932._name_removed__res_0x7f1e060c);
                    ClipboardManager clipboardManager = this.A00;
                    redeemableVoucherReceiptComponentView.A03.A08(C0C4.A04(lya.A04), CallerContext.A00(redeemableVoucherReceiptComponentView.getContext()));
                    String str8 = lya.A05;
                    if (str8 != null) {
                        redeemableVoucherReceiptComponentView.A05.setText(str8);
                        redeemableVoucherReceiptComponentView.A00.setVisibility(0);
                    }
                    redeemableVoucherReceiptComponentView.A04.setText(lya.A03);
                    if (lya.A06) {
                        redeemableVoucherReceiptComponentView.A04.setGravity(19);
                        redeemableVoucherReceiptComponentView.A02.setVisibility(0);
                        ViewOnClickListenerC48817NbU.A00(redeemableVoucherReceiptComponentView.A02, clipboardManager, redeemableVoucherReceiptComponentView, lya, 17);
                    }
                    InterfaceC50589Ob5 interfaceC50589Ob52 = lya.A02;
                    if (interfaceC50589Ob52 != null) {
                        redeemableVoucherReceiptComponentView.A07.A03(interfaceC50589Ob52, new C49846O0y(interfaceC50840OfA, redeemableVoucherReceiptComponentView, 0));
                        redeemableVoucherReceiptComponentView.A07.setVisibility(0);
                    }
                    InterfaceC50589Ob5 interfaceC50589Ob53 = lya.A00;
                    if (interfaceC50589Ob53 != null) {
                        redeemableVoucherReceiptComponentView.A06.A03(interfaceC50589Ob53, new C49846O0y(interfaceC50840OfA, redeemableVoucherReceiptComponentView, 1));
                        redeemableVoucherReceiptComponentView.A06.setVisibility(0);
                    }
                    InterfaceC50589Ob5 interfaceC50589Ob54 = lya.A01;
                    if (interfaceC50589Ob54 != null) {
                        redeemableVoucherReceiptComponentView.A08.A03(interfaceC50589Ob54, new C49846O0y(interfaceC50840OfA, redeemableVoucherReceiptComponentView, 2));
                        redeemableVoucherReceiptComponentView.A01.setVisibility(0);
                    }
                    c46373LyqA002.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa2);
                    return c46373LyqA002;
                }
                return c46373Lyq;
            case BUTTON_VIEW_EXTENSION:
            case SUPPORT_ACTION:
            default:
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mjvB8x, "Type ", AnonymousClass001.A0k()));
            case FACEPILE_EXTENSION:
                nxa2 = (Nxa) oux;
                LyS lyS = (LyS) nxa2.A00;
                c46373LyqA002 = A00(viewGroup, viewA0C, viewA0C);
                ReceiptFacepileExtensionView receiptFacepileExtensionView = (ReceiptFacepileExtensionView) c46373LyqA002.A0G(C01932._name_removed__res_0x7f1e01ed);
                receiptFacepileExtensionView.A02 = lyS;
                Context context2 = receiptFacepileExtensionView.getContext();
                AbstractC44812L6r.A1G(context2);
                receiptFacepileExtensionView.A00.removeAllViews();
                Iterator<E> it5 = receiptFacepileExtensionView.A02.A00.iterator();
                while (it5.hasNext()) {
                    MSn mSn = (MSn) it5.next();
                    View viewA0C2 = ECF.A0C(LayoutInflater.from(context2), receiptFacepileExtensionView.A00, C01932._name_removed__res_0x7f1e06b7);
                    UserTileView userTileView = (UserTileView) AbstractC07540Bh.A02(viewA0C2, R.id._name_removed__res_0x7f0b180b);
                    C1CP c1cp = new C1CP();
                    c1cp.A04(mSn.A02);
                    User user = new User(c1cp);
                    String str9 = mSn.A00;
                    switch (str9.hashCode()) {
                        case 446168736:
                            if (!str9.equals("GREEN_CHECK_MARK")) {
                                throw AbstractC44814L6t.A0s("Type ", str9);
                            }
                            userKey = user.A0n;
                            enumC51172Oe = EnumC51172Oe.A0X;
                            userTileView.A03(C53512a1.A04(userKey, enumC51172Oe));
                            TextView textView = (TextView) AbstractC07540Bh.A02(viewA0C2, R.id._name_removed__res_0x7f0b0f3f);
                            ECG.A1B(textView, (MigColorScheme) ECG.A0t(receiptFacepileExtensionView.A01));
                            textView.setText(mSn.A01);
                            receiptFacepileExtensionView.A00.addView(viewA0C2);
                        case 892336978:
                            if (!str9.equals("GRAY_OUT")) {
                                throw AbstractC44814L6t.A0s("Type ", str9);
                            }
                            userTileView.A03(C53512a1.A02(user.A0n));
                            userTileView.setAlpha(0.5f);
                            TextView textView2 = (TextView) AbstractC07540Bh.A02(viewA0C2, R.id._name_removed__res_0x7f0b0f3f);
                            ECG.A1B(textView2, (MigColorScheme) ECG.A0t(receiptFacepileExtensionView.A01));
                            textView2.setText(mSn.A01);
                            receiptFacepileExtensionView.A00.addView(viewA0C2);
                        case 1368037356:
                            if (!str9.equals("BLACK_CROSS_MARK")) {
                                throw AbstractC44814L6t.A0s("Type ", str9);
                            }
                            userKey = user.A0n;
                            enumC51172Oe = EnumC51172Oe.A0W;
                            userTileView.A03(C53512a1.A04(userKey, enumC51172Oe));
                            TextView textView22 = (TextView) AbstractC07540Bh.A02(viewA0C2, R.id._name_removed__res_0x7f0b0f3f);
                            ECG.A1B(textView22, (MigColorScheme) ECG.A0t(receiptFacepileExtensionView.A01));
                            textView22.setText(mSn.A01);
                            receiptFacepileExtensionView.A00.addView(viewA0C2);
                        default:
                            throw AbstractC44814L6t.A0s("Type ", str9);
                    }
                }
                c46373LyqA002.A0H(fbUserSessionA0N, interfaceC50840OfA, nxa2);
                return c46373LyqA002;
        }
    }
}

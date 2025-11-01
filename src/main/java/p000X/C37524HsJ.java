package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FbImageView;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsJ */
/* loaded from: classes8.dex */
public final class C37524HsJ extends C4K7 {
    public int A00;
    public Context A01;
    public DialogInterfaceC37358Hog A02;
    public C1Ae A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public JQ4 A0F;
    public MigColorScheme A0G;
    public ImmutableList A0H;
    public Integer A0I;
    public Integer A0J;
    public List A0K;
    public boolean A0L;

    /* JADX WARN: Code restructure failed: missing block: B:96:0x00ee, code lost:
    
        if (p000X.C18N.A1X(p000X.C1CO.A08(), 36320811846157167L) != false) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C37524HsJ c37524HsJ, MediaResource mediaResource) {
        String string;
        String str;
        InterfaceC44607KzR interfaceC44607KzR;
        List list = c37524HsJ.A0K;
        int iIndexOf = list.indexOf(mediaResource);
        Context context = c37524HsJ.A01;
        MigColorScheme migColorScheme = c37524HsJ.A0G;
        if (list.contains(mediaResource)) {
            List list2 = c37524HsJ.A0K;
            list2.remove(mediaResource);
            JQ4 jq4 = c37524HsJ.A0F;
            if (jq4 != null) {
                boolean zIsEmpty = list2.isEmpty();
                C39195Iiq c39195Iiq = jq4.A01;
                if (((C146316sN) C273418w.A0D(c39195Iiq.A09)).A00(jq4.A00, c39195Iiq.A0d) && (interfaceC44607KzR = c39195Iiq.A0Z) != null) {
                    interfaceC44607KzR.CP7(mediaResource, zIsEmpty);
                }
            }
        } else if (list.size() >= 1) {
            int size = list.size();
            C273418w.A0G(c37524HsJ.A07);
            if (size != -1) {
                C5VO c5vo = mediaResource.A0R;
                if (c5vo != C5VO.A0G || (str = mediaResource.A0y) == null || ((C34160G9x) C273418w.A0D(c37524HsJ.A05)).A00(fbUserSession, str)) {
                    if (mediaResource.A03() && c37524HsJ.A0I == C0RG.A01 && context != null) {
                        string = C18N.A0t(context, 2132023254);
                    } else if (c5vo != C5VO.A0I || context == null) {
                        A01(c37524HsJ, mediaResource);
                    } else {
                        if (((C34170GAm) C273418w.A0D(c37524HsJ.A0B)).A00(mediaResource.A0G, fbUserSession, "swipeable_media_tray_popup")) {
                            if (c37524HsJ.A0I == C0RG.A01) {
                                AbstractC165617oR.A19(c37524HsJ.A07, fbUserSession, 0);
                            }
                            ((JYD) C273418w.A0D(c37524HsJ.A0C)).A01(fbUserSession, new KCC(fbUserSession, c37524HsJ, mediaResource, iIndexOf), mediaResource, false);
                        }
                        string = c37524HsJ.A0I == C0RG.A01 ? context.getString(2132035202) : C18O.A0f(context, context.getString(2132018603), 2132033816);
                        C24750yX.A0F(string);
                    }
                    AbstractC165607oQ.A1G(context, string, 1);
                    return;
                }
                return;
            }
            if (context != null && migColorScheme != null) {
                C273418w.A0G(c37524HsJ.A04);
                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                c23061AwO.A0M(2132033809);
                C273418w.A0G(c37524HsJ.A07);
                c23061AwO.A0J(context.getString(2132033807, AnonymousClass001.A1Z(-1)));
                c23061AwO.A0D(new DialogInterfaceOnClickListenerC42079Jv8(1), 2132033808);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                c37524HsJ.A02 = dialogInterfaceC37358HogA0L;
                JFP.A00(dialogInterfaceC37358HogA0L);
                return;
            }
        }
        A02(c37524HsJ, mediaResource, iIndexOf);
    }

    public static final void A01(C37524HsJ c37524HsJ, MediaResource mediaResource) {
        InterfaceC44607KzR interfaceC44607KzR;
        c37524HsJ.A0K.add(mediaResource);
        JQ4 jq4 = c37524HsJ.A0F;
        if (jq4 != null) {
            C39195Iiq c39195Iiq = jq4.A01;
            if (!((C146316sN) C273418w.A0D(c39195Iiq.A09)).A00(jq4.A00, c39195Iiq.A0d) || (interfaceC44607KzR = c39195Iiq.A0Z) == null) {
                return;
            }
            interfaceC44607KzR.BoJ(mediaResource);
        }
    }

    public static final void A02(C37524HsJ c37524HsJ, MediaResource mediaResource, int i) {
        JRB jrb = new JRB();
        jrb.A00 = false;
        jrb.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iIndexOf = c37524HsJ.A0H.indexOf(mediaResource);
        if (iIndexOf != -1) {
            if (c37524HsJ.A0L) {
                iIndexOf++;
            }
            c37524HsJ.A0C(iIndexOf, jrb);
        }
        if (i >= 0) {
            List list = c37524HsJ.A0K;
            int size = list.size();
            while (i < size) {
                int iIndexOf2 = c37524HsJ.A0H.indexOf(list.get(i));
                if (iIndexOf2 != -1) {
                    if (c37524HsJ.A0L) {
                        iIndexOf2++;
                    }
                    c37524HsJ.A0C(iIndexOf2, jrb);
                }
                i++;
            }
        }
        JQ4 jq4 = c37524HsJ.A0F;
        if (jq4 != null) {
            JQ3 jq3 = jq4.A01.A0V;
            SwipeableMediaTrayContainerView.A01(jq3.A00, jq3.A01);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x007c  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0I(C44C c44c, List list, int i) throws Resources.NotFoundException {
        BetterTextView betterTextView;
        int i2;
        Resources resources;
        int i3;
        Object[] objArr;
        List listA07 = list;
        int i4 = i;
        C24750yX.A0G(listA07, 2);
        if (this.A0L) {
            if (i == 0) {
                return;
            } else {
                i4 = i - 1;
            }
        }
        if (C0DB.A01(listA07)) {
            JRB jrb = JRB.A02;
            C24750yX.A0K(jrb, AnonymousClass000.A00(76));
            listA07 = C24750yX.A07(jrb);
        }
        for (Object obj : listA07) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayPickerGridAdapter.Payload");
            JRB jrb2 = (JRB) obj;
            MediaResource mediaResource = (MediaResource) AbstractC93744aC.A0g(this.A0H, i4);
            if (jrb2.A00 && (c44c instanceof C37594HtS)) {
                C37594HtS c37594HtS = (C37594HtS) c44c;
                C24750yX.A0G(mediaResource, 0);
                C5VO c5vo = mediaResource.A0R;
                C5VO c5vo2 = C5VO.A0G;
                if (c5vo != c5vo2) {
                    boolean z = c5vo == C5VO.A0I;
                    Preconditions.checkArgument(z);
                    c37594HtS.A06 = mediaResource;
                    K4X k4x = c37594HtS.A04;
                    if (!C24750yX.areEqual(k4x.A0B, mediaResource)) {
                        if (c5vo != c5vo2) {
                            boolean z2 = c5vo == C5VO.A0I;
                            Preconditions.checkArgument(z2);
                            k4x.A0B = mediaResource;
                            String strA0U = ((C78543ks) C273418w.A0D(k4x.A08)).A0U(C0RG.A04, mediaResource.A06);
                            C24750yX.A0C(strA0U);
                            C5VO c5vo3 = C5VO.A0I;
                            if (c5vo == c5vo3) {
                                C36480HUx c36480HUx = (C36480HUx) C273418w.A0D(k4x.A09);
                                long jRound = Math.round(AbstractC36437HSs.A00(mediaResource.A08));
                                int i5 = (int) (jRound / 3600);
                                long j = jRound % 3600;
                                int i6 = (int) (j / 60);
                                int i7 = (int) (j % 60);
                                Context context = c36480HUx.A00;
                                String strA0r = AbstractC22360AkL.A0r(context.getResources(), i7, R.plurals._name_removed__res_0x7f120145);
                                C24750yX.A0C(strA0r);
                                if (i6 > 0) {
                                    strA0r = AbstractC10760Rg.A0b(AbstractC22360AkL.A0r(context.getResources(), i6, R.plurals._name_removed__res_0x7f120144), strA0r, ' ');
                                }
                                if (i5 > 0) {
                                    strA0r = AbstractC10760Rg.A0b(AbstractC22360AkL.A0r(context.getResources(), i6, R.plurals._name_removed__res_0x7f120143), strA0r, ' ');
                                }
                                resources = k4x.A00.getResources();
                                i3 = 2132035176;
                                objArr = new Object[]{strA0U, strA0r};
                            } else {
                                resources = k4x.A00.getResources();
                                i3 = 2132030444;
                                objArr = new Object[]{strA0U};
                            }
                            k4x.A0E = resources.getString(i3, objArr);
                            C43961wV c43961wV = k4x.A0D;
                            if (c43961wV.A05()) {
                                K4X.A00(mediaResource.A0G, (ImageView) AbstractC93744aC.A09(c43961wV), k4x);
                            } else {
                                c43961wV.A02 = new KHX(mediaResource, k4x, 1);
                                c43961wV.A01();
                            }
                            c43961wV.A04();
                            k4x.A0C.setVisibility(0);
                            if (c5vo == c5vo3) {
                                TextView textView = k4x.A03;
                                textView.setVisibility(0);
                                textView.setText(((C36480HUx) C273418w.A0D(k4x.A09)).A00(mediaResource.A08));
                            } else {
                                k4x.A03.setVisibility(8);
                            }
                            k4x.A02.setVisibility(AbstractC165627oS.A01(mediaResource.A03() ? 1 : 0));
                        }
                    }
                    c37594HtS.A05.A02 = mediaResource;
                }
            }
            if (jrb2.A01) {
                List list2 = this.A0K;
                int iIndexOf = list2.indexOf(mediaResource);
                Integer num = this.A0J;
                if (num != null && iIndexOf >= 0) {
                    int iIntValue = num.intValue();
                    if (c44c instanceof C37594HtS) {
                        ((C37594HtS) c44c).A03.A00.setBackgroundTintList(new ColorStateList(new int[][]{new int[0]}, new int[]{iIntValue}));
                    }
                }
                boolean zContains = list2.contains(mediaResource);
                if (c44c instanceof C37594HtS) {
                    C37594HtS c37594HtS2 = (C37594HtS) c44c;
                    J25 j25 = c37594HtS2.A03;
                    if (zContains) {
                        String strValueOf = String.valueOf(iIndexOf + 1);
                        betterTextView = j25.A00;
                        betterTextView.setText(strValueOf);
                        if (strValueOf.length() > 2) {
                            betterTextView.setTextSize(betterTextView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190141));
                        }
                        i2 = 0;
                    } else {
                        betterTextView = j25.A00;
                        i2 = 8;
                    }
                    betterTextView.setVisibility(i2);
                    K4X k4x2 = c37594HtS2.A04;
                    ImageView imageView = (ImageView) AbstractC93744aC.A09(k4x2.A0D);
                    if (zContains) {
                        imageView.setColorFilter(k4x2.A00.getColor(C01872._name_removed__res_0x7f1801fc));
                    } else {
                        imageView.clearColorFilter();
                    }
                    if (k4x2.A0E != null) {
                        String string = k4x2.A00.getResources().getString(zContains ? 2132032796 : 2132034938);
                        C24750yX.A0F(string);
                        k4x2.A0C.setContentDescription(AbstractC10760Rg.A0b(k4x2.A0E, string, ' '));
                    }
                }
                if (zContains) {
                    this.A00 = Math.max(i4, this.A00);
                }
            }
        }
    }

    public final void A0J() {
        this.A0K.clear();
        JRB jrb = new JRB();
        jrb.A00 = false;
        jrb.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0B(0, getItemCount(), jrb);
        this.A00 = -1;
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        throw AnonymousClass001.A0P("Unexpected bind.");
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        C24750yX.A0G(viewGroup, 0);
        Context context = viewGroup.getContext();
        this.A01 = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e0777, viewGroup, false);
            MigColorScheme migColorSchemeA0W = AbstractC36439HSu.A0W(viewInflate);
            MigColorScheme migColorScheme = this.A0G;
            if (migColorScheme != null) {
                migColorSchemeA0W = migColorScheme;
            }
            int iB7P = migColorSchemeA0W.B7P();
            int iBHB = migColorSchemeA0W.BHB();
            C273418w.A0G(this.A06);
            List list = C44C.A0J;
            C24750yX.A0G(fbUserSessionA0G, 1);
            C37590HtO c37590HtO = new C37590HtO(viewInflate);
            c37590HtO.A00 = fbUserSessionA0G;
            c37590HtO.A01 = AbstractC165607oQ.A0M();
            CustomFrameLayout customFrameLayout = (CustomFrameLayout) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b15fd);
            c37590HtO.A03 = customFrameLayout;
            FbImageView fbImageView = (FbImageView) AbstractC07540Bh.A02(customFrameLayout, R.id._name_removed__res_0x7f0b15fe);
            c37590HtO.A04 = fbImageView;
            AbstractC36436HSr.A1H(fbImageView, EnumC34131dQ.A1c, AbstractC165617oR.A0D(c37590HtO.A01), iB7P);
            AbstractC165617oR.A11(customFrameLayout, iBHB);
            K09.A01(viewInflate, c37590HtO, 85);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37590HtO.A02 = new JMF(this);
            return c37590HtO;
        }
        if (i == 3) {
            View viewInflate2 = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e077a, viewGroup, false);
            MigColorScheme migColorSchemeA0W2 = this.A0G;
            if (migColorSchemeA0W2 == null) {
                migColorSchemeA0W2 = AbstractC36439HSu.A0W(viewInflate2);
            }
            C273418w.A0G(this.A08);
            int iB7P2 = migColorSchemeA0W2.B7P();
            int iAp2 = migColorSchemeA0W2.Ap2();
            List list2 = C44C.A0J;
            C18P.A1I(fbUserSessionA0G, viewInflate2);
            C37591HtP c37591HtP = new C37591HtP(viewInflate2);
            c37591HtP.A00 = fbUserSessionA0G;
            c37591HtP.A02 = AbstractC165607oQ.A0M();
            c37591HtP.A01 = C273518x.A00(67762);
            CustomFrameLayout customFrameLayout2 = (CustomFrameLayout) AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b160f);
            c37591HtP.A04 = customFrameLayout2;
            FbImageView fbImageView2 = (FbImageView) AbstractC07540Bh.A02(customFrameLayout2, R.id._name_removed__res_0x7f0b1610);
            c37591HtP.A05 = fbImageView2;
            AbstractC36436HSr.A1H(fbImageView2, EnumC34131dQ.A3y, AbstractC165617oR.A0D(c37591HtP.A02), iB7P2);
            AbstractC165617oR.A11(customFrameLayout2, iAp2);
            TextView textViewA0l = AbstractC36435HSq.A0l(customFrameLayout2, R.id._name_removed__res_0x7f0b1611);
            if (C18N.A1X(C273418w.A09(c37591HtP.A01), 36321052385166542L)) {
                textViewA0l.setText(2132023734);
            }
            textViewA0l.setTextColor(iB7P2);
            K09.A01(viewInflate2, c37591HtP, 86);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c37591HtP.A03 = new JMG(this);
            return c37591HtP;
        }
        View viewInflate3 = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e077b, viewGroup, false);
        C273418w.A0G(this.A09);
        List list3 = C44C.A0J;
        int iA04 = AbstractC93754aD.A04(fbUserSessionA0G, viewInflate3, 1);
        C37594HtS c37594HtS = new C37594HtS(viewInflate3);
        c37594HtS.A01 = fbUserSessionA0G;
        Context contextA0B = AbstractC93734aB.A0B(viewInflate3);
        c37594HtS.A00 = contextA0B;
        C273318u.A05(contextA0B, 164186);
        K4X k4x = new K4X();
        k4x.A04 = fbUserSessionA0G;
        k4x.A00 = contextA0B;
        k4x.A08 = C273518x.A00(82004);
        k4x.A09 = C273518x.A00(101334);
        CustomFrameLayout customFrameLayout3 = (CustomFrameLayout) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b160d);
        k4x.A0C = customFrameLayout3;
        k4x.A0D = AbstractC36439HSu.A0f(viewInflate3, R.id._name_removed__res_0x7f0b161b);
        K09.A01(customFrameLayout3, k4x, 87);
        customFrameLayout3.setOnLongClickListener(new K0Q(k4x, iA04));
        customFrameLayout3.setOnTouchListener(new K0U(k4x));
        TextView textViewA0l2 = AbstractC36435HSq.A0l(viewInflate3, R.id._name_removed__res_0x7f0b183e);
        k4x.A03 = textViewA0l2;
        textViewA0l2.setVisibility(8);
        TextView textViewA0l3 = AbstractC36435HSq.A0l(viewInflate3, R.id._name_removed__res_0x7f0b095e);
        k4x.A02 = textViewA0l3;
        textViewA0l3.setVisibility(8);
        k4x.A01 = AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b1614);
        int dimensionPixelSize = contextA0B.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
        k4x.A07 = new C78303kQ(dimensionPixelSize, dimensionPixelSize, 2048.0f, 0.6666667f);
        k4x.A05 = new C42425K7b(k4x, 0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37594HtS.A04 = k4x;
        k4x.A0A = new JQ5(fbUserSessionA0G, c37594HtS);
        C273318u.A05(contextA0B, 164185);
        J25 j25 = new J25();
        j25.A00 = (BetterTextView) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b1424);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37594HtS.A03 = j25;
        C273318u.A05(contextA0B, 147836);
        C41631Jkm c41631Jkm = new C41631Jkm(contextA0B);
        c37594HtS.A05 = c41631Jkm;
        c41631Jkm.A01 = new KCO(c37594HtS);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37594HtS.A02 = new JMH(this);
        MigColorScheme migColorScheme2 = this.A0G;
        c41631Jkm.A07.A01 = migColorScheme2 != null ? migColorScheme2.AeB() : 0;
        return c37594HtS;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        int size = this.A0H.size();
        return this.A0L ? size + 1 : size;
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        if (this.A0L) {
            if (i == 0) {
                return 3L;
            }
            i--;
        }
        return AbstractC93734aB.A0r(this.A0H, i).A0G.hashCode();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return (this.A0L && i == 0) ? 3 : 1;
    }
}

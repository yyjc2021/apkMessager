package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.commerce.model.retail.ReceiptCancellation;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.messaging.business.commerce.model.retail.RetailAdjustment;
import com.facebook.messaging.business.common.activity.BusinessActivity;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.text.DateFormat;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KJH implements C4LW {

    /* renamed from: $t */
    public final int f2441$t;
    public final long A00;
    public final Object A01;

    public KJH(IY9 iy9, int i, long j) {
        this.f2441$t = i;
        this.A01 = iy9;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        long j;
        C40898JXb c40898JXb;
        Integer num;
        int i = this.f2441$t;
        IY9 iy9 = (IY9) this.A01;
        if (i != 0) {
            IY9.A05(iy9, C0RG.A00);
            j = this.A00;
            c40898JXb = iy9.A09;
            Preconditions.checkNotNull(c40898JXb);
            num = C0RG.A01;
        } else {
            IY9.A06(iy9, C0RG.A0C);
            j = this.A00;
            c40898JXb = iy9.A09;
            Preconditions.checkNotNull(c40898JXb);
            num = C0RG.A00;
        }
        C0Js c0Js = iy9.A05;
        Preconditions.checkNotNull(c0Js);
        c40898JXb.A01(num, th != null ? th.getMessage() : null, c0Js.now() - j, false);
        JVB jvb = iy9.A0C;
        if (jvb != null) {
            jvb.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02f5 A[LOOP:1: B:102:0x02ef->B:104:0x02f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0224  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        Object obj2;
        long j;
        boolean z;
        C38015I4i c38015I4i;
        Uri uriA04;
        Uri uriA042;
        boolean z2;
        View view;
        int i;
        boolean zIsEmpty;
        C4GG it;
        boolean zIsEmpty2;
        boolean zIsEmpty3;
        LogoImage logoImage;
        Receipt receipt;
        int i2 = this.f2441$t;
        GraphQLResult graphQLResult = (GraphQLResult) obj;
        IY9 iy9 = (IY9) this.A01;
        if (i2 != 0) {
            IY9.A05(iy9, C0RG.A00);
            obj2 = ((AbstractC1519679d) graphQLResult).A03;
            if (obj2 != null) {
                IY9.A03((C38015I4i) ((HT4) obj2).A0T(C38015I4i.class, -1353269209), iy9);
            }
            IY9.A04(iy9);
            j = this.A00;
            z = false;
        } else {
            IY9.A06(iy9, C0RG.A00);
            obj2 = ((AbstractC1519679d) graphQLResult).A03;
            if (obj2 != null && (c38015I4i = (C38015I4i) ((HT4) obj2).A0T(C38015I4i.class, -1353269209)) != null) {
                String strA0m = c38015I4i.A0m();
                String strA0t = c38015I4i.A0t(204158082);
                String strA0t2 = c38015I4i.A0t(2033945320);
                if (strA0t2 == null || strA0t2.length() == 0) {
                    uriA04 = null;
                } else {
                    try {
                        uriA04 = C0C4.A04(strA0t2);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        uriA04 = null;
                    }
                }
                String strA0t3 = c38015I4i.A0t(-892481550);
                String strA0t4 = c38015I4i.A0t(110549828);
                LogoImage logoImageA00 = C41959JsU.A00(c38015I4i);
                String strA0t5 = c38015I4i.A0t(2072725154);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(c38015I4i.A0c(25666410, C58462jc.class, -1982061896));
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    String strA0t6 = ht4A0V.A0t(-997869876);
                    String strA0t7 = ht4A0V.A0t(-1730290838);
                    RetailAdjustment retailAdjustment = new RetailAdjustment();
                    retailAdjustment.A01 = strA0t6;
                    retailAdjustment.A00 = strA0t7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) retailAdjustment);
                }
                ImmutableList immutableListBuild = builderA0x.build();
                String strA0t8 = c38015I4i.A0t(807093299);
                if (strA0t8 == null || strA0t8.length() == 0) {
                    uriA042 = null;
                } else {
                    try {
                        uriA042 = C0C4.A04(strA0t8);
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                        uriA042 = null;
                    }
                }
                String strA0t9 = c38015I4i.A0t(-1987784558);
                Receipt receipt2 = new Receipt(uriA042, uriA04, logoImageA00, C41959JsU.A02((C38023I4q) c38015I4i.A0L(818275078, C38023I4q.class, -463555935)), c38015I4i.A0t(791289388), c38015I4i.A0t(542894014), c38015I4i.A0t(-2060319484), strA0t4, c38015I4i.A0t(114603), strA0m, strA0t5, c38015I4i.A0t(1850931627), strA0t, c38015I4i.A0t(789711435), c38015I4i.A0t(-330487567), strA0t9, strA0t3, null, immutableListBuild, 0, c38015I4i.getIntValue(-1057143934), false);
                iy9.A08 = receipt2;
                iy9.A0B.A01 = receipt2;
                TreeJNI treeJNIA0L = c38015I4i.A0L(-1625150076, C58462jc.class, -1363569435);
                if (treeJNIA0L != null) {
                    iy9.A00 = AbstractC22354AkF.A01(treeJNIA0L);
                }
                IY9.A03(c38015I4i, iy9);
                if (iy9.A08 != null) {
                    Preconditions.checkNotNull(iy9.A0A);
                    Preconditions.checkNotNull(iy9.A04);
                    C43961wV c43961wV = iy9.A0E;
                    CommerceBubbleModel commerceBubbleModel = iy9.A0B.A01;
                    String str = (commerceBubbleModel == null || commerceBubbleModel.BLW() != C0RG.A01) ? null : ((Receipt) commerceBubbleModel).A0F;
                    Preconditions.checkNotNull(c43961wV);
                    if (TextUtils.isEmpty(str)) {
                        c43961wV.A03();
                        z2 = false;
                    } else {
                        ((TextView) c43961wV.A01()).setText(str);
                        c43961wV.A04();
                        z2 = true;
                    }
                    if (!z2) {
                        C41674JlY c41674JlY = iy9.A0A;
                        Preconditions.checkNotNull(c41674JlY);
                        FbDraweeView fbDraweeView = iy9.A06;
                        CommerceBubbleModel commerceBubbleModel2 = iy9.A0B.A01;
                        if (commerceBubbleModel2 == null) {
                            logoImage = null;
                            boolean z3 = c41674JlY.A01(IY9.A0Z, fbDraweeView, logoImage);
                            iy9.A02.removeAllViews();
                            IY9.A04(iy9);
                            if (iy9.A0Q != null || z3 || z2) {
                                view = iy9.A01;
                                i = 0;
                            } else {
                                view = iy9.A01;
                                i = 8;
                            }
                            view.setVisibility(i);
                            zIsEmpty = TextUtils.isEmpty(iy9.A08.A0G);
                            BetterTextView betterTextView = iy9.A0K;
                            if (zIsEmpty) {
                                betterTextView.setVisibility(0);
                                iy9.A0J.setVisibility(0);
                                iy9.A0J.setText(DateFormat.getDateTimeInstance(0, 3, iy9.A0Y.A04()).format(AbstractC22360AkL.A0n(iy9.A08.A01)));
                            } else {
                                betterTextView.setVisibility(8);
                                iy9.A0J.setVisibility(8);
                            }
                            if (!iy9.A0S) {
                                Receipt receipt3 = iy9.A08;
                                String str2 = receipt3.A0J;
                                RetailAddress retailAddress = receipt3.A05;
                                if (str2 == null) {
                                    str2 = null;
                                }
                                BetterTextView betterTextView2 = iy9.A0O;
                                if (str2 != null) {
                                    betterTextView2.setVisibility(0);
                                    iy9.A0O.setText(str2);
                                } else {
                                    betterTextView2.setVisibility(8);
                                }
                                if (retailAddress != null) {
                                    String str3 = retailAddress.A06;
                                    boolean zIsEmpty4 = TextUtils.isEmpty(str3);
                                    BetterTextView betterTextView3 = iy9.A0F;
                                    if (zIsEmpty4) {
                                        betterTextView3.setVisibility(8);
                                    } else {
                                        betterTextView3.setVisibility(0);
                                        iy9.A0F.setText(str3);
                                    }
                                    String str4 = retailAddress.A07;
                                    boolean zIsEmpty5 = TextUtils.isEmpty(str4);
                                    BetterTextView betterTextView4 = iy9.A0G;
                                    if (zIsEmpty5) {
                                        betterTextView4.setVisibility(8);
                                    } else {
                                        betterTextView4.setVisibility(0);
                                        iy9.A0G.setText(str4);
                                    }
                                    Preconditions.checkNotNull(iy9.A0A);
                                    String strA00 = C41674JlY.A00(iy9.getContext(), retailAddress);
                                    if (!TextUtils.isEmpty(strA00)) {
                                        iy9.A0H.setVisibility(0);
                                        iy9.A0H.setText(strA00);
                                    }
                                    if (iy9.A0O.getVisibility() != 0 || iy9.A0F.getVisibility() == 0 || iy9.A0G.getVisibility() == 0 || iy9.A0H.getVisibility() == 0) {
                                        iy9.A0N.setVisibility(0);
                                    } else {
                                        iy9.A0N.setVisibility(8);
                                    }
                                    zIsEmpty3 = TextUtils.isEmpty(iy9.A08.A0I);
                                    BetterTextView betterTextView5 = iy9.A0L;
                                    if (zIsEmpty3) {
                                        betterTextView5.setVisibility(0);
                                        iy9.A0M.setVisibility(0);
                                        iy9.A0M.setText(iy9.A08.A0I);
                                    } else {
                                        betterTextView5.setVisibility(8);
                                        iy9.A0M.setVisibility(8);
                                    }
                                } else {
                                    iy9.A0F.setVisibility(8);
                                    iy9.A0G.setVisibility(8);
                                }
                                iy9.A0H.setVisibility(8);
                                if (iy9.A0O.getVisibility() != 0) {
                                    iy9.A0N.setVisibility(0);
                                    zIsEmpty3 = TextUtils.isEmpty(iy9.A08.A0I);
                                    BetterTextView betterTextView52 = iy9.A0L;
                                    if (zIsEmpty3) {
                                    }
                                }
                            }
                            iy9.A03.removeAllViews();
                            IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020278), iy9.A08.A0B, false);
                            IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020277), iy9.A08.A0A, false);
                            it = iy9.A08.A07.iterator();
                            while (it.hasNext()) {
                                RetailAdjustment retailAdjustment2 = (RetailAdjustment) it.next();
                                IY9.A07(iy9, retailAdjustment2.A01, retailAdjustment2.A00, false);
                            }
                            IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020280), iy9.A08.A0D, false);
                            IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020282), iy9.A08.A0C, true);
                            if (!TextUtils.isEmpty(iy9.A08.A0B) && TextUtils.isEmpty(iy9.A08.A0A) && TextUtils.isEmpty(iy9.A08.A0D) && TextUtils.isEmpty(iy9.A08.A0C)) {
                                iy9.A0P.setVisibility(8);
                            } else {
                                iy9.A0P.setVisibility(0);
                            }
                            zIsEmpty2 = TextUtils.isEmpty(iy9.A08.A0H);
                            BetterTextView betterTextView6 = iy9.A0I;
                            if (zIsEmpty2) {
                                betterTextView6.setVisibility(0);
                                iy9.A0I.setText(StringLocaleUtil.A00(AbstractC93744aC.A05(iy9).getString(2132020273), iy9.A08.A0H));
                            } else {
                                betterTextView6.setVisibility(8);
                            }
                        } else {
                            Integer numBLW = commerceBubbleModel2.BLW();
                            if (numBLW == C0RG.A01) {
                                receipt = (Receipt) commerceBubbleModel2;
                            } else {
                                if (numBLW != C0RG.A0C || (receipt = ((ReceiptCancellation) commerceBubbleModel2).A01) == null) {
                                }
                                if (c41674JlY.A01(IY9.A0Z, fbDraweeView, logoImage)) {
                                }
                                iy9.A02.removeAllViews();
                                IY9.A04(iy9);
                                if (iy9.A0Q != null) {
                                    view = iy9.A01;
                                    i = 0;
                                    view.setVisibility(i);
                                    zIsEmpty = TextUtils.isEmpty(iy9.A08.A0G);
                                    BetterTextView betterTextView7 = iy9.A0K;
                                    if (zIsEmpty) {
                                    }
                                    if (!iy9.A0S) {
                                    }
                                    iy9.A03.removeAllViews();
                                    IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020278), iy9.A08.A0B, false);
                                    IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020277), iy9.A08.A0A, false);
                                    it = iy9.A08.A07.iterator();
                                    while (it.hasNext()) {
                                    }
                                    IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020280), iy9.A08.A0D, false);
                                    IY9.A07(iy9, AbstractC93744aC.A05(iy9).getString(2132020282), iy9.A08.A0C, true);
                                    if (!TextUtils.isEmpty(iy9.A08.A0B)) {
                                        iy9.A0P.setVisibility(0);
                                        zIsEmpty2 = TextUtils.isEmpty(iy9.A08.A0H);
                                        BetterTextView betterTextView62 = iy9.A0I;
                                        if (zIsEmpty2) {
                                        }
                                    }
                                }
                            }
                            logoImage = receipt.A04;
                            if (c41674JlY.A01(IY9.A0Z, fbDraweeView, logoImage)) {
                            }
                            iy9.A02.removeAllViews();
                            IY9.A04(iy9);
                            if (iy9.A0Q != null) {
                            }
                        }
                    }
                }
            }
            j = this.A00;
            z = true;
        }
        C40898JXb c40898JXb = iy9.A09;
        Preconditions.checkNotNull(c40898JXb);
        Integer num = z ? C0RG.A00 : C0RG.A01;
        boolean zA1S = AnonymousClass001.A1S(obj2);
        C0Js c0Js = iy9.A05;
        Preconditions.checkNotNull(c0Js);
        c40898JXb.A01(num, null, c0Js.now() - j, zA1S);
        JVB jvb = iy9.A0C;
        if (jvb != null) {
            if (obj2 == null) {
                jvb.A00();
            } else {
                BusinessActivity businessActivity = jvb.A00;
                businessActivity.A01.A05(businessActivity.A02);
            }
        }
    }
}

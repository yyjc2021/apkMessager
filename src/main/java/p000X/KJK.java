package p000X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.messaging.business.commerce.model.retail.RetailCarrier;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.facebook.messaging.business.common.activity.BusinessActivity;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedReliabilityLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class KJK implements C4LW {

    /* renamed from: $t */
    public final int f2444$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    public KJK(int i, long j, Object obj, Object obj2) {
        this.f2444$t = i;
        this.A01 = obj2;
        this.A02 = obj;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2444$t) {
            case 0:
                J6N j6n = (J6N) this.A01;
                JLR jlr = j6n.A06;
                if (jlr != null) {
                    IY6 iy6 = jlr.A00;
                    JVB jvb = iy6.A04;
                    if (jvb != null) {
                        jvb.A00();
                    }
                    iy6.A01.setVisibility(4);
                    if (iy6.A05.getFooterViewsCount() != 0) {
                        iy6.A05.removeFooterView(iy6.A00);
                    }
                }
                j6n.A07 = null;
                j6n.A05.A01(C0RG.A0N, th != null ? th.getMessage() : null, j6n.A00.now() - this.A00, false);
                break;
            case 1:
                C40898JXb c40898JXb = (C40898JXb) this.A02;
                Integer num = C0RG.A0C;
                IY8 iy8 = (IY8) this.A01;
                CallerContext callerContext = IY8.A0c;
                C0Js c0Js = iy8.A09;
                Preconditions.checkNotNull(c0Js);
                c40898JXb.A01(num, th != null ? th.getMessage() : null, c0Js.now() - this.A00, false);
                JVB jvb2 = iy8.A0J;
                if (jvb2 != null) {
                    jvb2.A00();
                    break;
                }
                break;
            default:
                C34591Gc2 c34591Gc2 = (C34591Gc2) this.A01;
                C0M4 c0m4 = c34591Gc2.A09;
                C33906Fxv c33906Fxv = (C33906Fxv) c0m4.get();
                CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) this.A02;
                ((C35261ff) c33906Fxv.A00.get()).A00("android_group_creation_retry_failure");
                ((C35261ff) ((C33906Fxv) c0m4.get()).A00.get()).A00("android_group_creation_final_failure");
                CreateGroupAggregatedReliabilityLogger createGroupAggregatedReliabilityLogger = (CreateGroupAggregatedReliabilityLogger) c34591Gc2.A0F.get();
                FbUserSession fbUserSession = c34591Gc2.A01;
                long j = createCustomizableGroupParams.A00;
                createGroupAggregatedReliabilityLogger.A01(fbUserSession, j);
                GQB gqb = (GQB) c34591Gc2.A0A.get();
                EUB eub = (EUB) gqb.A00.A02(String.valueOf(j));
                if (eub != null) {
                    GQB.A00(eub, gqb);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0263  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4A0J;
        HT4 ht4A0J2;
        Object obj2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        BetterTextView betterTextView;
        String str;
        Receipt receipt;
        Shipment shipment;
        Shipment shipment2;
        Shipment shipment3;
        boolean zA01;
        int i;
        Shipment shipment4;
        ImmutableList immutableList;
        JVB jvb;
        RetailAddress retailAddress;
        String strA00;
        HT4 ht4A0J6;
        ImmutableList immutableListA0a;
        String strA0m;
        ImmutableList immutableListA0a2;
        switch (this.f2444$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                J6N j6n = (J6N) this.A01;
                j6n.A07 = null;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null && (ht4A0J3 = C18N.A0J((HT4) obj2, C58462jc.class, 3480, -667503845)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, 1357653639, -446122121)) != null && (ht4A0J5 = C18N.A0J(ht4A0J4, C58462jc.class, 333351159, 1963484242)) != null) {
                    j6n.A01 = (C58462jc) ht4A0J5.A0S(C58462jc.class, -1121199273);
                }
                JLR jlr = j6n.A06;
                if (jlr != null) {
                    HT4 ht4 = (HT4) abstractC1519679d.A03;
                    ImmutableList immutableListBuild = null;
                    if (ht4 != null) {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        HT4 ht4A0J7 = C18N.A0J(ht4, C58462jc.class, 3480, -667503845);
                        if (ht4A0J7 != null && (ht4A0J = C18N.A0J(ht4A0J7, C58462jc.class, 1357653639, -446122121)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C58462jc.class, 333351159, 1963484242)) != null) {
                            ImmutableList immutableListA0a3 = ht4A0J2.A0a(-1071286667, C58462jc.class);
                            if (immutableListA0a3 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C4GG c4ggA0e = C18N.A0e(immutableListA0a3);
                            while (c4ggA0e.hasNext()) {
                                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                                C58462jc c58462jcA0K = C18N.A0K(ht4A0V, -1625150076, 373805713);
                                if (c58462jcA0K != null) {
                                    ImmutableList immutableListA1H = c58462jcA0K.A1H();
                                    if (!immutableListA1H.isEmpty()) {
                                        ImmutableList.Builder builder2 = ImmutableList.builder();
                                        C4GG c4ggA0e2 = C18N.A0e(immutableListA1H);
                                        while (c4ggA0e2.hasNext()) {
                                            PlatformGenericAttachmentItem platformGenericAttachmentItemA00 = AbstractC41090Jbz.A00((L0U) c4ggA0e2.next());
                                            if (platformGenericAttachmentItemA00 != null) {
                                                builder2.add((Object) platformGenericAttachmentItemA00);
                                            }
                                        }
                                        builder.add((Object) new Receipt(null, null, null, null, null, null, null, null, null, ht4A0V.A0m(), null, ht4A0V.A0t(1850931627), null, null, null, null, ht4A0V.A0t(-892481550), builder2.build(), null, AbstractC22354AkF.A01(c58462jcA0K), 0, ht4A0V.getBooleanValue(1643262091)));
                                    }
                                }
                            }
                        }
                        immutableListBuild = builder.build();
                    }
                    IY6 iy6 = jlr.A00;
                    JVB jvb2 = iy6.A04;
                    if (jvb2 != null) {
                        BusinessActivity businessActivity = jvb2.A00;
                        businessActivity.A01.A05(businessActivity.A02);
                    }
                    if (immutableListBuild != null) {
                        iy6.A02.A02.addAll(immutableListBuild);
                        AbstractC17590kg.A00(iy6.A02, 1869394395);
                    }
                    iy6.A01.setVisibility(4);
                    if (iy6.A05.getFooterViewsCount() != 0) {
                        iy6.A05.removeFooterView(iy6.A00);
                    }
                }
                j6n.A05.A01(C0RG.A0N, null, j6n.A00.now() - this.A00, true);
                return;
            case 1:
                Object obj3 = ((AbstractC1519679d) obj).A03;
                if (obj3 != null) {
                    IY8 iy8 = (IY8) this.A01;
                    I8J i8j = (I8J) ((HT4) obj3).A0T(I8J.class, -619122164);
                    CallerContext callerContext = IY8.A0c;
                    if (i8j != null) {
                        Preconditions.checkNotNull(iy8.A0C);
                        iy8.A0F = C41174JdO.A00.A03(i8j);
                        Preconditions.checkNotNull(iy8.A0C);
                        Receipt receipt2 = null;
                        HT4 ht4A0J8 = C18N.A0J(i8j, C58462jc.class, 1082290744, 2063170968);
                        if (ht4A0J8 != null && (strA0m = ht4A0J8.A0m()) != null && strA0m.length() != 0) {
                            String strA0t = i8j.A0t(1234304940);
                            C38023I4q c38023I4q = (C38023I4q) i8j.A0L(-1040194294, C38023I4q.class, -1653349434);
                            RetailAddress retailAddressA02 = c38023I4q != null ? C41959JsU.A02(c38023I4q) : null;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            HT4 ht4A0J9 = C18N.A0J(i8j, C38016I4j.class, -1337026665, 1613421307);
                            if (ht4A0J9 != null && (immutableListA0a2 = ht4A0J9.A0a(1203327745, I8I.class)) != null) {
                                C4GG c4ggA0e3 = C18N.A0e(immutableListA0a2);
                                while (c4ggA0e3.hasNext()) {
                                    AbstractC41090Jbz.A01(arrayListA0t, c4ggA0e3);
                                }
                            }
                            receipt2 = new Receipt(null, null, C41959JsU.A00(ht4A0J8), retailAddressA02, null, null, null, null, null, strA0m, null, null, strA0t, null, ht4A0J8.A0t(-330487567), null, null, arrayListA0t, null, 0, 0, false);
                        }
                        iy8.A0E = receipt2;
                        if (iy8.A0F != null && (ht4A0J6 = C18N.A0J(i8j, C58462jc.class, 1849648892, -590829585)) != null && (immutableListA0a = ht4A0J6.A0a(1194641906, I8H.class)) != null && !immutableListA0a.isEmpty()) {
                            iy8.A0Z = iy8.A0F.A09;
                        }
                    }
                }
                IY8 iy82 = (IY8) this.A01;
                CallerContext callerContext2 = IY8.A0c;
                Shipment shipment5 = iy82.A0F;
                if (shipment5 == null || shipment5.A03 == null) {
                    iy82.A0L.setVisibility(8);
                    iy82.A00.setVisibility(8);
                } else {
                    iy82.A0L.setVisibility(0);
                    iy82.A00.setVisibility(0);
                }
                Receipt receipt3 = iy82.A0E;
                BetterTextView betterTextView2 = iy82.A0M;
                if (receipt3 != null) {
                    betterTextView2.setVisibility(0);
                    iy82.A01.setVisibility(0);
                } else {
                    betterTextView2.setVisibility(8);
                    iy82.A01.setVisibility(8);
                }
                iy82.A0Q.setVisibility(0);
                iy82.A0P.setVisibility(0);
                Shipment shipment6 = iy82.A0F;
                if (shipment6 == null || TextUtils.isEmpty(shipment6.A0B)) {
                    Shipment shipment7 = iy82.A0F;
                    if (shipment7 == null || TextUtils.isEmpty(shipment7.A0C)) {
                        iy82.A0Q.setVisibility(8);
                        iy82.A0P.setVisibility(8);
                        receipt = iy82.A0E;
                        if (receipt != null || TextUtils.isEmpty(receipt.A0J)) {
                            iy82.A0W.setVisibility(8);
                        } else {
                            iy82.A0W.setText(iy82.A0E.A0J);
                            iy82.A0W.setVisibility(0);
                        }
                        shipment = iy82.A0F;
                        if (shipment != null || (retailAddress = shipment.A05) == null) {
                            iy82.A0S.setVisibility(8);
                            iy82.A0T.setVisibility(8);
                        } else {
                            if (!TextUtils.isEmpty(retailAddress.A06) || !TextUtils.isEmpty(retailAddress.A07)) {
                                String str2 = retailAddress.A06;
                                boolean zIsEmpty = TextUtils.isEmpty(str2);
                                BetterTextView betterTextView3 = iy82.A0S;
                                if (zIsEmpty) {
                                    betterTextView3.setVisibility(8);
                                } else {
                                    betterTextView3.setText(str2);
                                    iy82.A0S.setVisibility(0);
                                }
                                String str3 = retailAddress.A07;
                                if (!TextUtils.isEmpty(str3)) {
                                    iy82.A0T.setText(str3);
                                    iy82.A0T.setVisibility(0);
                                }
                                Preconditions.checkNotNull(iy82.A0H);
                                strA00 = C41674JlY.A00(iy82.getContext(), retailAddress);
                                if (TextUtils.isEmpty(strA00)) {
                                    iy82.A0U.setVisibility(0);
                                    iy82.A0U.setText(strA00);
                                }
                                if (iy82.A0W.getVisibility() != 0 || iy82.A0S.getVisibility() == 0 || iy82.A0T.getVisibility() == 0 || iy82.A0U.getVisibility() == 0) {
                                    iy82.A0V.setVisibility(0);
                                } else {
                                    iy82.A0V.setVisibility(8);
                                }
                                shipment2 = iy82.A0F;
                                if (shipment2 != null) {
                                    iy82.A0O.setText(shipment2.A0G);
                                }
                                shipment3 = iy82.A0F;
                                if (shipment3 != null || TextUtils.isEmpty(shipment3.A0H)) {
                                    iy82.A0Y.setVisibility(8);
                                    iy82.A0X.setVisibility(8);
                                } else {
                                    iy82.A0Y.setVisibility(0);
                                    iy82.A0X.setVisibility(0);
                                    iy82.A0X.setText(iy82.A0F.A0H);
                                }
                                Shipment shipment8 = iy82.A0F;
                                RetailCarrier retailCarrier = shipment8 == null ? shipment8.A07 : null;
                                C41674JlY c41674JlY = iy82.A0H;
                                Preconditions.checkNotNull(c41674JlY);
                                FbDraweeView fbDraweeView = iy82.A0A;
                                LogoImage logoImage = retailCarrier == null ? retailCarrier.A01 : null;
                                CallerContext callerContext3 = IY8.A0c;
                                zA01 = c41674JlY.A01(callerContext3, fbDraweeView, logoImage);
                                Preconditions.checkNotNull(iy82.A0H);
                                BetterTextView betterTextView4 = iy82.A0N;
                                String str4 = retailCarrier != null ? retailCarrier.A02 : null;
                                Preconditions.checkNotNull(betterTextView4);
                                if (zA01 || TextUtils.isEmpty(str4)) {
                                    i = 8;
                                } else {
                                    betterTextView4.setText(str4);
                                    i = 0;
                                }
                                betterTextView4.setVisibility(i);
                                iy82.A04.removeAllViews();
                                shipment4 = iy82.A0F;
                                if (shipment4 != null || shipment4.A08.isEmpty()) {
                                    iy82.A0R.setVisibility(8);
                                    iy82.A04.setVisibility(8);
                                } else {
                                    int i2 = 0;
                                    iy82.A0R.setVisibility(0);
                                    iy82.A04.setVisibility(0);
                                    int size = iy82.A0F.A08.size();
                                    AbstractC36436HSr.A14(AbstractC93744aC.A05(iy82), iy82.A0R, size == 1 ? 2132020262 : 2132020263);
                                    C4GG it = iy82.A0F.A08.iterator();
                                    while (it.hasNext()) {
                                        PlatformGenericAttachmentItem platformGenericAttachmentItem = (PlatformGenericAttachmentItem) it.next();
                                        String str5 = platformGenericAttachmentItem.A0G;
                                        if (!TextUtils.isEmpty(str5)) {
                                            View viewInflate = View.inflate(iy82.getContext(), C01932._name_removed__res_0x7f1e056a, null);
                                            FbDraweeView fbDraweeView2 = (FbDraweeView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b04f4);
                                            Uri uri = platformGenericAttachmentItem.A03;
                                            if (uri != null) {
                                                fbDraweeView2.A08(uri, callerContext3);
                                            }
                                            TextView textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b04f6);
                                            if (textViewA0D != null) {
                                                textViewA0D.setText(str5);
                                            }
                                            TextView textViewA0D2 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b04f5);
                                            if (textViewA0D2 != null) {
                                                String str6 = platformGenericAttachmentItem.A0B;
                                                if (TextUtils.isEmpty(str6)) {
                                                    textViewA0D2.setVisibility(8);
                                                } else {
                                                    textViewA0D2.setText(str6);
                                                    textViewA0D2.setVisibility(0);
                                                }
                                            }
                                            iy82.A04.addView(viewInflate);
                                            int iA0J = AbstractC36435HSq.A0J(AbstractC93744aC.A05(iy82), 2132344837);
                                            int iA0J2 = AbstractC36435HSq.A0J(AbstractC93744aC.A05(iy82), C01882._name_removed__res_0x7f19001b);
                                            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(viewInflate);
                                            marginLayoutParamsA0i.setMargins(iA0J2, iA0J, iA0J2, 0);
                                            viewInflate.setLayoutParams(marginLayoutParamsA0i);
                                            i2++;
                                            if (i2 >= 20) {
                                            }
                                        }
                                    }
                                }
                                iy82.A06.removeAllViews();
                                immutableList = iy82.A0Z;
                                if (immutableList != null || immutableList.isEmpty()) {
                                    IY8.A03(iy82, AbstractC93744aC.A05(iy82).getString(2132020295), "");
                                } else {
                                    C4GG it2 = iy82.A0Z.iterator();
                                    while (it2.hasNext()) {
                                        ShipmentTrackingEvent shipmentTrackingEvent = (ShipmentTrackingEvent) it2.next();
                                        IY8.A03(iy82, shipmentTrackingEvent.A04, shipmentTrackingEvent.A05);
                                    }
                                }
                                if (iy82.A0D != null) {
                                    C40890JWt c40890JWt = iy82.A0I;
                                    Preconditions.checkNotNull(c40890JWt);
                                    CommerceBubbleModel commerceBubbleModel = iy82.A0D;
                                    FbMapViewDelegate fbMapViewDelegate = iy82.A0B;
                                    Preconditions.checkNotNull(iy82.A08);
                                    c40890JWt.A01(fbMapViewDelegate, commerceBubbleModel);
                                }
                                if (obj3 != null && iy82.A02 != null && iy82.A03 != null && iy82.A05 != null) {
                                    Preconditions.checkNotNull(iy82.A0H);
                                    View view = iy82.A02;
                                    FrameLayout frameLayout = iy82.A03;
                                    LinearLayout linearLayout = iy82.A05;
                                    Preconditions.checkNotNull(view);
                                    Preconditions.checkNotNull(frameLayout);
                                    Preconditions.checkNotNull(linearLayout);
                                    frameLayout.setVisibility(8);
                                    linearLayout.setVisibility(0);
                                    view.requestLayout();
                                }
                                C40898JXb c40898JXb = (C40898JXb) this.A02;
                                Integer num = C0RG.A0C;
                                boolean zA1S = AnonymousClass001.A1S(obj3);
                                C0Js c0Js = iy82.A09;
                                Preconditions.checkNotNull(c0Js);
                                c40898JXb.A01(num, null, c0Js.now() - this.A00, zA1S);
                                jvb = iy82.A0J;
                                if (jvb == null) {
                                    if (obj3 == null) {
                                        jvb.A00();
                                        return;
                                    } else {
                                        BusinessActivity businessActivity2 = jvb.A00;
                                        businessActivity2.A01.A05(businessActivity2.A02);
                                        return;
                                    }
                                }
                                return;
                            }
                            iy82.A0S.setVisibility(8);
                            iy82.A0T.setVisibility(8);
                            Preconditions.checkNotNull(iy82.A0H);
                            strA00 = C41674JlY.A00(iy82.getContext(), retailAddress);
                            if (TextUtils.isEmpty(strA00)) {
                            }
                            if (iy82.A0W.getVisibility() != 0) {
                                iy82.A0V.setVisibility(0);
                            }
                            shipment2 = iy82.A0F;
                            if (shipment2 != null) {
                            }
                            shipment3 = iy82.A0F;
                            if (shipment3 != null) {
                                iy82.A0Y.setVisibility(8);
                                iy82.A0X.setVisibility(8);
                            }
                            Shipment shipment82 = iy82.A0F;
                            if (shipment82 == null) {
                            }
                            C41674JlY c41674JlY2 = iy82.A0H;
                            Preconditions.checkNotNull(c41674JlY2);
                            FbDraweeView fbDraweeView3 = iy82.A0A;
                            if (retailCarrier == null) {
                            }
                            CallerContext callerContext32 = IY8.A0c;
                            zA01 = c41674JlY2.A01(callerContext32, fbDraweeView3, logoImage);
                            Preconditions.checkNotNull(iy82.A0H);
                            BetterTextView betterTextView42 = iy82.A0N;
                            if (retailCarrier != null) {
                            }
                            Preconditions.checkNotNull(betterTextView42);
                            if (zA01) {
                                i = 8;
                            }
                            betterTextView42.setVisibility(i);
                            iy82.A04.removeAllViews();
                            shipment4 = iy82.A0F;
                            if (shipment4 != null) {
                                iy82.A0R.setVisibility(8);
                                iy82.A04.setVisibility(8);
                            }
                            iy82.A06.removeAllViews();
                            immutableList = iy82.A0Z;
                            if (immutableList != null) {
                                IY8.A03(iy82, AbstractC93744aC.A05(iy82).getString(2132020295), "");
                            }
                            if (iy82.A0D != null) {
                            }
                            if (obj3 != null) {
                                Preconditions.checkNotNull(iy82.A0H);
                                View view2 = iy82.A02;
                                FrameLayout frameLayout2 = iy82.A03;
                                LinearLayout linearLayout2 = iy82.A05;
                                Preconditions.checkNotNull(view2);
                                Preconditions.checkNotNull(frameLayout2);
                                Preconditions.checkNotNull(linearLayout2);
                                frameLayout2.setVisibility(8);
                                linearLayout2.setVisibility(0);
                                view2.requestLayout();
                            }
                            C40898JXb c40898JXb2 = (C40898JXb) this.A02;
                            Integer num2 = C0RG.A0C;
                            boolean zA1S2 = AnonymousClass001.A1S(obj3);
                            C0Js c0Js2 = iy82.A09;
                            Preconditions.checkNotNull(c0Js2);
                            c40898JXb2.A01(num2, null, c0Js2.now() - this.A00, zA1S2);
                            jvb = iy82.A0J;
                            if (jvb == null) {
                            }
                        }
                        iy82.A0U.setVisibility(8);
                        if (iy82.A0W.getVisibility() != 0) {
                        }
                        shipment2 = iy82.A0F;
                        if (shipment2 != null) {
                        }
                        shipment3 = iy82.A0F;
                        if (shipment3 != null) {
                        }
                        Shipment shipment822 = iy82.A0F;
                        if (shipment822 == null) {
                        }
                        C41674JlY c41674JlY22 = iy82.A0H;
                        Preconditions.checkNotNull(c41674JlY22);
                        FbDraweeView fbDraweeView32 = iy82.A0A;
                        if (retailCarrier == null) {
                        }
                        CallerContext callerContext322 = IY8.A0c;
                        zA01 = c41674JlY22.A01(callerContext322, fbDraweeView32, logoImage);
                        Preconditions.checkNotNull(iy82.A0H);
                        BetterTextView betterTextView422 = iy82.A0N;
                        if (retailCarrier != null) {
                        }
                        Preconditions.checkNotNull(betterTextView422);
                        if (zA01) {
                        }
                        betterTextView422.setVisibility(i);
                        iy82.A04.removeAllViews();
                        shipment4 = iy82.A0F;
                        if (shipment4 != null) {
                        }
                        iy82.A06.removeAllViews();
                        immutableList = iy82.A0Z;
                        if (immutableList != null) {
                        }
                        if (iy82.A0D != null) {
                        }
                        if (obj3 != null) {
                        }
                        C40898JXb c40898JXb22 = (C40898JXb) this.A02;
                        Integer num22 = C0RG.A0C;
                        boolean zA1S22 = AnonymousClass001.A1S(obj3);
                        C0Js c0Js22 = iy82.A09;
                        Preconditions.checkNotNull(c0Js22);
                        c40898JXb22.A01(num22, null, c0Js22.now() - this.A00, zA1S22);
                        jvb = iy82.A0J;
                        if (jvb == null) {
                        }
                    } else {
                        betterTextView = iy82.A0P;
                        str = iy82.A0F.A0C;
                    }
                } else {
                    betterTextView = iy82.A0P;
                    str = iy82.A0F.A0B;
                }
                betterTextView.setText(str);
                receipt = iy82.A0E;
                if (receipt != null) {
                    iy82.A0W.setVisibility(8);
                }
                shipment = iy82.A0F;
                if (shipment != null) {
                    iy82.A0S.setVisibility(8);
                    iy82.A0T.setVisibility(8);
                    iy82.A0U.setVisibility(8);
                }
                if (iy82.A0W.getVisibility() != 0) {
                }
                shipment2 = iy82.A0F;
                if (shipment2 != null) {
                }
                shipment3 = iy82.A0F;
                if (shipment3 != null) {
                }
                Shipment shipment8222 = iy82.A0F;
                if (shipment8222 == null) {
                }
                C41674JlY c41674JlY222 = iy82.A0H;
                Preconditions.checkNotNull(c41674JlY222);
                FbDraweeView fbDraweeView322 = iy82.A0A;
                if (retailCarrier == null) {
                }
                CallerContext callerContext3222 = IY8.A0c;
                zA01 = c41674JlY222.A01(callerContext3222, fbDraweeView322, logoImage);
                Preconditions.checkNotNull(iy82.A0H);
                BetterTextView betterTextView4222 = iy82.A0N;
                if (retailCarrier != null) {
                }
                Preconditions.checkNotNull(betterTextView4222);
                if (zA01) {
                }
                betterTextView4222.setVisibility(i);
                iy82.A04.removeAllViews();
                shipment4 = iy82.A0F;
                if (shipment4 != null) {
                }
                iy82.A06.removeAllViews();
                immutableList = iy82.A0Z;
                if (immutableList != null) {
                }
                if (iy82.A0D != null) {
                }
                if (obj3 != null) {
                }
                C40898JXb c40898JXb222 = (C40898JXb) this.A02;
                Integer num222 = C0RG.A0C;
                boolean zA1S222 = AnonymousClass001.A1S(obj3);
                C0Js c0Js222 = iy82.A09;
                Preconditions.checkNotNull(c0Js222);
                c40898JXb222.A01(num222, null, c0Js222.now() - this.A00, zA1S222);
                jvb = iy82.A0J;
                if (jvb == null) {
                }
                break;
            default:
                C34591Gc2 c34591Gc2 = (C34591Gc2) this.A01;
                C0M4 c0m4 = c34591Gc2.A09;
                C33906Fxv c33906Fxv = (C33906Fxv) c0m4.get();
                CreateCustomizableGroupParams createCustomizableGroupParams = (CreateCustomizableGroupParams) this.A02;
                ((C35261ff) c33906Fxv.A00.get()).A00(ECE.A00(431));
                c0m4.get();
                ((CreateGroupAggregatedLatencyLogger) c34591Gc2.A0C.get()).A00(c34591Gc2.A01, this.A00);
                ((GQB) c34591Gc2.A0A.get()).A00.A02(String.valueOf(createCustomizableGroupParams.A00));
                ((C34364GJz) c34591Gc2.A03.get()).A00(((ThreadSummary) obj).A0i);
                return;
        }
    }
}

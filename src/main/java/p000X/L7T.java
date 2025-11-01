package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.services.weather.WeatherData;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.cart.model.SimpleCartItem;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.datamodel.GeneralP2pPaymentCustomConfig;
import com.facebook.payments.p2p.model.MarketplaceTransactionDisclaimerScreenDataParcelable;
import com.facebook.payments.p2p.model.P2pPromotionScreenInfoParcelable;
import com.facebook.payments.p2p.service.model.cards.FetchPaymentCardsResult;
import com.facebook.payments.p2p.service.model.request.CreateGroupRequestResult;
import com.facebook.payments.p2p.service.model.request.FetchPaymentRequestsResult;
import com.facebook.payments.p2p.service.model.transactions.FetchTransactionListResult;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.shipping.model.AddressFormConfig;
import com.facebook.payments.shipping.model.AddressFormField;
import com.facebook.payments.shipping.model.AddressFormFieldList;
import com.facebook.payments.shipping.model.PaymentsFormSelectFieldItem;
import com.facebook.payments.shipping.model.PaymentsFormValidationRule;
import com.facebook.payments.shipping.model.SimpleMailingAddress;
import com.facebook.quicksilver.model.CloudGamingGredosVirtualGamepad;
import com.facebook.quicksilver.model.CloudGamingSupportedFeature;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;
import org.pytorch.IValue;
import org.pytorch.Tensor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class L7T implements Function {

    /* renamed from: $t */
    public final int f2635$t;
    public final Object A00;

    public L7T(Object obj, int i) {
        this.f2635$t = i;
        this.A00 = obj;
    }

    public static C2AH A00(ListenableFuture listenableFuture, Object obj, int i) {
        return C2AA.A01(new L7T(obj, i), listenableFuture);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2040:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:2043:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:2046:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:2049:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:2052:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:2055:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:2058:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:2062:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:2063:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:2069:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:2091:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:2092:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:2109:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:2112:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:2122:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:2125:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:2128:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:2139:0x0464 A[LOOP:1: B:2137:0x045e->B:2139:0x0464, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:2140:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:2141:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:2142:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:2143:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:2144:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:2147:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:2150:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:2153:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:2156:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:2159:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:2163:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:2173:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:2176:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:2179:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:2186:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:2189:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:2192:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:2193:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:2194:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:2328:0x0b42  */
    /* JADX WARN: Removed duplicated region for block: B:2411:0x0cae  */
    /* JADX WARN: Removed duplicated region for block: B:2450:0x0d55  */
    /* JADX WARN: Removed duplicated region for block: B:2480:0x0e1d  */
    /* JADX WARN: Removed duplicated region for block: B:2495:0x0e86  */
    /* JADX WARN: Removed duplicated region for block: B:2498:0x0e8b A[PHI: r2
      0x0e8b: PHI (r2v50 java.lang.String) = 
      (r2v49 java.lang.String)
      (r2v56 java.lang.String)
      (r2v56 java.lang.String)
      (r2v56 java.lang.String)
      (r2v56 java.lang.String)
      (r2v56 java.lang.String)
      (r2v56 java.lang.String)
      (r2v56 java.lang.String)
     binds: [B:2496:0x0e87, B:2449:0x0d53, B:2451:0x0d5b, B:2453:0x0d61, B:2455:0x0d67, B:2457:0x0d71, B:2459:0x0d7f, B:2461:0x0d90] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2501:0x0e90 A[PHI: r2 r8
      0x0e90: PHI (r2v51 java.lang.String) = 
      (r2v50 java.lang.String)
      (r2v55 java.lang.String)
      (r2v55 java.lang.String)
      (r2v55 java.lang.String)
      (r2v55 java.lang.String)
      (r2v55 java.lang.String)
      (r2v55 java.lang.String)
      (r2v55 java.lang.String)
     binds: [B:2499:0x0e8c, B:2464:0x0db7, B:2466:0x0dbf, B:2468:0x0dc5, B:2470:0x0dcb, B:2472:0x0dd5, B:2474:0x0de3, B:2476:0x0df4] A[DONT_GENERATE, DONT_INLINE]
      0x0e90: PHI (r8v13 com.facebook.payments.currency.CurrencyAmount) = 
      (r8v12 com.facebook.payments.currency.CurrencyAmount)
      (r8v17 com.facebook.payments.currency.CurrencyAmount)
      (r8v17 com.facebook.payments.currency.CurrencyAmount)
      (r8v17 com.facebook.payments.currency.CurrencyAmount)
      (r8v17 com.facebook.payments.currency.CurrencyAmount)
      (r8v17 com.facebook.payments.currency.CurrencyAmount)
      (r8v17 com.facebook.payments.currency.CurrencyAmount)
      (r8v17 com.facebook.payments.currency.CurrencyAmount)
     binds: [B:2499:0x0e8c, B:2464:0x0db7, B:2466:0x0dbf, B:2468:0x0dc5, B:2470:0x0dcb, B:2472:0x0dd5, B:2474:0x0de3, B:2476:0x0df4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2504:0x0e94 A[PHI: r2 r8 r10
      0x0e94: PHI (r2v52 java.lang.String) = 
      (r2v51 java.lang.String)
      (r2v54 java.lang.String)
      (r2v54 java.lang.String)
      (r2v54 java.lang.String)
      (r2v54 java.lang.String)
     binds: [B:2502:0x0e91, B:2479:0x0e1b, B:2481:0x0e23, B:2483:0x0e29, B:2485:0x0e2f] A[DONT_GENERATE, DONT_INLINE]
      0x0e94: PHI (r8v14 com.facebook.payments.currency.CurrencyAmount) = 
      (r8v13 com.facebook.payments.currency.CurrencyAmount)
      (r8v16 com.facebook.payments.currency.CurrencyAmount)
      (r8v16 com.facebook.payments.currency.CurrencyAmount)
      (r8v16 com.facebook.payments.currency.CurrencyAmount)
      (r8v16 com.facebook.payments.currency.CurrencyAmount)
     binds: [B:2502:0x0e91, B:2479:0x0e1b, B:2481:0x0e23, B:2483:0x0e29, B:2485:0x0e2f] A[DONT_GENERATE, DONT_INLINE]
      0x0e94: PHI (r10v16 com.facebook.payments.currency.CurrencyAmount) = 
      (r10v15 com.facebook.payments.currency.CurrencyAmount)
      (r10v18 com.facebook.payments.currency.CurrencyAmount)
      (r10v18 com.facebook.payments.currency.CurrencyAmount)
      (r10v18 com.facebook.payments.currency.CurrencyAmount)
      (r10v18 com.facebook.payments.currency.CurrencyAmount)
     binds: [B:2502:0x0e91, B:2479:0x0e1b, B:2481:0x0e23, B:2483:0x0e29, B:2485:0x0e2f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2505:0x0e96  */
    /* JADX WARN: Removed duplicated region for block: B:2506:0x0e99  */
    /* JADX WARN: Removed duplicated region for block: B:2570:0x1027  */
    /* JADX WARN: Removed duplicated region for block: B:2833:0x1754  */
    /* JADX WARN: Removed duplicated region for block: B:2842:0x029c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2865:0x0319 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2867:0x0338 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:2870:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object apply(Object obj) throws UnsupportedEncodingException {
        String str;
        InterfaceC50550OYb interfaceC50550OYb;
        LVK lvkBKL;
        Object obj2;
        LVI lviA03;
        Object objA00;
        double dAkV;
        double dAkV2;
        double dAkV3;
        double dAkV4;
        double dAkV5;
        double dAkV6;
        int iA0A;
        Object objA002;
        Object obj3;
        int iOptInt;
        Object objBAr;
        ImmutableList immutableListM410of;
        ImmutableList immutableListM410of2;
        InterfaceC50765Odv interfaceC50765OdvAo9;
        InterfaceC50798OeS interfaceC50798OeSAo6;
        InterfaceC50765Odv interfaceC50765OdvAo92;
        InterfaceC50798OeS interfaceC50798OeSAo62;
        Object obj4;
        Object obj5;
        C58462jc c58462jc;
        ImmutableList immutableListA1K;
        String strA0t;
        String strA0k;
        CurrencyAmount currencyAmount;
        String strA0n;
        String strA0k2;
        String strA0k3;
        String strA0l;
        String strA0t2;
        Li0 li0;
        ImmutableList immutableListA0d;
        String strA0t3;
        CurrencyAmount currencyAmount2;
        CurrencyAmount currencyAmount3;
        ImmutableList immutableListA0d2;
        P2pPromotionScreenInfoParcelable p2pPromotionScreenInfoParcelable;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        boolean z;
        String string;
        String string2;
        Context context;
        int i;
        AbstractC1519679d abstractC1519679d;
        Object obj11;
        HT4 ht4A0F;
        HT4 ht4A0J;
        Object obj12;
        Object obj13;
        String strA0t4;
        EnumC94414bQ enumC94414bQ;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        FbpayPin fbpayPin;
        ImmutableMap immutableMapBuild;
        Object obj20;
        Object obj21;
        Object obj22;
        C45895Llz c45895LlzA0w;
        TreeJNI treeJNIA0L;
        C45804LkS c45804LkSA0w;
        HT4 ht4A0J2;
        HT4 ht4A0K;
        C45904LmA c45904LmA;
        int i2;
        Uri uriA04;
        String strA0t5;
        String strA0t6;
        String strA0t7;
        String strA0t8;
        String strA0t9;
        HT4 ht4A0J3;
        int i3;
        boolean booleanValue;
        C45895Llz c45895LlzA0w2;
        ImmutableSet immutableSetA08;
        C4GG c4ggA0e;
        boolean booleanValue2;
        C4GG c4ggA0e2;
        MJ3 mj3;
        C47842MpD c47842MpD;
        MIK mik;
        HT4 ht4A0J4;
        HT4 ht4A0J5;
        HT4 ht4A0J6;
        C45804LkS c45804LkSA0w2;
        HT4 ht4A0J7;
        String strA0v;
        switch (this.f2635$t) {
            case 0:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return ((Function1) this.A00).invoke(obj);
            case 1:
                str = (String) obj;
                interfaceC50550OYb = ((C49084NgF) this.A00).A03;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                lvkBKL = ((LLK) interfaceC50550OYb).BKL();
                obj2 = null;
                if (lvkBKL != null && (lviA03 = LLK.A03(lvkBKL)) != null) {
                    return lviA03.A07(str).A01;
                }
                return obj2;
            case 2:
                str = (String) obj;
                interfaceC50550OYb = ((C49084NgF) this.A00).A03;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                lvkBKL = ((LLK) interfaceC50550OYb).BKL();
                obj2 = null;
                if (lvkBKL != null) {
                    return lviA03.A07(str).A01;
                }
                return obj2;
            case 3:
                str = (String) obj;
                interfaceC50550OYb = ((NgI) this.A00).A06;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                lvkBKL = ((LLK) interfaceC50550OYb).BKL();
                obj2 = null;
                if (lvkBKL != null) {
                }
                return obj2;
            case 4:
                str = (String) obj;
                interfaceC50550OYb = ((C49085NgG) this.A00).A06;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                lvkBKL = ((LLK) interfaceC50550OYb).BKL();
                obj2 = null;
                if (lvkBKL != null) {
                }
                return obj2;
            case 5:
                C49124Nh4 c49124Nh4 = (C49124Nh4) this.A00;
                C49124Nh4.A06(c49124Nh4, (List) obj);
                return C49124Nh4.A03(c49124Nh4);
            case 6:
                List<C48073Mt8> list = (List) obj;
                NE1 ne1 = (NE1) ((KJF) this.A00).A00;
                synchronized (ne1) {
                    if (list.isEmpty()) {
                        objA00 = Collections.emptyList();
                    } else {
                        C46777MPj c46777MPj = (C46777MPj) ne1.A0A.get();
                        if (c46777MPj == null) {
                            throw AnonymousClass001.A0P("Module not initialized");
                        }
                        C0M4 c0m4 = ne1.A03;
                        int iA00 = AbstractC44810L6p.A0C(c0m4).A00();
                        int iA002 = AbstractC44810L6p.A0C(c0m4).A00();
                        long[] jArr = {list.size(), 3, iA00, iA002};
                        FloatBuffer floatBufferAsFloatBuffer = AbstractC44813L6s.A0l(list.size() * 3 * iA00 * iA002 * 4).asFloatBuffer();
                        for (C48073Mt8 c48073Mt8 : list) {
                            C2D2 c2d2 = null;
                            try {
                                C4KU c4ku = (C4KU) ne1.A07.get();
                                int[] iArr = c48073Mt8.A02;
                                C2D2 c2d2A04 = c4ku.A04(c48073Mt8.A00, iA00, iA002);
                                ((Bitmap) c2d2A04.A09()).setPixels(iArr, 0, iA00, 0, 0, iA00, iA002);
                                c2d2 = c2d2A04;
                                float[] dataAsFloatArray = AbstractC48599NBp.A00((Bitmap) c2d2A04.A09(), NE1.A0B, NE1.A0C).getDataAsFloatArray();
                                floatBufferAsFloatBuffer.put(dataAsFloatArray, 0, dataAsFloatArray.length);
                                c2d2A04.close();
                            } catch (Throwable th) {
                                C2D2.A04(c2d2);
                                throw th;
                            }
                        }
                        try {
                            Tensor[] tensorList = c46777MPj.A00.forward(IValue.from(Tensor.fromBlob(floatBufferAsFloatBuffer, jArr, MHJ.CONTIGUOUS))).toTensorList();
                            if (ne1.A01 == null) {
                                IValue[] list2 = c46777MPj.A00.runMethod("labels", new IValue[0]).toList();
                                ne1.A01 = AnonymousClass001.A0t();
                                for (IValue iValue : list2) {
                                    ne1.A01.add(iValue.toStr());
                                }
                            }
                            if (tensorList.length < 2) {
                                throw AnonymousClass001.A0P("Inference output should be at least length of 2.");
                            }
                            String strA01 = ((C48661NFd) ne1.A05.get()).A01("bi_fbnet_qat_mobile_pytorch", ne1.A00);
                            if (ne1.A02 == null) {
                                try {
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    ne1.A02 = jSONObjectA15;
                                    AbstractC44811L6q.A1Q("label_values", ne1.A01, jSONObjectA15);
                                } catch (JSONException unused) {
                                    throw AnonymousClass001.A0P("Could not create JSON object for metadata");
                                }
                            }
                            JSONObject jSONObject = ne1.A02;
                            float[] dataAsFloatArray2 = tensorList[0].getDataAsFloatArray();
                            float[] dataAsFloatArray3 = tensorList[1].getDataAsFloatArray();
                            C48179MvP c48179MvP = C48179MvP.A07;
                            objA00 = AbstractC47100McI.A00(strA01, list, jSONObject, dataAsFloatArray2, dataAsFloatArray3);
                        } catch (Throwable th2) {
                            throw C18O.A0W("Module run failed when forward: ", th2.getMessage());
                        }
                    }
                }
                return objA00;
            case 7:
                List<C48073Mt8> list3 = (List) obj;
                C48194Mvi c48194Mvi = (C48194Mvi) ((KJF) this.A00).A00;
                synchronized (c48194Mvi) {
                    if (list3.isEmpty()) {
                        objA002 = Collections.emptyList();
                    } else {
                        C46777MPj c46777MPj2 = (C46777MPj) c48194Mvi.A09.get();
                        if (c46777MPj2 == null) {
                            throw AnonymousClass001.A0P("Module not initialized");
                        }
                        float[] fArr = new float[3];
                        C0M4 c0m42 = c48194Mvi.A02;
                        NGl nGlA0C = AbstractC44810L6p.A0C(c0m42);
                        if (nGlA0C.A0G) {
                            dAkV = nGlA0C.A02;
                        } else {
                            dAkV = ((MobileConfigUnsafeContext) nGlA0C.A0S).AkV(C1DO.A09, 37154739880198198L);
                            nGlA0C.A02 = dAkV;
                            nGlA0C.A0G = true;
                        }
                        fArr[0] = (float) dAkV;
                        NGl nGlA0C2 = AbstractC44810L6p.A0C(c0m42);
                        if (nGlA0C2.A0F) {
                            dAkV2 = nGlA0C2.A01;
                        } else {
                            dAkV2 = ((MobileConfigUnsafeContext) nGlA0C2.A0S).AkV(C1DO.A09, 37154739880263735L);
                            nGlA0C2.A01 = dAkV2;
                            nGlA0C2.A0F = true;
                        }
                        fArr[1] = (float) dAkV2;
                        NGl nGlA0C3 = AbstractC44810L6p.A0C(c0m42);
                        if (nGlA0C3.A0E) {
                            dAkV3 = nGlA0C3.A00;
                        } else {
                            dAkV3 = ((MobileConfigUnsafeContext) nGlA0C3.A0S).AkV(C1DO.A09, 37154739880329272L);
                            nGlA0C3.A00 = dAkV3;
                            nGlA0C3.A0E = true;
                        }
                        fArr[2] = (float) dAkV3;
                        float[] fArr2 = new float[3];
                        NGl nGlA0C4 = AbstractC44810L6p.A0C(c0m42);
                        if (nGlA0C4.A0J) {
                            dAkV4 = nGlA0C4.A05;
                        } else {
                            dAkV4 = ((MobileConfigUnsafeContext) nGlA0C4.A0S).AkV(C1DO.A09, 37154739880394809L);
                            nGlA0C4.A05 = dAkV4;
                            nGlA0C4.A0J = true;
                        }
                        fArr2[0] = (float) dAkV4;
                        NGl nGlA0C5 = AbstractC44810L6p.A0C(c0m42);
                        if (nGlA0C5.A0I) {
                            dAkV5 = nGlA0C5.A04;
                        } else {
                            dAkV5 = ((MobileConfigUnsafeContext) nGlA0C5.A0S).AkV(C1DO.A09, 37154739880460346L);
                            nGlA0C5.A04 = dAkV5;
                            nGlA0C5.A0I = true;
                        }
                        fArr2[1] = (float) dAkV5;
                        NGl nGlA0C6 = AbstractC44810L6p.A0C(c0m42);
                        if (nGlA0C6.A0H) {
                            dAkV6 = nGlA0C6.A03;
                        } else {
                            dAkV6 = ((MobileConfigUnsafeContext) nGlA0C6.A0S).AkV(C1DO.A09, 37154739880591419L);
                            nGlA0C6.A03 = dAkV6;
                            nGlA0C6.A0H = true;
                        }
                        fArr2[2] = (float) dAkV6;
                        int iA02 = AbstractC44810L6p.A0C(c0m42).A02();
                        int iA01 = AbstractC44810L6p.A0C(c0m42).A01();
                        long[] jArr2 = {list3.size(), 3, iA02, iA01};
                        FloatBuffer floatBufferAsFloatBuffer2 = AbstractC44813L6s.A0l(list3.size() * 3 * iA02 * iA01 * 4).asFloatBuffer();
                        for (C48073Mt8 c48073Mt82 : list3) {
                            C2D2 c2d22 = null;
                            try {
                                Bitmap.Config config = c48073Mt82.A00;
                                if (config != null) {
                                    C4KU c4ku2 = (C4KU) c48194Mvi.A06.get();
                                    int[] iArr2 = c48073Mt82.A02;
                                    C2D2 c2d2A042 = c4ku2.A04(config, iA02, iA01);
                                    ((Bitmap) c2d2A042.A09()).setPixels(iArr2, 0, iA02, 0, 0, iA02, iA01);
                                    c2d22 = c2d2A042;
                                    float[] dataAsFloatArray4 = AbstractC48599NBp.A00((Bitmap) c2d2A042.A09(), fArr, fArr2).getDataAsFloatArray();
                                    floatBufferAsFloatBuffer2.put(dataAsFloatArray4, 0, dataAsFloatArray4.length);
                                }
                                C2D2.A04(c2d22);
                            } catch (Throwable th3) {
                                C2D2.A04(null);
                                throw th3;
                            }
                        }
                        try {
                            Tensor[] tensorList2 = c46777MPj2.A00.forward(IValue.from(Tensor.fromBlob(floatBufferAsFloatBuffer2, jArr2, MHJ.CONTIGUOUS))).toTensorList();
                            if (c48194Mvi.A00 == null) {
                                IValue[] list4 = c46777MPj2.A00.runMethod("labels", new IValue[0]).toList();
                                c48194Mvi.A00 = AnonymousClass001.A0t();
                                for (IValue iValue2 : list4) {
                                    c48194Mvi.A00.add(iValue2.toStr());
                                }
                            }
                            if (tensorList2.length < 2) {
                                throw AnonymousClass001.A0P("Inference output should be at least length of 2.");
                            }
                            C48661NFd c48661NFd = (C48661NFd) c48194Mvi.A04.get();
                            NGl nGlA0C7 = AbstractC44810L6p.A0C(c0m42);
                            if (nGlA0C7.A0A) {
                                iA0A = nGlA0C7.A07;
                            } else {
                                iA0A = (int) C18N.A0A(C1DO.A09, nGlA0C7.A0S, 36591789926056078L);
                                nGlA0C7.A07 = iA0A;
                                nGlA0C7.A0A = true;
                            }
                            String strA012 = c48661NFd.A01("deceptive_links_phishing_fbnet", Integer.toString(iA0A));
                            if (c48194Mvi.A01 == null) {
                                try {
                                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                    c48194Mvi.A01 = jSONObjectA152;
                                    AbstractC44811L6q.A1Q("label_values", c48194Mvi.A00, jSONObjectA152);
                                } catch (JSONException unused2) {
                                    throw AnonymousClass001.A0P("Could not create JSON object for metadata");
                                }
                            }
                            JSONObject jSONObject2 = c48194Mvi.A01;
                            float[] dataAsFloatArray5 = tensorList2[0].getDataAsFloatArray();
                            float[] dataAsFloatArray6 = tensorList2[1].getDataAsFloatArray();
                            C48179MvP c48179MvP2 = C48179MvP.A07;
                            objA002 = AbstractC47100McI.A00(strA012, list3, jSONObject2, dataAsFloatArray5, dataAsFloatArray6);
                        } catch (Throwable th4) {
                            throw C18O.A0W("Module run failed when forward: ", th4.getMessage());
                        }
                    }
                }
                return objA002;
            case 8:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                obj2 = null;
                if (abstractC1519679d2 != null && (obj3 = abstractC1519679d2.A03) != null) {
                    HT4 ht4 = (HT4) obj3;
                    if (ht4.A0O(C45537LfZ.class, -886547336) != null && AbstractC165607oQ.A0F(ht4, C45537LfZ.class, -886547336).A0L(-318567584, C45536LfY.class, 1496416202) != null && C18N.A0J(AbstractC165607oQ.A0F(ht4, C45537LfZ.class, -886547336), C45536LfY.class, -318567584, 1496416202).A0L(1223440372, C45901Lm7.class, 1738951884) != null) {
                        C45901Lm7 c45901Lm7 = (C45901Lm7) C18N.A0J(AbstractC165607oQ.A0F(ht4, C45537LfZ.class, -886547336), C45536LfY.class, -318567584, 1496416202).A0L(1223440372, C45901Lm7.class, 1738951884);
                        if (c45901Lm7.A0w() != null && c45901Lm7.A0x() != null && c45901Lm7.A0x().A0L(321701236, C45534LfW.class, -1109277745) != null && c45901Lm7.A0x().A0v(GraphQLStringDefUtil.A00(), "GraphQLInspirationsWeatherConditionsCode", 1326621460) != null) {
                            C49182Nio c49182Nio = (C49182Nio) this.A00;
                            if (c49182Nio.A03 != null) {
                                C18N.A14(c49182Nio.A0D).execute(new Runnable() { // from class: X.O7b
                                    public static final String __redex_internal_original_name = "Fb4aWeatherDataSource$2$$ExternalSyntheticLambda0";

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ((C49182Nio) this.A00.A00).A03.Cen();
                                    }
                                });
                            }
                            int intValue = c45901Lm7.A0w().getIntValue(-1880608562);
                            int intValue2 = c45901Lm7.A0w().getIntValue(1053806206);
                            int intValue3 = c45901Lm7.A0w().getIntValue(-1844506131);
                            int intValue4 = c45901Lm7.A0w().getIntValue(1388504029);
                            String strA0t10 = C18N.A0J(c45901Lm7.A0x(), C45534LfW.class, 321701236, -1109277745).A0t(3594628);
                            AnonymousClass066.A00(strA0t10);
                            boolean zEquals = strA0t10.toUpperCase().equals("CELSIUS");
                            float f = 0.0f;
                            float doubleValue = (float) c45901Lm7.A0x().A0L(321701236, C45534LfW.class, -1109277745).getDoubleValue(111972721);
                            if (zEquals) {
                                f = doubleValue;
                                doubleValue = 0.0f;
                            }
                            String strA10 = c45901Lm7.A0x().A0v(GraphQLStringDefUtil.A00(), "GraphQLInspirationsWeatherConditionsCode", 1326621460) != null ? ECG.A10(c45901Lm7.A0x(), "GraphQLInspirationsWeatherConditionsCode", 1326621460) : "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                            c49182Nio.A06 = c45901Lm7.A0x().A0t(1870005699);
                            c49182Nio.A00 = c45901Lm7.A0x().getDoubleValue(1726810768);
                            String str2 = strA0t10.equals("CELSIUS") ? "C" : "F";
                            WeatherData weatherData = new WeatherData();
                            weatherData.sunriseHour = intValue;
                            weatherData.sunriseMinute = intValue2;
                            weatherData.sunsetHour = intValue3;
                            weatherData.sunsetMinute = intValue4;
                            weatherData.tempCelsius = f;
                            weatherData.tempFahrenheit = doubleValue;
                            weatherData.preferredTempUnit = str2;
                            weatherData.currentConditionCode = strA10;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c49182Nio.A02 = weatherData;
                            return weatherData;
                        }
                    }
                }
                return obj2;
            case 9:
                return ((LocaleMember) obj).A00.getISO3Country();
            case 10:
                try {
                    Object obj23 = ((LBK) this.A00).A01.get(obj);
                    if (obj23 != null) {
                        return obj23;
                    }
                    Preconditions.checkNotNull(obj23);
                    throw C0RU.createAndThrow();
                } catch (ExecutionException e) {
                    Throwables.propagate(e);
                    throw C0RU.createAndThrow();
                }
            case 11:
                Throwable e2 = (Throwable) obj;
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(e2);
                if (graphQLErrorFromException == null) {
                    return e2;
                }
                String str3 = graphQLErrorFromException.debugInfo;
                boolean zOptBoolean = false;
                int iOptInt2 = Integer.MAX_VALUE;
                try {
                    C06D.A02(str3);
                    JSONObject jSONObjectA18 = C18N.A18(str3);
                    iOptInt = jSONObjectA18.optInt("num_current_attempts", 0);
                    try {
                        iOptInt2 = jSONObjectA18.optInt("num_remaining_attempts", Integer.MAX_VALUE);
                        zOptBoolean = jSONObjectA18.optBoolean("auth_factor_expired", false);
                    } catch (NullPointerException | JSONException e3) {
                        e2 = e3;
                    }
                } catch (NullPointerException | JSONException e4) {
                    e2 = e4;
                    iOptInt = 0;
                }
                OKB okb = new OKB(e2);
                okb.mNumCurrentAttempts = iOptInt;
                okb.mNumRemainingAttempts = iOptInt2;
                okb.mAuthFactorExpired = zOptBoolean;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return okb;
            case 12:
                C58462jc c58462jcA0K = C18N.A0K((C58462jc) obj, -1075724407, 1889249680);
                C06D.A02(c58462jcA0K);
                if (AbstractC22353AkE.A1X(c58462jcA0K)) {
                    return AnonymousClass001.A0K();
                }
                C58462jc c58462jcA0K2 = C18N.A0K(c58462jcA0K, -860066186, 1155687200);
                C06D.A02(c58462jcA0K2);
                throw AbstractC47413Mhi.A00(c58462jcA0K2.A0t(-817778335), AbstractC44810L6p.A0k(c58462jcA0K2), c58462jcA0K2.getIntValue(1635686852));
            case 13:
                InterfaceC50608ObO interfaceC50608ObO = (InterfaceC50608ObO) obj;
                if (interfaceC50608ObO.BM3() != null && interfaceC50608ObO.BM3().BGs()) {
                    InterfaceC50606ObM interfaceC50606ObMAaE = interfaceC50608ObO.BM3().AaE();
                    C06D.A02(interfaceC50606ObMAaE);
                    return AbstractC47404MhZ.A00(interfaceC50606ObMAaE.A9h());
                }
                if (interfaceC50608ObO.BM3() == null || interfaceC50608ObO.BM3().B4y() == null) {
                    throw AnonymousClass001.A0T("Api Failure!");
                }
                InterfaceC50808Oec interfaceC50808OecA9x = interfaceC50608ObO.BM3().B4y().A9x();
                String strAml = interfaceC50808OecA9x.Aml();
                String strAmc = interfaceC50808OecA9x.Amc();
                int iAmb = interfaceC50808OecA9x.Amb();
                if (strAml == null) {
                    strAml = "";
                }
                if (strAmc == null) {
                    strAmc = "";
                }
                throw new OKO(iAmb, strAml, strAmc);
            case 14:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                Function function = (Function) this.A00;
                if (interfaceC50532OXf == null || (objBAr = interfaceC50532OXf.BAr()) == null) {
                    throw new NullPointerException();
                }
                return function.apply(objBAr);
            case 15:
                InterfaceC50604ObK interfaceC50604ObK = (InterfaceC50604ObK) obj;
                ImmutableList.m410of();
                ImmutableList.m410of();
                InterfaceC50766Odw interfaceC50766OdwA9k = interfaceC50604ObK.A9k();
                ImmutableList.Builder builder = ImmutableList.builder();
                if (interfaceC50766OdwA9k == null || (interfaceC50765OdvAo92 = interfaceC50766OdwA9k.Ao9()) == null || (interfaceC50798OeSAo62 = interfaceC50765OdvAo92.Ao6()) == null) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    Iterator<E> it = interfaceC50798OeSAo62.B5K().iterator();
                    while (it.hasNext()) {
                        builder.add((Object) ((InterfaceC50764Odu) it.next()).A9v());
                    }
                    immutableListM410of = builder.build();
                }
                C24750yX.A0C(immutableListM410of);
                InterfaceC50766Odw interfaceC50766OdwA9k2 = interfaceC50604ObK.A9k();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                if (interfaceC50766OdwA9k2 == null || (interfaceC50765OdvAo9 = interfaceC50766OdwA9k2.Ao9()) == null || (interfaceC50798OeSAo6 = interfaceC50765OdvAo9.Ao6()) == null) {
                    immutableListM410of2 = ImmutableList.m410of();
                } else {
                    Iterator<E> it2 = interfaceC50798OeSAo6.AlY().iterator();
                    while (it2.hasNext()) {
                        builder2.add((Object) ((InterfaceC50763Odt) it2.next()).A9p());
                    }
                    immutableListM410of2 = builder2.build();
                }
                C24750yX.A0C(immutableListM410of2);
                J8L j8l = new J8L();
                j8l.A00 = immutableListM410of2;
                j8l.A01 = immutableListM410of;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return j8l;
            case 21:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 != null && (obj4 = abstractC1519679d3.A03) != null) {
                    HT4 ht42 = (HT4) obj4;
                    if (ht42.A0O(C45654Lho.class, 1871793467) != null) {
                        if (AbstractC165607oQ.A0F(ht42, C45654Lho.class, 1871793467).A0L(2064228198, C45653Lhn.class, -1407567124) == null || C18N.A0J(AbstractC165607oQ.A0F(ht42, C45654Lho.class, 1871793467), C45653Lhn.class, 2064228198, -1407567124).A0v(GraphQLStringDefUtil.A00(), "GraphQLFbpayPinStatus", 433215887) == null) {
                            return FbpayPin.A01;
                        }
                        String strA0v2 = C18N.A0J(AbstractC165607oQ.A0F(ht42, C45654Lho.class, 1871793467), C45653Lhn.class, 2064228198, -1407567124).A0v(GraphQLStringDefUtil.A00(), "GraphQLFbpayPinStatus", 433215887);
                        String str4 = "LOCKED";
                        switch (strA0v2.hashCode()) {
                            case -2044123382:
                                if (!strA0v2.equals("LOCKED")) {
                                    str4 = null;
                                    break;
                                }
                                break;
                            case -2026521607:
                                if (strA0v2.equals("DELETED")) {
                                    str4 = "DELETED";
                                    break;
                                }
                                break;
                            case 1053567612:
                                if (strA0v2.equals("DISABLED")) {
                                    str4 = "DISABLED";
                                    break;
                                }
                                break;
                            case 1925346054:
                                if (strA0v2.equals("ACTIVE")) {
                                    str4 = "ACTIVE";
                                    break;
                                }
                                break;
                        }
                        FbpayPin fbpayPin2 = new FbpayPin();
                        fbpayPin2.A00 = str4;
                        fbpayPin = fbpayPin2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return fbpayPin;
                    }
                }
                throw AnonymousClass001.A0P("The result for fetching pin is null.");
            case 22:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                ImmutableList.Builder builder3 = ImmutableList.builder();
                if (abstractC1519679d4 != null && (obj5 = abstractC1519679d4.A03) != null) {
                    HT4 ht43 = (HT4) obj5;
                    if (ht43.A0L(714121865, C45663Lhx.class, -41278269) != null && C18N.A0J(ht43, C45663Lhx.class, 714121865, -41278269).A0L(845854766, C45662Lhw.class, -1701223740) != null) {
                        ImmutableList immutableListA0b = C18N.A0J(C18N.A0J(ht43, C45663Lhx.class, 714121865, -41278269), C45662Lhw.class, 845854766, -1701223740).A0b(-1608192825, C45661Lhv.class);
                        C24750yX.A0C(immutableListA0b);
                        C4GG it3 = immutableListA0b.iterator();
                        while (it3.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it3);
                            if (ht4A0V.A0T(C45660Lhu.class, -259596384) != null && (c58462jc = (C58462jc) AbstractC165607oQ.A0H(AbstractC22353AkE.A0N(ht4A0V, C45660Lhu.class, -259596384), C58462jc.class, 620226131, -1466498706)) != null && (immutableListA1K = c58462jc.A1K(-1463411244, 1264906014)) != null && (strA0t = c58462jc.A0t(2116204999)) != null) {
                                HT4 ht44 = (HT4) C18N.A0p(immutableListA1K);
                                MHQ mhq = MHQ.SEARCH_ITEM;
                                HT4 ht45 = (HT4) c58462jc.A0Q(C58462jc.class, -1323878056);
                                String str5 = "";
                                if (ht45 == null || (strA0k = ht45.A0k()) == null) {
                                    strA0k = "";
                                }
                                HT4 ht4A0J8 = C18N.A0J(ht44, C58462jc.class, 277108806, 579244465);
                                if (ht4A0J8 == null || (strA0l = AbstractC44810L6p.A0l(ht4A0J8)) == null || (strA0t2 = ht4A0J8.A0t(-1413853096)) == null) {
                                    currencyAmount = new CurrencyAmount("THB", 0L);
                                } else {
                                    Parcelable.Creator creator = CurrencyAmount.CREATOR;
                                    currencyAmount = AbstractC44812L6r.A0j(strA0t2, strA0l);
                                }
                                C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jc, C58462jc.class, -1185250696, -2057177940);
                                while (true) {
                                    if (c4ggA0T.hasNext()) {
                                        strA0n = AbstractC93734aB.A0V(c4ggA0T).A0n();
                                        if (strA0n != null) {
                                        }
                                    } else {
                                        strA0n = "";
                                    }
                                }
                                int intValue5 = c58462jc.getIntValue(-707838201);
                                HT4 ht4A0J9 = C18N.A0J(c58462jc, C58462jc.class, -2060497896, 869084929);
                                if (ht4A0J9 == null || (strA0k2 = ht4A0J9.A0k()) == null) {
                                    strA0k2 = "";
                                }
                                HT4 ht4A0J10 = C18N.A0J(c58462jc, C58462jc.class, -810628520, -548339759);
                                if (ht4A0J10 != null && (strA0k3 = ht4A0J10.A0k()) != null) {
                                    str5 = strA0k3;
                                }
                                builder3.add((Object) new SimpleCartItem(mhq, currencyAmount, strA0t, strA0n, str5, strA0k2, strA0k, 1, intValue5));
                            }
                        }
                    }
                }
                return builder3.build();
            case 23:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                C28051Cd c28051Cd = NjN.A0H;
                if (graphQLResult == null || (obj10 = ((AbstractC1519679d) graphQLResult).A03) == null) {
                    li0 = null;
                } else {
                    C45877Llh c45877Llh = (C45877Llh) obj10;
                    if (c45877Llh.A0w() != null && AbstractC44811L6q.A0L(c45877Llh) != null && AbstractC44812L6r.A0k(c45877Llh) != null && AbstractC44812L6r.A0k(c45877Llh).A0L(-1104705058, Li3.class, -958006737) != null) {
                        li0 = (Li0) AbstractC165607oQ.A0H(C18N.A0J(AbstractC44812L6r.A0k(c45877Llh), Li3.class, -1104705058, -958006737), Li0.class, 571049604, 358321682);
                    }
                }
                if (graphQLResult == null || (obj9 = ((AbstractC1519679d) graphQLResult).A03) == null) {
                    immutableListA0d = null;
                } else {
                    C45877Llh c45877Llh2 = (C45877Llh) obj9;
                    if (c45877Llh2.A0w() != null && AbstractC44811L6q.A0L(c45877Llh2) != null && AbstractC44812L6r.A0k(c45877Llh2) != null) {
                        immutableListA0d = AbstractC44812L6r.A0k(c45877Llh2).A0d(GraphQLStringDefUtil.A00(), "GraphQLPeerToPeerPaymentAction", 906275327);
                        C24750yX.A0C(immutableListA0d);
                    }
                }
                Country countryA00 = NjN.A00(graphQLResult);
                if (graphQLResult == null || (obj8 = ((AbstractC1519679d) graphQLResult).A03) == null) {
                    strA0t3 = null;
                    if (graphQLResult != null) {
                        obj7 = ((AbstractC1519679d) graphQLResult).A03;
                        if (obj7 == null) {
                            C45877Llh c45877Llh3 = (C45877Llh) obj7;
                            if (c45877Llh3.A0w() == null || AbstractC44811L6q.A0L(c45877Llh3) == null || AbstractC44812L6r.A0k(c45877Llh3) == null || AbstractC44812L6r.A0k(c45877Llh3).A0w() == null || AbstractC44810L6p.A0l(AbstractC44812L6r.A0k(c45877Llh3).A0w()) == null || AbstractC44812L6r.A0k(c45877Llh3).A0w().A0t(1776758148) == null) {
                                currencyAmount2 = null;
                                if (graphQLResult == null) {
                                    currencyAmount3 = null;
                                    if (graphQLResult != null) {
                                        obj6 = ((AbstractC1519679d) graphQLResult).A03;
                                        if (obj6 == null) {
                                            C45877Llh c45877Llh4 = (C45877Llh) obj6;
                                            if (c45877Llh4.A0w() == null || AbstractC44811L6q.A0L(c45877Llh4) == null || AbstractC44812L6r.A0k(c45877Llh4) == null) {
                                                immutableListA0d2 = null;
                                            } else {
                                                immutableListA0d2 = AbstractC44812L6r.A0k(c45877Llh4).A0d(GraphQLStringDefUtil.A00(), "GraphQLPeerToPeerPaymentMethodCategory", -1614480005);
                                                C24750yX.A0C(immutableListA0d2);
                                            }
                                        }
                                    }
                                }
                            } else {
                                Parcelable.Creator creator2 = CurrencyAmount.CREATOR;
                                currencyAmount2 = new CurrencyAmount(AbstractC44810L6p.A0l(AbstractC44812L6r.A0k(c45877Llh3).A0w()), Long.parseLong(AbstractC44812L6r.A0k(c45877Llh3).A0w().A0t(1776758148)));
                            }
                            Object obj24 = ((AbstractC1519679d) graphQLResult).A03;
                            if (obj24 != null) {
                                C45877Llh c45877Llh5 = (C45877Llh) obj24;
                                if (c45877Llh5.A0w() != null && AbstractC44811L6q.A0L(c45877Llh5) != null && AbstractC44812L6r.A0k(c45877Llh5) != null && AbstractC44812L6r.A0k(c45877Llh5).A0x() != null && AbstractC44810L6p.A0l(AbstractC44812L6r.A0k(c45877Llh5).A0x()) != null && AbstractC44812L6r.A0k(c45877Llh5).A0x().A0t(1776758148) != null) {
                                    Parcelable.Creator creator3 = CurrencyAmount.CREATOR;
                                    currencyAmount3 = new CurrencyAmount(AbstractC44810L6p.A0l(AbstractC44812L6r.A0k(c45877Llh5).A0x()), Long.parseLong(AbstractC44812L6r.A0k(c45877Llh5).A0x().A0t(1776758148)));
                                }
                                obj6 = ((AbstractC1519679d) graphQLResult).A03;
                                if (obj6 == null) {
                                }
                            }
                        }
                    }
                } else {
                    C45877Llh c45877Llh6 = (C45877Llh) obj8;
                    if (c45877Llh6.A0w() != null && AbstractC44811L6q.A0L(c45877Llh6) != null && AbstractC44812L6r.A0k(c45877Llh6) != null) {
                        strA0t3 = AbstractC44812L6r.A0k(c45877Llh6).A0t(1108728155);
                    }
                    obj7 = ((AbstractC1519679d) graphQLResult).A03;
                    if (obj7 == null) {
                    }
                }
                MarketplaceTransactionDisclaimerScreenDataParcelable marketplaceTransactionDisclaimerScreenDataParcelable = null;
                if (NjN.A02(graphQLResult) == null) {
                    p2pPromotionScreenInfoParcelable = null;
                } else {
                    C45672LiD c45672LiDA02 = NjN.A02(graphQLResult);
                    p2pPromotionScreenInfoParcelable = new P2pPromotionScreenInfoParcelable();
                    p2pPromotionScreenInfoParcelable.A00 = c45672LiDA02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (li0 != null) {
                    marketplaceTransactionDisclaimerScreenDataParcelable = new MarketplaceTransactionDisclaimerScreenDataParcelable();
                    marketplaceTransactionDisclaimerScreenDataParcelable.A00 = li0;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                GeneralP2pPaymentCustomConfig generalP2pPaymentCustomConfig = new GeneralP2pPaymentCustomConfig();
                generalP2pPaymentCustomConfig.A00 = countryA00;
                generalP2pPaymentCustomConfig.A07 = strA0t3;
                generalP2pPaymentCustomConfig.A08 = null;
                generalP2pPaymentCustomConfig.A05 = immutableListA0d2;
                generalP2pPaymentCustomConfig.A01 = currencyAmount2;
                generalP2pPaymentCustomConfig.A02 = currencyAmount3;
                generalP2pPaymentCustomConfig.A03 = marketplaceTransactionDisclaimerScreenDataParcelable;
                generalP2pPaymentCustomConfig.A04 = p2pPromotionScreenInfoParcelable;
                generalP2pPaymentCustomConfig.A06 = immutableListA0d;
                generalP2pPaymentCustomConfig.A09 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return generalP2pPaymentCustomConfig;
            case 24:
            case 25:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult != null) {
                    z = operationResult.success;
                }
                return Boolean.valueOf(z);
            case 26:
                NDT ndt = (NDT) obj;
                boolean z2 = ndt.A03;
                String string3 = ndt.A02;
                boolean zIsEmpty = TextUtils.isEmpty(string3);
                if (z2) {
                    if (zIsEmpty) {
                        string3 = ((NvY) this.A00).A00.getString(2132033637);
                    }
                    string = ndt.A01;
                    if (TextUtils.isEmpty(string)) {
                        string = ((NvY) this.A00).A00.getString(2132033636);
                    }
                    string2 = ndt.A00;
                    if (TextUtils.isEmpty(string2)) {
                        context = ((NvY) this.A00).A00;
                        i = 2132020687;
                        string2 = context.getString(i);
                    }
                } else {
                    if (zIsEmpty) {
                        string3 = ((NvY) this.A00).A00.getString(2132022501);
                    }
                    string = ndt.A01;
                    if (TextUtils.isEmpty(string)) {
                        string = ((NvY) this.A00).A00.getString(2132022500);
                    }
                    string2 = ndt.A00;
                    if (TextUtils.isEmpty(string2)) {
                        context = ((NvY) this.A00).A00;
                        i = 2132020688;
                        string2 = context.getString(i);
                    }
                }
                NDT ndt2 = new NDT();
                ndt2.A03 = true;
                ndt2.A02 = string3;
                ndt2.A01 = string;
                ndt2.A00 = string2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ndt2;
            case 27:
                abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null) {
                    return null;
                }
                return abstractC1519679d.A03;
            case 28:
                return ImmutableList.copyOf((Collection) ((FetchPaymentRequestsResult) obj).A00);
            case 29:
                return ((FetchTransactionListResult) obj).A00;
            case 30:
                abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null) {
                    return null;
                }
                return abstractC1519679d.A03;
            case 31:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                if (abstractC1519679d5 == null || (obj11 = abstractC1519679d5.A03) == null || (ht4A0F = AbstractC165607oQ.A0F((HT4) obj11, C58462jc.class, -2067863115)) == null || (ht4A0J = C18N.A0J(ht4A0F, C58462jc.class, -1062319133, -675316094)) == null) {
                    return null;
                }
                return ht4A0J.A0c(79305447, C58462jc.class, -1637705107);
            case 32:
                PaymentMethodsInfo paymentMethodsInfo = (PaymentMethodsInfo) obj;
                if (paymentMethodsInfo != null) {
                    return paymentMethodsInfo.A03;
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                return ((OperationResult) obj).A09();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return ((OperationResult) obj).resultDataString;
            case 36:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                if (abstractC1519679d6 == null || (obj12 = abstractC1519679d6.A03) == null) {
                    return null;
                }
                return C18N.A0J((HT4) obj12, C58462jc.class, 457017913, -735897460).A0L(835184387, C58462jc.class, -1637131577);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                OperationResult operationResult2 = (OperationResult) obj;
                if (operationResult2 == null) {
                    return null;
                }
                if (operationResult2.success) {
                    return operationResult2.A0B(CreateGroupRequestResult.class);
                }
                EnumC37701k2 enumC37701k2 = operationResult2.errorCode;
                String str6 = operationResult2.errorDescription;
                C2N6.A07(str6, "errorDescription");
                CreateGroupRequestResult createGroupRequestResult = new CreateGroupRequestResult();
                createGroupRequestResult.A01 = enumC37701k2;
                C2N6.A07(str6, "errorDescription");
                createGroupRequestResult.A02 = str6;
                createGroupRequestResult.A03 = "";
                createGroupRequestResult.A00 = 0L;
                fbpayPin = createGroupRequestResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return fbpayPin;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 51:
                return null;
            case 44:
                return NjN.A00((GraphQLResult) obj);
            case 45:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                if (abstractC1519679d7 == null || (obj13 = abstractC1519679d7.A03) == null) {
                    return null;
                }
                C45877Llh c45877Llh7 = (C45877Llh) obj13;
                if (c45877Llh7.A0w() == null || AbstractC44811L6q.A0L(c45877Llh7) == null || AbstractC44812L6r.A0k(c45877Llh7) == null) {
                    return null;
                }
                return AbstractC44812L6r.A0k(c45877Llh7).A0t(1108728155);
            case 46:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj;
                if (abstractC1519679d8 == null || (obj14 = abstractC1519679d8.A03) == null) {
                    strA0t4 = null;
                    enumC94414bQ = abstractC1519679d8 == null ? null : abstractC1519679d8.A01;
                } else {
                    C45877Llh c45877Llh8 = (C45877Llh) obj14;
                    if (c45877Llh8.A0w() != null && AbstractC44811L6q.A0L(c45877Llh8) != null && AbstractC44812L6r.A0k(c45877Llh8) != null) {
                        strA0t4 = AbstractC44812L6r.A0k(c45877Llh8).A0t(1108728155);
                    }
                }
                return new C10230Ou(strA0t4, enumC94414bQ);
            case 47:
                AbstractC1519679d abstractC1519679d9 = (AbstractC1519679d) obj;
                if (abstractC1519679d9 == null || (obj15 = abstractC1519679d9.A03) == null) {
                    return null;
                }
                C45877Llh c45877Llh9 = (C45877Llh) obj15;
                if (c45877Llh9.A0w() == null || AbstractC44811L6q.A0L(c45877Llh9) == null || AbstractC44812L6r.A0k(c45877Llh9) == null) {
                    return null;
                }
                return AbstractC44812L6r.A0k(c45877Llh9).A0q();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                AbstractC1519679d abstractC1519679d10 = (AbstractC1519679d) obj;
                if (abstractC1519679d10 == null || (obj16 = abstractC1519679d10.A03) == null) {
                    return null;
                }
                C45877Llh c45877Llh10 = (C45877Llh) obj16;
                if (c45877Llh10.A0w() == null || AbstractC44811L6q.A0L(c45877Llh10) == null || AbstractC44812L6r.A0k(c45877Llh10) == null) {
                    return null;
                }
                ImmutableList immutableListA0d3 = AbstractC44812L6r.A0k(c45877Llh10).A0d(GraphQLStringDefUtil.A00(), "GraphQLP2PFeature", 1184290414);
                C24750yX.A0C(immutableListA0d3);
                return immutableListA0d3;
            case 49:
                return ((FetchPaymentCardsResult) obj).A01;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                AbstractC1519679d abstractC1519679d11 = (AbstractC1519679d) obj;
                if (abstractC1519679d11 == null || (obj17 = abstractC1519679d11.A03) == null) {
                    return null;
                }
                C45880Llk c45880Llk = (C45880Llk) obj17;
                if (c45880Llk.A0w() == null || c45880Llk.A0w().A0L(-860066186, C45683LiP.class, -67467434) == null) {
                    return null;
                }
                AbstractC44811L6q.A10(C18N.A0J(c45880Llk.A0w(), C45683LiP.class, -860066186, -67467434), C58462jc.class, 2019799088, -1973844842);
                return AbstractC165607oQ.A0H(C18N.A0J(c45880Llk.A0w(), C45683LiP.class, -860066186, -67467434), C58462jc.class, 2019799088, -1973844842);
            case 52:
                AbstractC1519679d abstractC1519679d12 = (AbstractC1519679d) obj;
                if (abstractC1519679d12 == null || (obj18 = abstractC1519679d12.A03) == null) {
                    return null;
                }
                return C18N.A0J((HT4) obj18, C45681LiN.class, -1711467486, -620928640).A0t(1915291855);
            case 53:
                AbstractC1519679d abstractC1519679d13 = (AbstractC1519679d) obj;
                if (abstractC1519679d13 == null || (obj19 = abstractC1519679d13.A03) == null) {
                    return null;
                }
                HT4 ht46 = (HT4) obj19;
                if (ht46.A0L(1288718772, C45686LiS.class, 1120318670) == null || C18N.A0J(ht46, C45686LiS.class, 1288718772, 1120318670).A0O(C45685LiR.class, -1772739126) == null) {
                    return null;
                }
                return AbstractC22355AkG.A0n(C18N.A0J(ht46, C45686LiS.class, 1288718772, 1120318670).A0O(C45685LiR.class, -1772739126), -947610820);
            case 54:
                AbstractC1519679d abstractC1519679d14 = (AbstractC1519679d) obj;
                if (abstractC1519679d14 == null || (obj20 = abstractC1519679d14.A03) == null) {
                    immutableMapBuild = null;
                } else {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(C18N.A0J((HT4) obj20, C45695Lib.class, -164161078, 1229304014), C45694Lia.class, 896699284, -2101323446);
                    ImmutableMap.Builder builderA0O = C18O.A0O();
                    C4GG it4 = immutableListA0x.iterator();
                    while (it4.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it4);
                        ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0V2, C45693LiZ.class, -708425068, -943235135);
                        ImmutableList.Builder builder4 = ImmutableList.builder();
                        C4GG it5 = immutableListA0x2.iterator();
                        while (it5.hasNext()) {
                            HT4 ht4A0V3 = AbstractC93734aB.A0V(it5);
                            String strA0j = ht4A0V3.A0j();
                            String strA0t11 = ht4A0V3.A0t(-1938755376);
                            String strA0t12 = ht4A0V3.A0t(-929008000);
                            boolean booleanValue3 = ht4A0V3.getBooleanValue(-814047531);
                            String strA0s = ht4A0V3.A0s();
                            String strA0v3 = ht4A0V3.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(254), 576861023);
                            String strA0t13 = ht4A0V3.A0t(598246771);
                            String strA0v4 = ht4A0V3.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(255), 2043344200);
                            ImmutableList immutableListA0x3 = AbstractC165607oQ.A0x(ht4A0V3, C45692LiY.class, -823812830, -478139800);
                            ImmutableList.Builder builder5 = ImmutableList.builder();
                            C4GG it6 = immutableListA0x3.iterator();
                            while (it6.hasNext()) {
                                HT4 ht4A0V4 = AbstractC93734aB.A0V(it6);
                                String strA0k4 = ht4A0V4.A0k();
                                String strA0r = ht4A0V4.A0r();
                                PaymentsFormSelectFieldItem paymentsFormSelectFieldItem = new PaymentsFormSelectFieldItem();
                                paymentsFormSelectFieldItem.A00 = strA0k4;
                                paymentsFormSelectFieldItem.A01 = strA0r;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder5.add((Object) paymentsFormSelectFieldItem);
                            }
                            ImmutableList immutableListBuild = builder5.build();
                            ImmutableList immutableListA0x4 = AbstractC165607oQ.A0x(ht4A0V3, C45691LiX.class, 2117924273, 454073800);
                            ImmutableList.Builder builder6 = ImmutableList.builder();
                            C4GG it7 = immutableListA0x4.iterator();
                            while (it7.hasNext()) {
                                HT4 ht4A0V5 = AbstractC93734aB.A0V(it7);
                                String strA0t14 = ht4A0V5.A0t(-1938755376);
                                String strA0u = ht4A0V5.A0u(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(115));
                                String strA0r2 = ht4A0V5.A0r();
                                PaymentsFormValidationRule paymentsFormValidationRule = new PaymentsFormValidationRule();
                                paymentsFormValidationRule.A00 = strA0t14;
                                paymentsFormValidationRule.A01 = strA0u;
                                paymentsFormValidationRule.A02 = strA0r2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                builder6.add((Object) paymentsFormValidationRule);
                            }
                            ImmutableList immutableListBuild2 = builder6.build();
                            AddressFormField addressFormField = new AddressFormField();
                            addressFormField.A02 = strA0j;
                            addressFormField.A03 = strA0t11;
                            addressFormField.A04 = strA0t12;
                            addressFormField.A09 = booleanValue3;
                            addressFormField.A05 = strA0s;
                            addressFormField.A06 = strA0v3;
                            addressFormField.A00 = immutableListBuild;
                            addressFormField.A01 = immutableListBuild2;
                            addressFormField.A07 = strA0t13;
                            addressFormField.A08 = strA0v4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder4.add((Object) addressFormField);
                        }
                        ImmutableList immutableListBuild3 = builder4.build();
                        AddressFormFieldList addressFormFieldList = new AddressFormFieldList();
                        addressFormFieldList.A00 = immutableListBuild3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0O.put(ht4A0V2.A0t(1481071862), addressFormFieldList);
                    }
                    immutableMapBuild = builderA0O.build();
                }
                AddressFormConfig addressFormConfig = new AddressFormConfig();
                addressFormConfig.A00 = immutableMapBuild;
                addressFormConfig.A01 = null;
                fbpayPin = addressFormConfig;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return fbpayPin;
            case 55:
                AbstractC1519679d abstractC1519679d15 = (AbstractC1519679d) obj;
                if (abstractC1519679d15 != null && (obj21 = abstractC1519679d15.A03) != null) {
                    HT4 ht47 = (HT4) obj21;
                    if (ht47.A0O(C45701Lih.class, -1592098330) != null && AbstractC165607oQ.A0F(ht47, C45701Lih.class, -1592098330).A0L(1091464861, C45700Lig.class, -2060476369) != null && C18N.A0J(AbstractC165607oQ.A0F(ht47, C45701Lih.class, -1592098330), C45700Lig.class, 1091464861, -2060476369).A0L(-627026130, C45699Lif.class, -377108864) != null) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        ImmutableList immutableListA0a = C18N.A0J(C18N.A0J(AbstractC165607oQ.A0F(ht47, C45701Lih.class, -1592098330), C45700Lig.class, 1091464861, -2060476369), C45699Lif.class, -627026130, -377108864).A0a(-922160133, C45698Lie.class);
                        C24750yX.A0C(immutableListA0a);
                        C4GG it8 = immutableListA0a.iterator();
                        while (it8.hasNext()) {
                            HT4 ht4A0V6 = AbstractC93734aB.A0V(it8);
                            String strA0t15 = null;
                            String strA0t16 = null;
                            String strA0t17 = null;
                            Country countryA002 = null;
                            String strA0t18 = null;
                            String strA0t19 = null;
                            String strA0m = ht4A0V6.A0m();
                            String strA0s2 = ht4A0V6.A0s();
                            String strA0t20 = ht4A0V6.A0t(-1106393889);
                            String strA0t21 = ht4A0V6.A0t(-1565768458);
                            boolean booleanValue4 = ht4A0V6.getBooleanValue(-1249853396);
                            HT4 ht4A0J11 = C18N.A0J(ht4A0V6, C45697Lid.class, -1147692044, 435953260);
                            if (ht4A0J11 != null) {
                                strA0t15 = ht4A0J11.A0t(874544020);
                                strA0t19 = ht4A0J11.A0t(-891990013);
                                strA0t16 = ht4A0J11.A0t(-1430646092);
                                strA0t17 = ht4A0J11.A0t(3053931);
                                strA0t18 = ht4A0J11.A0t(-2053263135);
                                if (ht4A0J11.A0t(957831062) != null) {
                                    countryA002 = Country.A00(null, ht4A0J11.A0t(957831062));
                                }
                            }
                            SimpleMailingAddress simpleMailingAddress = new SimpleMailingAddress();
                            simpleMailingAddress.mId = strA0m;
                            simpleMailingAddress.mAddressee = strA0t15;
                            simpleMailingAddress.mStreet = strA0t19;
                            simpleMailingAddress.mBuilding = strA0t16;
                            simpleMailingAddress.mCity = strA0t17;
                            simpleMailingAddress.mPostalCode = strA0t18;
                            simpleMailingAddress.A00 = countryA002;
                            simpleMailingAddress.mLabel = strA0s2;
                            simpleMailingAddress.mCityName = strA0t20;
                            simpleMailingAddress.mRegionName = strA0t21;
                            simpleMailingAddress.mIsDefault = booleanValue4;
                            simpleMailingAddress.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builderA0x.add((Object) simpleMailingAddress);
                        }
                        return builderA0x.build();
                    }
                }
                return ImmutableList.m410of();
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                AbstractC1519679d abstractC1519679d16 = (AbstractC1519679d) obj;
                return (abstractC1519679d16 == null || (obj22 = abstractC1519679d16.A03) == null) ? AbstractC93734aB.A0x().build() : ((HT4) obj22).A0c(-336959801, C58462jc.class, -1680232930);
            case 57:
                AbstractC1519679d abstractC1519679d17 = (AbstractC1519679d) obj;
                C48377N0v c48377N0v = (C48377N0v) this.A00;
                N3O n3o = new N3O(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, AnonymousClass001.A0x());
                if (abstractC1519679d17 != null) {
                    Lm0 lm0 = (Lm0) abstractC1519679d17.A03;
                    FbUserSession fbUserSession = C19p.A07;
                    AbstractC93754aD.A1E(c48377N0v.A06);
                    if (lm0 != null && (c45895LlzA0w = lm0.A0w()) != null && c45895LlzA0w.A0w() != null) {
                        String strA102 = null;
                        String strA103 = null;
                        C48215Mw4 c48215Mw4 = null;
                        String strA104 = null;
                        String strA105 = null;
                        String str7 = null;
                        String strA106 = null;
                        String strA107 = null;
                        Boolean boolA0n = null;
                        Boolean boolA0n2 = null;
                        Boolean boolA0n3 = null;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        C45895Llz c45895LlzA0w3 = lm0.A0w();
                        if (c45895LlzA0w3 != null && (c45804LkSA0w2 = c45895LlzA0w3.A0w()) != null && (ht4A0J7 = C18N.A0J(c45804LkSA0w2, C45803LkR.class, 112261540, 2138827401)) != null && (strA0v = ht4A0J7.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstantGameSupportCheckResponseCode", 1676268331)) != null) {
                            str7 = strA0v;
                            hashSetA0x = AbstractC93764aE.A0e("responseCode", hashSetA0x, hashSetA0x);
                            strA102 = ECI.A10(ht4A0J7.A0t(1852205027), null);
                            graphQLTextWithEntities = ht4A0J7.A0L(954925063, C45801LkP.class, 1322824252) != null ? (GraphQLTextWithEntities) AbstractC41082Jbr.A01(ht4A0J7.A0L(954925063, C45801LkP.class, 1322824252), GraphQLTextWithEntities.class, -618821372) : null;
                            HT4 ht48 = (HT4) ht4A0J7.A0Q(C45802LkQ.class, 349376736);
                            strA10 = ht48 != null ? ECI.A10(ht48.A0k(), null) : null;
                            HT4 ht4A0J12 = C18N.A0J(ht4A0J7, C45800LkO.class, 1583739286, 1003207618);
                            strA10 = ht4A0J12 != null ? ECI.A10(ht4A0J12.A0k(), null) : null;
                            strA104 = ECI.A10(ht4A0J7.A0t(1000967864), null);
                            strA103 = ECI.A10(ht4A0J7.A0t(-91678259), null);
                            strA105 = ECI.A10(ht4A0J7.A0t(1675247119), null);
                        }
                        C45895Llz c45895LlzA0w4 = lm0.A0w();
                        if (c45895LlzA0w4 != null && (ht4A0J6 = C18N.A0J(c45895LlzA0w4, C45797LkL.class, 1091464861, -54463467)) != null) {
                            strA107 = ECI.A10(ht4A0J6.A0t(-265713450), null);
                            strA106 = ECI.A10(ht4A0J6.A0t(1221504847), null);
                        }
                        C45895Llz c45895LlzA0w5 = lm0.A0w();
                        if (c45895LlzA0w5 != null && (c45804LkSA0w = c45895LlzA0w5.A0w()) != null && (ht4A0J2 = C18N.A0J(c45804LkSA0w, C45799LkN.class, 1554253136, 1490348676)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J2, C45795LkJ.class, -1912476310, 1881188725)) != null && (c45904LmA = (C45904LmA) ht4A0K.A0L(-1058180099, C45904LmA.class, -1131100699)) != null) {
                            String strA0m2 = ht4A0K.A0m();
                            str = strA0m2 != null ? strA0m2 : null;
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            C45793LkH c45793LkHA0x = c45904LmA.A0x();
                            if (c45793LkHA0x != null) {
                                C24750yX.A0C(c45793LkHA0x.A0c(102977279, C45792LkG.class, 251026747));
                                C45793LkH c45793LkHA0x2 = c45904LmA.A0x();
                                C24750yX.A0F(c45793LkHA0x2);
                                C4GG c4ggA0h = AbstractC93754aD.A0h(c45793LkHA0x2, C45792LkG.class, 102977279, 251026747);
                                C24750yX.A0C(c4ggA0h);
                                while (c4ggA0h.hasNext()) {
                                    HT4 ht4A0V7 = AbstractC93734aB.A0V(c4ggA0h);
                                    if (ht4A0V7 != null) {
                                        GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                                        String strA00 = AbstractC93724aA.A00(113);
                                        if (ht4A0V7.A0v(graphQLStringDefUtilA00, strA00, -517618225) != null) {
                                            arrayListA0t.add(String.valueOf(ECG.A10(ht4A0V7, strA00, -517618225)));
                                        }
                                    }
                                }
                            }
                            EnumC25981CMb enumC25981CMb = EnumC25981CMb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            EnumC25981CMb enumC25981CMb2 = (EnumC25981CMb) c45904LmA.A0h(enumC25981CMb, -1743567613);
                            if (enumC25981CMb2 == null) {
                                enumC25981CMb2 = enumC25981CMb;
                            }
                            String strA0v5 = c45904LmA.A0v(GraphQLStringDefUtil.A00(), "GraphQLGamesProviderType", -1160056886);
                            if (strA0v5 == null) {
                                i2 = -1;
                                uriA04 = null;
                                String str8 = strA0m2 != null ? strA0m2 : null;
                                String strA0l2 = ht4A0K.A0l() != null ? ht4A0K.A0l() : null;
                                C45895Llz c45895LlzA0w6 = lm0.A0w();
                                C45804LkS c45804LkSA0w3 = c45895LlzA0w6 != null ? c45895LlzA0w6.A0w() : null;
                                C45793LkH c45793LkHA0x3 = c45904LmA.A0x();
                                HT4 ht4A0J13 = c45793LkHA0x3 == null ? C18N.A0J(c45793LkHA0x3, C45790LkE.class, -1724546052, -1732019359) : null;
                                C45793LkH c45793LkHA0x4 = c45904LmA.A0x();
                                HT4 ht4A0J14 = c45793LkHA0x4 != null ? C18N.A0J(c45793LkHA0x4, C45791LkF.class, -165098705, 608027114) : null;
                                HT4 ht4A0J15 = C18N.A0J(ht4A0K, C45784Lk5.class, -124360823, -1266820868);
                                C45782Lk3 c45782Lk3 = ht4A0J15 != null ? (C45782Lk3) ht4A0J15.A0L(-1458646552, C45782Lk3.class, 148642903) : null;
                                HT4 ht4A0J16 = C18N.A0J(ht4A0K, C45784Lk5.class, -124360823, -1266820868);
                                C45783Lk4 c45783Lk4 = ht4A0J16 == null ? (C45783Lk4) ht4A0J16.A0L(209739616, C45783Lk4.class, -1311027487) : null;
                                strA0t5 = c45904LmA.A0t(1129157524);
                                if (strA0t5 != null) {
                                    try {
                                        URLDecoder.decode(strA0t5, "UTF-8");
                                    } catch (UnsupportedEncodingException e5) {
                                        C18960nH.A0S("GameInformation", e5, "Invalid encoding given to URLDecoder.");
                                    }
                                }
                                strA0t6 = c45904LmA.A0t(-1164304410);
                                if (strA0t6 != null) {
                                    try {
                                        URLDecoder.decode(strA0t6, "UTF-8");
                                    } catch (UnsupportedEncodingException e6) {
                                        C18960nH.A0S("GameInformation", e6, "Invalid encoding splash portrait uri given to URLDecoder.");
                                    }
                                }
                                C45895Llz c45895LlzA0w7 = lm0.A0w();
                                String strA0t22 = (c45895LlzA0w7 != null || (ht4A0J5 = C18N.A0J(c45895LlzA0w7, C45797LkL.class, 1091464861, -54463467)) == null) ? null : ht4A0J5.A0t(-67533804);
                                C45895Llz c45895LlzA0w8 = lm0.A0w();
                                String strA0t23 = (c45895LlzA0w8 != null || (ht4A0J4 = C18N.A0J(c45895LlzA0w8, C45797LkL.class, 1091464861, -54463467)) == null) ? null : ht4A0J4.A0t(626745980);
                                EnumC25981CMb enumC25981CMb3 = (EnumC25981CMb) EnumHelper.A00(enumC25981CMb2.name(), enumC25981CMb);
                                strA0t7 = c45904LmA.A0t(-1768818785);
                                String strDecode = "";
                                String strDecode2 = "";
                                if (strA0t7 != null) {
                                    try {
                                        strDecode = URLDecoder.decode(strA0t7, "UTF-8");
                                    } catch (UnsupportedEncodingException e7) {
                                        C18960nH.A0S("GameInformation", e7, "Invalid encoding given to URLDecoder.");
                                    }
                                }
                                String strA0t24 = c45904LmA.A0t(567063650);
                                strA0t8 = c45904LmA.A0t(-737588058);
                                if (strA0t8 != null) {
                                    try {
                                        strDecode2 = URLDecoder.decode(strA0t8, "UTF-8");
                                    } catch (UnsupportedEncodingException e8) {
                                        C18960nH.A0S("GameInformation", e8, "Invalid encoding given to URLDecoder.");
                                    }
                                }
                                String strA0t25 = c45904LmA.A0t(1841809690);
                                strA0t9 = c45904LmA.A0t(-1183847627);
                                if (strA0t9 != null && strA0t9.length() != 0) {
                                    try {
                                        uriA04 = C0C4.A04(URLDecoder.decode(strA0t9, "UTF-8"));
                                    } catch (UnsupportedEncodingException e9) {
                                        C18960nH.A0S("GameInformation", e9, "Invalid encoding given to URLDecoder.");
                                    }
                                }
                                String strA0k5 = ht4A0J13 == null ? ht4A0J13.A0k() : null;
                                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                                String strA0t26 = c45904LmA.A0t(1734516868);
                                String strA0t27 = c45904LmA.A0t(275290592);
                                String strA0t28 = ht4A0K.A0t(1503728696);
                                String strA0t29 = c45904LmA.A0t(-823445795);
                                ht4A0J3 = C18N.A0J(c45904LmA, C45788LkC.class, -865041584, 1578673788);
                                if (ht4A0J3 == null) {
                                    MIK mik2 = MIK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                    if (ht4A0J3.A0h(mik2, 1326124193) == null || ht4A0J3.A0h(mik2, 1326124193) == null || (mik = (MIK) ht4A0J3.A0h(mik2, 1326124193)) == null) {
                                        i3 = 2132024251;
                                        if (c45904LmA.A0L(-1967291776, C45789LkD.class, 275196293) == null) {
                                            TreeJNI treeJNIA0L2 = c45904LmA.A0L(-1967291776, C45789LkD.class, 275196293);
                                            C24750yX.A0F(treeJNIA0L2);
                                            booleanValue = treeJNIA0L2.getBooleanValue(-2020490193);
                                        } else {
                                            booleanValue = false;
                                        }
                                        boolean booleanValue5 = c45904LmA.getBooleanValue(1956337483);
                                        String strA0k6 = ht4A0J14 == null ? ht4A0J14.A0k() : null;
                                        ImmutableList immutableListA0R = AbstractC93764aE.A0R(c45904LmA, -1920570742);
                                        boolean booleanValue6 = c45904LmA.getBooleanValue(-1001188074);
                                        ImmutableSet immutableSetA082 = ImmutableSet.A08(AbstractC93764aE.A0R(c45904LmA, 1630753688));
                                        c45895LlzA0w2 = lm0.A0w();
                                        if (c45895LlzA0w2 != null || c45895LlzA0w2.A0w() == null || c45904LmA.A0L(-85904877, C45786LkA.class, -312456817) == null) {
                                            immutableSetA08 = null;
                                        } else {
                                            HT4 ht4A0J17 = C18N.A0J(c45904LmA, C45786LkA.class, -85904877, -312456817);
                                            C24750yX.A0F(ht4A0J17);
                                            immutableSetA08 = ImmutableSet.A08(AbstractC165607oQ.A0x(ht4A0J17, Lk9.class, -338465012, -655859418));
                                        }
                                        boolean booleanValue7 = c45904LmA.getBooleanValue(943681134);
                                        int intValue6 = c45904LmA.getIntValue(-2101995259);
                                        ImmutableList immutableListA0e = c45904LmA.A0e(EnumC46629MIl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -30457717);
                                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0e);
                                        c4ggA0e = C18N.A0e(immutableListA0e);
                                        while (c4ggA0e.hasNext()) {
                                            EnumC46629MIl enumC46629MIl = (EnumC46629MIl) c4ggA0e.next();
                                            CloudGamingSupportedFeature cloudGamingSupportedFeature = new CloudGamingSupportedFeature();
                                            cloudGamingSupportedFeature.A00 = enumC46629MIl;
                                            arrayListA0y.add(cloudGamingSupportedFeature);
                                        }
                                        ImmutableList immutableListA0d4 = C18N.A0d(arrayListA0y);
                                        boolean booleanValue8 = c45904LmA.getBooleanValue(-1886955980);
                                        boolean booleanValue9 = c45904LmA.getBooleanValue(810467371);
                                        String strA0t30 = c45904LmA.A0t(-1138585879);
                                        boolean booleanValue10 = c45904LmA.getBooleanValue(681593897);
                                        Lk7 lk7A0w = c45904LmA.A0w();
                                        int intValue7 = lk7A0w != null ? lk7A0w.getIntValue(1477689398) : 0;
                                        Lk7 lk7A0w2 = c45904LmA.A0w();
                                        int intValue8 = lk7A0w2 != null ? lk7A0w2.getIntValue(3178685) : 0;
                                        Lk7 lk7A0w3 = c45904LmA.A0w();
                                        int intValue9 = lk7A0w3 != null ? lk7A0w3.getIntValue(-618857213) : 0;
                                        Lk7 lk7A0w4 = c45904LmA.A0w();
                                        int intValue10 = lk7A0w4 != null ? lk7A0w4.getIntValue(3446818) : 0;
                                        if (c45904LmA.A0L(917358966, Lk8.class, -1117148949) != null) {
                                            booleanValue2 = false;
                                        } else {
                                            TreeJNI treeJNIA0L3 = c45904LmA.A0L(917358966, Lk8.class, -1117148949);
                                            C24750yX.A0F(treeJNIA0L3);
                                            booleanValue2 = treeJNIA0L3.getBooleanValue(1587634046);
                                        }
                                        ImmutableList immutableListA0c = c45904LmA.A0c(236345884, C45787LkB.class, 1853051936);
                                        ArrayList arrayListA0y2 = AbstractC22356AkH.A0y(immutableListA0c);
                                        c4ggA0e2 = C18N.A0e(immutableListA0c);
                                        while (c4ggA0e2.hasNext()) {
                                            HT4 ht4A0V8 = AbstractC93734aB.A0V(c4ggA0e2);
                                            C24750yX.A0F(ht4A0V8);
                                            C24750yX.A0G(ht4A0V8, 1);
                                            CloudGamingGredosVirtualGamepad cloudGamingGredosVirtualGamepad = new CloudGamingGredosVirtualGamepad();
                                            cloudGamingGredosVirtualGamepad.A0K = ht4A0V8.getBooleanValue(-1609594047);
                                            cloudGamingGredosVirtualGamepad.A0L = ht4A0V8.getBooleanValue(-404264951);
                                            cloudGamingGredosVirtualGamepad.A07 = ht4A0V8.getIntValue(-653078265);
                                            cloudGamingGredosVirtualGamepad.A08 = ht4A0V8.getIntValue(-1917927154);
                                            cloudGamingGredosVirtualGamepad.A09 = ht4A0V8.getIntValue(171852375);
                                            cloudGamingGredosVirtualGamepad.A02 = ht4A0V8.getDoubleValue(-1106363674);
                                            cloudGamingGredosVirtualGamepad.A03 = ht4A0V8.getDoubleValue(106854733);
                                            cloudGamingGredosVirtualGamepad.A04 = ht4A0V8.getDoubleValue(106854734);
                                            cloudGamingGredosVirtualGamepad.A05 = ht4A0V8.getDoubleValue(109250890);
                                            cloudGamingGredosVirtualGamepad.A06 = ht4A0V8.getDoubleValue(-645511976);
                                            cloudGamingGredosVirtualGamepad.A0C = ht4A0V8.A0t(970405380);
                                            cloudGamingGredosVirtualGamepad.A0D = ht4A0V8.A0t(-2129020825);
                                            cloudGamingGredosVirtualGamepad.A0E = ht4A0V8.A0t(1448443576);
                                            cloudGamingGredosVirtualGamepad.A0F = ht4A0V8.A0t(1434921384);
                                            cloudGamingGredosVirtualGamepad.A0H = ht4A0V8.A0t(-624113587);
                                            cloudGamingGredosVirtualGamepad.A0G = ht4A0V8.A0t(1440392096);
                                            String strA0v6 = ht4A0V8.A0v(GraphQLStringDefUtil.A00(), "GraphQLCloudGamingVirtualGamepadCollisionShape", -1706341292);
                                            if (strA0v6 == null) {
                                                strA0v6 = "CIRCLE";
                                            }
                                            cloudGamingGredosVirtualGamepad.A0B = strA0v6;
                                            String strA0v7 = ht4A0V8.A0v(GraphQLStringDefUtil.A00(), "GraphQLCloudGamingVirtualGamepadOrientation", 1857906773);
                                            if (strA0v7 == null) {
                                                strA0v7 = "NONE";
                                            }
                                            cloudGamingGredosVirtualGamepad.A0I = strA0v7;
                                            String strA0v8 = ht4A0V8.A0v(GraphQLStringDefUtil.A00(), "GraphQLCloudGamingVirtualGamepadWidgetType", -923027371);
                                            if (strA0v8 == null) {
                                                strA0v8 = "BUTTON";
                                            }
                                            cloudGamingGredosVirtualGamepad.A0J = strA0v8;
                                            ImmutableList immutableListA0d5 = ht4A0V8.A0d(GraphQLStringDefUtil.A00(), "GraphQLCloudGamingVirtualGamepadKeycode", -815004468);
                                            C24750yX.A0C(immutableListA0d5);
                                            cloudGamingGredosVirtualGamepad.A0A = ImmutableList.copyOf((Collection) immutableListA0d5);
                                            cloudGamingGredosVirtualGamepad.A00 = ht4A0V8.getDoubleValue(-1654716197);
                                            cloudGamingGredosVirtualGamepad.A01 = ht4A0V8.getDoubleValue(-1654716196);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0y2.add(cloudGamingGredosVirtualGamepad);
                                        }
                                        ImmutableList immutableListA0d6 = C18N.A0d(arrayListA0y2);
                                        HT4 ht4A0J18 = C18N.A0J(lm0, C45796LkK.class, 1752691827, 1000460873);
                                        C45907LmD c45907LmD = ht4A0J18 == null ? (C45907LmD) AbstractC165607oQ.A0H(ht4A0J18, C45907LmD.class, 1127315489, -472136628) : null;
                                        boolean booleanValue11 = lm0.getBooleanValue(20175072);
                                        boolean booleanValue12 = c45804LkSA0w3 == null ? c45804LkSA0w3.getBooleanValue(1394074261) : false;
                                        int intValue11 = c45904LmA.getIntValue(423394408);
                                        String strA0t31 = c45904LmA.A0t(469354622);
                                        TreeJNI treeJNIA0L4 = c45904LmA.A0L(-78252307, C45785Lk6.class, -1477771970);
                                        boolean z3 = treeJNIA0L4 == null && treeJNIA0L4.getBooleanValue(-1342561660);
                                        boolean booleanValue13 = c45904LmA.getBooleanValue(1973125468);
                                        boolean booleanValue14 = c45904LmA.getBooleanValue(540316697);
                                        ImmutableList immutableListA0R2 = AbstractC93764aE.A0R(c45904LmA, -1130339554);
                                        ImmutableList immutableListA0R3 = AbstractC93764aE.A0R(c45904LmA, 257361733);
                                        ImmutableList immutableListA0d7 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesPassThroughRequestType", 1414843732);
                                        C24750yX.A0C(immutableListA0d7);
                                        ImmutableList immutableListA0d8 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesGenericDialogType", 1063350784);
                                        C24750yX.A0C(immutableListA0d8);
                                        ImmutableList immutableListA0d9 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesGenericDialogType", -1114739261);
                                        C24750yX.A0C(immutableListA0d9);
                                        ImmutableList immutableListA0d10 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesGenericDialogType", 523882266);
                                        C24750yX.A0C(immutableListA0d10);
                                        mj3 = (MJ3) c45904LmA.A0h(MJ3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -669719862);
                                        if (mj3 == null) {
                                            mj3 = MJ3.PLATFORM;
                                        }
                                        c48215Mw4 = new C48215Mw4(uriA04, enumC25981CMb3, (EnumC46636MIs) c45904LmA.A0h(EnumC46636MIs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1049570100), mj3, c45907LmD, (InterfaceC50615ObV) c45904LmA.A0L(-61106031, C45924LmW.class, -1437979622), c45782Lk3, c45783Lk4, (C45794LkI) c45904LmA.A0L(1199922923, C45794LkI.class, -92499828), null, immutableListA0d10, immutableListA0d4, immutableListA0R2, immutableListA0d6, immutableListA0d9, immutableListCopyOf, immutableListA0d8, immutableListA0R3, immutableListA0d7, immutableListA0R, immutableSetA08, immutableSetA082, ECH.A0q(c45904LmA, 1396226347), strA0t23, strA0t31, strA0t30, strA0t24, strA0t27, strA0t26, strA0t28, strA0t25, str8, strA0l2, strDecode, strDecode2, strA0k6, strA0t22, strA0k5, strA0t29, strA0t6, strA0t5, intValue11, intValue7, intValue8, intValue9, intValue10, i2, intValue6, i3, booleanValue13, booleanValue2, z3, booleanValue12, booleanValue10, booleanValue7, c45904LmA.getBooleanValue(581255048), booleanValue, booleanValue5, booleanValue6, booleanValue11, booleanValue14, booleanValue9, booleanValue8);
                                        c47842MpD = c48215Mw4.A0H;
                                        if (c47842MpD != null) {
                                            boolean booleanValue15 = c45904LmA.getBooleanValue(315759889);
                                            synchronized (c47842MpD) {
                                                c47842MpD.A00 = booleanValue15;
                                            }
                                        }
                                    } else {
                                        int iOrdinal = mik.ordinal();
                                        if (iOrdinal != 1) {
                                            i3 = 2132024250;
                                            if (iOrdinal != 2) {
                                            }
                                        } else {
                                            i3 = 2132023029;
                                        }
                                        if (c45904LmA.A0L(-1967291776, C45789LkD.class, 275196293) == null) {
                                        }
                                        boolean booleanValue52 = c45904LmA.getBooleanValue(1956337483);
                                        if (ht4A0J14 == null) {
                                        }
                                        ImmutableList immutableListA0R4 = AbstractC93764aE.A0R(c45904LmA, -1920570742);
                                        boolean booleanValue62 = c45904LmA.getBooleanValue(-1001188074);
                                        ImmutableSet immutableSetA0822 = ImmutableSet.A08(AbstractC93764aE.A0R(c45904LmA, 1630753688));
                                        c45895LlzA0w2 = lm0.A0w();
                                        if (c45895LlzA0w2 != null) {
                                            immutableSetA08 = null;
                                            boolean booleanValue72 = c45904LmA.getBooleanValue(943681134);
                                            int intValue62 = c45904LmA.getIntValue(-2101995259);
                                            ImmutableList immutableListA0e2 = c45904LmA.A0e(EnumC46629MIl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -30457717);
                                            ArrayList arrayListA0y3 = AbstractC22356AkH.A0y(immutableListA0e2);
                                            c4ggA0e = C18N.A0e(immutableListA0e2);
                                            while (c4ggA0e.hasNext()) {
                                            }
                                            ImmutableList immutableListA0d42 = C18N.A0d(arrayListA0y3);
                                            boolean booleanValue82 = c45904LmA.getBooleanValue(-1886955980);
                                            boolean booleanValue92 = c45904LmA.getBooleanValue(810467371);
                                            String strA0t302 = c45904LmA.A0t(-1138585879);
                                            boolean booleanValue102 = c45904LmA.getBooleanValue(681593897);
                                            Lk7 lk7A0w5 = c45904LmA.A0w();
                                            if (lk7A0w5 != null) {
                                            }
                                            Lk7 lk7A0w22 = c45904LmA.A0w();
                                            if (lk7A0w22 != null) {
                                            }
                                            Lk7 lk7A0w32 = c45904LmA.A0w();
                                            if (lk7A0w32 != null) {
                                            }
                                            Lk7 lk7A0w42 = c45904LmA.A0w();
                                            if (lk7A0w42 != null) {
                                            }
                                            if (c45904LmA.A0L(917358966, Lk8.class, -1117148949) != null) {
                                            }
                                            ImmutableList immutableListA0c2 = c45904LmA.A0c(236345884, C45787LkB.class, 1853051936);
                                            ArrayList arrayListA0y22 = AbstractC22356AkH.A0y(immutableListA0c2);
                                            c4ggA0e2 = C18N.A0e(immutableListA0c2);
                                            while (c4ggA0e2.hasNext()) {
                                            }
                                            ImmutableList immutableListA0d62 = C18N.A0d(arrayListA0y22);
                                            HT4 ht4A0J182 = C18N.A0J(lm0, C45796LkK.class, 1752691827, 1000460873);
                                            if (ht4A0J182 == null) {
                                            }
                                            boolean booleanValue112 = lm0.getBooleanValue(20175072);
                                            if (c45804LkSA0w3 == null) {
                                            }
                                            int intValue112 = c45904LmA.getIntValue(423394408);
                                            String strA0t312 = c45904LmA.A0t(469354622);
                                            TreeJNI treeJNIA0L42 = c45904LmA.A0L(-78252307, C45785Lk6.class, -1477771970);
                                            if (treeJNIA0L42 == null) {
                                                boolean booleanValue132 = c45904LmA.getBooleanValue(1973125468);
                                                boolean booleanValue142 = c45904LmA.getBooleanValue(540316697);
                                                ImmutableList immutableListA0R22 = AbstractC93764aE.A0R(c45904LmA, -1130339554);
                                                ImmutableList immutableListA0R32 = AbstractC93764aE.A0R(c45904LmA, 257361733);
                                                ImmutableList immutableListA0d72 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesPassThroughRequestType", 1414843732);
                                                C24750yX.A0C(immutableListA0d72);
                                                ImmutableList immutableListA0d82 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesGenericDialogType", 1063350784);
                                                C24750yX.A0C(immutableListA0d82);
                                                ImmutableList immutableListA0d92 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesGenericDialogType", -1114739261);
                                                C24750yX.A0C(immutableListA0d92);
                                                ImmutableList immutableListA0d102 = c45904LmA.A0d(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesGenericDialogType", 523882266);
                                                C24750yX.A0C(immutableListA0d102);
                                                mj3 = (MJ3) c45904LmA.A0h(MJ3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -669719862);
                                                if (mj3 == null) {
                                                }
                                                c48215Mw4 = new C48215Mw4(uriA04, enumC25981CMb3, (EnumC46636MIs) c45904LmA.A0h(EnumC46636MIs.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1049570100), mj3, c45907LmD, (InterfaceC50615ObV) c45904LmA.A0L(-61106031, C45924LmW.class, -1437979622), c45782Lk3, c45783Lk4, (C45794LkI) c45904LmA.A0L(1199922923, C45794LkI.class, -92499828), null, immutableListA0d102, immutableListA0d42, immutableListA0R22, immutableListA0d62, immutableListA0d92, immutableListCopyOf, immutableListA0d82, immutableListA0R32, immutableListA0d72, immutableListA0R4, immutableSetA08, immutableSetA0822, ECH.A0q(c45904LmA, 1396226347), strA0t23, strA0t312, strA0t302, strA0t24, strA0t27, strA0t26, strA0t28, strA0t25, str8, strA0l2, strDecode, strDecode2, strA0k6, strA0t22, strA0k5, strA0t29, strA0t6, strA0t5, intValue112, intValue7, intValue8, intValue9, intValue10, i2, intValue62, i3, booleanValue132, booleanValue2, z3, booleanValue12, booleanValue102, booleanValue72, c45904LmA.getBooleanValue(581255048), booleanValue, booleanValue52, booleanValue62, booleanValue112, booleanValue142, booleanValue92, booleanValue82);
                                                c47842MpD = c48215Mw4.A0H;
                                                if (c47842MpD != null) {
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if ("HTML5".equals(strA0v5)) {
                                    i2 = 0;
                                } else if ("APERTURE".equals(strA0v5)) {
                                    i2 = 1;
                                } else {
                                    i2 = 2;
                                    if (!"GREDOS".equals(strA0v5)) {
                                    }
                                }
                                uriA04 = null;
                                if (strA0m2 != null) {
                                }
                                if (ht4A0K.A0l() != null) {
                                }
                                C45895Llz c45895LlzA0w62 = lm0.A0w();
                                if (c45895LlzA0w62 != null) {
                                }
                                C45793LkH c45793LkHA0x32 = c45904LmA.A0x();
                                if (c45793LkHA0x32 == null) {
                                }
                                C45793LkH c45793LkHA0x42 = c45904LmA.A0x();
                                if (c45793LkHA0x42 != null) {
                                }
                                HT4 ht4A0J152 = C18N.A0J(ht4A0K, C45784Lk5.class, -124360823, -1266820868);
                                if (ht4A0J152 != null) {
                                }
                                HT4 ht4A0J162 = C18N.A0J(ht4A0K, C45784Lk5.class, -124360823, -1266820868);
                                if (ht4A0J162 == null) {
                                }
                                strA0t5 = c45904LmA.A0t(1129157524);
                                if (strA0t5 != null) {
                                }
                                strA0t6 = c45904LmA.A0t(-1164304410);
                                if (strA0t6 != null) {
                                }
                                C45895Llz c45895LlzA0w72 = lm0.A0w();
                                if (c45895LlzA0w72 != null) {
                                    C45895Llz c45895LlzA0w82 = lm0.A0w();
                                    if (c45895LlzA0w82 != null) {
                                        EnumC25981CMb enumC25981CMb32 = (EnumC25981CMb) EnumHelper.A00(enumC25981CMb2.name(), enumC25981CMb);
                                        strA0t7 = c45904LmA.A0t(-1768818785);
                                        String strDecode3 = "";
                                        String strDecode22 = "";
                                        if (strA0t7 != null) {
                                        }
                                        String strA0t242 = c45904LmA.A0t(567063650);
                                        strA0t8 = c45904LmA.A0t(-737588058);
                                        if (strA0t8 != null) {
                                        }
                                        String strA0t252 = c45904LmA.A0t(1841809690);
                                        strA0t9 = c45904LmA.A0t(-1183847627);
                                        if (strA0t9 != null) {
                                            uriA04 = C0C4.A04(URLDecoder.decode(strA0t9, "UTF-8"));
                                        }
                                        if (ht4A0J13 == null) {
                                        }
                                        ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA0t);
                                        String strA0t262 = c45904LmA.A0t(1734516868);
                                        String strA0t272 = c45904LmA.A0t(275290592);
                                        String strA0t282 = ht4A0K.A0t(1503728696);
                                        String strA0t292 = c45904LmA.A0t(-823445795);
                                        ht4A0J3 = C18N.A0J(c45904LmA, C45788LkC.class, -865041584, 1578673788);
                                        if (ht4A0J3 == null) {
                                        }
                                    }
                                }
                            }
                        }
                        C45895Llz c45895LlzA0w9 = lm0.A0w();
                        if (c45895LlzA0w9 != null && (treeJNIA0L = c45895LlzA0w9.A0L(-2145569371, C45798LkM.class, -1013750451)) != null) {
                            boolA0n = AbstractC22355AkG.A0n(treeJNIA0L, 2017228089);
                            boolA0n2 = AbstractC22355AkG.A0n(treeJNIA0L, 1667966121);
                            boolA0n3 = AbstractC22355AkG.A0n(treeJNIA0L, -161443050);
                        }
                        return new N3O(graphQLTextWithEntities, c48215Mw4, boolA0n, boolA0n2, boolA0n3, strA10, strA102, strA103, str, strA104, strA105, str7, strA10, strA106, strA107, hashSetA0x);
                    }
                }
                return n3o;
        }
    }

    public L7T(Function1 function1, int i) {
        this.f2635$t = i;
        this.A00 = function1;
    }
}

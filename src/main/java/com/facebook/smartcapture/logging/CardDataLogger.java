package com.facebook.smartcapture.logging;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.papaya.store.PapayaStore;
import com.facebook.smartcapture.logging.C0251MC;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC272018e;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50867Og2;
import p000X.AbstractC51808P3q;
import p000X.AbstractC53185Q6b;
import p000X.AbstractC93754aD;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C118685iS;
import p000X.C1Ae;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C54493R8a;
import p000X.ECF;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC90164Io;
import p000X.MPS;
import p000X.RunnableC54923RTc;

/* loaded from: classes10.dex */
public final class CardDataLogger {
    public static final long CARD_EXPIRY_KEY = 200003;
    public static final long CARD_NAME_KEY = 200004;
    public static final long CARD_NUMBER_KEY = 200002;
    public static final String CARD_PAPAYA_STORE_NAME = "FB_CARD_SCANNER_FA";
    public static final long CARD_SESSION_ID_KEY = 200001;
    public static final long DIGIT_OCR_RESULT_KEY = 200008;
    public static final long IS_USER_EDITED_KEY = 200006;
    public static final long MERGED_OCR_RESULT_KEY = 200010;
    public static final long OCR_RESULT_KEY = 200007;
    public static final long PROCESSING_TIME_KEY = 200005;
    public static final long RECORD_ID = 200000;
    public static final long TEXT_OCR_RESULT_KEY = 200009;
    public final C1Ae kinjector;
    public final C273418w papayaUtil$delegate;
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(CardDataLogger.class, "papayaUtil", "getPapayaUtil()Lcom/facebook/smartcapture/federatedanalytics/PapayaUtil;")};
    public static final Companion Companion = new Companion();

    public CardDataLogger(C1Ae c1Ae) {
        C24750yX.A0G(c1Ae, 1);
        this.kinjector = c1Ae;
        this.papayaUtil$delegate = C273318u.A03(c1Ae.A00.A00, 132488);
    }

    private final MPS getPapayaUtil() {
        return (MPS) C273418w.A0D(this.papayaUtil$delegate);
    }

    public final void logFederatedAnalyticsCardData(FbUserSession fbUserSession, FederatedAnalyticsCardData federatedAnalyticsCardData) {
        C24750yX.A0I(fbUserSession, federatedAnalyticsCardData);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        boolean zAc6 = interfaceC90164IoA08.Ac6(C0251MC.android_payment.log_card_scanner_fl_fa);
        long jAxK = interfaceC90164IoA08.AxK(C0251MC.android_payment.ecp_card_data_storage_time_hrs);
        boolean zAc62 = interfaceC90164IoA08.Ac6(C0251MC.android_payment.enable_card_scanner_papaya);
        if (zAc6) {
            if (jAxK > 0) {
                ImmutableMap.Builder builderA15 = ECF.A15();
                ImmutableMap.Builder builderA152 = ECF.A15();
                ImmutableMap.Builder builderA153 = ECF.A15();
                ImmutableMap.Builder builderA154 = ECF.A15();
                ImmutableMap.Builder builderA155 = ECF.A15();
                ImmutableMap.Builder builderA156 = ECF.A15();
                ImmutableMap.Builder builderA157 = ECF.A15();
                String str = federatedAnalyticsCardData.sessionId;
                if (str != null) {
                    AbstractC50865Og0.A1P(builderA154, str, CARD_SESSION_ID_KEY);
                }
                String str2 = federatedAnalyticsCardData.cardNumber;
                if (str2 != null) {
                    AbstractC50865Og0.A1P(builderA154, str2, CARD_NUMBER_KEY);
                }
                String str3 = federatedAnalyticsCardData.expiryDate;
                if (str3 != null) {
                    AbstractC50865Og0.A1P(builderA154, str3, CARD_EXPIRY_KEY);
                }
                String str4 = federatedAnalyticsCardData.name;
                if (str4 != null) {
                    AbstractC50865Og0.A1P(builderA154, str4, CARD_NAME_KEY);
                }
                builderA153.put(Long.valueOf(PROCESSING_TIME_KEY), Long.valueOf(federatedAnalyticsCardData.processingTime));
                builderA153.put(Long.valueOf(IS_USER_EDITED_KEY), Long.valueOf(federatedAnalyticsCardData.isUserEdited ? 1L : 0L));
                String str5 = federatedAnalyticsCardData.ocrResult;
                if (str5 != null) {
                    AbstractC50865Og0.A1P(builderA154, str5, OCR_RESULT_KEY);
                }
                String str6 = federatedAnalyticsCardData.digitOcrResult;
                if (str6 != null) {
                    AbstractC50865Og0.A1P(builderA154, str6, DIGIT_OCR_RESULT_KEY);
                }
                String str7 = federatedAnalyticsCardData.textOcrResult;
                if (str7 != null) {
                    AbstractC50865Og0.A1P(builderA154, str7, TEXT_OCR_RESULT_KEY);
                }
                String str8 = federatedAnalyticsCardData.mergedOcrResult;
                if (str8 != null) {
                    AbstractC50865Og0.A1P(builderA154, str8, MERGED_OCR_RESULT_KEY);
                }
                AbstractC50867Og2.A0z(builderA152, builderA15, builderA153);
                AbstractC50867Og2.A10(builderA154, builderA15, builderA155, builderA156, builderA157);
                AbstractC53185Q6b.A00((PapayaStore) AbstractC93754aD.A0m(this.kinjector, fbUserSession, 148394), AbstractC51808P3q.A00, builderA15.build(), CARD_PAPAYA_STORE_NAME, RECORD_ID, TimeUnit.HOURS.toMillis(jAxK));
                if (zAc62) {
                    InterfaceC76673fl interfaceC76673fl = getPapayaUtil().A00.A00.A00;
                    C118685iS c118685iS = (C118685iS) C1C7.A03(interfaceC76673fl, fbUserSession, 49718);
                    c118685iS.A03.execute(new RunnableC54923RTc((C54493R8a) AbstractC272018e.A09(interfaceC76673fl, 148419), c118685iS, new SettableFuture()));
                }
            }
        }
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}

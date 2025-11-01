package com.facebook.messenger.plugins.scamdetectionplugin;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messenger.mcp.sessionedcontext.MessengerSessionedMCPContext;
import com.facebook.messenger.plugins.scamdetectionplugin.ScamDetectionPluginCallbacks;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.AccountSession;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.messenger.odiemessageprovider.ODIEMessageProviderModelsMCFBridgejniDispatcher;
import com.messenger.odiescamusecase.ODIEScamUseCaseModelsMCFBridgejniDispatcher;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC18130li;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC47202MeB;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CQ;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C118595iC;
import p000X.C168547uP;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C22550AnU;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C37781kC;
import p000X.C46107LqW;
import p000X.C46965MYk;
import p000X.C47247Meu;
import p000X.C47783MoB;
import p000X.C49659Nst;
import p000X.InterfaceC09350Kg;
import p000X.MEQ;
import p000X.MER;
import p000X.N26;
import p000X.Nt4;
import p000X.NtQ;
import p000X.NtS;
import p000X.NtU;
import p000X.NtW;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ScamDetectionPluginPostmailbox extends Postmailbox {
    public static final C47247Meu Companion = new C47247Meu();
    public static final String TAG = "ScamDetectionPluginPostmailbox";
    public final C118595iC aiMobileConfigs;
    public volatile N26 scamDetectionUseCaseManager;
    public final MessengerSessionedMCPContext sessionedAppContext;

    @DebugMetadata(m488c = "com.facebook.messenger.plugins.scamdetectionplugin.ScamDetectionPluginPostmailbox$ScamDetectionPlugin_ODIEScamPredictionPredict$1", m489f = "ScamDetectionPluginPostmailbox.kt", i = {}, m490l = {77}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.messenger.plugins.scamdetectionplugin.ScamDetectionPluginPostmailbox$ScamDetectionPlugin_ODIEScamPredictionPredict$1 */
    public final class C01841 extends C0NU implements Function2 {
        public final /* synthetic */ ScamDetectionPluginCallbacks.ODIEScamPredictionCallback $completionHandler;
        public final /* synthetic */ long $otherUserPk;
        public final /* synthetic */ String $text;
        public final /* synthetic */ long $threadPk;
        public int label;
        public final /* synthetic */ ScamDetectionPluginPostmailbox this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01841(ScamDetectionPluginCallbacks.ODIEScamPredictionCallback oDIEScamPredictionCallback, ScamDetectionPluginPostmailbox scamDetectionPluginPostmailbox, String str, InterfaceC09350Kg interfaceC09350Kg, long j, long j2) {
            super(2, interfaceC09350Kg);
            this.this$0 = scamDetectionPluginPostmailbox;
            this.$text = str;
            this.$completionHandler = oDIEScamPredictionCallback;
            this.$threadPk = j;
            this.$otherUserPk = j2;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return new C01841(this.$completionHandler, this.this$0, this.$text, interfaceC09350Kg, this.$threadPk, this.$otherUserPk);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C01841) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            Object oDINApiResult = obj;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            try {
                if (i == 0) {
                    C0AX.A01(obj);
                    if (this.this$0.scamDetectionUseCaseManager == null) {
                        this.this$0.initializeScamDetection();
                    }
                    ScamDetectionPluginPostmailbox scamDetectionPluginPostmailbox = this.this$0;
                    String str = this.$text;
                    this.label = 1;
                    oDINApiResult = scamDetectionPluginPostmailbox.getODINApiResult(str, this);
                    if (oDINApiResult == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                Number number = (Number) oDINApiResult;
                if (number != null) {
                    this.this$0.processPredictionResult(number, this.$threadPk, this.$otherUserPk);
                }
                this.$completionHandler.run(number);
            } catch (Exception e) {
                C18960nH.A0H(ScamDetectionPluginPostmailbox.TAG, "Error in scam prediction", e);
                this.$completionHandler.run(null);
            }
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScamDetectionPluginPostmailbox(AccountSession accountSession, MessengerSessionedMCPContext messengerSessionedMCPContext) {
        super(accountSession, messengerSessionedMCPContext);
        C18P.A1I(accountSession, messengerSessionedMCPContext);
        this.sessionedAppContext = messengerSessionedMCPContext;
        this.aiMobileConfigs = (C118595iC) C272118f.A01(68360);
    }

    private final String getConcatenatedConversationText(MER mer) {
        boolean zA1X = C18N.A1X(C1CO.A05(this.sessionedAppContext.fbUserSession), 72342852881163466L);
        try {
            int iODIEScamPredictionContextGetMessageCountNative = ODIEScamUseCaseModelsMCFBridgejniDispatcher.ODIEScamPredictionContextGetMessageCountNative(mer);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            for (int i = 0; i < iODIEScamPredictionContextGetMessageCountNative; i++) {
                String strODIEScamPredictionContextGetStringAtIndexNative = ODIEScamUseCaseModelsMCFBridgejniDispatcher.ODIEScamPredictionContextGetStringAtIndexNative(mer, i);
                boolean zODIEScamPredictionContextIsSentByViewerAtIndexNative = ODIEScamUseCaseModelsMCFBridgejniDispatcher.ODIEScamPredictionContextIsSentByViewerAtIndexNative(mer, i);
                if (strODIEScamPredictionContextGetStringAtIndexNative != null) {
                    if (zA1X) {
                        if (zODIEScamPredictionContextIsSentByViewerAtIndexNative) {
                            sbA0k.append("[reporter] ");
                        } else {
                            sbA0k.append("[responsible] ");
                        }
                    }
                    sbA0k.append(strODIEScamPredictionContextGetStringAtIndexNative);
                    sbA0k.append(". ");
                    C0CQ.A02(strODIEScamPredictionContextGetStringAtIndexNative, 50);
                }
            }
            return AbstractC18130li.A0B(C24750yX.A03(sbA0k)).toString();
        } catch (Exception e) {
            C18960nH.A0H(TAG, "Error processing conversation context", e);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getODINApiResult(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(7, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 7);
            }
        }
        Object objPredictScamScoreAsync = c23000AvB.A01;
        Object obj = C0AY.A02;
        int i2 = c23000AvB.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objPredictScamScoreAsync);
                N26 n26 = this.scamDetectionUseCaseManager;
                if (n26 == null) {
                    C18960nH.A0E(TAG, "Scam detection use case manager is null after initialization");
                    return null;
                }
                c23000AvB.A00 = 1;
                objPredictScamScoreAsync = predictScamScoreAsync(n26, str, c23000AvB);
                if (objPredictScamScoreAsync == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objPredictScamScoreAsync);
            }
            C46107LqW c46107LqW = (C46107LqW) objPredictScamScoreAsync;
            return new Double(c46107LqW != null ? ((Number) c46107LqW.A00).doubleValue() : 0.0d);
        } catch (Exception e) {
            C18960nH.A0H(TAG, "Error getting ODIN API result", e);
            return null;
        }
    }

    public final void initializeScamDetection() throws Exception {
        try {
            if (this.scamDetectionUseCaseManager == null) {
                try {
                    FbUserSession fbUserSession = this.sessionedAppContext.fbUserSession;
                    C24750yX.A0G(fbUserSession, 1);
                    NtU ntU = new NtU();
                    ntU.A00 = fbUserSession;
                    NtW ntW = new NtW();
                    ntW.A00 = fbUserSession;
                    ntW.A01 = C1CO.A03();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ntU.A03 = ntW;
                    Nt4 nt4 = new Nt4();
                    nt4.A00 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ntU.A02 = nt4;
                    NtQ ntQ = new NtQ();
                    ntQ.A00 = fbUserSession;
                    NtS ntS = new NtS();
                    ntS.A00 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ntQ.A01 = ntS;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C46965MYk c46965MYk = new C46965MYk();
                    c46965MYk.A00 = ntQ;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ntU.A04 = c46965MYk;
                    ntU.A01 = AbstractC29061Hl.A02(fbUserSession, 83268);
                    QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                    if (qPLInstance == null) {
                        throw AnonymousClass001.A0O();
                    }
                    ntU.A05 = qPLInstance;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    N26 n26 = new N26();
                    n26.A00 = ntU;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    n26.A01();
                    this.scamDetectionUseCaseManager = n26;
                } catch (Exception e) {
                    C18960nH.A0H(TAG, "Error initializing scam detection use case manager", e);
                    throw e;
                }
            }
        } catch (Exception e2) {
            C18960nH.A0H(TAG, "Error during scam detection initialization", e2);
        }
    }

    public final Object predictScamScoreAsync(N26 n26, String str, InterfaceC09350Kg interfaceC09350Kg) {
        return AbstractC42681u7.A00(interfaceC09350Kg, AbstractC22353AkE.A14(), new C22550AnU(n26, str, null, 41));
    }

    public final void processPredictionResult(Number number, long j, long j2) {
        FbUserSession fbUserSession = this.sessionedAppContext.fbUserSession;
        boolean zA1S = C18O.A1S((number.doubleValue() > ((MobileConfigUnsafeContext) AbstractC93734aB.A0o(fbUserSession, 0)).AkJ(73187277811089719L) ? 1 : (number.doubleValue() == ((MobileConfigUnsafeContext) AbstractC93734aB.A0o(fbUserSession, 0)).AkJ(73187277811089719L) ? 0 : -1)));
        C47783MoB c47783MoB = (C47783MoB) AbstractC272018e.A05(132720);
        if (zA1S) {
            C0M4 c0m4 = c47783MoB.A00.A00;
            if (((C168547uP) c0m4.get()).A04(fbUserSession, false)) {
                C168547uP c168547uP = (C168547uP) c0m4.get();
                if (c168547uP.A01(fbUserSession) == C0RG.A00) {
                    c168547uP.A02(fbUserSession, C0RG.A01);
                }
                ((C37781kC) C1C7.A05(fbUserSession, 65700)).A0M(C49659Nst.A00, Long.valueOf(j), "proactive_warning_negative", AbstractC47202MeB.A00(C0RG.A0u), 2, j2);
            }
        }
    }

    @Override // com.facebook.messenger.plugins.scamdetectionplugin.Postmailbox
    public void ScamDetectionPlugin_ODIEScamPredictionPredict(MEQ meq, MER mer, ScamDetectionPluginCallbacks.ODIEScamPredictionCallback oDIEScamPredictionCallback) {
        AbstractC93764aE.A13(meq, mer, oDIEScamPredictionCallback);
        String concatenatedConversationText = getConcatenatedConversationText(mer);
        long jODIEMessageGetClientThreadPkNative = ODIEMessageProviderModelsMCFBridgejniDispatcher.ODIEMessageGetClientThreadPkNative(meq);
        long jODIEMessageGetOtherUserPkNative = ODIEMessageProviderModelsMCFBridgejniDispatcher.ODIEMessageGetOtherUserPkNative(meq);
        AbstractC42681u7.A02(null, null, new C01841(oDIEScamPredictionCallback, this, concatenatedConversationText, null, jODIEMessageGetClientThreadPkNative, jODIEMessageGetOtherUserPkNative), AbstractC93754aD.A10(), 3);
    }
}

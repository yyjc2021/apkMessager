package p000X;

import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class T8L {
    public static Integer A00;

    public static final void A00(MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession, FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLogger, AnonymousClass473 anonymousClass473, CQB cqb, CZ8 cz8, int i, boolean z) {
        C06E c06e;
        String str;
        TurnMetaData turnMetaData;
        String str2;
        A00 = Integer.valueOf(i);
        C142196ky c142196ky = TRe.A00;
        C24750yX.A0G(c142196ky, 1);
        HashMap mapA0w = AnonymousClass001.A0w();
        String str3 = null;
        C142236l4 c142236l4 = new C142236l4(null, PeX.A03, c142196ky, EnumC142226l3.A05, EnumC142216l2.A02, C0RG.A0C, AbstractC50863Ofy.A15(), i, true, false, false);
        AbstractC56274RzQ abstractC56274RzQ = (AbstractC56274RzQ) AbstractC36439HSu.A0o(anonymousClass473, ST2.class, U26.A00);
        LightweightQuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null) {
            qPLInstance = new AnonymousClass053();
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C56716SSz c56716SSz = new C56716SSz(qPLInstance, abstractC56274RzQ, anonymousClass473, mapA0w, 88, false);
        c56716SSz.A01 = c142236l4;
        c56716SSz.A00 = abstractC56274RzQ;
        c56716SSz.A02 = anonymousClass473;
        c56716SSz.A03 = atomicBoolean;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c56716SSz.onStartFlow(null);
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 != null && (str2 = c80113nmA00.A04) != null) {
            c56716SSz.annotateLocalCallId(str2);
        }
        MetaAiVoiceState metaAiVoiceState = cz8.A01;
        if (metaAiVoiceState != null && (turnMetaData = metaAiVoiceState.turnMetaData) != null) {
            str3 = turnMetaData.turnUuid;
        }
        c56716SSz.annotateTurnId(str3);
        c56716SSz.markerPointVoiceSessionStatus(cqb);
        if (metaAiRsysSdkRealTimeSession != null && (c06e = metaAiRsysSdkRealTimeSession.A0I) != null) {
            if (!c06e.isEmpty() && (str = (String) ((C03R) c06e.A0R()).first) != null) {
                c56716SSz.annotateLastContextToken(str);
            }
            c56716SSz.annotateContextTokenList(c06e);
        }
        if (z) {
            c56716SSz.markerPointFirstResponseReceived();
        } else if (fOAMessagingAiVoiceLogger != null && fOAMessagingAiVoiceLogger.isFirstUserPrompt()) {
            fOAMessagingAiVoiceLogger.setIsFirstUserPrompt(false);
            c56716SSz.annotateIsFirstUserPrompt();
        }
        c56716SSz.annotateIsProactivePrompt(z);
    }
}

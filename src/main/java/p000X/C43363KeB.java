package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.plugins.floatingpill.eventhandler.peoplesummary.PeopleSummaryFloatingPillEventHandler;
import com.meta.metaai.messaging.peoplesummary.model.PeopleSummaryParams;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.KeB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43363KeB extends C0RQ implements Function0 {
    public final /* synthetic */ String $contactId;
    public final /* synthetic */ long $summaryLastSeenTimestampInSec;
    public final /* synthetic */ PeopleSummaryFloatingPillEventHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43363KeB(PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler, String str, long j) {
        super(0);
        this.this$0 = peopleSummaryFloatingPillEventHandler;
        this.$contactId = str;
        this.$summaryLastSeenTimestampInSec = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        PeopleSummaryFloatingPillEventHandler peopleSummaryFloatingPillEventHandler = this.this$0;
        Context context = peopleSummaryFloatingPillEventHandler.A02;
        FbUserSession fbUserSession = peopleSummaryFloatingPillEventHandler.A03;
        String str = this.$contactId;
        long j = this.$summaryLastSeenTimestampInSec;
        C24750yX.A0G(str, 1);
        PeopleSummaryParams peopleSummaryParams = new PeopleSummaryParams();
        peopleSummaryParams.A02 = str;
        peopleSummaryParams.A00 = j;
        peopleSummaryParams.A01 = C0RG.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C39661Isp c39661Isp = new C39661Isp(fbUserSession, C0RG.A00, 16);
        c39661Isp.A00 = fbUserSession;
        c39661Isp.A01 = peopleSummaryParams;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC41147Jcw.A01(context, null, null, null, c39661Isp, "PEOPLE_SUMMARY_IMPLEMENTATION", true);
        return C0Es.A00;
    }
}

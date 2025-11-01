package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.rtc.launch.CallStartOutcome;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKB extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ String $interactionId;
    public final /* synthetic */ boolean $isVideoCall;
    public final /* synthetic */ String $localCallId;
    public final /* synthetic */ C32192F4r this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKB(Context context, FbUserSession fbUserSession, C32192F4r c32192F4r, String str, String str2, boolean z) {
        super(1);
        this.this$0 = c32192F4r;
        this.$context = context;
        this.$isVideoCall = z;
        this.$interactionId = str;
        this.$fbUserSession = fbUserSession;
        this.$localCallId = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ImmutableList immutableListA01;
        ThreadSummary threadSummary = (ThreadSummary) obj;
        if (threadSummary == null || !threadSummary.A29 || (immutableListA01 = C5T5.A01(threadSummary)) == null) {
            return new C1FJ(new CallStartOutcome(C8BI.A02, "ThreadSummaryNotCallable"));
        }
        C32192F4r c32192F4r = this.this$0;
        return C32192F4r.A00(this.$context, this.$fbUserSession, AbstractC22352AkD.A0b(threadSummary), c32192F4r, immutableListA01, this.$interactionId, this.$localCallId, this.$isVideoCall);
    }
}

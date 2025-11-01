package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class AXK extends C0RQ implements Function0 {
    public final /* synthetic */ WeakReference $contextRef;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ WeakReference $fragmentManagerRef;
    public final /* synthetic */ InterfaceC22079AfF $metaAiThreadSummaryLauncher;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ Integer $unreadMessageCount;
    public final /* synthetic */ Long $unreadTimestampMs;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AXK(FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22079AfF interfaceC22079AfF, Integer num, Long l, WeakReference weakReference, WeakReference weakReference2) {
        super(0);
        this.$fragmentManagerRef = weakReference;
        this.$contextRef = weakReference2;
        this.$metaAiThreadSummaryLauncher = interfaceC22079AfF;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$unreadTimestampMs = l;
        this.$unreadMessageCount = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C0X0 c0x0 = (C0X0) this.$fragmentManagerRef.get();
        Context context = (Context) this.$contextRef.get();
        if (c0x0 != null && context != null) {
            InterfaceC22079AfF interfaceC22079AfF = this.$metaAiThreadSummaryLauncher;
            FbUserSession fbUserSession = this.$fbUserSession;
            ThreadKey threadKey = this.$threadKey;
            long jLongValue = this.$unreadTimestampMs.longValue();
            interfaceC22079AfF.D9Q(context, c0x0, fbUserSession, threadKey, C170447xc.A03, this.$unreadMessageCount.intValue(), jLongValue);
        }
        return C0Es.A00;
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.7sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167697sx extends C0RQ implements Function0 {
    public final /* synthetic */ BTI $aiLookupSpanRendererConfig;
    public final /* synthetic */ boolean $aiTaskCheckForBotResponse;
    public final /* synthetic */ Function1 $enableAiLookupRender;
    public final /* synthetic */ Function1 $enableAiTaskRender;
    public final /* synthetic */ C0K4 $remindersEntitySpanClickHandler;
    public final /* synthetic */ C140626hx $this_inlineEntityFeature;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ C0K4 $threadSurfingClickHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C167697sx(BTI bti, ThreadKey threadKey, C140626hx c140626hx, C0K4 c0k4, C0K4 c0k42, Function1 function1, Function1 function12, boolean z) {
        super(0);
        this.$this_inlineEntityFeature = c140626hx;
        this.$threadSurfingClickHandler = c0k4;
        this.$remindersEntitySpanClickHandler = c0k42;
        this.$threadKey = threadKey;
        this.$aiTaskCheckForBotResponse = z;
        this.$enableAiLookupRender = function1;
        this.$enableAiTaskRender = function12;
        this.$aiLookupSpanRendererConfig = bti;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C140626hx c140626hx = this.$this_inlineEntityFeature;
        InterfaceC22349AkA interfaceC22349AkA = (InterfaceC22349AkA) c140626hx.A07;
        Context contextAZ5 = interfaceC22349AkA.AZ5();
        C62082rd c62082rdAo0 = interfaceC22349AkA.Ao0();
        C6BA c6baBMt = c140626hx.BMt();
        InterfaceC22348Ak9 interfaceC22348Ak9Af7 = c140626hx.Af7();
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
        C0K4 c0k4 = this.$threadSurfingClickHandler;
        C27285Cry c27285Cry = c0k4 != null ? (C27285Cry) c0k4.getValue() : null;
        C0K4 c0k42 = this.$remindersEntitySpanClickHandler;
        C27284Crx c27284Crx = c0k42 != null ? (C27284Crx) c0k42.getValue() : null;
        ThreadKey threadKey = this.$threadKey;
        boolean z = this.$aiTaskCheckForBotResponse;
        Function1 function1 = this.$enableAiLookupRender;
        Function1 function12 = this.$enableAiTaskRender;
        BTI bti = this.$aiLookupSpanRendererConfig;
        C18Q.A0J(1, contextAZ5, c62082rdAo0, c6baBMt, threadKey);
        AbstractC93754aD.A1M(interfaceC22348Ak9Af7, fbUserSessionAo4);
        AbstractC165637oT.A1O(function1, function12);
        C9X3 c9x3 = new C9X3();
        c9x3.A00 = contextAZ5;
        c9x3.A01 = c62082rdAo0;
        c9x3.A07 = c6baBMt;
        c9x3.A04 = threadKey;
        c9x3.A08 = interfaceC22348Ak9Af7;
        c9x3.A02 = fbUserSessionAo4;
        c9x3.A0B = z;
        c9x3.A09 = function1;
        c9x3.A0A = function12;
        c9x3.A03 = bti;
        c9x3.A06 = c27285Cry;
        c9x3.A05 = c27284Crx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9x3;
    }
}

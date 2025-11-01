package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.threadlist.plugins.core.clickhandler.DefaultThreadListClickHandler;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6kr */
/* loaded from: classes4.dex */
public final class C142126kr extends C0RQ implements Function0 {
    public final /* synthetic */ CallerContext $callerContext;
    public final /* synthetic */ C0X0 $fragmentManager;
    public final /* synthetic */ String $moduleName;
    public final /* synthetic */ DefaultThreadListClickHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C142126kr(C0X0 c0x0, CallerContext callerContext, DefaultThreadListClickHandler defaultThreadListClickHandler, String str) {
        super(0);
        this.this$0 = defaultThreadListClickHandler;
        this.$callerContext = callerContext;
        this.$moduleName = str;
        this.$fragmentManager = c0x0;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C4M7 c4m7 = (C4M7) this.this$0.A08.A00.get();
        CallerContext callerContext = this.$callerContext;
        String str = this.$moduleName;
        DefaultThreadListClickHandler defaultThreadListClickHandler = this.this$0;
        return c4m7.A02(defaultThreadListClickHandler.A00, defaultThreadListClickHandler.A01, this.$fragmentManager, defaultThreadListClickHandler.A02, callerContext, str);
    }
}

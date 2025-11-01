package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.8kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C183588kU extends C0RQ implements Function0 {
    public final /* synthetic */ Runnable $animationRunnable;
    public final /* synthetic */ C2JG $animationTransitionCount;
    public final /* synthetic */ int $animationTransitionCountValue;
    public final /* synthetic */ String $businessChatSubtitle;
    public final /* synthetic */ C4C8 $handler;
    public final /* synthetic */ C2JG $subtitle;
    public final /* synthetic */ C183328jv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C183588kU(C4C8 c4c8, C2JG c2jg, C2JG c2jg2, C183328jv c183328jv, Runnable runnable, String str, int i) {
        super(0);
        this.this$0 = c183328jv;
        this.$subtitle = c2jg;
        this.$animationTransitionCount = c2jg2;
        this.$handler = c4c8;
        this.$animationRunnable = runnable;
        this.$animationTransitionCountValue = i;
        this.$businessChatSubtitle = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        C183328jv c183328jv = this.this$0;
        if (c183328jv.A02 && (str = c183328jv.A00) != null && str.length() != 0) {
            this.$subtitle.A05(new C29716Dx9(c183328jv, this.$businessChatSubtitle, this.$animationTransitionCountValue, 1));
            if (AbstractC165627oS.A08(this.$animationTransitionCount) < 6) {
                this.$handler.Cht(this.$animationRunnable, 4000L);
            }
        }
        return new C2JO(new C22408Al8(24, this.$animationRunnable, this.$handler));
    }
}

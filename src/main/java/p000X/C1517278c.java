package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.78c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1517278c extends C0RQ implements Function1 {
    public final /* synthetic */ BTI $aiLookupSpanRendererConfig;
    public final /* synthetic */ boolean $aiTaskCheckForBotResponse;
    public final /* synthetic */ Function1 $enableAiLookupRender;
    public final /* synthetic */ Function1 $enableAiTaskRender;
    public final /* synthetic */ C0K4 $remindersEntitySpanClickHandler;
    public final /* synthetic */ C140626hx $this_inlineEntityFeature;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ C0K4 $threadSurfingClickHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1517278c(BTI bti, ThreadKey threadKey, C140626hx c140626hx, C0K4 c0k4, C0K4 c0k42, Function1 function1, Function1 function12, boolean z) {
        super(1);
        this.$this_inlineEntityFeature = c140626hx;
        this.$threadSurfingClickHandler = c0k4;
        this.$remindersEntitySpanClickHandler = c0k42;
        this.$threadKey = threadKey;
        this.$aiTaskCheckForBotResponse = z;
        this.$enableAiLookupRender = function1;
        this.$enableAiTaskRender = function12;
        this.$aiLookupSpanRendererConfig = bti;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        List list = (List) obj;
        C24750yX.A0G(list, 0);
        C167687sw c167687sw = new C167687sw();
        C140626hx c140626hx = this.$this_inlineEntityFeature;
        C0K4 c0k4 = this.$threadSurfingClickHandler;
        C0K4 c0k42 = this.$remindersEntitySpanClickHandler;
        ThreadKey threadKey = this.$threadKey;
        boolean z = this.$aiTaskCheckForBotResponse;
        list.add(C186848qi.A03(c167687sw, new C167697sx(this.$aiLookupSpanRendererConfig, threadKey, c140626hx, c0k4, c0k42, this.$enableAiLookupRender, this.$enableAiTaskRender, z)));
        return C0Es.A00;
    }
}

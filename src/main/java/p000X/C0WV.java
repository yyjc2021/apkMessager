package p000X;

import android.view.ViewGroup;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0WV */
/* loaded from: classes.dex */
public final class C0WV extends C0RQ implements Function0 {
    public final /* synthetic */ ViewGroup $container;
    public final /* synthetic */ Object $mergedTransition;
    public final /* synthetic */ C11860Wa this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WV(ViewGroup viewGroup, C11860Wa c11860Wa, Object obj) {
        super(0);
        this.this$0 = c11860Wa;
        this.$container = viewGroup;
        this.$mergedTransition = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        this.this$0.A02.A0H(this.$container, this.$mergedTransition);
        return C0Es.A00;
    }
}

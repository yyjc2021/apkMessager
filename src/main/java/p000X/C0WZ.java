package p000X;

import android.view.ViewGroup;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0WZ */
/* loaded from: classes.dex */
public final class C0WZ extends C0RQ implements Function0 {
    public final /* synthetic */ ViewGroup $container;
    public final /* synthetic */ Object $mergedTransition;
    public final /* synthetic */ C03G $seekCancelLambda;
    public final /* synthetic */ C11860Wa this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WZ(ViewGroup viewGroup, C11860Wa c11860Wa, Object obj, C03G c03g) {
        super(0);
        this.this$0 = c11860Wa;
        this.$container = viewGroup;
        this.$mergedTransition = obj;
        this.$seekCancelLambda = c03g;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        C11860Wa c11860Wa = this.this$0;
        c11860Wa.A00 = c11860Wa.A02.A03(this.$container, this.$mergedTransition);
        C11860Wa c11860Wa2 = this.this$0;
        boolean zA1S = AnonymousClass001.A1S(c11860Wa2.A00);
        Object obj = this.$mergedTransition;
        ViewGroup viewGroup = this.$container;
        if (zA1S) {
            this.$seekCancelLambda.element = new C0WY(viewGroup, c11860Wa2, obj);
            return C0Es.A00;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unable to start transition ");
        sbA0k.append(obj);
        sbA0k.append(" for container ");
        sbA0k.append(viewGroup);
        throw AnonymousClass001.A0P(AnonymousClass001.A0g(sbA0k, '.'));
    }
}

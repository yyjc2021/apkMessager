package p000X;

import android.os.Handler;
import kotlin.jvm.functions.Function1;

/* renamed from: X.62A */
/* loaded from: classes4.dex */
public final class C62A extends C0RQ implements Function1 {
    public final /* synthetic */ C1075453g $growAnimator;
    public final /* synthetic */ C1075453g $growAnimatorRunnable;
    public final /* synthetic */ C1075453g $springAnimation;
    public final /* synthetic */ C1075453g $startAnimatorRunnable;
    public final /* synthetic */ Handler $uiHandler;
    public final /* synthetic */ AnonymousClass625 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C62A(Handler handler, C1075453g c1075453g, C1075453g c1075453g2, C1075453g c1075453g3, C1075453g c1075453g4, AnonymousClass625 anonymousClass625) {
        super(1);
        this.this$0 = anonymousClass625;
        this.$uiHandler = handler;
        this.$startAnimatorRunnable = c1075453g;
        this.$growAnimatorRunnable = c1075453g2;
        this.$growAnimator = c1075453g3;
        this.$springAnimation = c1075453g4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass625.A05(this.$uiHandler, this.$startAnimatorRunnable, this.$growAnimatorRunnable, this.$growAnimator, this.$springAnimation);
        return C0Es.A00;
    }
}

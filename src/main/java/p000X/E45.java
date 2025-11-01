package p000X;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* loaded from: classes6.dex */
public final class E45 extends C0RQ implements Function2 {
    public final /* synthetic */ boolean $disableReactionTrayReset;
    public final /* synthetic */ boolean $enableAnimatedReactions;
    public final /* synthetic */ JLD $eventsController;
    public final /* synthetic */ C24748Bkn this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E45(JLD jld, C24748Bkn c24748Bkn, boolean z, boolean z2) {
        super(2);
        this.this$0 = c24748Bkn;
        this.$enableAnimatedReactions = z;
        this.$disableReactionTrayReset = z2;
        this.$eventsController = jld;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C37313HnJ c37313HnJ;
        String str = (String) obj;
        View view = (View) obj2;
        C18O.A1K(str, 0, view);
        C24748Bkn c24748Bkn = this.this$0;
        EB0 eb0 = c24748Bkn.A04;
        if (eb0 != null) {
            eb0.CNw(view, c24748Bkn.A02, str);
        }
        if (this.$enableAnimatedReactions && !this.$disableReactionTrayReset && (c37313HnJ = this.$eventsController.A00) != null) {
            c37313HnJ.smoothScrollTo(0, 0);
        }
        return C0Es.A00;
    }
}

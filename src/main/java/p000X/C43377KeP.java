package p000X;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeP, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43377KeP extends C0RQ implements Function0 {
    public final /* synthetic */ Drawable $currentBackground;
    public final /* synthetic */ float $currentElevation;
    public final /* synthetic */ float $currentTranslation;
    public final /* synthetic */ View $view;
    public final /* synthetic */ C37006Hgv this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43377KeP(Drawable drawable, View view, C37006Hgv c37006Hgv, float f, float f2) {
        super(0);
        this.this$0 = c37006Hgv;
        this.$view = view;
        this.$currentElevation = f;
        this.$currentTranslation = f2;
        this.$currentBackground = drawable;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ArrayList<Animator.AnimatorListener> listeners = this.this$0.getListeners();
        if (listeners != null) {
            List listA0m = AbstractC12100Xa.A0m(listeners);
            C37006Hgv c37006Hgv = this.this$0;
            Iterator it = listA0m.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationEnd(c37006Hgv);
            }
        }
        View view = this.$view;
        if (view != null) {
            view.post(new KXK(this.$currentBackground, view, this.$currentElevation, this.$currentTranslation));
        }
        return C0Es.A00;
    }
}

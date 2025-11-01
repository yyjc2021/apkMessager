package p000X;

import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0WY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0WY extends C0RQ implements Function0 {
    public final /* synthetic */ ViewGroup $container;
    public final /* synthetic */ Object $mergedTransition;
    public final /* synthetic */ C11860Wa this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WY(ViewGroup viewGroup, C11860Wa c11860Wa, Object obj) {
        super(0);
        this.this$0 = c11860Wa;
        this.$mergedTransition = obj;
        this.$container = viewGroup;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws Throwable {
        List list = this.this$0.A03;
        if ((list instanceof Collection) && list.isEmpty()) {
            C11860Wa c11860Wa = this.this$0;
            C0XI c0xi = c11860Wa.A02;
            Object obj = c11860Wa.A00;
            C24750yX.A0F(obj);
            final C11860Wa c11860Wa2 = this.this$0;
            final ViewGroup viewGroup = this.$container;
            c0xi.A07(new Runnable() { // from class: X.0WW
                public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$onStart$4$2$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C0WY.A00(viewGroup, c11860Wa2);
                }
            }, obj);
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((C0WK) it.next()).A00.A05) {
                    C0TY c0ty = new C0TY();
                    C11860Wa c11860Wa3 = this.this$0;
                    C0XI c0xi2 = c11860Wa3.A02;
                    c11860Wa3.A03.get(0);
                    Object obj2 = this.$mergedTransition;
                    final C11860Wa c11860Wa4 = this.this$0;
                    c0xi2.A0I(c0ty, obj2, new Runnable() { // from class: X.0WX
                        public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$onStart$4$2$$ExternalSyntheticLambda1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C11860Wa c11860Wa5 = c11860Wa4;
                            C24750yX.A0G(c11860Wa5, 0);
                            Iterator it2 = c11860Wa5.A03.iterator();
                            while (it2.hasNext()) {
                                ((C0WK) it2.next()).A00.A04(c11860Wa5);
                            }
                        }
                    });
                    c0ty.A00();
                    break;
                }
            }
            C11860Wa c11860Wa5 = this.this$0;
            C0XI c0xi3 = c11860Wa5.A02;
            Object obj3 = c11860Wa5.A00;
            C24750yX.A0F(obj3);
            final C11860Wa c11860Wa22 = this.this$0;
            final ViewGroup viewGroup2 = this.$container;
            c0xi3.A07(new Runnable() { // from class: X.0WW
                public static final String __redex_internal_original_name = "DefaultSpecialEffectsController$TransitionEffect$onStart$4$2$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C0WY.A00(viewGroup2, c11860Wa22);
                }
            }, obj3);
        }
        return C0Es.A00;
    }

    public static final void A00(ViewGroup viewGroup, C11860Wa c11860Wa) {
        C24750yX.A0I(c11860Wa, viewGroup);
        Iterator it = c11860Wa.A03.iterator();
        while (it.hasNext()) {
            C07590Bm c07590Bm = ((C0WK) it.next()).A00;
            View view = c07590Bm.A00().getView();
            if (view != null) {
                AbstractC07630Bq.A00(view, viewGroup, c07590Bm.A00);
            }
        }
    }
}

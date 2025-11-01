package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AbH */
/* loaded from: classes5.dex */
public final class C21842AbH extends C0RQ implements Function2 {
    public final /* synthetic */ Function1 $onItemClick;
    public final /* synthetic */ Function2 $onItemFeedbackMenuClick;
    public final /* synthetic */ Function1 $onItemLongClick;
    public final /* synthetic */ boolean $showContextualFeedbackMenuOption;
    public final /* synthetic */ boolean $showWWAIFeedbackMenuOption;
    public final /* synthetic */ C25175Brg this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21842AbH(C25175Brg c25175Brg, Function1 function1, Function1 function12, Function2 function2, boolean z, boolean z2) {
        super(2);
        this.this$0 = c25175Brg;
        this.$onItemClick = function1;
        this.$onItemLongClick = function12;
        this.$onItemFeedbackMenuClick = function2;
        this.$showContextualFeedbackMenuOption = z;
        this.$showWWAIFeedbackMenuOption = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        String str = (String) obj2;
        C24750yX.A0G(str, 1);
        C25175Brg c25175Brg = this.this$0;
        MigColorScheme migColorScheme = c25175Brg.A05;
        Function1 function1 = this.$onItemClick;
        Function1 function12 = this.$onItemLongClick;
        Function2 function2 = this.$onItemFeedbackMenuClick;
        boolean z = !c25175Brg.A04.A08.A15() && (this.$showContextualFeedbackMenuOption || this.$showWWAIFeedbackMenuOption);
        AbstractC93764aE.A0k(2, migColorScheme, function1, function12);
        C24750yX.A0G(function2, 5);
        C195809Lb c195809Lb = new C195809Lb();
        c195809Lb.A01 = str;
        c195809Lb.A00 = migColorScheme;
        c195809Lb.A02 = function1;
        c195809Lb.A03 = function12;
        c195809Lb.A04 = function2;
        c195809Lb.A05 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195809Lb;
    }
}

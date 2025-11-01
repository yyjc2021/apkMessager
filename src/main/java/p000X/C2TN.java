package p000X;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2TN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2TN extends C0RQ implements Function2 {
    public final /* synthetic */ Function0 $onRefresh;
    public final /* synthetic */ List $onScrollListeners;
    public final /* synthetic */ C873844v $recyclerEventsController;
    public final /* synthetic */ C52202Sz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2TN(C52202Sz c52202Sz, C873844v c873844v, List list, Function0 function0) {
        super(2);
        this.this$0 = c52202Sz;
        this.$onRefresh = function0;
        this.$onScrollListeners = list;
        this.$recyclerEventsController = c873844v;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C45251ym c45251ym = (C45251ym) obj2;
        C24750yX.A0G(c45251ym, 1);
        C52202Sz c52202Sz = this.this$0;
        boolean z = c52202Sz.A0O;
        Function0 function0 = this.$onRefresh;
        List list = this.$onScrollListeners;
        C2TZ.A03(c52202Sz.A0A, c52202Sz.A0B, c52202Sz.A0D, this.$recyclerEventsController, c45251ym, list, function0, z);
        return new C2K7(new C61962rQ(1, c45251ym, this.$recyclerEventsController, this.$onScrollListeners, this.this$0));
    }
}

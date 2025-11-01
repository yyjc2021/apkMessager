package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3V extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ Function0 $onBackClick;
    public final /* synthetic */ C0WF $rowItemUiState;
    public final /* synthetic */ String $title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3V(String str, Function0 function0, C0WF c0wf, int i) {
        super(2);
        this.$rowItemUiState = c0wf;
        this.$onBackClick = function0;
        this.$title = str;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C0WF c0wf = this.$rowItemUiState;
        AbstractC57569Sr3.A00(interfaceC10960SgA0R, this.$title, this.$onBackClick, c0wf, AbstractC58458THb.A00(this.$$changed));
        return C0Es.A00;
    }
}

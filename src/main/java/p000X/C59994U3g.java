package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3g */
/* loaded from: classes11.dex */
public final class C59994U3g extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ int $$default;
    public final /* synthetic */ InterfaceC30164EAy $eventListeners;
    public final /* synthetic */ boolean $isPrimaryButtonToRightEnabled;
    public final /* synthetic */ Function0 $onBackClick;
    public final /* synthetic */ C0WF $uiState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59994U3g(InterfaceC30164EAy interfaceC30164EAy, Function0 function0, C0WF c0wf, int i, int i2, boolean z) {
        super(2);
        this.$uiState = c0wf;
        this.$eventListeners = interfaceC30164EAy;
        this.$onBackClick = function0;
        this.$isPrimaryButtonToRightEnabled = z;
        this.$$changed = i;
        this.$$default = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        C0WF c0wf = this.$uiState;
        SpY.A00(interfaceC10960SgA0R, this.$eventListeners, this.$onBackClick, c0wf, AbstractC58458THb.A00(this.$$changed), this.$$default, this.$isPrimaryButtonToRightEnabled);
        return C0Es.A00;
    }
}

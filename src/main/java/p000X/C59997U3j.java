package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3j */
/* loaded from: classes11.dex */
public final class C59997U3j extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ C23931BRi $friendRequest;
    public final /* synthetic */ boolean $isPrimaryButtonToRightEnabled;
    public final /* synthetic */ Function0 $onConfirmClick;
    public final /* synthetic */ Function0 $onDeleteClick;
    public final /* synthetic */ Function0 $onRowClick;
    public final /* synthetic */ Function0 $onRowImpression;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C59997U3j(C23931BRi c23931BRi, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i, boolean z) {
        super(2);
        this.$friendRequest = c23931BRi;
        this.$onConfirmClick = function0;
        this.$onDeleteClick = function02;
        this.$onRowClick = function03;
        this.$onRowImpression = function04;
        this.$isPrimaryButtonToRightEnabled = z;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        TI4.A01(AbstractC56224RyX.A0R(obj, obj2), this.$friendRequest, this.$onConfirmClick, this.$onDeleteClick, this.$onRowClick, this.$onRowImpression, AbstractC58458THb.A00(this.$$changed), this.$isPrimaryButtonToRightEnabled);
        return C0Es.A00;
    }
}

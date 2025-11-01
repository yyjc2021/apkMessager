package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class U3U extends C0RQ implements Function2 {
    public final /* synthetic */ C23931BRi $friendRequest;
    public final /* synthetic */ boolean $isPrimaryButtonToRightEnabled;
    public final /* synthetic */ Function0 $onConfirmClick;
    public final /* synthetic */ Function0 $onDeleteClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U3U(C23931BRi c23931BRi, Function0 function0, Function0 function02, boolean z) {
        super(2);
        this.$friendRequest = c23931BRi;
        this.$onConfirmClick = function0;
        this.$onDeleteClick = function02;
        this.$isPrimaryButtonToRightEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
        if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            C23931BRi c23931BRi = this.$friendRequest;
            TI4.A00(interfaceC10960Sg, c23931BRi, c23931BRi.A04, this.$onConfirmClick, this.$onDeleteClick, (InterfaceC60216UDy) c23931BRi.A02, 8, this.$isPrimaryButtonToRightEnabled);
        }
        return C0Es.A00;
    }
}

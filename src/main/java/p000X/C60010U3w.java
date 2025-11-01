package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.U3w */
/* loaded from: classes11.dex */
public final class C60010U3w extends C0RQ implements Function2 {
    public final /* synthetic */ int $$changed;
    public final /* synthetic */ boolean $isLoading;
    public final /* synthetic */ boolean $isPrimaryButtonToRightEnabled;
    public final /* synthetic */ InterfaceC60216UDy $mutualFriendList;
    public final /* synthetic */ Function0 $onAddClick;
    public final /* synthetic */ Function0 $onCancelClick;
    public final /* synthetic */ Function0 $onRemoveClick;
    public final /* synthetic */ String $socialContext;
    public final /* synthetic */ EnumC25918CJq $status;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C60010U3w(EnumC25918CJq enumC25918CJq, String str, Function0 function0, Function0 function02, Function0 function03, InterfaceC60216UDy interfaceC60216UDy, int i, boolean z, boolean z2) {
        super(2);
        this.$status = enumC25918CJq;
        this.$onAddClick = function0;
        this.$onCancelClick = function02;
        this.$onRemoveClick = function03;
        this.$socialContext = str;
        this.$mutualFriendList = interfaceC60216UDy;
        this.$isLoading = z;
        this.$isPrimaryButtonToRightEnabled = z2;
        this.$$changed = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        InterfaceC10960Sg interfaceC10960SgA0R = AbstractC56224RyX.A0R(obj, obj2);
        EnumC25918CJq enumC25918CJq = this.$status;
        Function0 function0 = this.$onAddClick;
        Function0 function02 = this.$onCancelClick;
        Function0 function03 = this.$onRemoveClick;
        TI5.A00(interfaceC10960SgA0R, enumC25918CJq, this.$socialContext, function0, function02, function03, this.$mutualFriendList, AbstractC58458THb.A00(this.$$changed), this.$isLoading, this.$isPrimaryButtonToRightEnabled);
        return C0Es.A00;
    }
}

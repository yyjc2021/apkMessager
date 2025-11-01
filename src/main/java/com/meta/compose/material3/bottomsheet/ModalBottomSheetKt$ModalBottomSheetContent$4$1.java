package com.meta.compose.material3.bottomsheet;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.meta.compose.material3.bottomsheet.ModalBottomSheetKt$ModalBottomSheetContent$4$1", m489f = "ModalBottomSheet.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class ModalBottomSheetKt$ModalBottomSheetContent$4$1 extends C0NU implements Function3 {
    public final /* synthetic */ Function1 $settleToDismiss;
    public /* synthetic */ float F$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModalBottomSheetKt$ModalBottomSheetContent$4$1(Function1 function1, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.$settleToDismiss = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        float fA00 = C18N.A00(obj2);
        ModalBottomSheetKt$ModalBottomSheetContent$4$1 modalBottomSheetKt$ModalBottomSheetContent$4$1 = new ModalBottomSheetKt$ModalBottomSheetContent$4$1(this.$settleToDismiss, (InterfaceC09350Kg) obj3);
        modalBottomSheetKt$ModalBottomSheetContent$4$1.F$0 = fA00;
        return modalBottomSheetKt$ModalBottomSheetContent$4$1.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        this.$settleToDismiss.invoke(new Float(this.F$0));
        return C0Es.A00;
    }
}

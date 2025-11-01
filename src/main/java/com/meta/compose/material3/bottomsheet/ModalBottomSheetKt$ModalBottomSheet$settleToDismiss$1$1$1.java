package com.meta.compose.material3.bottomsheet;

import dalvik.annotation.optimization.NeverInline;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.EnumC39729Ity;
import p000X.InterfaceC09350Kg;
import p000X.JYC;

@DebugMetadata(m488c = "com.meta.compose.material3.bottomsheet.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", m489f = "ModalBottomSheet.kt", i = {}, m490l = {161}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ float $it;
    public final /* synthetic */ JYC $sheetState;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(JYC jyc, InterfaceC09350Kg interfaceC09350Kg, float f) {
        super(2, interfaceC09350Kg);
        this.$sheetState = jyc;
        this.$it = f;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1(this.$sheetState, interfaceC09350Kg, this.$it);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            JYC jyc = this.$sheetState;
            float f = this.$it;
            this.label = 1;
            AnchoredDraggableState anchoredDraggableState = jyc.A03;
            Object value = anchoredDraggableState.A04.getValue();
            Object objA03 = AnchoredDraggableState.A03(anchoredDraggableState, value, anchoredDraggableState.A04(), f);
            boolean zA1Z = AbstractC165627oS.A1Z(objA03, anchoredDraggableState.A0D);
            AnchoredDraggableKt$animateTo$2 anchoredDraggableKt$animateTo$2 = new AnchoredDraggableKt$animateTo$2(anchoredDraggableState, null, f);
            EnumC39729Ity enumC39729Ity = EnumC39729Ity.A02;
            if ((zA1Z ? anchoredDraggableState.A06(enumC39729Ity, objA03, this, anchoredDraggableKt$animateTo$2) : anchoredDraggableState.A06(enumC39729Ity, value, this, anchoredDraggableKt$animateTo$2)) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}

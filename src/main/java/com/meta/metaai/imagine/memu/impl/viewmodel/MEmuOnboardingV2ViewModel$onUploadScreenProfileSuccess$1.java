package com.meta.metaai.imagine.memu.impl.viewmodel;

import androidx.lifecycle.ViewModelKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42501to;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C39562Ir3;
import p000X.C40961JZq;
import p000X.C42830KNb;
import p000X.C42842KNn;
import p000X.C42843KNo;
import p000X.C43335Kdc;
import p000X.EnumC40068Izi;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;

@DebugMetadata(m488c = "com.meta.metaai.imagine.memu.impl.viewmodel.MEmuOnboardingV2ViewModel$onUploadScreenProfileSuccess$1", m489f = "MEmuOnboardingV2ViewModel.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class MEmuOnboardingV2ViewModel$onUploadScreenProfileSuccess$1 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $extendedCaptureSuccess;
    public final /* synthetic */ boolean $shouldAutoClose;
    public int label;
    public final /* synthetic */ C39562Ir3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MEmuOnboardingV2ViewModel$onUploadScreenProfileSuccess$1(C39562Ir3 c39562Ir3, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.this$0 = c39562Ir3;
        this.$extendedCaptureSuccess = z;
        this.$shouldAutoClose = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new MEmuOnboardingV2ViewModel$onUploadScreenProfileSuccess$1(this.this$0, interfaceC09350Kg, this.$extendedCaptureSuccess, this.$shouldAutoClose);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MEmuOnboardingV2ViewModel$onUploadScreenProfileSuccess$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        this.this$0.A02 = EnumC40068Izi.DISMISS_UPLOAD_SUCCESS;
        C42830KNb c42830KNb = new C42830KNb(this.$extendedCaptureSuccess ? C42842KNn.A00 : C42843KNo.A00);
        C40961JZq c40961JZq = this.this$0.A09;
        if (c40961JZq == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        c40961JZq.A02(c42830KNb);
        if (this.$shouldAutoClose) {
            C39562Ir3 c39562Ir3 = this.this$0;
            InterfaceC880948m interfaceC880948m = c39562Ir3.A0F;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            c39562Ir3.A0F = AbstractC22353AkE.A16(AbstractC42501to.A00, new C43335Kdc(c39562Ir3, null, 32), ViewModelKt.getViewModelScope(c39562Ir3));
        }
        return C0Es.A00;
    }
}

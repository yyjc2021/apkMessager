package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", m489f = "Share.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0b0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C12920b0 extends C0NU implements Function2 {
    public /* synthetic */ int I$0;
    public int label;

    public C12920b0(InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C12920b0 c12920b0 = new C12920b0(interfaceC09350Kg);
        c12920b0.I$0 = AnonymousClass001.A01(obj);
        return c12920b0;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        return Boolean.valueOf(this.I$0 > 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C12920b0) create(Integer.valueOf(AnonymousClass001.A01(obj)), (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }
}

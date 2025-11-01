package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", m489f = "SharingStarted.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07430Aw extends C0NU implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;

    public C07430Aw(InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C07430Aw c07430Aw = new C07430Aw(interfaceC09350Kg);
        c07430Aw.L$0 = obj;
        return c07430Aw;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C07430Aw c07430Aw = new C07430Aw((InterfaceC09350Kg) obj2);
        c07430Aw.L$0 = obj;
        return c07430Aw.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        return Boolean.valueOf(this.L$0 != EnumC07490Bc.A02);
    }
}

package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", m489f = "ChannelFlow.kt", i = {}, m490l = {208}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11330Tw extends C0NU implements Function2 {
    public final /* synthetic */ InterfaceC17470kT $downstream;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11330Tw(InterfaceC09350Kg interfaceC09350Kg, InterfaceC17470kT interfaceC17470kT) {
        super(2, interfaceC09350Kg);
        this.$downstream = interfaceC17470kT;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C11330Tw c11330Tw = new C11330Tw(interfaceC09350Kg, this.$downstream);
        c11330Tw.L$0 = obj;
        return c11330Tw;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C11330Tw) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            Object obj2 = this.L$0;
            InterfaceC17470kT interfaceC17470kT = this.$downstream;
            this.label = 1;
            if (interfaceC17470kT.emit(obj2, this) == c0ay) {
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

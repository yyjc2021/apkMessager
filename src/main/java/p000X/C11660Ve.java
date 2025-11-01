package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.StartedLazily$command$1", m489f = "SharingStarted.kt", i = {}, m490l = {151}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11660Ve extends C0NU implements Function2 {
    public final /* synthetic */ C0WF $subscriptionCount;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11660Ve(InterfaceC09350Kg interfaceC09350Kg, C0WF c0wf) {
        super(2, interfaceC09350Kg);
        this.$subscriptionCount = c0wf;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C11660Ve c11660Ve = new C11660Ve(interfaceC09350Kg, this.$subscriptionCount);
        c11660Ve.L$0 = obj;
        return c11660Ve;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C11660Ve) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.L$0;
            C0BN c0bn = new C0BN();
            C0WF c0wf = this.$subscriptionCount;
            C271617z c271617z = new C271617z(c0bn, interfaceC17470kT, 9);
            this.label = 1;
            if (c0wf.collect(c271617z, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw new C20440pp();
    }
}

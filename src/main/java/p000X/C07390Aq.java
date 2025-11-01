package p000X;

import com.facebook.smartcapture.logging.C0251MC;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m489f = "ChannelFlow.kt", i = {}, m490l = {C0251MC.android_payment.__CONFIG__}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: X.0Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07390Aq extends C0NU implements Function2 {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AbstractC09230Jo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07390Aq(InterfaceC09350Kg interfaceC09350Kg, AbstractC09230Jo abstractC09230Jo) {
        super(2, interfaceC09350Kg);
        this.this$0 = abstractC09230Jo;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C07390Aq c07390Aq = new C07390Aq(interfaceC09350Kg, this.this$0);
        c07390Aq.L$0 = obj;
        return c07390Aq;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C07390Aq) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C4KY c4ky = (C4KY) this.L$0;
            AbstractC09230Jo abstractC09230Jo = this.this$0;
            this.label = 1;
            if (abstractC09230Jo.A05(c4ky, this) == c0ay) {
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

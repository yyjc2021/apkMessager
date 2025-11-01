package com.facebook.messaging.msys.thread.writewithai.viewmodel;

import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC22361AkM;
import p000X.AnonymousClass001;
import p000X.BRD;
import p000X.BTN;
import p000X.BTO;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0WC;
import p000X.C23149Ay1;
import p000X.C23937BRo;
import p000X.CJV;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.msys.thread.writewithai.viewmodel.WriteWithAiViewModel$1", m489f = "WriteWithAiViewModel.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WriteWithAiViewModel$1 extends C0NU implements Function3 {
    public /* synthetic */ int I$0;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C23149Ay1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WriteWithAiViewModel$1(C23149Ay1 c23149Ay1, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.this$0 = c23149Ay1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        int iA01 = AnonymousClass001.A01(obj2);
        WriteWithAiViewModel$1 writeWithAiViewModel$1 = new WriteWithAiViewModel$1(this.this$0, (InterfaceC09350Kg) obj3);
        writeWithAiViewModel$1.L$0 = obj;
        writeWithAiViewModel$1.I$0 = iA01;
        return writeWithAiViewModel$1.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0021  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object value;
        boolean z;
        boolean z2;
        List list;
        String str;
        CJV cjv;
        List list2;
        CharSequence charSequence;
        BRD brd;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        BTN btn = (BTN) this.L$0;
        int i = this.I$0;
        C23149Ay1 c23149Ay1 = this.this$0;
        C0WC c0wc = c23149Ay1.A0F;
        do {
            value = c0wc.getValue();
            C23937BRo c23937BRo = (C23937BRo) value;
            z = btn.A01;
            if (!z) {
                z2 = i == 0;
            }
            list = (List) btn.A00;
            BTO btoA02 = c23149Ay1.A02();
            str = (btoA02 == null || (brd = (BRD) btoA02.A00) == null) ? null : brd.A01;
            cjv = c23937BRo.A00;
            list2 = c23937BRo.A03;
            charSequence = c23937BRo.A01;
            AbstractC22361AkM.A0y(1, cjv, list, list2);
        } while (!c0wc.AH4(value, new C23937BRo(cjv, charSequence, str, list, list2, z, z, z, z2)));
        return C0Es.A00;
    }
}

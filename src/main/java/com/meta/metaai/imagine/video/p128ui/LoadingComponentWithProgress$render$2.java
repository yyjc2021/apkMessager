package com.meta.metaai.imagine.video.p128ui;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC066207a;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41456Jhw;
import p000X.AbstractC43451vZ;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C2JG;
import p000X.IL3;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.meta.metaai.imagine.video.ui.LoadingComponentWithProgress$render$2", m489f = "LoadingComponentWithProgress.kt", i = {0, 0}, m490l = {73}, m491m = "invokeSuspend", n = {"startTime", "estimatedGenerationDuration"}, s = {"J$0", "J$1"})
/* loaded from: classes8.dex */
public final class LoadingComponentWithProgress$render$2 extends C0NU implements Function2 {
    public final /* synthetic */ C2JG $maxEstimatedCompletionTimeMillis$delegate;
    public final /* synthetic */ C2JG $progress$delegate;
    public long J$0;
    public long J$1;
    public int label;
    public final /* synthetic */ IL3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadingComponentWithProgress$render$2(C2JG c2jg, C2JG c2jg2, IL3 il3, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = il3;
        this.$maxEstimatedCompletionTimeMillis$delegate = c2jg;
        this.$progress$delegate = c2jg2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new LoadingComponentWithProgress$render$2(this.$maxEstimatedCompletionTimeMillis$delegate, this.$progress$delegate, this.this$0, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((LoadingComponentWithProgress$render$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        long jA0A;
        long jLongValue;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            jA0A = AbstractC93754aD.A0A(this.this$0.A01);
            jLongValue = AbstractC36440HSv.A0d(this.$maxEstimatedCompletionTimeMillis$delegate).longValue() - jA0A;
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            jLongValue = this.J$1;
            jA0A = this.J$0;
            C0AX.A01(obj);
        }
        while (AbstractC36440HSv.A0d(this.$maxEstimatedCompletionTimeMillis$delegate).longValue() > 0) {
            AbstractC41456Jhw.A00(this.$progress$delegate, Float.valueOf(AbstractC066207a.A01((System.currentTimeMillis() - jA0A) / jLongValue, 0.0f, 0.99f)));
            this.J$0 = jA0A;
            this.J$1 = jLongValue;
            this.label = 1;
            if (AbstractC43451vZ.A01(this, 100L) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}

package com.meta.metaai.imagine.video.data;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC43451vZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CN;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C43258Kbm;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;

@DebugMetadata(m488c = "com.meta.metaai.imagine.video.data.ImagineVideoRepository$retry$1", m489f = "ImagineVideoRepository.kt", i = {0, 0, 1, 1}, m490l = {659, 678}, m491m = "invokeSuspend", n = {"$this$flow", "remainingRetries", "$this$flow", "remainingRetries"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes8.dex */
public final class ImagineVideoRepository$retry$1 extends C0NU implements Function2 {
    public final /* synthetic */ Function0 $block;
    public final /* synthetic */ long $initialDelay;
    public final /* synthetic */ int $times;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagineVideoRepository$retry$1(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, int i, long j) {
        super(2, interfaceC09350Kg);
        this.$times = i;
        this.$block = function0;
        this.$initialDelay = j;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        ImagineVideoRepository$retry$1 imagineVideoRepository$retry$1 = new ImagineVideoRepository$retry$1(interfaceC09350Kg, this.$block, this.$times, this.$initialDelay);
        imagineVideoRepository$retry$1.L$0 = obj;
        return imagineVideoRepository$retry$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((ImagineVideoRepository$retry$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0058 -> B:7:0x0015). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        C0CN c0cn;
        int i;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            obj2 = this.L$0;
            c0cn = new C0CN();
            c0cn.element = this.$times;
        } else if (i2 == 1) {
            c0cn = (C0CN) this.L$1;
            obj2 = this.L$0;
            C0AX.A01(obj);
            i = c0cn.element;
            if (i > 0) {
                return C0Es.A00;
            }
            c0cn.element = i - 1;
            long j = this.$initialDelay * ((this.$times + 1) - r1);
            this.L$0 = obj2;
            this.L$1 = c0cn;
            this.label = 2;
            if (AbstractC43451vZ.A01(this, j) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            c0cn = (C0CN) this.L$1;
            obj2 = this.L$0;
            C0AX.A01(obj);
        }
        InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.$block.invoke();
        C43258Kbm c43258Kbm = new C43258Kbm(c0cn, obj2, 17);
        this.L$0 = obj2;
        this.L$1 = c0cn;
        this.label = 1;
        if (interfaceC17500kW.collect(c43258Kbm, this) == c0ay) {
            return c0ay;
        }
        i = c0cn.element;
        if (i > 0) {
        }
    }
}

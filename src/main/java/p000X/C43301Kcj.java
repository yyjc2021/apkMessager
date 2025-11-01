package p000X;

import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "libraries.zero.zbd.ZeroBalanceDetection", m489f = "ZeroBalanceDetection.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, m490l = {192, 197}, m491m = "buildPaidPingsJobList", n = {"this", "detectionMethod", "earlyReturnChannel", "logger", "asyncPingsList", "this", "detectionMethod", "earlyReturnChannel", "logger", "asyncPingsList", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"})
/* renamed from: X.Kcj */
/* loaded from: classes8.dex */
public final class C43301Kcj extends C0M7 {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C42036JuI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43301Kcj(InterfaceC09350Kg interfaceC09350Kg, C42036JuI c42036JuI) {
        super(interfaceC09350Kg);
        this.this$0 = c42036JuI;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return C42036JuI.A03(null, this, null, null, this.this$0);
    }
}

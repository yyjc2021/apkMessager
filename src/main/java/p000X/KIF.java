package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KIF implements InterfaceC44359KvM {
    public final /* synthetic */ C41681s6 A00;
    public final /* synthetic */ Function1 A01;

    public KIF(C41681s6 c41681s6, Function1 function1) {
        this.A01 = function1;
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC44359KvM
    public void BxG() {
        this.A01.invoke(this.A00);
    }
}

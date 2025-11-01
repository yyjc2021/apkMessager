package p000X;

import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class KHS implements InterfaceC55970RtT {
    public Function1 A00;
    public Function1 A01;
    public Function1 A02;

    @Override // p000X.InterfaceC55970RtT
    public void BtL(C53926Qj3 c53926Qj3) {
        this.A01.invoke(new CancellationException("Video trimming was cancelled"));
    }

    @Override // p000X.InterfaceC55970RtT
    public void Bwa(List list) {
        Function1 function1;
        Object objA0P;
        C24750yX.A0G(list, 0);
        C53774Qan c53774Qan = (C53774Qan) AbstractC12100Xa.A0V(list);
        if (c53774Qan == null) {
            function1 = this.A01;
            objA0P = AnonymousClass001.A0P("Empty results from video trimming");
        } else {
            function1 = this.A00;
            objA0P = c53774Qan.A0M;
        }
        function1.invoke(objA0P);
    }

    @Override // p000X.InterfaceC55970RtT
    public void C3p(C53926Qj3 c53926Qj3, Throwable th) {
        C24750yX.A0G(th, 0);
        this.A01.invoke(th);
    }

    @Override // p000X.InterfaceC55970RtT
    public void CMv(double d) {
        this.A02.invoke(Double.valueOf(d));
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSo(File file, long j) {
    }

    @Override // p000X.InterfaceC55970RtT
    public void CSq(C53774Qan c53774Qan) {
    }

    @Override // p000X.InterfaceC55970RtT
    public void onStart() {
        this.A02.invoke(Double.valueOf(0.0d));
    }
}

package p000X;

import android.content.Context;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;

/* loaded from: classes8.dex */
public final class KDM implements InterfaceC164727mf {
    public CallerContext A00;
    public FbDraweeView A01;
    public C53F A02;
    public InterfaceC162197iL A03;

    @Override // p000X.InterfaceC164727mf
    public C53F AsT() {
        return this.A02;
    }

    @Override // p000X.InterfaceC164727mf
    public void Crt() {
        AnonymousClass540 anonymousClass540 = C5LL.A02;
        this.A03 = anonymousClass540;
        AbstractC1286864n.A05(this.A01, this.A02, anonymousClass540, this.A00);
    }

    @Override // p000X.InterfaceC164727mf
    public void Cwx(CallerContext callerContext) {
        C24750yX.A0G(callerContext, 0);
        this.A00 = callerContext;
    }

    @Override // p000X.InterfaceC164727mf
    public void Czv(C53F c53f) {
        this.A02 = c53f;
        AbstractC1286864n.A05(this.A01, c53f, this.A03, this.A00);
    }

    @Override // p000X.InterfaceC164727mf
    public void Czx(InterfaceC162197iL interfaceC162197iL) {
        C24750yX.A0G(interfaceC162197iL, 0);
        this.A03 = interfaceC162197iL;
        AbstractC1286864n.A05(this.A01, this.A02, interfaceC162197iL, this.A00);
    }

    @Override // p000X.InterfaceC164727mf
    public Context getContext() {
        return AbstractC93734aB.A0B(this.A01);
    }
}

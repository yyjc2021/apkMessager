package p000X;

import android.content.Context;

/* loaded from: classes10.dex */
public final class R5T implements InterfaceC56103Rvt, InterfaceC55976Rtc {
    public C53660QVo A00;
    public InterfaceC56153Rws A01;

    @Override // p000X.InterfaceC55976Rtc
    public void AAM(String str) {
        if (((R7K) this.A01).A07 == 0) {
            throw AnonymousClass001.A0P(str);
        }
    }

    @Override // p000X.InterfaceC56103Rvt
    public InterfaceC56160Rwz AfJ(P3F p3f) {
        C24750yX.A0G(p3f, 0);
        InterfaceC56160Rwz interfaceC56160RwzAfJ = this.A01.AfJ(p3f);
        C24750yX.A0C(interfaceC56160RwzAfJ);
        return interfaceC56160RwzAfJ;
    }

    @Override // p000X.InterfaceC56103Rvt
    public InterfaceC55689Rmq AfK(Q6E q6e) {
        C24750yX.A0G(q6e, 0);
        return this.A01.AfK(q6e);
    }

    @Override // p000X.InterfaceC56103Rvt
    public Object Afq(Q64 q64) {
        throw AnonymousClass001.A0P("ConnectConfigurationKey not supported!");
    }

    @Override // p000X.InterfaceC56103Rvt
    public Object Afr(QSt qSt) {
        C24750yX.A0G(qSt, 0);
        return this.A01.Afr(qSt);
    }

    @Override // p000X.InterfaceC56103Rvt
    public boolean BVx(P3F p3f) {
        C24750yX.A0G(p3f, 0);
        return this.A01.BVx(p3f);
    }

    @Override // p000X.InterfaceC56103Rvt
    public boolean BVy(Q6E q6e) {
        C24750yX.A0G(q6e, 0);
        return this.A01.BVy(q6e);
    }

    @Override // p000X.InterfaceC55976Rtc
    public synchronized void destroy() {
        this.A01.release();
    }

    @Override // p000X.InterfaceC56103Rvt
    public Context getContext() {
        Context context = this.A01.getContext();
        C24750yX.A0C(context);
        return context;
    }

    @Override // p000X.InterfaceC55976Rtc
    public synchronized void pause() {
        this.A01.disconnect();
    }

    @Override // p000X.InterfaceC55976Rtc
    public synchronized void resume() {
        this.A01.AHj(new C53855QhP(this.A00));
    }
}

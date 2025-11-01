package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tmj */
/* loaded from: classes11.dex */
public final class C59347Tmj implements InterfaceC60131U9v {
    public final /* synthetic */ U8U A00;
    public final /* synthetic */ SOL A01;
    public final /* synthetic */ TmC A02;

    public C59347Tmj(U8U u8u, SOL sol, TmC tmC) {
        this.A02 = tmC;
        this.A00 = u8u;
        this.A01 = sol;
    }

    @Override // p000X.InterfaceC60131U9v
    public void C4u(Throwable th) {
        U8U u8u = this.A00;
        SOL sol = this.A01;
        String message = th.getMessage();
        C56663SNu c56663SNu = new C56663SNu(sol);
        c56663SNu.A00 = null;
        c56663SNu.A01 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u8u.AOu(c56663SNu);
    }

    @Override // p000X.InterfaceC60131U9v
    public void CY5(JSONObjectImpl jSONObjectImpl) {
        U8U u8u = this.A00;
        C56663SNu c56663SNu = new C56663SNu(this.A01);
        c56663SNu.A00 = jSONObjectImpl;
        c56663SNu.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u8u.AOu(c56663SNu);
    }
}

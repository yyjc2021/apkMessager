package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tmi */
/* loaded from: classes11.dex */
public final class C59346Tmi implements InterfaceC60131U9v {
    public final /* synthetic */ U8U A00;
    public final /* synthetic */ SOP A01;
    public final /* synthetic */ TmC A02;

    public C59346Tmi(U8U u8u, SOP sop, TmC tmC) {
        this.A02 = tmC;
        this.A00 = u8u;
        this.A01 = sop;
    }

    @Override // p000X.InterfaceC60131U9v
    public void C4u(Throwable th) {
        U8U u8u = this.A00;
        SOP sop = this.A01;
        String message = th.getMessage();
        C56661SNs c56661SNs = new C56661SNs(sop);
        c56661SNs.A00 = null;
        c56661SNs.A01 = message;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u8u.AOu(c56661SNs);
    }

    @Override // p000X.InterfaceC60131U9v
    public void CY5(JSONObjectImpl jSONObjectImpl) {
        U8U u8u = this.A00;
        C56661SNs c56661SNs = new C56661SNs(this.A01);
        c56661SNs.A00 = jSONObjectImpl;
        c56661SNs.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        u8u.AOu(c56661SNs);
    }
}

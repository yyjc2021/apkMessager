package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;

/* renamed from: X.Tf0, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58920Tf0 implements OWG {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ TLI A01;
    public final /* synthetic */ InterfaceC60131U9v A02;

    public C58920Tf0(FbUserSession fbUserSession, TLI tli, InterfaceC60131U9v interfaceC60131U9v) {
        this.A01 = tli;
        this.A02 = interfaceC60131U9v;
        this.A00 = fbUserSession;
    }

    @Override // p000X.OWG
    public void C4e(Throwable th, int i) {
        this.A02.C4u(th);
    }

    @Override // p000X.OWG
    public void CYA(String str, int i) {
        JSONObjectImpl jSONObjectImplA00;
        try {
            InterfaceC60131U9v interfaceC60131U9v = this.A02;
            if (str == null) {
                jSONObjectImplA00 = null;
            } else {
                if (str.startsWith("for (;;);")) {
                    str = str.substring(9);
                }
                jSONObjectImplA00 = C3LH.A01.A00(str);
            }
            interfaceC60131U9v.CY5(jSONObjectImplA00);
        } catch (IOException e) {
            this.A02.C4u(e);
        }
    }
}

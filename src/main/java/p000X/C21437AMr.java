package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.AMr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21437AMr implements InterfaceC22152Agc {
    public final FbUserSession A00;
    public final InterfaceC21903AcN A01 = AnonymousClass709.A07;
    public final InterfaceC22152Agc A02;
    public final AJw A03;

    @NeverInline
    public C21437AMr(FbUserSession fbUserSession, InterfaceC22152Agc interfaceC22152Agc) {
        this.A00 = fbUserSession;
        this.A02 = interfaceC22152Agc;
        AJw aJw = new AJw();
        aJw.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = aJw;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22152Agc
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        AbstractC93764aE.A13(c44101wk, c6ba, interfaceC21908AcS);
        C24750yX.A0G(list, 4);
        if (!this.A03.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C2GO c2goA00 = C2GL.A00(c44101wk);
        c2goA00.A2P(this.A02.Cq3(c44101wk, c6ba, interfaceC21908AcS, list, i));
        TypedValue typedValue = new TypedValue();
        Context context = c44101wk.A0C;
        AbstractC165647oU.A0n(context, typedValue, c2goA00);
        c2goA00.A1J(AbstractC187088rA.A00(context, AbstractC165607oQ.A0w(interfaceC21908AcS)));
        return c2goA00.A2N();
    }
}

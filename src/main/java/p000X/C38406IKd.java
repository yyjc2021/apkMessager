package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.IKd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38406IKd extends C1H4 {
    public float A00;
    public FbUserSession A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C33151bO c33151bO = (C33151bO) AbstractC29061Hl.A06(this.A01, 68393);
        C41681s6 c41681s6 = c479229a.A06;
        C2GO c2goA00 = C2GL.A00(c41681s6);
        float f = this.A00;
        c2goA00.A0a(f);
        c2goA00.A0p(f);
        c2goA00.A0G();
        Context contextA00 = C41681s6.A00(c41681s6);
        boolean zA00 = c33151bO.A00();
        C37064Hhx c37064Hhx = new C37064Hhx();
        c37064Hhx.A01 = contextA00;
        c37064Hhx.A00 = f;
        c37064Hhx.A03 = zA00;
        c37064Hhx.A02 = AbstractC36435HSq.A0V(1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2goA00.A1Q(c37064Hhx);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        Drawable drawableA09 = c45761zkA0O.A09(EnumC34131dQ.A0P);
        C37060Hht c37060Hht = new C37060Hht();
        c37060Hht.A01 = drawableA09;
        c37060Hht.A00 = AbstractC36435HSq.A0V(1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c49312FhA05.A2S(c37060Hht);
        c2goA00.A2P(c49312FhA05.A2N());
        return c2goA00.A2N();
    }
}

package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.BnC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24897BnC extends C1H4 {
    public static final CallerContext A02 = CallerContext.A0B("MemoryViewerTemplatesMessagesBackground");
    public FbUserSession A00;
    public String A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC165637oT.A0S(AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0), C0RG.A0Y, C2GD.ABSOLUTE);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(interfaceC84623wX);
        ((HTF) c53gA0E).A0A = new IEJ();
        C53E c53eA0L = AbstractC22353AkE.A0L(c2h4A0V);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A01);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA0L.A2P(uriA04);
        c53eA0L.A0q(100.0f);
        c53eA0L.A0b(100.0f);
        AbstractC165617oR.A18(c53eA0L, c53gA0E);
        c53eA0L.A2T(A02);
        AbstractC165627oS.A1E(c53eA0L, c2h4A0V);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0S);
    }
}

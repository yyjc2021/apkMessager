package p000X;

import android.graphics.Color;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.BrI */
/* loaded from: classes6.dex */
public final class C25151BrI extends C1H4 {
    public static final CallerContext A03 = CallerContext.A0B("MemoryViewerBackgroundImage");
    public final String A00;
    public final boolean A01;
    public final FbUserSession A02;

    public C25151BrI(FbUserSession fbUserSession, boolean z, String str) {
        C18P.A1I(fbUserSession, str);
        this.A02 = fbUserSession;
        this.A00 = str;
        this.A01 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, zA1b ? 1 : 0), 100.0f, zA1b ? 1 : 0);
        C2GD c2gd = C2GD.ABSOLUTE;
        C29X c29xA0S2 = AbstractC165637oT.A0S(c29xA0S, C0RG.A0Y, c2gd);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(interfaceC84623wX);
        if (this.A01) {
            ((HTF) c53gA0E).A0A = new BPD(5, 4.0f, zA1b ? 1 : 0);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(this.A00);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A0q(100.0f);
        c53eA06.A0b(100.0f);
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A2T(A03);
        AbstractC165627oS.A1E(c53eA06, c2h4A0V);
        C190758yW c190758yWA05 = C190768yX.A05(c41681s62);
        c190758yWA05.A2P(new int[]{Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b ? 1 : 0), Color.argb(StringTreeSet.OFFSET_BASE_ENCODING, zA1b ? 1 : 0, zA1b ? 1 : 0, zA1b ? 1 : 0)});
        c190758yWA05.A25(c2gd);
        c190758yWA05.A1v(AnonymousClass277.ALL, 0.0f);
        return AbstractC165607oQ.A0Y(c190758yWA05.A2N(), c41681s6, c2h4A0V, c29xA0S2);
    }
}

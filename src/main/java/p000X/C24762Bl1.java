package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.Bl1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24762Bl1 extends C1H4 {
    public FbUserSession A00;
    public C22485AmP A01;
    public InterfaceC187048r6 A02;
    public HighlightsFeedContent A03;
    public Long A04;
    public Long A05;
    public String A06;
    public List A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        String str = this.A06;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        FbUserSession fbUserSession = this.A00;
        InterfaceC22184AhD interfaceC22184AhD = (InterfaceC22184AhD) AbstractC29061Hl.A06(fbUserSession, 66588);
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        C51S c51s = (C51S) C28231Dh.A01(contextA00, 65901);
        C118315hS c118315hSA0e = AbstractC22359AkK.A0e();
        HighlightsFeedContent highlightsFeedContent = this.A03;
        CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
        AbstractC272018e.A05(131355);
        C48363N0d c48363N0dA00 = C48458N5y.A00(contextA00, fbUserSession, highlightsFeedContent);
        List list = this.A07;
        AbstractC12100Xa.A0b(", ", "", "", list, C43834Km6.A00, -1);
        boolean z = this.A08;
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C29102DnB(this, 31), AbstractC93744aC.A1a(z));
        if (cluA00 != null && cluA00 == CLU.A0A) {
            C22369AkV.A03(CO7.A0H, null, 238, 2, 3, 3);
        }
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        ImmutableList immutableListA0d = C18N.A0d(list);
        C28463DbE c28463DbE = new C28463DbE(c2h4A0V, this, cluA00, c48363N0dA00, c51s, c118315hSA0e);
        C8XM c8xm = new C8XM(this.A02);
        return AbstractC22355AkG.A0K(new C94K(drawable, null, C94L.A00, new C28461DbC(c2h4A0V, this, c48363N0dA00, c51s), new C28460DbB(this), c28463DbE, c8xm, new ALS(), interfaceC22184AhD, immutableListA0d, str, 2, true, z, true, false, false, true, true), c41681s6, c2h4A0V);
    }
}

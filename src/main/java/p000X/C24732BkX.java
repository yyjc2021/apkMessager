package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24732BkX extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public C22485AmP A02;
    public C22711AqC A03;
    public HighlightsFeedContent A04;
    public C22487AmR A05;
    public C23916BQt A06;
    public MigColorScheme A07;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24733BkY c24733BkY;
        HighlightsFeedContent highlightsFeedContent = this.A04;
        if (highlightsFeedContent.A01 == CLU.A08.value) {
            FbUserSession fbUserSession = this.A00;
            MigColorScheme migColorScheme = this.A07;
            C22485AmP c22485AmP = this.A02;
            AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, c22485AmP);
            C24372Bej c24372Bej = new C24372Bej();
            c24372Bej.A00 = fbUserSession;
            c24372Bej.A02 = highlightsFeedContent;
            c24372Bej.A03 = migColorScheme;
            c24372Bej.A01 = c22485AmP;
            c24733BkY = c24372Bej;
        } else {
            MigColorScheme migColorScheme2 = this.A07;
            C22485AmP c22485AmP2 = this.A02;
            FbUserSession fbUserSession2 = this.A00;
            C45761zk c45761zk = this.A01;
            C22711AqC c22711AqC = this.A03;
            C22487AmR c22487AmR = this.A05;
            C23916BQt c23916BQt = this.A06;
            AbstractC22363AkO.A1V(migColorScheme2, c22485AmP2, fbUserSession2, c45761zk, c22711AqC);
            AbstractC22360AkL.A1Q(c22487AmR, c23916BQt);
            C24733BkY c24733BkY2 = new C24733BkY();
            c24733BkY2.A04 = highlightsFeedContent;
            c24733BkY2.A07 = migColorScheme2;
            c24733BkY2.A02 = c22485AmP2;
            c24733BkY2.A00 = fbUserSession2;
            c24733BkY2.A01 = c45761zk;
            c24733BkY2.A03 = c22711AqC;
            c24733BkY2.A05 = c22487AmR;
            c24733BkY2.A06 = c23916BQt;
            c24733BkY = c24733BkY2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24733BkY;
    }
}

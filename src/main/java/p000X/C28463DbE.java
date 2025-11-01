package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.DbE */
/* loaded from: classes6.dex */
public final class C28463DbE implements InterfaceC22142AgS {
    public final /* synthetic */ C2H4 A00;
    public final /* synthetic */ C24762Bl1 A01;
    public final /* synthetic */ CLU A02;
    public final /* synthetic */ C48363N0d A03;
    public final /* synthetic */ C51S A04;
    public final /* synthetic */ C118315hS A05;

    public C28463DbE(C2H4 c2h4, C24762Bl1 c24762Bl1, CLU clu, C48363N0d c48363N0d, C51S c51s, C118315hS c118315hS) {
        this.A02 = clu;
        this.A05 = c118315hS;
        this.A01 = c24762Bl1;
        this.A03 = c48363N0d;
        this.A04 = c51s;
        this.A00 = c2h4;
    }

    @Override // p000X.InterfaceC22142AgS
    public void CNv(C41681s6 c41681s6, String str, String str2, int i, boolean z) {
        C24762Bl1 c24762Bl1;
        Long l;
        Long l2;
        C18P.A1I(str, str2);
        CLU clu = this.A02;
        if (clu != null && clu == CLU.A0A) {
            C22369AkV.A01(CO7.A0H, 238, 3);
        }
        C48363N0d c48363N0d = this.A03;
        if (c48363N0d.A05.A01 != CLU.A0A.value || (l = (c24762Bl1 = this.A01).A05) == null || (l2 = c24762Bl1.A04) == null) {
            C24762Bl1 c24762Bl12 = this.A01;
            DB4.A04(c24762Bl12.A01, c24762Bl12.A03);
        } else {
            ThreadKey threadKeyA02 = this.A04.A02(l.longValue());
            if (threadKeyA02 == null) {
                throw AnonymousClass001.A0O();
            }
            c48363N0d.A01(threadKeyA02, str, str2, l2.longValue());
        }
    }

    @Override // p000X.InterfaceC22142AgS
    public boolean CNx(String str) {
        boolean zA0V;
        C22710AqA c22710AqAA00 = ((C22711AqC) C272118f.A01(83094)).A00(AbstractC480329m.A00(this.A00));
        C24762Bl1 c24762Bl1 = this.A01;
        FbUserSession fbUserSession = c24762Bl1.A00;
        HighlightsFeedContent highlightsFeedContent = c24762Bl1.A03;
        synchronized (c22710AqAA00) {
            zA0V = C24750yX.A0V(fbUserSession, highlightsFeedContent);
            C22710AqA.A07(c22710AqAA00, C22383Akj.A0B(highlightsFeedContent, c22710AqAA00, 24), zA0V ? 1 : 0);
        }
        AbstractC27692D0b.A01(c24762Bl1.A01, highlightsFeedContent, null, zA0V);
        return zA0V;
    }
}

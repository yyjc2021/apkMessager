package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class ABU implements EA4 {
    public final /* synthetic */ View A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C181728gv A02;
    public final /* synthetic */ C181718gu A03;
    public final /* synthetic */ C6ZG A04;
    public final /* synthetic */ String A05;

    public ABU(View view, FbUserSession fbUserSession, C181728gv c181728gv, C181718gu c181718gu, C6ZG c6zg, String str) {
        this.A02 = c181728gv;
        this.A00 = view;
        this.A04 = c6zg;
        this.A05 = str;
        this.A01 = fbUserSession;
        this.A03 = c181718gu;
    }

    @Override // p000X.EA4
    public void C4R() {
        this.A04.A00();
    }

    @Override // p000X.EA4
    public void CD1() {
        C273418w.A0G(this.A02.A04);
    }

    @Override // p000X.EA4
    public void CXm(C99H c99h) {
        HT4 ht4;
        String strA0n;
        String strA0l;
        HT4 ht42 = (HT4) c99h.A0T(C58462jc.class, -370149678);
        if (ht42 == null || (ht4 = (HT4) ht42.A0P(C58462jc.class, -1587208257)) == null || (strA0n = ht4.A0n()) == null || strA0n.length() == 0 || (strA0l = ht42.A0l()) == null || strA0l.length() == 0) {
            this.A04.A00();
            return;
        }
        if (c99h.A0t(-339130083) == null) {
            C181728gv c181728gv = this.A02;
            C866941r c866941r = (C866941r) C273418w.A0D(c181728gv.A01);
            String str = this.A05;
            c866941r.A01(str, new C22558And(this.A03, this.A04, this.A00, c99h, c181728gv, this.A01, str, 1));
            return;
        }
        C6SR c6sr = this.A04.A00;
        C6SR.A0Z(c6sr);
        c6sr.A1c();
        C6HS c6hs = (C6HS) c6sr.A2J.get();
        FbUserSession fbUserSession = c6sr.A0F;
        AnonymousClass066.A00(fbUserSession);
        c6hs.A06(fbUserSession, c6sr.A0q.A0I.A04, null);
    }
}

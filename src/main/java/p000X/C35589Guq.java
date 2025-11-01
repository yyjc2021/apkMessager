package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.Guq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35589Guq implements UBW {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C33838Fwg A02;
    public final /* synthetic */ C33842Fwk A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public C35589Guq(FbUserSession fbUserSession, C33838Fwg c33838Fwg, C33842Fwk c33842Fwk, String str, String str2, int i) {
        this.A05 = str;
        this.A04 = str2;
        this.A03 = c33842Fwk;
        this.A02 = c33838Fwg;
        this.A01 = fbUserSession;
        this.A00 = i;
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        ThreadKey threadKeyA0A = AbstractC76803hP.A0A(this.A05, this.A04);
        C33744Fut c33744Fut = this.A03.A00.A03;
        if (c33744Fut != null) {
            InterfaceC883249o interfaceC883249o = c33744Fut.A00;
            C141006ie c141006ie = new C141006ie();
            c141006ie.A00(threadKeyA0A);
            c141006ie.A02(EnumC28021Bz.A1s);
            interfaceC883249o.Cg8(new ThreadViewParams(c141006ie));
        }
        C33838Fwg c33838Fwg = this.A02;
        FbUserSession fbUserSession = this.A01;
        String strA0g = C18O.A0g(threadKeyA0A);
        long j = this.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1045));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("page_id", ((FbUserSessionImpl) fbUserSession).A00);
            c62112rgA0A.A6X("total_contacts", Long.valueOf(c33838Fwg.A00.get()));
            c62112rgA0A.A7f("thread_id", strA0g);
            c62112rgA0A.A6X("clicked_rownum", Long.valueOf(j));
            c62112rgA0A.Beo();
        }
    }
}

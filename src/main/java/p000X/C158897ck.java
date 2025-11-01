package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158897ck implements InterfaceC162427ii {
    public static final C158897ck A00 = new C158897ck();

    @Override // p000X.InterfaceC162427ii
    public void Chz(Uri uri, FbUserSession fbUserSession, C6FQ c6fq, C113955Wf c113955Wf) {
        Uri uri2;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c113955Wf, c6fq);
        String str = c113955Wf.A0E;
        int iA08 = AbstractC18130li.A08(str, "on Twitter", 0, false);
        String strA0r = iA08 >= 0 ? AbstractC93744aC.A0r(C24750yX.A05(str, 0, iA08)) : null;
        c6fq.A0D = "Twitter";
        if (strA0r != null) {
            C139816gW c139816gW = c113955Wf.A05;
            c6fq.A05 = (c139816gW == null || (uri2 = c139816gW.A00) == null) ? new C139816gW(uri, C6SD.A04, C0RG.A00, strA0r, "") : new C139816gW(uri2, C6SD.A04, C0RG.A00, strA0r, "");
        }
    }
}

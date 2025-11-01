package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ACh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21203ACh implements InterfaceC162427ii {
    public static final C21203ACh A00 = new C21203ACh();

    @Override // p000X.InterfaceC162427ii
    public void Chz(Uri uri, FbUserSession fbUserSession, C6FQ c6fq, C113955Wf c113955Wf) {
        AbstractC93764aE.A13(fbUserSession, c113955Wf, c6fq);
        String str = c113955Wf.A0E;
        int iA08 = AbstractC18130li.A08(str, "(@", 0, false);
        int iA082 = AbstractC18130li.A08(str, ") on Threads", 0, false);
        String strA0D = iA082 < 0 ? "" : AbstractC18130li.A0D("(@", AbstractC93744aC.A0r(C24750yX.A05(str, iA08, iA082)));
        C139816gW c139816gW = c113955Wf.A05;
        Uri uri2 = c139816gW != null ? c139816gW.A00 : null;
        String str2 = c113955Wf.A0D;
        if (AbstractC12100Xa.A15(AbstractC141906kR.A00, str2)) {
            str2 = str;
        }
        c6fq.A05 = new C139816gW(uri2, C6SD.A04, C0RG.A00, strA0D, str2);
        c6fq.A0E = "";
        c6fq.A0D = AbstractC22351AkC.A00(121);
        c6fq.A01(C189588wS.A00, new C186288pk(EnumC188648up.A03));
    }
}

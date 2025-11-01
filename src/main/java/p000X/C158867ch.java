package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158867ch implements InterfaceC162427ii {
    public static final C158867ch A00 = new C158867ch();

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    @Override // p000X.InterfaceC162427ii
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Chz(Uri uri, FbUserSession fbUserSession, C6FQ c6fq, C113955Wf c113955Wf) {
        boolean z;
        Uri uri2;
        C130906Du c130906Du;
        Uri uri3;
        String string;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(c113955Wf, 1, c6fq);
        String str = c113955Wf.A0D;
        int iA08 = AbstractC18130li.A08(str, "(@", 0, false);
        int iA082 = AbstractC18130li.A08(str, ") on Instagram", 0, false);
        String strA0D = iA082 >= 0 ? AbstractC18130li.A0D("(@", AbstractC93744aC.A0r(C24750yX.A05(str, iA08, iA082))) : null;
        String strA0C = c113955Wf.A0E;
        if (AbstractC18130li.A0V(strA0C, "on Instagram", false)) {
            strA0C = AbstractC18130li.A0C("\"", "\"", AbstractC18130li.A0H(strA0C, "on Instagram: ", strA0C));
        }
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        if (!(interfaceC1519178w instanceof C130906Du) || (c130906Du = (C130906Du) interfaceC1519178w) == null || (uri3 = c130906Du.A00) == null || (string = uri3.toString()) == null) {
            z = false;
        } else {
            boolean zEndsWith = string.endsWith("ig_web_button_share_sheet");
            z = true;
            if (!zEndsWith) {
            }
        }
        c6fq.A0D = AbstractC22351AkC.A00(40);
        C24750yX.A0G(strA0C, 0);
        c6fq.A0E = strA0C;
        if (strA0D != null) {
            C139816gW c139816gW = c113955Wf.A05;
            c6fq.A05 = (c139816gW == null || (uri2 = c139816gW.A00) == null) ? new C139816gW(uri, C6SD.A04, C0RG.A00, strA0D, "") : new C139816gW(uri2, C6SD.A04, C0RG.A00, strA0D, "");
        }
        if (z) {
            c6fq.A0C = "";
        }
    }
}

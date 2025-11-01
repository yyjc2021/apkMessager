package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.7cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158907cl implements InterfaceC162427ii {
    public static final C158907cl A00 = new C158907cl();

    @Override // p000X.InterfaceC162427ii
    public void Chz(Uri uri, FbUserSession fbUserSession, C6FQ c6fq, C113955Wf c113955Wf) {
        Uri uri2;
        String string;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(c113955Wf, 1, c6fq);
        InterfaceC1519178w interfaceC1519178w = c113955Wf.A04;
        C130906Du c130906Du = interfaceC1519178w instanceof C130906Du ? (C130906Du) interfaceC1519178w : null;
        boolean z = false;
        if (c130906Du != null && (uri2 = c130906Du.A00) != null && (string = uri2.toString()) != null && AbstractC18130li.A0V(string, "youtu.be", false)) {
            z = true;
        }
        c6fq.A0D = "YouTube";
        if (z) {
            c6fq.A0C = "";
        }
    }
}

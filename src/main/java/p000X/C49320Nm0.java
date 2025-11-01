package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.collect.ImmutableList;
import org.apache.http.client.methods.HttpGet;

/* renamed from: X.Nm0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49320Nm0 implements C4G0 {
    public C43Z A00;
    public InterfaceC89084Dk A01;
    public final C60192oE A02;

    public C49320Nm0() {
        C60192oE c60192oE = (C60192oE) C272118f.A01(16900);
        InterfaceC89084Dk interfaceC89084Dk = (InterfaceC89084Dk) AbstractC272018e.A05(66269);
        C43Z c43z = (C43Z) AbstractC272018e.A05(32928);
        this.A02 = c60192oE;
        this.A01 = interfaceC89084Dk;
        this.A00 = c43z;
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws C38Q {
        ImmutableList immutableListA00;
        String str = c1nl.A06;
        if (!C18M.A00(1463).equals(str)) {
            throw AbstractC10760Rg.A04("unknown operation type: ", str);
        }
        String string = c1nl.A00.getString("linkshim_link_extra");
        String str2 = this.A01.Ax1().mSessionCookiesString;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (str2 != null && (immutableListA00 = this.A00.A00(str2)) != null) {
            C4GG it = immutableListA00.iterator();
            while (it.hasNext()) {
                AnonymousClass001.A1H(sbA0k, it.next());
                sbA0k.append(";");
            }
        }
        HttpGet httpGet = new HttpGet(string);
        httpGet.addHeader("Cookie", sbA0k.toString());
        this.A02.A01(C61402qR.A00("linkshim", new C50269OJg(this), httpGet).A00());
        return OperationResult.A00;
    }
}

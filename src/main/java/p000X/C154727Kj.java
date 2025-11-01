package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.7Kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C154727Kj extends C1H4 {
    public LiveData A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public CharSequence A03;
    public String A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A00, 100.0f, AbstractC93734aB.A1b(c479229a) ? 1 : 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        FbUserSession fbUserSession = this.A01;
        String str = this.A04;
        CharSequence charSequence = this.A03;
        c2h4A00.A00(new C24999Boq(this.A00, fbUserSession, this.A02, charSequence, str));
        return C2H5.A0Y(c41681s6, c2h4A00, c29xA0S);
    }
}

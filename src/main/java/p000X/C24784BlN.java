package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BlN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24784BlN extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public E6X A03;
    public MigColorScheme A04;
    public Integer A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A02;
        Integer num = this.A05;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A04;
        return new C25204BsG(fbUserSession, null, this.A03, migColorScheme, num, 2132021493, this.A06, i, this.A01, 2132021492, this.A07, this.A08, this.A09, false, false, false, false);
    }
}

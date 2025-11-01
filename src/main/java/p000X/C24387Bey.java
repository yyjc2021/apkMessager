package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bey, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24387Bey extends C1H4 {
    public FbUserSession A00;
    public UBW A01;
    public MigColorScheme A02;
    public boolean A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        SpannableString spannableString = (SpannableString) C29691Dwk.A00(c479229a, this, AbstractC22352AkD.A1b(c479229a), 31);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s6, migColorScheme);
        dbbA00.A0J(this.A01, AbstractC480029j.A08(c479229a, 2132030666), this.A03);
        int i = D9Y.A00;
        int iA03 = AbstractC22355AkG.A03(spannableString, 0);
        C24750yX.A0G(migColorScheme, 0);
        DBB.A07(dbbA00, migColorScheme, spannableString, iA03, i);
        return dbbA00.A0A();
    }
}

package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.IMj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38464IMj extends C1H4 {
    public int A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public EnumC39762IuV A03;
    public EnumC39829Iva A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        EnumC39829Iva enumC39829Iva = this.A04;
        EnumC39762IuV enumC39762IuV = this.A03;
        if (enumC39762IuV == null) {
            enumC39762IuV = EnumC39762IuV.A03;
        }
        return new C38567IQi(null, (I1L) I1I.A05(I1L.A00, AbstractC36438HSt.A0n(AbstractC36436HSr.A07(AbstractC165607oQ.A09(c479229a.A06)))), enumC39762IuV, enumC39829Iva, C0RG.A00, AbstractC480029j.A08(c479229a, this.A00), new C29977E3s(this, 16), true);
    }
}

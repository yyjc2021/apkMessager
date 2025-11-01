package p000X;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.List;

/* renamed from: X.BmV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24854BmV extends C1H4 {
    public ColorStateList A00;
    public ColorStateList A01;
    public View A02;
    public Fragment A03;
    public C0X0 A04;
    public FbUserSession A05;
    public C29X A06;
    public ThreadKey A07;
    public C146426sY A08;
    public InterfaceC22548AnS A09;
    public C70I A0A;
    public C4H5 A0B;
    public InterfaceC30135E9v A0C;
    public List A0D;
    public boolean A0E;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        D90 d90 = (D90) C2J4.A00(c479229a, C29575Dus.A00, AbstractC22352AkD.A1b(c479229a));
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        String strA03 = C24750yX.A03(num.intValue() != 1 ? EnumC56727STk.A01 : EnumC56727STk.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29574Dur.A00);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            d90.A02(strA03);
            c2jgA00.A02();
        }
        C2JI.A00(c479229a, new C22410AlA(strA03, d90, 44), AbstractC22352AkD.A1a());
        C29X c29x = this.A06;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A05;
        boolean z = this.A0E;
        C0X0 c0x0 = this.A04;
        Fragment fragment = this.A03;
        InterfaceC22548AnS interfaceC22548AnS = this.A09;
        return AbstractC165617oR.A0J(new IR9(this.A00, this.A01, this.A02, fragment, c0x0, null, fbUserSession, null, this.A07, this.A08, interfaceC22548AnS, C9Y7.A03, this.A0B, this.A0C, null, this.A0D, z, this.A0A.A01, true), c41681s6, c2h4A0V, c29x);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bf4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24393Bf4 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC36401HRb A02;
    public ImmutableList A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C27464CvY c27464CvYA0T = AbstractC22361AkM.A0T(c479229a, 0);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1)), C0RG.A0C, 1.0f, 1);
        Integer num = C0RG.A00;
        C29X c29xA002 = C61682qx.A00(c29xA00, num, 1, 9221401712017801217L);
        MigColorScheme migColorScheme = this.A01;
        C29X c29xA0f = AbstractC22362AkN.A0f(c29xA002, num, migColorScheme.BHB());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        InterfaceC36401HRb interfaceC36401HRb = this.A02;
        c2h4A0V.A00(new C25126Bqt(null, migColorScheme, EnumC93924aW.A02, EnumC34121dP.A02, interfaceC36401HRb, null, AbstractC480029j.A08(c2h4A0V, 2132027589), null, 0, true, false, false, false));
        ImmutableList immutableList = this.A03;
        DBB dbbA00 = c27464CvYA0T.A00(c2h4A0V.A00, migColorScheme);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            EOC eoc = (EOC) c4ggA0e.next();
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            CharSequence title = eoc.getTitle();
            C24750yX.A0C(title);
            c27858DAoA00.A06 = title;
            c27858DAoA00.A08(eoc.A01());
            c27858DAoA00.A07(DRS.A00(eoc, 135), "android.widget.Button");
            C27858DAo.A01(dbbA00, c27858DAoA00);
        }
        return DBB.A00(c41681s6, c2h4A0V, c29xA0f, dbbA00);
    }
}

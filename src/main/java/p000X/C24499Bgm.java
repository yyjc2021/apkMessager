package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.Bgm */
/* loaded from: classes6.dex */
public final class C24499Bgm extends C1H4 {
    public int A00;
    public long A01;
    public FbUserSession A02;
    public C26893ClH A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int i = this.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new DQZ(EnumC34131dQ.A3i, AbstractC480029j.A08(c479229a, 2132022913), 61));
        arrayListA0t.add(new DQZ(EnumC34131dQ.A0J, AbstractC480029j.A08(c479229a, 2132035312), 72));
        arrayListA0t.add(new DQZ(EnumC34131dQ.A3j, AbstractC480029j.A08(c479229a, 2132022915), 62));
        AbstractC272018e.A05(67974);
        if (C18N.A1X(C1CO.A0B(this.A02, 0), 36323646525624702L)) {
            arrayListA0t.add(new DQZ(EnumC34131dQ.A3d, AbstractC480029j.A09(c479229a, String.valueOf(i), 2132022916), 84));
        }
        ImmutableList immutableListA0d = C18N.A0d(arrayListA0t);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Object objA01 = C272118f.A01(82495);
        C29Y c29y = C29X.A02;
        C29970E3l c29970E3l = new C29970E3l(40, objA01, this);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, c29970E3l);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C4GG c4ggA0e = C18N.A0e(immutableListA0d);
        while (c4ggA0e.hasNext()) {
            InterfaceC36411HRl interfaceC36411HRl = (InterfaceC36411HRl) c4ggA0e.next();
            int iA04 = c45761zkA0O.A04(interfaceC36411HRl.As2());
            C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V);
            AbstractC22360AkL.A1D(c58hA0X, null, num, new C22549AnT(6, interfaceC36411HRl, objA01, this));
            DAl dAlA01 = DAl.A01();
            dAlA01.A00 = interfaceC36411HRl.As9();
            CharSequence title = interfaceC36411HRl.getTitle();
            dAlA01.A08(title);
            MigColorScheme migColorScheme = this.A04;
            dAlA01.A03 = AbstractC27714D0z.A01(title.toString(), iA04, migColorScheme.BHB(), migColorScheme.B7P());
            dAlA01.A07 = migColorScheme;
            dAlA01.A04 = new C22959AuW(15, interfaceC36411HRl, objA01, this);
            AbstractC22359AkK.A1L(c2h4A0V, dAlA01.A05(), c58hA0X);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Y);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bez, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24388Bez extends C1H4 {
    public FbUserSession A00;
    public C23958BSv A01;
    public AbstractC26204CYl A02;
    public MigColorScheme A03;

    /* JADX WARN: Removed duplicated region for block: B:19:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        boolean z2;
        C24750yX.A0G(c479229a, 0);
        C23958BSv c23958BSv = this.A01;
        List list = (List) c23958BSv.A04;
        boolean zIsEmpty = list.isEmpty();
        Object obj = c23958BSv.A03;
        Integer num = C0RG.A00;
        if (obj != num || c23958BSv.A06) {
            z = false;
        } else {
            z = true;
            if (zIsEmpty) {
            }
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(num, 100.0f, 0));
        Integer num2 = C0RG.A01;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(c29xA0d, num2, 100.0f, 0), num, AbstractC165607oQ.A0f(AbstractC22353AkE.A03(AbstractC480329m.A00(c479229a), EnumC41571rt.A04)), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BTR btr = (BTR) c23958BSv.A02;
        AbstractC26204CYl abstractC26204CYl = this.A02;
        C24750yX.A0G(abstractC26204CYl, 2);
        C24112BaX c24112BaX = new C24112BaX();
        c24112BaX.A00 = btr;
        c24112BaX.A01 = abstractC26204CYl;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24112BaX);
        c2h4A0V.A00(new C24946Bnz(null, new C29674DwT(this, 15), null));
        if (z) {
            MigColorScheme migColorScheme = this.A03;
            C24750yX.A0G(migColorScheme, 1);
            C24247Bci c24247Bci = new C24247Bci();
            c24247Bci.A01 = migColorScheme;
            c24247Bci.A02 = list;
            c24247Bci.A00 = abstractC26204CYl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c24247Bci);
        }
        MigColorScheme migColorScheme2 = this.A03;
        int i = c23958BSv.A00;
        String str = c23958BSv.A05;
        if (str == null) {
            str = "";
        }
        Integer num3 = (Integer) c23958BSv.A01;
        if (obj == num2) {
            z2 = zIsEmpty ? false : true;
        }
        return AbstractC165607oQ.A0Y(new C25120Bqn(abstractC26204CYl, migColorScheme2, Integer.valueOf(i), num3, str, list, z ? 8.0f : 23.0f, false, true, z2, false, true), c41681s6, c2h4A0V, c29xA01);
    }
}

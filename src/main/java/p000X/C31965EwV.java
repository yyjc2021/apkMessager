package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.EwV */
/* loaded from: classes7.dex */
public final class C31965EwV extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("AlbumInfoRowSpec");
    public int A00;
    public int A01;
    public FbUserSession A02;
    public MigColorScheme A03;
    public GDY A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6A0N);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A15, new C187238rR(this, 36), 0));
        GDY gdy = this.A04;
        String str = gdy.A03;
        int i = gdy.A00;
        C29X c29xA00 = AbstractC22362AkN.A0N(AbstractC22361AkM.A0I(null), resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f190004), 0).A00(C61692qy.A01(c29xA0d, C0RG.A0N, AbstractC22356AkH.A0t(c479229a, str, Integer.valueOf(i), 2132018540), 0));
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A00.A00;
        EEP eep = new EEP(c41681s6, new EEQ());
        FbUserSession fbUserSession = this.A02;
        EEQ eeq = eep.A01;
        eeq.A05 = fbUserSession;
        BitSet bitSet = eep.A02;
        bitSet.set(1);
        eeq.A06 = A05;
        bitSet.set(0);
        int dimensionPixelSize = this.A00;
        int dimensionPixelSize2 = dimensionPixelSize;
        if (dimensionPixelSize == -1) {
            dimensionPixelSize = resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
        }
        eep.A19(dimensionPixelSize);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        int dimensionPixelSize3 = this.A01;
        if (dimensionPixelSize3 == -1) {
            dimensionPixelSize3 = resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
        }
        eep.A1y(anonymousClass277, dimensionPixelSize3);
        eeq.A04 = gdy.A00();
        bitSet.set(2);
        if (dimensionPixelSize2 == -1) {
            dimensionPixelSize2 = resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f190044);
        }
        eep.A1J(dimensionPixelSize2);
        c2h4A00.A00(eep.A2N());
        C2H4 c2h4A002 = C1GB.A00(c41681s6);
        C41681s6 c41681s62 = c2h4A002.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        c2heA05.A2R();
        AbstractC22358AkJ.A1Q(c2heA05, str);
        MigColorScheme migColorScheme = this.A03;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2g(1);
        AbstractC93744aC.A1H(c2h4A002, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s62, 0);
        c2heA052.A2R();
        AbstractC22358AkJ.A1P(c2heA052, String.valueOf(i));
        c2heA052.A2p(migColorScheme);
        c2heA052.A2g(1);
        AbstractC93744aC.A1H(c2h4A002, c2heA052);
        c2h4A00.A00(C2H5.A03(c41681s6, c2h4A002));
        return C2H5.A0W(c41681s6A0N, c2h4A00, c29xA00);
    }
}

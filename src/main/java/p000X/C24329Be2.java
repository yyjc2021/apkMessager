package p000X;

import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Be2 */
/* loaded from: classes6.dex */
public final class C24329Be2 extends C1H4 {
    public LiveData A00;
    public FbUserSession A01;
    public C26765CjC A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Object objA00 = AbstractC41083Jbs.A00(this.A00, c479229a);
        if (objA00 == null) {
            objA00 = CL5.A05;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0T = AbstractC22362AkN.A0T(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1), 1);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s62 = c2h4A0V.A00;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s62, this.A03);
        C27858DAo c27858DAoA00 = C27858DAo.A00();
        C27858DAo.A03(c27858DAoA00, c2h4A0V, 2132019032);
        C27858DAo.A01(dbbA00, c27858DAoA00);
        Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s62);
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132019030);
        String strA082 = AbstractC480029j.A08(c2h4A0V, 2132019031);
        C22580Anz c22580Anz = new C22580Anz(this, new C22445All(this, 26), 5);
        C0DK c0dk = new C0DK(resourcesA0E);
        c0dk.A03(strA08);
        dbbA00.A0L(AbstractC22359AkK.A0D(c0dk, c22580Anz, "[[learn-more-avatar-visibility]]", strA082));
        dbbA00.A0D(2132019028);
        C27808D5i c27808D5i = new C27808D5i();
        C27808D5i.A00(c27808D5i, this, 1);
        c27808D5i.A01 = objA00;
        c27808D5i.A06(AbstractC480029j.A08(c2h4A0V, 2132019025), CL5.A02);
        if (!AbstractC93764aE.A1G()) {
            c27808D5i.A06(AbstractC480029j.A08(c2h4A0V, 2132019026), CL5.A03);
        }
        c27808D5i.A06(AbstractC480029j.A08(c2h4A0V, 2132019027), CL5.A04);
        DBB.A04(c27808D5i, dbbA00);
        dbbA00.A0C(2132019024);
        return DBB.A00(c41681s6, c2h4A0V, c29xA0T, dbbA00);
    }
}

package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.orca.R;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class ILI extends C1H4 {
    public MutableLiveData A00;
    public NG9 A01;
    public List A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, new C50367OOd(this, 41));
        boolean zA1X = AbstractC22359AkK.A1X((Boolean) AbstractC41083Jbs.A00(this.A00, c479229a));
        NG9 ng9 = this.A01;
        boolean zA1X2 = C18N.A1X(ng9.A0D.A00, 36324788986271641L);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 1, AbstractC165627oS.A0G());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(new C38515IOi(ng9, null, new C43390Kec(0, c2h4A0V, this, function0A00, zA1X2, zA1X)));
        if (!zA1X2 && zA1X) {
            Class<?> cls = c2h4A0V.getClass();
            Map map = C08O.A03;
            C24750yX.A0G(cls, 1);
            AbstractC36440HSv.A11(ng9, c2h4A0V, C29W.A08, AbstractC47058Mbc.A00(ng9, AbstractC069208n.A01(cls)), R.string._name_removed__res_0x7f140052);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA00);
    }
}

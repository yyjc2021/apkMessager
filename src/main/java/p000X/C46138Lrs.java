package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.orca.R;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Lrs, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46138Lrs extends C1H4 {
    public MutableLiveData A00;
    public NG9 A01;
    public List A02;
    public Function0 A03;
    public Function0 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer numValueOf;
        C24750yX.A0G(c479229a, 0);
        boolean zA1a = AbstractC22358AkJ.A1a((Boolean) AbstractC41083Jbs.A00(this.A00, c479229a));
        NG9 ng9 = this.A01;
        boolean zA1X = C18N.A1X(ng9.A0D.A00, 36324788986271641L);
        L72 l72 = new L72(this, 35);
        Integer numValueOf2 = Integer.valueOf(R.string._name_removed__res_0x7f14004c);
        L72 l722 = new L72(this, 36);
        if (zA1X) {
            numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f140048);
        } else {
            numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f140049);
            if (!zA1a) {
                numValueOf = null;
            }
        }
        return new C38559IQa(ng9, null, null, null, C29W.A05, null, numValueOf2, numValueOf, l72, l722, new L9C(this, 44), R.string._name_removed__res_0x7f140009, R.string._name_removed__res_0x7f14003b, false, true);
    }
}

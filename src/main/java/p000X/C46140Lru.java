package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.orca.R;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lru, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46140Lru extends C1H4 {
    public MutableLiveData A00;
    public ContactEntryModel A01;
    public NG9 A02;
    public CardDetails A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        Function0 function0A00 = AbstractC76923hg.A00(c479229a, C50367OOd.A01(this, 40));
        boolean zA1a = AbstractC22358AkJ.A1a((Boolean) AbstractC41083Jbs.A00(this.A00, c479229a));
        NG9 ng9 = this.A02;
        C24750yX.A0G(ng9, 0);
        ng9.A0D.A00.Ac6(AbstractC47622MlR.A02);
        String strA0v = C18N.A0v(ng9.A0D.A00, 36874677963588010L);
        C24750yX.A0F(strA0v);
        boolean z = this.A06;
        C24750yX.A0G(strA0v, 1);
        if (z) {
            i = R.string._name_removed__res_0x7f140050;
        } else {
            boolean zEquals = strA0v.equals(AbstractC47047MbR.A00(C0RG.A0C));
            i = R.string._name_removed__res_0x7f14004e;
            if (zEquals) {
                i = R.string._name_removed__res_0x7f14004f;
            }
        }
        Integer numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f140101);
        if (!z) {
            numValueOf = null;
        }
        C50367OOd c50367OOdA01 = C50367OOd.A01(this, 38);
        Integer numValueOf2 = Integer.valueOf(R.string._name_removed__res_0x7f14004c);
        C50367OOd c50367OOdA012 = C50367OOd.A01(this, 39);
        Integer numValueOf3 = Integer.valueOf(R.string._name_removed__res_0x7f140049);
        C29Y c29y = C29X.A02;
        C29X c29xA0K = AbstractC165637oT.A0K(null, new C61682qx(C0RG.A1O, 0, Double.doubleToRawLongBits(16.0d)), 0, Double.doubleToRawLongBits(12.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C38401IJy c38401IJy = new C38401IJy();
        c38401IJy.A00 = ng9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A00.A00(c38401IJy);
        C26T c26tA0F = C2H5.A0F(c41681s6, c2h4A00, c29xA0K);
        C26T c26t = null;
        if (strA0v.equals(AbstractC47047MbR.A00(C0RG.A00))) {
            c26t = c26tA0F;
        }
        return new C38559IQa(ng9, null, null, c26t, C29W.A05, numValueOf, numValueOf2, numValueOf3, c50367OOdA01, c50367OOdA012, new C43777Kkz(1, this, function0A00, zA1a, false), R.string._name_removed__res_0x7f140102, i, false, true);
    }
}

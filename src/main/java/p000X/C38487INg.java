package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.orca.R;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.INg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38487INg extends C1H4 {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public NG9 A04;
    public CardDetails A05;
    public Integer A06;
    public Function0 A07;
    public Function0 A08;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        String str = (String) AbstractC41083Jbs.A00(this.A00, c479229a);
        if (str == null) {
            str = "";
        }
        boolean zA1X = AbstractC22359AkK.A1X((Boolean) AbstractC41083Jbs.A00(this.A02, c479229a));
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C43985Koc(this, 19));
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, C43413Kf4.A00, new Object[0]);
        String str2 = (String) AbstractC41083Jbs.A00(this.A01, c479229a);
        String str3 = str2 != null ? str2 : "";
        C57162hE c57162hE2 = (C57162hE) C2J4.A00(c479229a, C43414Kf5.A00, new Object[0]);
        Function1 function1A012 = AbstractC76923hg.A01(c479229a, new HK9(c57162hE2, this, c479229a, str3, 0));
        boolean zA1X2 = AbstractC22359AkK.A1X((Boolean) AbstractC41083Jbs.A00(this.A03, c479229a));
        CardDetails cardDetails = this.A05;
        C24750yX.A0G(cardDetails, 0);
        int i = Integer.parseInt(NEL.A00(cardDetails.A07).securityCodeLength);
        boolean zA0B = NQ7.A0B(cardDetails, str);
        if (str3.length() == 5) {
            z = AbstractC22352AkD.A0y("(0[1-9]|1[0-2])/[0-9]{2}$").A08(str3);
        }
        int iIntValue = this.A06.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                zA0B = z;
            } else {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                if (zA0B) {
                    zA0B = true;
                    if (!z) {
                        zA0B = false;
                    }
                }
            }
        }
        return new C38559IQa(this.A04, null, null, null, C29W.A05, null, Integer.valueOf(R.string._name_removed__res_0x7f14004c), null, new C50367OOd(this, 31), new C50367OOd(this, 32), new C43793KlF(this, c57162hE2, c57162hE, str3, str, function1A012, function1A01, i, zA1X), R.string._name_removed__res_0x7f1400f8, R.string._name_removed__res_0x7f14003c, zA1X2, zA0B);
    }
}

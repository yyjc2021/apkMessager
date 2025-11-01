package p000X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Lrv */
/* loaded from: classes9.dex */
public final class C46141Lrv extends C1H4 {
    public MutableLiveData A00;
    public NG9 A01;
    public Integer A02;
    public List A03;
    public Function0 A04;
    public Function0 A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        List<ContactEntryModel> list = this.A03;
        ArrayList arrayListA1S = AnonymousClass177.A1S(list);
        for (ContactEntryModel contactEntryModel : list) {
            ContactEntryModel contactEntryModelA00 = C100314mH.A00(contactEntryModel, this.A01, this.A02);
            if (contactEntryModelA00 != null) {
                contactEntryModel = contactEntryModelA00;
            }
            arrayListA1S.add(contactEntryModel);
        }
        Number number = (Number) AbstractC41083Jbs.A00(this.A00, c479229a);
        int iIntValue = number != null ? number.intValue() : 0;
        Function1 function1A0v = AbstractC44814L6t.A0v(c479229a, this, 11);
        C2JG c2jgA00 = C2JB.A00(c479229a, ONO.A00);
        Function1 function1A0v2 = AbstractC44814L6t.A0v(c479229a, c2jgA00, 10);
        NG9 ng9 = this.A01;
        C99424kh c99424kh = ng9.A0D;
        boolean zA1X = C18N.A1X(c99424kh.A00, 36311728008400694L);
        boolean zA1X2 = C18N.A1X(c99424kh.A00, 36311728008466231L);
        Integer numValueOf = Integer.valueOf(R.string._name_removed__res_0x7f14008a);
        if (this.A08) {
            i = R.string._name_removed__res_0x7f140050;
        } else {
            numValueOf = null;
            i = R.string._name_removed__res_0x7f14003b;
        }
        return new C38559IQa(ng9, null, null, null, C29W.A05, numValueOf, Integer.valueOf(R.string._name_removed__res_0x7f14004c), null, C50367OOd.A01(this, 10), C50367OOd.A01(this, 11), new C43789KlB(this, c2jgA00, arrayListA1S, function1A0v, function1A0v2, iIntValue, zA1X, zA1X2), R.string._name_removed__res_0x7f14008b, i, false, true);
    }
}

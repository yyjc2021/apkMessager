package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HKJ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2094$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;
    public final String A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKJ(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, String str3, int i) {
        super(1);
        this.f2094$t = i;
        this.A03 = obj;
        this.A07 = str;
        this.A06 = str2;
        this.A05 = obj2;
        this.A02 = obj3;
        this.A08 = str3;
        this.A04 = obj4;
        this.A00 = obj5;
        this.A01 = obj6;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00d5  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        boolean z;
        if (this.f2094$t != 0) {
            C24750yX.A0G(obj, 0);
            Object obj2 = this.A04;
            C43763Kkl c43763Kkl = obj2 != null ? new C43763Kkl(6, obj2, obj) : null;
            if (c43763Kkl == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            Object obj3 = this.A03;
            if (obj3 == null) {
                throw AnonymousClass001.A0L("Required value was null.");
            }
            C43763Kkl c43763Kkl2 = new C43763Kkl(6, obj3, obj);
            Object obj4 = this.A05;
            C43763Kkl c43763Kkl3 = obj4 != null ? new C43763Kkl(6, obj4, obj) : null;
            Object obj5 = this.A00;
            C43763Kkl c43763Kkl4 = obj5 != null ? new C43763Kkl(6, obj5, obj) : null;
            Object obj6 = this.A02;
            C43763Kkl c43763Kkl5 = obj6 != null ? new C43763Kkl(6, obj6, obj) : null;
            Object obj7 = this.A01;
            C43763Kkl c43763Kkl6 = obj7 != null ? new C43763Kkl(6, obj7, obj) : null;
            String str = this.A07;
            String str2 = this.A06;
            String str3 = this.A08;
            IQI iqi = new IQI();
            iqi.A07 = c43763Kkl;
            iqi.A06 = c43763Kkl2;
            iqi.A08 = c43763Kkl3;
            iqi.A03 = c43763Kkl4;
            iqi.A05 = c43763Kkl5;
            iqi.A04 = c43763Kkl6;
            iqi.A01 = str;
            iqi.A00 = str2;
            iqi.A02 = str3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return iqi;
        }
        List<C58F> list = (List) obj;
        if (list != null) {
            String str4 = this.A08;
            if ((list instanceof Collection) && list.isEmpty()) {
                z = true;
                C34421GQn c34421GQn = (C34421GQn) this.A03;
                String str5 = this.A07;
                c34421GQn.A07(str5, "is_msgr_account_saved", !(!z));
                if (z) {
                }
                while (r1.hasNext()) {
                }
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (C24750yX.areEqual(((C58F) it.next()).A01.A01.A02, str4)) {
                        z = false;
                        break;
                    }
                }
                z = true;
                C34421GQn c34421GQn2 = (C34421GQn) this.A03;
                String str52 = this.A07;
                c34421GQn2.A07(str52, "is_msgr_account_saved", !(!z));
                if (z && ((C4MQ) C273418w.A0D(AbstractC33560Fre.A01)).Ac4(18310519324760073L)) {
                    return false;
                }
                for (C58F c58f : list) {
                    String str6 = this.A06;
                    if (C24750yX.areEqual(str6, c58f.A01.A01.A02)) {
                        GHW ghw = (GHW) this.A05;
                        FLL fll = (FLL) this.A02;
                        long j = Long.parseLong(str4);
                        long j2 = Long.parseLong(str6);
                        C24750yX.A0G(fll, 0);
                        GHW.A00(fll, ghw, Long.valueOf(j), Long.valueOf(j2), "msgr_eligibility_check_fb_account_saved");
                        c34421GQn2.A07(str52, "is_fb_account_saved", true);
                        if (fll != FLL.A02 && !((C4MQ) C273418w.A0D(((C33699Fu2) AbstractC165617oR.A0o(this.A01)).A00)).Ac4(18306580840072236L)) {
                            return false;
                        }
                        GHW.A00(fll, ghw, Long.valueOf(Long.parseLong(str4)), str6 != null ? C18O.A0c(str6) : null, "msgr_auto_login_qe");
                        ((C45651zZ) this.A00).A09(C0RG.A00);
                        return true;
                    }
                }
            }
        }
        ((C34421GQn) this.A03).A07(this.A07, "is_fb_account_saved", false);
        return false;
    }
}

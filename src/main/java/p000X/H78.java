package p000X;

import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.facebook.messaging.search.data.model.MessageSearchMatchRangesModel;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H78 implements Function {

    /* renamed from: $t */
    public final int f2022$t;
    public final Object A00;
    public final String A01;

    public H78(String str, Object obj, int i) {
        this.f2022$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0163 A[PHI: r4
      0x0163: PHI (r4v5 boolean) = (r4v3 boolean), (r4v6 boolean) binds: [B:165:0x0136, B:163:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        OKO okoA00;
        C40746JQq c40746JQq;
        C58462jc c58462jcA0K;
        HT4 ht4A0J;
        String strA0t;
        HT4 ht4A0J2;
        C58462jc c58462jcA0K2;
        C58462jc c58462jcA0K3;
        ImmutableList immutableListM410of;
        String strA0t2;
        boolean zA1W;
        C32711FZq c32711FZq;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        String strA0t3;
        C31370ElV c31370ElVA0w;
        switch (this.f2022$t) {
            case 0:
                C58462jc c58462jc = (C58462jc) obj;
                String strA0t4 = null;
                if (c58462jc == null || (c58462jcA0K2 = C18N.A0K(c58462jc, 986016248, -1203717159)) == null || (c58462jcA0K3 = C18N.A0K(c58462jcA0K2, -860066186, -1973844842)) == null) {
                    okoA00 = null;
                    if (c58462jc != null) {
                    }
                    c40746JQq = new C40746JQq(okoA00, strA0t4);
                    if (c58462jc != null || (c58462jcA0K = C18N.A0K(c58462jc, 986016248, -1203717159)) == null || (ht4A0J = C18N.A0J(c58462jcA0K, C58462jc.class, -303793002, 744240956)) == null || (strA0t = ht4A0J.A0t(-1485040125)) == null) {
                        return c40746JQq;
                    }
                    FBCreditCardFormApi fBCreditCardFormApi = (FBCreditCardFormApi) this.A00;
                    fBCreditCardFormApi.A02.A08(strA0t, this.A01, fBCreditCardFormApi.A08);
                    return c40746JQq;
                }
                int intValue = c58462jcA0K3.getIntValue(1635686852);
                String strA0t5 = c58462jcA0K3.A0t(-817778335);
                if (strA0t5 == null) {
                    strA0t5 = "";
                }
                String strA0t6 = c58462jcA0K3.A0t(-481040315);
                okoA00 = AbstractC47413Mhi.A00(strA0t5, strA0t6 != null ? strA0t6 : "", intValue);
                C58462jc c58462jcA0K4 = C18N.A0K(c58462jc, 986016248, -1203717159);
                if (c58462jcA0K4 != null && (ht4A0J2 = C18N.A0J(c58462jcA0K4, C58462jc.class, -303793002, 744240956)) != null) {
                    strA0t4 = ht4A0J2.A0t(-1485040125);
                }
                c40746JQq = new C40746JQq(okoA00, strA0t4);
                return c58462jc != null ? c40746JQq : c40746JQq;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                Preconditions.checkNotNull(abstractC1519679d);
                Object obj2 = this.A00;
                String str = this.A01;
                Object obj3 = abstractC1519679d.A03;
                if (obj3 == null || (ht4A0J3 = C18N.A0J((HT4) obj3, C58462jc.class, 648617679, -1515470180)) == null || (ht4A0J4 = C18N.A0J(ht4A0J3, C58462jc.class, 1097546742, 780024201)) == null) {
                    immutableListM410of = ImmutableList.m410of();
                    strA0t2 = null;
                    zA1W = AbstractC93744aC.A1W(immutableListM410of);
                    c32711FZq = new C32711FZq();
                    c32711FZq.A00 = zA1W ? 1 : 0;
                } else {
                    int iA01 = AbstractC22354AkF.A01(ht4A0J4);
                    HT4 ht4 = (HT4) ht4A0J4.A0S(C58462jc.class, -1744364900);
                    if (ht4 != null) {
                        zA1W = true;
                        if (!AbstractC22353AkE.A1Y(ht4)) {
                            zA1W = false;
                            zA1W = false;
                            strA0t2 = ht4 == null ? null : ht4.A0t(-77796550);
                            immutableListM410of = ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(new H78(str, obj2, 2), ht4A0J4.A0b(-142935101, C58462jc.class)));
                            C24750yX.A0G(immutableListM410of, 1);
                            c32711FZq = new C32711FZq();
                            c32711FZq.A00 = iA01;
                        }
                    }
                }
                c32711FZq.A03 = zA1W;
                c32711FZq.A02 = strA0t2;
                c32711FZq.A01 = immutableListM410of;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c32711FZq;
            case 2:
                HT4 ht42 = (HT4) obj;
                G4l g4l = (G4l) this.A00;
                String str2 = this.A01;
                C58462jc c58462jc2 = (C58462jc) ht42.A0T(C58462jc.class, -6253768);
                C58462jc c58462jcA0K5 = C18N.A0K(ht42, -1205067842, 206890943);
                String strA0l = null;
                C31686Eqn c31686EqnA17 = c58462jc2 == null ? null : c58462jc2.A17();
                Boolean bool = Boolean.FALSE;
                String strA0y = c58462jc2 == null ? null : ECG.A0y(c58462jc2);
                C2N6.A07(strA0y, "message");
                String strA0z = c58462jc2 == null ? null : ECG.A0z(c58462jc2);
                C2N6.A07(strA0z, "messageId");
                ImmutableList immutableListCopyOf = c58462jcA0K5 == null ? null : ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(ECW.A00(g4l, 40), c58462jcA0K5.A1K(1443265168, 1861910286)));
                C51b c51b = C51b.A0U;
                String strA0m = c31686EqnA17 != null ? c31686EqnA17.A0m() : null;
                C2N6.A07(str2, "threadKey");
                long jLongValue = (c58462jc2 == null ? null : Long.valueOf(c58462jc2.getTimeValue(55126294))).longValue();
                if (c31686EqnA17 == null || (c31370ElVA0w = c31686EqnA17.A0w()) == null) {
                    strA0t3 = null;
                    if (c31686EqnA17 != null) {
                    }
                    return new MessageSearchMessageModel(null, c51b, immutableListCopyOf, bool, null, null, null, strA0y, strA0z, null, null, strA0m, strA0l, strA0t3, str2, jLongValue, G4l.A00(c31686EqnA17, g4l));
                }
                strA0t3 = c31370ElVA0w.A0t(1565793390);
                strA0l = c31686EqnA17.A0l();
                return new MessageSearchMessageModel(null, c51b, immutableListCopyOf, bool, null, null, null, strA0y, strA0z, null, null, strA0m, strA0l, strA0t3, str2, jLongValue, G4l.A00(c31686EqnA17, g4l));
            default:
                HT4 ht43 = (HT4) obj;
                int iA012 = ECG.A01(AbstractC165607oQ.A0H(ht43, C58462jc.class, 759722059, 1861910286));
                byte[] bytes = this.A01.getBytes();
                int iA02 = ECG.A02(AbstractC165607oQ.A0H(ht43, C58462jc.class, 759722059, 1861910286));
                C24750yX.A0G(bytes, 0);
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i < bytes.length) {
                        if ((bytes[i] & 192) != 128) {
                            if (i2 != iA02) {
                                i2++;
                            }
                        }
                        i++;
                    } else {
                        i = -1;
                    }
                }
                return new MessageSearchMatchRangesModel(iA012, i);
        }
    }
}

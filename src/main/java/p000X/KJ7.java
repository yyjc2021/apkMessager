package p000X;

import android.view.View;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.payments.p2m.invoicecreation.config.shared.P2mPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableEntry;
import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KJ7 implements Function {

    /* renamed from: $t */
    public final int f2436$t;
    public final Object A00;

    public KJ7(Object obj, int i) {
        this.f2436$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        Object obj2;
        P2mPaymentConfig p2mPaymentConfig;
        Object obj3;
        Object obj4;
        switch (this.f2436$t) {
            case 0:
                C42347K4a c42347K4a = (C42347K4a) this.A00;
                View view = (View) obj;
                MontageBackgroundColor montageBackgroundColor = c42347K4a.A0B.A0Q.A0O;
                if (montageBackgroundColor == null) {
                    if (view != null) {
                        return c42347K4a.A07.A0Q(view);
                    }
                    return null;
                }
                C42041JuR c42041JuR = c42347K4a.A07;
                c42041JuR.A0r(montageBackgroundColor);
                if (view != null) {
                    return c42041JuR.A0P(view);
                }
                return null;
            case 1:
            case 2:
            case 6:
            case 11:
            case 12:
            default:
                return ((Function1) this.A00).invoke(obj);
            case 3:
                GraphQLResult graphQLResult = (GraphQLResult) obj;
                C38951Icv c38951Icv = (C38951Icv) this.A00;
                if (graphQLResult == null) {
                    throw AnonymousClass001.A0O();
                }
                c38951Icv.A04 = AbstractC33463Fq2.A00(graphQLResult);
                return AnonymousClass001.A0K();
            case 4:
                GraphQLResult graphQLResult2 = (GraphQLResult) obj;
                if (graphQLResult2 == null) {
                    throw AnonymousClass001.A0O();
                }
                C38050I5r c38050I5rA00 = AbstractC33463Fq2.A00(graphQLResult2);
                if (c38050I5rA00 != null && c38050I5rA00.getBooleanValue(-2109392274)) {
                    ((C38957Id1) this.A00).A00 = new BigDecimal(c38050I5rA00.getIntValue(1286592507));
                }
                return true;
            case 5:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                boolean booleanValue = false;
                boolean booleanValue2 = false;
                boolean booleanValue3 = false;
                String strA0t = null;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    HT4 ht4 = (HT4) obj2;
                    if (ht4.A0L(1026442562, I66.class, 1602613840) != null && C18N.A0J(ht4, I66.class, 1026442562, 1602613840).A0L(1226297707, I65.class, -1306476708) != null) {
                        HT4 ht4A0J = C18N.A0J(C18N.A0J(ht4, I66.class, 1026442562, 1602613840), I65.class, 1226297707, -1306476708);
                        Preconditions.checkNotNull(ht4A0J);
                        booleanValue3 = ht4A0J.getBooleanValue(1422692302);
                        booleanValue2 = ht4A0J.getBooleanValue(-265953066);
                        strA0t = ht4A0J.A0t(1719045504);
                        booleanValue = ht4A0J.getBooleanValue(-1426590804);
                    }
                }
                P2mPaymentConfig p2mPaymentConfig2 = new P2mPaymentConfig();
                p2mPaymentConfig2.A02 = booleanValue;
                p2mPaymentConfig2.A03 = booleanValue2;
                p2mPaymentConfig2.A04 = booleanValue3;
                p2mPaymentConfig2.A01 = strA0t;
                p2mPaymentConfig2.A00 = null;
                p2mPaymentConfig = p2mPaymentConfig2;
                break;
            case 7:
                MY2 my2 = (MY2) this.A00;
                P2pPaymentData p2pPaymentData = my2.A04;
                P2pPaymentConfig p2pPaymentConfig = my2.A03;
                MSh mSh = new MSh();
                mSh.A02 = p2pPaymentData;
                mSh.A01 = p2pPaymentConfig;
                mSh.A00 = (MG4) obj;
                p2mPaymentConfig = mSh;
                break;
            case 8:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (obj3 = abstractC1519679d2.A03) == null) {
                    return null;
                }
                HT4 ht42 = (HT4) obj3;
                if (ht42.A0L(-803632390, I6B.class, 402637396) == null) {
                    return null;
                }
                String strA0t2 = C18N.A0J(ht42, I6B.class, -803632390, 402637396).A0t(1729455531);
                ImmutableList immutableListA0R = AbstractC93764aE.A0R(C18N.A0J(ht42, I6B.class, -803632390, 402637396), 1203480039);
                J86 j86 = new J86();
                j86.A00 = immutableListA0R;
                j86.A01 = strA0t2;
                p2mPaymentConfig = j86;
                break;
                break;
            case 9:
                C58462jc c58462jcA0K = C18N.A0K((C38102I7r) obj, 693933935, 684260477);
                if (c58462jcA0K == null) {
                    return null;
                }
                return c58462jcA0K.A0m();
            case 10:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (obj4 = abstractC1519679d3.A03) == null) {
                    return null;
                }
                return C18N.A0K((HT4) obj4, 457017913, -735897460).A1K(540141662, 1926109530);
            case 13:
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C4GG c4ggA0p = AbstractC36437HSs.A0p(((C39068Ife) this.A00).A00);
                while (c4ggA0p.hasNext()) {
                    JS4 js4A11 = AbstractC36435HSq.A11(c4ggA0p);
                    if (js4A11.A00 == ((JS4) entry.getKey()).A00) {
                        key = js4A11;
                    }
                }
                return key;
            case 14:
                return Integer.valueOf(((JS4) obj).A00);
            case 15:
                AbstractC40990JaK abstractC40990JaK = (AbstractC40990JaK) obj;
                C39071Ifh c39071Ifh = (C39071Ifh) this.A00;
                return new ImmutableEntry(c39071Ifh.A04().get(AnonymousClass001.A01(abstractC40990JaK.A01())), c39071Ifh.A03().get(AnonymousClass001.A01(abstractC40990JaK.A00())));
            case 16:
                JU3 ju3 = new JU3();
                HT4 ht4A0J2 = C18N.A0J((HT4) ((HT4) ((AbstractC1519679d) obj).A03).A0O(I7Z.class, -880672893), I7Y.class, 1850695975, -1822604258);
                if (ht4A0J2 != null) {
                    ht4A0J2.A0t(507156368);
                    ju3.A01 = AbstractC36437HSs.A12(ht4A0J2, 962034828);
                    ju3.A00 = AbstractC36437HSs.A12(ht4A0J2, 725577993);
                    ju3.A02 = AbstractC36437HSs.A12(ht4A0J2, -1908627920);
                    ht4A0J2.A0t(2097666357);
                    ht4A0J2.A0t(-2010541977);
                    ju3.A05 = AbstractC36437HSs.A12(ht4A0J2, 1962911923);
                    ju3.A03 = AbstractC36437HSs.A12(ht4A0J2, -1295494462);
                    ju3.A04 = AbstractC36437HSs.A12(ht4A0J2, 1759326522);
                    ju3.A06 = AbstractC36437HSs.A12(ht4A0J2, -1518833602);
                }
                return ju3;
            case 17:
                return new C39333InE(((C39335InG) this.A00).A00.A00, obj);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return p2mPaymentConfig;
    }

    public KJ7(Function1 function1, int i) {
        this.f2436$t = i;
        this.A00 = function1;
    }
}

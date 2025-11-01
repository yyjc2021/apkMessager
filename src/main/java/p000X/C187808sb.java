package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.CQLResultSet;
import com.facebook.tigon.tigonhuc.HucClient;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.8sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187808sb implements InterfaceC90064Id {

    /* renamed from: $t */
    public final int f533$t;
    public final Object A00;
    public final String A01;

    @NeverInline
    public C187808sb(String str, Object obj, int i) {
        this.f533$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC90064Id
    public void CQS(Map map) {
        int i;
        C1070751e c1070751e;
        Object c183488kJ;
        switch (this.f533$t) {
            case 0:
                if (map != null) {
                    ((C5LA) this.A00).A02.setResult(MailboxFeature.getNonNullNotificationValue(C22C.A00, map, this.A01, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS));
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 1:
                if (map != null) {
                    L7B l7b = C5XP.A00;
                    MailboxFeature.getNonNullNotificationValue(l7b, map, this.A01, 8);
                    ((C5XQ) this.A00).A01.setResult(new C5XS((String) map.get(l7b.A00(7))));
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 2:
                C183478kI c183478kI = (C183478kI) this.A00;
                i = c183478kI.A03;
                AbstractC1070851f.A05(i);
                if (map != null) {
                    L7B l7b2 = C37771kB.A00;
                    String str = this.A01;
                    CQLResultSet cQLResultSet = (CQLResultSet) MailboxFeature.getNonNullNotificationValue(l7b2, map, str, 20);
                    CQLResultSet cQLResultSet2 = (CQLResultSet) MailboxFeature.getNonNullNotificationValue(l7b2, map, str, 8);
                    CQLResultSet cQLResultSet3 = (CQLResultSet) MailboxFeature.getNonNullNotificationValue(l7b2, map, str, 7);
                    CQLResultSet cQLResultSet4 = (CQLResultSet) map.get(l7b2.A00(19));
                    CQLResultSet cQLResultSet5 = (CQLResultSet) map.get(l7b2.A00(18));
                    Number number = (Number) map.get(l7b2.A00(16));
                    Number number2 = (Number) map.get(l7b2.A00(14));
                    Number number3 = (Number) map.get(l7b2.A00(12));
                    Number number4 = (Number) map.get(l7b2.A00(10));
                    CQLResultSet cQLResultSet6 = (CQLResultSet) map.get(l7b2.A00(0));
                    c1070751e = c183478kI.A05;
                    C112335Oa c112335Oa = new C112335Oa(cQLResultSet);
                    C112345Ob c112345Ob = new C112345Ob(cQLResultSet2);
                    C112355Oc c112355Oc = new C112355Oc(cQLResultSet3);
                    C112365Od c112365Od = cQLResultSet4 == null ? null : new C112365Od(cQLResultSet4);
                    c183488kJ = new C183488kJ(cQLResultSet6 != null ? new C112375Oe(cQLResultSet6) : null, c112355Oc, c112345Ob, cQLResultSet5 == null ? null : new C112385Of(cQLResultSet5), c112365Od, c112335Oa, number, number2, number3, number4);
                    c1070751e.setResult(c183488kJ);
                    AbstractC1070851f.A04(i);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            case 3:
                C126975ya c126975ya = (C126975ya) this.A00;
                i = c126975ya.A00;
                AbstractC1070851f.A05(i);
                if (map != null) {
                    L7B l7b3 = C877146l.A00;
                    String str2 = (String) map.get(l7b3.A00(60));
                    String str3 = (String) map.get(l7b3.A00(64));
                    MailboxFeature.getNonNullNotificationValue(l7b3, map, this.A01, 56);
                    c1070751e = c126975ya.A02;
                    c183488kJ = new C126985yd(str2, str3);
                    c1070751e.setResult(c183488kJ);
                    AbstractC1070851f.A04(i);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
            default:
                C80S c80s = (C80S) this.A00;
                i = c80s.A00;
                AbstractC1070851f.A05(i);
                if (map != null) {
                    c80s.A01.setResult(MailboxFeature.getNonNullNotificationValue(C877146l.A00, map, this.A01, 65));
                    AbstractC1070851f.A04(i);
                    return;
                }
                C06D.A02(map);
                throw C0RU.createAndThrow();
        }
    }
}

package p000X;

import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6i9 */
/* loaded from: classes4.dex */
public final class C140716i9 {
    public static final List A06 = new ArrayList();
    public final long A00;
    public final long A01;
    public final long A02;
    public final PrivacyContext A03;
    public final boolean A04;
    public final boolean A05;

    public C140716i9(long j, long j2, long j3, boolean z, boolean z2) {
        this.A01 = j;
        this.A00 = j2;
        this.A02 = j3;
        this.A04 = z;
        this.A05 = z2;
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", "210592065166328");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        this.A03 = privacyContextNewPrivacyContextNative;
    }

    private final void A00(C7JI c7ji) {
        long j = this.A02;
        if (j != 0) {
            PrivacyContext privacyContext = this.A03;
            String str = c7ji.A04;
            Long lValueOf = Long.valueOf(this.A00);
            long j2 = c7ji.A00;
            List list = c7ji.A05;
            Boolean boolValueOf = Boolean.valueOf(this.A04);
            Boolean boolValueOf2 = Boolean.valueOf(this.A05);
            Long l = c7ji.A02;
            Long l2 = c7ji.A03;
            long j3 = c7ji.A01;
            long j4 = this.A01;
            Long lValueOf2 = Long.valueOf(j);
            Object[] objArr = new Object[88];
            System.arraycopy(new Object[]{22, 0L, (byte) 0, null, 22, 0L, (byte) 0, null, 3, 0L, (byte) 0, str, 3, 0L, (byte) 0, null, 3, 0L, (byte) 0, null, 22, 0L, (byte) 0, null, 22, 0L, (byte) 0}, 0, objArr, 0, 27);
            System.arraycopy(new Object[]{null, 22, 0L, (byte) 0, lValueOf, 0, 0L, (byte) 1, Long.valueOf(j2), 8, 0L, (byte) 0, list, 24, 0L, (byte) 0, boolValueOf, 24, 0L, (byte) 0, boolValueOf2, 3, 0L, (byte) 0, null, 3, 0L}, 0, objArr, 27, 27);
            System.arraycopy(new Object[]{(byte) 0, null, 22, 0L, (byte) 0, null, 22, 0L, (byte) 0, l, 22, 0L, (byte) 0, l2, 22, 0L, (byte) 0, null, 0, 0L, (byte) 1, Long.valueOf(j3), 0, 0L, (byte) 1, Long.valueOf(j4), 3}, 0, objArr, 54, 27);
            System.arraycopy(new Object[]{0L, (byte) 0, null, 22, 0L, (byte) 0, lValueOf2}, 0, objArr, 81, 7);
            TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 22, objArr, C7WE.A00);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0050, code lost:
    
        if (r1.isEmpty() == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Integer num, Long l, Long l2, String str, List list, long j, long j2) {
        List list2;
        C24750yX.A0G(num, 0);
        C7JI c7ji = new C7JI();
        c7ji.A00 = j;
        c7ji.A01 = j2;
        c7ji.A02 = l;
        c7ji.A03 = l2;
        c7ji.A05 = list;
        c7ji.A04 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (this.A05) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                list2 = A06;
            } else if (iIntValue == 1) {
                list2 = A06;
                list2.clear();
            } else {
                if (iIntValue != 2) {
                    List list3 = A06;
                    list3.add(c7ji);
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        A00((C7JI) it.next());
                    }
                    list3.clear();
                    return;
                }
                list2 = A06;
            }
            list2.add(c7ji);
            return;
        }
        A00(c7ji);
    }
}

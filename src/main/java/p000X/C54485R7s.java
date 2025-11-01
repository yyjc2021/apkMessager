package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.R7s */
/* loaded from: classes10.dex */
public final class C54485R7s implements InterfaceC55699Rn0 {
    public C177158Rg A00;

    @Override // p000X.InterfaceC55699Rn0
    public int[] B70(List list) {
        int i;
        C24750yX.A0G(list, 1);
        Integer numA03 = this.A00.A03();
        int iIntValue = numA03 != null ? numA03.intValue() : 30;
        if (iIntValue <= 0) {
            iIntValue = 30;
        }
        int i2 = iIntValue * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        Iterator it = list.iterator();
        int[] iArr = null;
        while (it.hasNext()) {
            int[] iArr2 = (int[]) it.next();
            int i3 = iArr2[1];
            if (i3 >= i2 && (i = iArr2[0]) < i2 && (iArr == null || i3 < iArr[1] || i > iArr[0])) {
                iArr = iArr2;
            }
        }
        if (iArr == null) {
            iArr = (int[]) AbstractC50864Ofz.A0z(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                int[] iArr3 = (int[]) it2.next();
                int i4 = iArr3[1];
                boolean zA1U = C18O.A1U(i4, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                int i5 = iArr3[0];
                int i6 = iArr[0];
                boolean zA1W = AbstractC22357AkI.A1W(i5, i6);
                boolean zA1P = AnonymousClass001.A1P(i5, i6);
                boolean z = i4 < iArr[1];
                if (zA1U && (zA1W || (zA1P && z))) {
                    iArr = iArr3;
                }
            }
        }
        return iArr;
    }
}

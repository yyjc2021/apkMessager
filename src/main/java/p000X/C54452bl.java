package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54452bl {
    public static C54452bl A04;
    public long A00;
    public final List A03 = new ArrayList();
    public String A01 = XplatRemoteAsset.UNKNOWN;
    public String A02 = XplatRemoteAsset.UNKNOWN;

    public final void A00(String str, String str2, List list, boolean z) {
        List list2 = this.A03;
        synchronized (list2) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                AbstractC63262tc abstractC63262tc = ((C1W7) it.next()).A00;
                AbstractC63262tc.A03(abstractC63262tc, new C57192hH(abstractC63262tc, str, str2, list, z), 2);
            }
        }
    }

    public final void A01(String str, String str2, List list, boolean z) {
        List list2 = this.A03;
        synchronized (list2) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                AbstractC63262tc abstractC63262tc = ((C1W7) it.next()).A00;
                AbstractC63262tc.A03(abstractC63262tc, new C74843bx(abstractC63262tc, str, str2, list, z), 3);
            }
        }
    }

    public final void A02(String str, List list, int i, boolean z) {
        List<C1W7> list2 = this.A03;
        synchronized (list2) {
            for (C1W7 c1w7 : list2) {
                String str2 = this.A01;
                String str3 = this.A02;
                long j = this.A00;
                AbstractC63262tc abstractC63262tc = c1w7.A00;
                AbstractC63262tc.A03(abstractC63262tc, new C57182hG(abstractC63262tc, str2, str3, str, list, i, j, z), 1);
                this.A01 = XplatRemoteAsset.UNKNOWN;
            }
        }
    }
}

package p000X;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KVE implements Runnable {
    public static final String __redex_internal_original_name = "TTRCQuickEventListener$1";
    public final /* synthetic */ C40164J3d A00;
    public final /* synthetic */ C29441Jj A01;

    public KVE(C40164J3d c40164J3d, C29441Jj c29441Jj) {
        this.A01 = c29441Jj;
        this.A00 = c40164J3d;
    }

    @Override // java.lang.Runnable
    public void run() {
        int length;
        C40164J3d c40164J3d = this.A00;
        int i = c40164J3d.A00;
        C29441Jj c29441Jj = this.A01;
        if (((C139996gs) c29441Jj.A02.get()).A01(i) != null) {
            Map map = c29441Jj.A03;
            Integer numValueOf = Integer.valueOf(i);
            List listA0t = (List) map.get(numValueOf);
            if (listA0t == null) {
                listA0t = AnonymousClass001.A0t();
                int[] iArr = c29441Jj.A00;
                if (iArr == null || (length = iArr.length) == 0) {
                    c29441Jj.A00 = new int[]{i};
                } else {
                    int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
                    c29441Jj.A00 = iArrCopyOf;
                    iArrCopyOf[length] = i;
                }
                C18N.A0V(c29441Jj.A01).updateListenerMarkers();
            }
            listA0t.add(c40164J3d);
            map.put(numValueOf, listA0t);
        }
    }
}

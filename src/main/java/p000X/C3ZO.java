package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.3ZO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3ZO implements Runnable {
    public static final String __redex_internal_original_name = "TTRCQuickEventListener$2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C29451Jk A01;
    public final /* synthetic */ C29441Jj A02;

    public C3ZO(C29451Jk c29451Jk, C29441Jj c29441Jj, int i) {
        this.A02 = c29441Jj;
        this.A01 = c29451Jk;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        int length;
        C29451Jk c29451Jk = this.A01;
        boolean zA1O = AnonymousClass001.A1O(c29451Jk.A00);
        C29441Jj c29441Jj = this.A02;
        Map map = c29441Jj.A03;
        int i = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        List list = (List) (zA1O ? map.get(numValueOf) : map.remove(numValueOf));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C89744Gn c89744Gn = ((C40164J3d) it.next()).A01;
                if (c89744Gn != null) {
                    c89744Gn.A00(c29451Jk);
                }
            }
        }
        if (zA1O) {
            return;
        }
        int[] iArr = c29441Jj.A00;
        int i2 = 0;
        if (iArr == null || (length = iArr.length) == 0) {
            return;
        }
        int i3 = length - 1;
        int[] iArr2 = new int[i3];
        int i4 = 0;
        do {
            int i5 = iArr[i2];
            if (i5 != i) {
                if (i4 == i3) {
                    return;
                }
                iArr2[i4] = i5;
                i4++;
            }
            i2++;
        } while (i2 < length);
        c29441Jj.A00 = iArr2;
        C18N.A0V(c29441Jj.A01).updateListenerMarkers();
    }
}

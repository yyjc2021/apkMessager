package p000X;

import android.view.MenuItem;
import com.facebook.orca.R;

/* renamed from: X.Gb4 */
/* loaded from: classes7.dex */
public final class C34532Gb4 implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f1803$t;
    public final Object A00;

    public C34532Gb4(Object obj, int i) {
        this.f1803$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x001b, code lost:
    
        if (r0 != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x001d, code lost:
    
        r1.CdK();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x002e, code lost:
    
        if (r0 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0030, code lost:
    
        r1.Bq1();
     */
    @Override // p000X.InterfaceC44202Ksk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onMenuItemClick(MenuItem menuItem) {
        HPK hpk;
        switch (this.f1803$t) {
            case 0:
                ((C35028GjL) this.A00).A01(menuItem.getItemId());
                break;
            case 1:
                C31966EwW c31966EwW = (C31966EwW) this.A00;
                if (menuItem != null && menuItem.getItemId() == R.id._name_removed__res_0x7f0b12ec) {
                    c31966EwW.A01.Buc();
                    break;
                }
                break;
            default:
                C24750yX.A0G(menuItem, 0);
                int itemId = menuItem.getItemId();
                if (itemId != R.id._name_removed__res_0x7f0b0892) {
                    if (itemId == R.id._name_removed__res_0x7f0b13e8) {
                        G5L g5l = (G5L) this.A00;
                        boolean z = g5l.A04;
                        hpk = g5l.A03;
                        break;
                    }
                } else {
                    G5L g5l2 = (G5L) this.A00;
                    boolean z2 = g5l2.A04;
                    hpk = g5l2.A03;
                    break;
                }
                break;
        }
        return true;
    }
}

package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.NfZ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49043NfZ implements OTA {
    public final /* synthetic */ MYA A00;

    public C49043NfZ(MYA mya) {
        this.A00 = mya;
    }

    @Override // p000X.OTA
    public void ASY(String str, boolean z) {
        MYA mya = this.A00;
        C18N.A1O(str, true, mya.A03);
        Map map = mya.A04;
        List listA0y = AbstractC44810L6p.A0y(str, map);
        if (listA0y != null) {
            Iterator it = listA0y.iterator();
            while (it.hasNext()) {
                ((OT9) it.next()).ASU();
            }
        }
        List listA0y2 = AbstractC44810L6p.A0y(str, map);
        if (listA0y2 != null) {
            listA0y2.clear();
        }
    }
}

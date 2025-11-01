package p000X;

import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: X.DVp, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28346DVp implements InterfaceC36356HPh {
    public C28540DcU A00;
    public C1071251k A01;
    public WeakHashMap A02;

    @Override // p000X.InterfaceC36356HPh
    public /* bridge */ /* synthetic */ void Cmg(View view, Object obj) {
        C25817CEd c25817CEd = (C25817CEd) obj;
        C24750yX.A0G(c25817CEd, 1);
        WeakHashMap weakHashMap = this.A02;
        C36509HWk c36509HWk = (C36509HWk) weakHashMap.get(c25817CEd.A00.A00());
        if (c36509HWk == null) {
            C23908BQl c23908BQl = c25817CEd.A00;
            if (c23908BQl == null || c23908BQl.A00() == null) {
                c36509HWk = C36509HWk.A07;
            } else {
                String strA00 = c23908BQl.A00();
                C36509HWk c36509HWk2 = C36509HWk.A07;
                C28540DcU c28540DcU = this.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(c28540DcU);
                c36509HWk = new C36509HWk(c36509HWk2, c23908BQl, null, strA00, arrayListA0t);
            }
            C24750yX.A0F(c36509HWk);
            weakHashMap.put(c25817CEd.A00.A00(), c36509HWk);
        }
        this.A01.A04(view, c36509HWk);
    }

    @Override // p000X.InterfaceC36356HPh
    public void DH8(View view) {
        this.A01.A02(view);
    }
}

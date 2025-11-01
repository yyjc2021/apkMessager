package p000X;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes7.dex */
public final class Gz9 implements InterfaceC36356HPh {
    public H95 A00;
    public C1071251k A01;
    public WeakHashMap A02;

    @Override // p000X.InterfaceC36356HPh
    public /* bridge */ /* synthetic */ void Cmg(View view, Object obj) {
        FDH fdh = (FDH) obj;
        C24750yX.A0G(fdh, 1);
        WeakHashMap weakHashMap = this.A02;
        C36509HWk c36509HWk = (C36509HWk) weakHashMap.get(AbstractC33381Foa.A00(fdh.A00));
        if (c36509HWk == null) {
            GL6 gl6 = fdh.A00;
            if (gl6 == null || AbstractC33381Foa.A00(gl6) == null) {
                c36509HWk = C36509HWk.A07;
            } else {
                GL6 gl62 = fdh.A00;
                c36509HWk = new C36509HWk(C36509HWk.A07, gl62, null, AbstractC33381Foa.A00(gl62), ECG.A15(this.A00));
            }
            C24750yX.A0F(c36509HWk);
            weakHashMap.put(AbstractC33381Foa.A00(fdh.A00), c36509HWk);
        }
        this.A01.A04(view, c36509HWk);
    }

    @Override // p000X.InterfaceC36356HPh
    public void DH8(View view) {
        this.A01.A02(view);
    }
}

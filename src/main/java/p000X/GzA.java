package p000X;

import android.view.View;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import java.util.WeakHashMap;

/* loaded from: classes7.dex */
public final class GzA implements InterfaceC36356HPh {
    public H94 A00;
    public C1071251k A01;
    public WeakHashMap A02;

    @Override // p000X.InterfaceC36356HPh
    public /* bridge */ /* synthetic */ void Cmg(View view, Object obj) {
        FDI fdi = (FDI) obj;
        C1071251k c1071251k = this.A01;
        if (c1071251k == null || fdi == null) {
            return;
        }
        WeakHashMap weakHashMap = this.A02;
        BroadcastFlowMnetItem broadcastFlowMnetItem = fdi.A00;
        C36509HWk c36509HWk = (C36509HWk) weakHashMap.get(broadcastFlowMnetItem == null ? null : AbstractC33349Fo4.A00(broadcastFlowMnetItem));
        if (c36509HWk == null) {
            BroadcastFlowMnetItem broadcastFlowMnetItem2 = fdi.A00;
            if (broadcastFlowMnetItem2 == null || AbstractC33349Fo4.A00(broadcastFlowMnetItem2) == null) {
                c36509HWk = C36509HWk.A07;
                C24750yX.A0D(c36509HWk);
            } else {
                BroadcastFlowMnetItem broadcastFlowMnetItem3 = fdi.A00;
                c36509HWk = new C36509HWk(C36509HWk.A07, broadcastFlowMnetItem3, null, broadcastFlowMnetItem3 == null ? null : AbstractC33349Fo4.A00(broadcastFlowMnetItem3), ECG.A15(this.A00));
            }
            BroadcastFlowMnetItem broadcastFlowMnetItem4 = fdi.A00;
            weakHashMap.put(broadcastFlowMnetItem4 == null ? null : AbstractC33349Fo4.A00(broadcastFlowMnetItem4), c36509HWk);
        }
        c1071251k.A04(view, c36509HWk);
    }

    @Override // p000X.InterfaceC36356HPh
    public void DH8(View view) {
        C1071251k c1071251k = this.A01;
        if (c1071251k != null) {
            c1071251k.A02(view);
        }
    }
}

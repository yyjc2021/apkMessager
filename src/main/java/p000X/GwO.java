package p000X;

import android.widget.Button;
import java.util.List;

/* loaded from: classes7.dex */
public final class GwO implements E8Q {
    public final /* synthetic */ C32823Fcq A00;
    public final /* synthetic */ List A01;

    public GwO(C32823Fcq c32823Fcq, List list) {
        this.A00 = c32823Fcq;
        this.A01 = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0039  */
    @Override // p000X.E8Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void CAI(int i, boolean z) {
        C32823Fcq c32823Fcq = this.A00;
        C40371pX c40371pX = (C40371pX) C273418w.A0D(c32823Fcq.A05);
        List list = this.A01;
        c40371pX.A00(AbstractC10760Rg.A0Z("Click on choice: ", ((C35511Gta) list.get(i)).A02), C0RG.A0j);
        c32823Fcq.A00 = i;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c32823Fcq.A03;
        int size = list.size();
        C24750yX.A0K(dialogInterfaceC37358Hog, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
        Button button = dialogInterfaceC37358Hog.A00.A0K;
        if (button != null) {
            int i2 = c32823Fcq.A00;
            if (i2 >= 0) {
                boolean z2 = i2 < size;
                button.setEnabled(z2);
            }
        }
        HNM hnm = c32823Fcq.A09;
        if (hnm != null) {
            hnm.Bku(c32823Fcq.A00);
        }
    }
}

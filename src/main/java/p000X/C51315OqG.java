package p000X;

import java.util.Collections;
import java.util.Map;

/* renamed from: X.OqG, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51315OqG implements InterfaceC55930Rsg {
    public final /* synthetic */ C104054tn A00;

    public C51315OqG(C104054tn c104054tn) {
        this.A00 = c104054tn;
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        C104054tn c104054tn = this.A00;
        C7Bq c7Bq = (C7Bq) c104054tn.A01.get(this);
        if (c7Bq != null) {
            C104054tn.A00(this, c104054tn, new C52312PkR(null, null, "Cancellation", Collections.emptyMap(), 0, c7Bq.A03.A00, true, false));
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        C24750yX.A0G(c53928Qj7, 0);
        Map map = this.A00.A01;
        C7Bq c7Bq = (C7Bq) map.get(this);
        if (c7Bq != null) {
            c7Bq.A01 = c53928Qj7;
            c7Bq.A00 = null;
            c7Bq.A02 = true;
            synchronized (c7Bq) {
                c7Bq.notify();
            }
            map.remove(this);
        }
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        C104054tn.A00(this, this.A00, c52312PkR);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
    }
}

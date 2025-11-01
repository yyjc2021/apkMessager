package p000X;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R4X implements InterfaceC56120RwL {
    public final Uri A00;
    public final /* synthetic */ C54015Qlr A01;

    public R4X(Uri uri, C54015Qlr c54015Qlr) {
        this.A01 = c54015Qlr;
        this.A00 = uri;
    }

    @Override // p000X.InterfaceC56120RwL
    public void BsM(long j) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        C24750yX.A0G(c53928Qj7, 0);
        C54015Qlr c54015Qlr = this.A01;
        Uri uri = this.A00;
        synchronized (c54015Qlr) {
            c54015Qlr.A01 = null;
            Map map = c54015Qlr.A0E;
            String str = c53928Qj7.A05;
            C52756Psr c52756Psr = new C52756Psr();
            c52756Psr.A01 = str;
            map.put(uri, c52756Psr);
            if (c54015Qlr.A0E.size() != c54015Qlr.A0D.size() || c54015Qlr.A09 == null) {
                C54015Qlr.A02(c54015Qlr);
            } else {
                C54015Qlr.A01(c54015Qlr);
            }
        }
    }

    @Override // p000X.InterfaceC56120RwL
    public void C4J(Exception exc, String str, String str2, Map map, int i, long j, boolean z) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        C24750yX.A0G(c52312PkR, 0);
        C54015Qlr.A00(c52312PkR, this.A01);
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5t(String str, Map map) {
    }

    @Override // p000X.InterfaceC56120RwL
    public void C5u(String str, Map map, boolean z) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTI(long j, boolean z) {
    }

    @Override // p000X.InterfaceC56120RwL
    public void CTN(String str, Map map) {
    }

    @Override // p000X.InterfaceC56120RwL
    public void CbM(QPH qph) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
    }
}

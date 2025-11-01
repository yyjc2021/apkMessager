package p000X;

import java.util.Map;

/* renamed from: X.R8m */
/* loaded from: classes10.dex */
public final class C54504R8m implements InterfaceC55811Rq6 {
    public final /* synthetic */ C53725QZo A00;

    public C54504R8m(C53725QZo c53725QZo) {
        this.A00 = c53725QZo;
    }

    @Override // p000X.InterfaceC55811Rq6
    public void C1b() {
        C53725QZo c53725QZo = this.A00;
        Object obj = c53725QZo.A06.get();
        if (c53725QZo.A00 == null || obj == null) {
            return;
        }
        synchronized (c53725QZo) {
            c53725QZo.A09.put(EnumC52175Pef.A04, PeH.A03);
            C53725QZo.A01(c53725QZo);
        }
    }

    @Override // p000X.InterfaceC55811Rq6
    public /* bridge */ /* synthetic */ void C1m(Object obj) {
        if (obj == null) {
            this.A00.A05.logError("Model download callback succeeded but path null", null);
            C1b();
            return;
        }
        C53725QZo c53725QZo = this.A00;
        synchronized (c53725QZo) {
            Map map = c53725QZo.A09;
            EnumC52175Pef enumC52175Pef = EnumC52175Pef.A04;
            map.put(enumC52175Pef, PeH.A02);
            c53725QZo.A08.put(enumC52175Pef, obj);
            C53725QZo.A00(c53725QZo);
        }
    }
}

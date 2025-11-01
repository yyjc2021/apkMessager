package p000X;

import java.util.Map;

/* renamed from: X.R8n */
/* loaded from: classes10.dex */
public final class C54505R8n implements InterfaceC55811Rq6 {
    public final /* synthetic */ C53725QZo A00;

    public C54505R8n(C53725QZo c53725QZo) {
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
            Map map = c53725QZo.A09;
            EnumC52175Pef enumC52175Pef = EnumC52175Pef.A06;
            PeH peH = PeH.A03;
            map.put(enumC52175Pef, peH);
            map.put(EnumC52175Pef.A07, peH);
            map.put(EnumC52175Pef.A05, peH);
            C53725QZo.A01(c53725QZo);
        }
    }

    @Override // p000X.InterfaceC55811Rq6
    public /* bridge */ /* synthetic */ void C1m(Object obj) {
        Map map = (Map) obj;
        if (map == null) {
            this.A00.A05.logError("Model download callback succeeded but results null", null);
            C1b();
            return;
        }
        C53725QZo c53725QZo = this.A00;
        synchronized (c53725QZo) {
            Map map2 = c53725QZo.A09;
            EnumC52175Pef enumC52175Pef = EnumC52175Pef.A06;
            PeH peH = PeH.A02;
            map2.put(enumC52175Pef, peH);
            EnumC52175Pef enumC52175Pef2 = EnumC52175Pef.A07;
            map2.put(enumC52175Pef2, peH);
            EnumC52175Pef enumC52175Pef3 = EnumC52175Pef.A05;
            map2.put(enumC52175Pef3, peH);
            Map map3 = c53725QZo.A08;
            map3.put(enumC52175Pef, map.get(PeG.A03));
            map3.put(enumC52175Pef2, map.get(PeG.A04));
            map3.put(enumC52175Pef3, map.get(PeG.A02));
            C53725QZo.A00(c53725QZo);
        }
    }
}

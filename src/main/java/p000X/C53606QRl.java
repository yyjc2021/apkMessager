package p000X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.QRl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53606QRl {
    public long A00;
    public final InterfaceC56076RvQ A01;
    public final Map A02;

    public C53606QRl(InterfaceC56076RvQ interfaceC56076RvQ, C53734QZx c53734QZx, Map map) {
        C24750yX.A0G(interfaceC56076RvQ, 3);
        HashMap mapA0w = AnonymousClass001.A0w();
        this.A02 = mapA0w;
        if (map != null) {
            mapA0w.putAll(map);
        }
        if (!mapA0w.containsKey("media_type")) {
            mapA0w.put("media_type", "video");
        }
        if (c53734QZx != null) {
            HashMap mapA0w2 = AnonymousClass001.A0w();
            int i = c53734QZx.A0C;
            if (i != 0) {
                mapA0w2.put("target_width", String.valueOf(i));
            }
            int i2 = c53734QZx.A0A;
            if (i2 != 0) {
                mapA0w2.put("target_height", String.valueOf(i2));
            }
            if (c53734QZx.A00() != 0) {
                mapA0w2.put("target_bit_rate", String.valueOf(c53734QZx.A00()));
            }
            mapA0w2.put("target_rotation_angle", String.valueOf(c53734QZx.A05));
            mapA0w.putAll(mapA0w2);
        }
        this.A01 = interfaceC56076RvQ;
    }

    public final void A00() {
        InterfaceC56076RvQ interfaceC56076RvQ = this.A01;
        Q8G.A00(interfaceC56076RvQ, null, "media_upload_process_cancel", this.A02, InterfaceC56076RvQ.A00(interfaceC56076RvQ, this.A00));
    }

    public final void A01() {
        InterfaceC56076RvQ interfaceC56076RvQ = this.A01;
        Q8G.A00(interfaceC56076RvQ, null, C18M.A00(1558), this.A02, InterfaceC56076RvQ.A00(interfaceC56076RvQ, this.A00));
    }

    public final void A02() {
        InterfaceC56076RvQ interfaceC56076RvQ = this.A01;
        this.A00 = interfaceC56076RvQ.now();
        Q8G.A00(interfaceC56076RvQ, null, C18M.A00(1557), this.A02, -1L);
    }

    public final void A03(Exception exc) {
        String strA00 = C18M.A00(1555);
        InterfaceC56076RvQ interfaceC56076RvQ = this.A01;
        Q8G.A00(interfaceC56076RvQ, exc, strA00, this.A02, InterfaceC56076RvQ.A00(interfaceC56076RvQ, this.A00));
    }

    public final void A04(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A02.put(str, str2);
    }
}

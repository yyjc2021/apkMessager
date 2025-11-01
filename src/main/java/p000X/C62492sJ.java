package p000X;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.2sJ */
/* loaded from: classes2.dex */
public final class C62492sJ implements InterfaceC75533dD {

    /* renamed from: $t */
    public final int f169$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C62492sJ(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f169$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
        this.A03 = obj4;
    }

    @Override // p000X.InterfaceC75533dD
    public /* bridge */ /* synthetic */ Object DEs(C53032Yd c53032Yd) throws IOException {
        Map mapUnmodifiableMap;
        if (this.f169$t == 0) {
            C54082b7 c54082b7 = (C54082b7) this.A02;
            InterfaceC75533dD interfaceC75533dD = (InterfaceC75533dD) this.A01;
            Executor executor = (Executor) this.A03;
            ExecutorService executorService = C53032Yd.A0C;
            try {
                executor.execute(new RunnableC54322bW(interfaceC75533dD, c53032Yd, c54082b7));
                return null;
            } catch (Exception e) {
                c54082b7.A01(new C74383b4("An exception was thrown by an Executor", e));
                return null;
            }
        }
        if (c53032Yd.A08() || (c53032Yd.A09() && (c53032Yd.A06() instanceof CancellationException))) {
            ((InterfaceC90394Jt) this.A02).CMc((C4Hb) this.A03, "DiskCacheProducer");
            ((InterfaceC877346o) this.A01).BtI();
            return null;
        }
        if (c53032Yd.A09()) {
            InterfaceC90394Jt interfaceC90394Jt = (InterfaceC90394Jt) this.A02;
            C4Hb c4Hb = (C4Hb) this.A03;
            interfaceC90394Jt.CMe(c4Hb, "DiskCacheProducer", c53032Yd.A06(), null);
            ((C50462Ke) this.A00).A00.CjS((InterfaceC877346o) this.A01, c4Hb);
            return null;
        }
        C2CF c2cf = (C2CF) c53032Yd.A07();
        C4Hb c4Hb2 = (C4Hb) this.A03;
        C46J c46j = (C46J) c4Hb2;
        C2CD c2cd = c46j.A07;
        if (c2cf == null || C50462Ke.A00(c2cf, c2cd)) {
            InterfaceC90394Jt interfaceC90394Jt2 = (InterfaceC90394Jt) this.A02;
            if (c2cf != null) {
                c2cf.A05();
            }
            interfaceC90394Jt2.CMg(c4Hb2, "DiskCacheProducer", !interfaceC90394Jt2.Crj(c4Hb2, "DiskCacheProducer") ? null : C52792Wy.A00("cached_value_found", String.valueOf(false)));
            ((C50462Ke) this.A00).A00.CjS((InterfaceC877346o) this.A01, c4Hb2);
            return null;
        }
        InterfaceC90394Jt interfaceC90394Jt3 = (InterfaceC90394Jt) this.A02;
        int iA05 = c2cf.A05();
        if (interfaceC90394Jt3.Crj(c4Hb2, "DiskCacheProducer")) {
            String strValueOf = String.valueOf(true);
            String strValueOf2 = String.valueOf(iA05);
            HashMap map = new HashMap(2);
            map.put("cached_value_found", strValueOf);
            map.put("encodedImageSize", strValueOf2);
            mapUnmodifiableMap = Collections.unmodifiableMap(map);
        } else {
            mapUnmodifiableMap = null;
        }
        interfaceC90394Jt3.CMg(c4Hb2, "DiskCacheProducer", mapUnmodifiableMap);
        interfaceC90394Jt3.Cbu(c4Hb2, "DiskCacheProducer", true);
        c46j.CkD("disk", "default");
        c4Hb2.Ck4("encoded_size", Integer.valueOf(c2cf.A05()));
        C2CF.A03(c2cf);
        c4Hb2.Ck4("encoded_width", Integer.valueOf(c2cf.A05));
        C2CF.A03(c2cf);
        c4Hb2.Ck4("encoded_height", Integer.valueOf(c2cf.A01));
        c4Hb2.Ck4("smart_query", c2cf.A0D.get("smart_query"));
        InterfaceC877346o interfaceC877346o = (InterfaceC877346o) this.A01;
        interfaceC877346o.CMz(1.0f);
        interfaceC877346o.CHQ(c2cf, 1);
        c2cf.close();
        return null;
    }
}

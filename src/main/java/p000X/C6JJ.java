package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Map;

/* renamed from: X.6JJ */
/* loaded from: classes4.dex */
public final class C6JJ implements InterfaceC90424Jx {
    public final C0SS A00 = new C0SS(10);

    public C6JJ(C0M4 c0m4) {
        ((C476427v) c0m4.get()).A01(this);
    }

    public final String A00(String str) {
        Map map;
        Object obj;
        if (str == null || (map = (Map) this.A00.A03(str)) == null || (obj = map.get("stream_id")) == null) {
            return null;
        }
        return (String) obj;
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(57);
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVr(C4GI c4gi) {
        C24750yX.A0G(c4gi, 0);
        if (c4gi.AVp() == 57) {
            C158577cB c158577cB = (C158577cB) c4gi;
            C24750yX.A0G(c158577cB, 0);
            P5T p5t = c158577cB.A01;
            if (p5t == null) {
                p5t = null;
            }
            P5T p5t2 = c158577cB.A00;
            if (p5t2 != null) {
                p5t = p5t2;
            } else if (p5t == null) {
                return;
            }
            String str = p5t.videoId;
            C24750yX.A0B(str);
            C0SS c0ss = this.A00;
            if (c0ss.A03(str) == null) {
                ImmutableMap.Builder builderA0O = C18O.A0O();
                builderA0O.put("stream_id", p5t.loapStreamId);
                builderA0O.put(TraceFieldType.StreamType, Integer.valueOf(p5t.loapStreamType));
                builderA0O.put(Property.SYMBOL_Z_ORDER_SOURCE, C116525do.A08.A02);
                c0ss.A05(str, AbstractC93744aC.A0R(builderA0O));
            }
        }
    }
}

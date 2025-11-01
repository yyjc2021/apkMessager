package p000X;

import com.facebook.inject.FbInjector;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class RCE implements InterfaceC55942Rst {
    public EnumC44931LCz A00;
    public Map A01;

    @Override // p000X.InterfaceC55942Rst
    public Map Adt(C52402Pmi c52402Pmi) {
        Map map = this.A01;
        return map == null ? C05A.A0E() : map;
    }

    @Override // p000X.InterfaceC55942Rst
    public Map AmG(C52402Pmi c52402Pmi) {
        HashMap mapA0w = AnonymousClass001.A0w();
        try {
            mapA0w.put("Stream-Id", AbstractC44810L6p.A0r("stream_id", C18N.A18(c52402Pmi.A00)));
            Map map = this.A01;
            if (map != null) {
                mapA0w.putAll(map);
            }
            return mapA0w;
        } catch (JSONException e) {
            throw new IllegalArgumentException("Invalid start Response", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0011  */
    @Override // p000X.InterfaceC55942Rst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map B8y(C53928Qj7 c53928Qj7, C52402Pmi c52402Pmi, C53769Qah c53769Qah) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (c52402Pmi != null) {
            try {
                String str = c52402Pmi.A00;
                if (str != null) {
                    boolean z = str.length() == 0;
                    if (!z) {
                        mapA0w.put("Stream-Id", AbstractC44810L6p.A0r("stream_id", C18N.A18(str)));
                    }
                }
            } catch (JSONException e) {
                throw new IllegalArgumentException("Invalid start response", e);
            }
        }
        if (c53769Qah == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC44810L6p.A1M("Segment-Type", mapA0w, c53769Qah.A04.value);
        AbstractC44810L6p.A1N("Segment-Start-Offset", mapA0w, c53769Qah.A03);
        Map map = this.A01;
        if (map != null) {
            mapA0w.putAll(map);
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC55942Rst
    public Map BFG(C53733QZw c53733QZw, C54044Qmv c54044Qmv) {
        if (!(this instanceof C51855P6m)) {
            Map map = this.A01;
            return map == null ? C05A.A0E() : map;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C51855P6m.A00(AbstractC93754aD.A0N(FbInjector.A00()), (C51855P6m) this, mapA0w);
        return mapA0w;
    }

    @Override // p000X.InterfaceC55942Rst
    public EnumC44931LCz BKp() {
        return this.A00;
    }
}

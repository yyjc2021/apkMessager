package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;

/* renamed from: X.PKg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51884PKg extends C51892PKv implements Serializable {
    public static final long serialVersionUID = 1;

    @Override // p000X.C51892PKv
    public void A08(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        Object obj2;
        String str = ((C51883PKf) this)._attrName;
        C38911mC c38911mC = (C38911mC) abstractC90784Lo.A00;
        Map map = c38911mC.A00;
        if (map == null || (obj2 = map.get(str)) == null ? (obj2 = c38911mC._shared.get(str)) == null : obj2 == C38911mC.A02) {
            if (this._nullSerializer != null) {
                c4mk.A0y(this._name);
                this._nullSerializer.A0D(c4mk, abstractC90784Lo, null);
                return;
            }
            return;
        }
        JsonSerializer jsonSerializerA01 = AbstractC51172OlW.A01(abstractC90784Lo, this, obj2);
        Object obj3 = this._suppressableValue;
        if (obj3 == null || !AbstractC51172OlW.A02(jsonSerializerA01, abstractC90784Lo, obj3, obj2)) {
            if (obj2 == obj && A0B(c4mk, jsonSerializerA01, abstractC90784Lo)) {
                return;
            }
            c4mk.A0y(this._name);
            AbstractC111145Jc abstractC111145Jc = this._typeSerializer;
            if (abstractC111145Jc == null) {
                jsonSerializerA01.A0D(c4mk, abstractC90784Lo, obj2);
            } else {
                jsonSerializerA01.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, obj2);
            }
        }
    }
}

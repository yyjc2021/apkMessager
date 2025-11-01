package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* renamed from: X.OlW */
/* loaded from: classes10.dex */
public abstract class AbstractC51172OlW implements InterfaceC56093Rvi, Serializable {
    public static final long serialVersionUID = 1;
    public transient List A00;
    public final C57z _metadata;

    public AbstractC51172OlW(C57z c57z) {
        this._metadata = c57z == null ? C57z.A03 : c57z;
    }

    public static JsonSerializer A01(AbstractC90784Lo abstractC90784Lo, C51892PKv c51892PKv, Object obj) {
        JsonSerializer jsonSerializer = c51892PKv._serializer;
        if (jsonSerializer != null) {
            return jsonSerializer;
        }
        Class<?> cls = obj.getClass();
        AbstractC52808Ptk abstractC52808Ptk = c51892PKv.A00;
        JsonSerializer jsonSerializerA00 = abstractC52808Ptk.A00(cls);
        return jsonSerializerA00 == null ? c51892PKv.A05(abstractC90784Lo, abstractC52808Ptk, cls) : jsonSerializerA00;
    }

    public static boolean A02(JsonSerializer jsonSerializer, AbstractC90784Lo abstractC90784Lo, Object obj, Object obj2) {
        return C51892PKv.A05 == obj ? jsonSerializer.A0G(abstractC90784Lo, obj2) : obj.equals(obj2);
    }

    public List A04(AbstractC63372to abstractC63372to) {
        AbstractC65042x3 abstractC65042x3Ayn;
        List listEmptyList = this.A00;
        if (listEmptyList == null) {
            AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
            if (abstractC72713VxA02 == null || (abstractC65042x3Ayn = Ayn()) == null || (listEmptyList = abstractC72713VxA02.A0r(abstractC65042x3Ayn)) == null) {
                listEmptyList = Collections.emptyList();
            }
            this.A00 = listEmptyList;
        }
        return listEmptyList;
    }

    @Override // p000X.InterfaceC56093Rvi
    public C38801m1 AUW(AbstractC63372to abstractC63372to, Class cls) {
        AbstractC65042x3 abstractC65042x3Ayn;
        C38801m1 c38801m1A07;
        C38801m1 c38801m1A00 = abstractC63372to.A00(cls);
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        return (abstractC72713VxA02 == null || (abstractC65042x3Ayn = Ayn()) == null || (c38801m1A07 = abstractC72713VxA02.A07(abstractC65042x3Ayn)) == null) ? c38801m1A00 : c38801m1A00.A00(c38801m1A07);
    }

    @Override // p000X.InterfaceC56093Rvi
    public C38661ln AUX(AbstractC63372to abstractC63372to, Class cls) {
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        AbstractC65042x3 abstractC65042x3Ayn = Ayn();
        if (abstractC65042x3Ayn == null) {
            return abstractC63372to.A01(cls);
        }
        C38661ln c38661lnA00 = abstractC63372to.A03(abstractC65042x3Ayn.A05())._includeAsProperty;
        C38661ln c38661lnA01 = abstractC63372to.A01(cls);
        if (c38661lnA01 != null) {
            c38661lnA00 = c38661lnA01.A00(c38661lnA00);
        }
        if (abstractC72713VxA02 == null) {
            return c38661lnA00;
        }
        C38661ln c38661lnA09 = abstractC72713VxA02.A09(abstractC65042x3Ayn);
        return c38661lnA00 != null ? c38661lnA00.A00(c38661lnA09) : c38661lnA09;
    }

    @Override // p000X.InterfaceC56093Rvi
    public C57z B0A() {
        return this._metadata;
    }

    public AbstractC51172OlW(AbstractC51172OlW abstractC51172OlW) {
        this._metadata = abstractC51172OlW._metadata;
    }
}

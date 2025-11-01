package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class PJT extends C4DW implements Serializable {
    public static final long serialVersionUID = 1;
    public HashMap _classMappings = null;
    public boolean _hasEnumDeserializer = false;

    private final JsonDeserializer A00(AbstractC38111ku abstractC38111ku) {
        HashMap map = this._classMappings;
        if (map == null) {
            return null;
        }
        return (JsonDeserializer) map.get(new RKO(abstractC38111ku._class));
    }

    @Override // p000X.C4DW, p000X.InterfaceC39021mQ
    public JsonDeserializer AU4(AnonymousClass373 anonymousClass373) {
        return A00(anonymousClass373);
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AU6(AbstractC38111ku abstractC38111ku) {
        return A00(abstractC38111ku);
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUB(JsonDeserializer jsonDeserializer, AbstractC83623uT abstractC83623uT, C83823us c83823us) {
        return A00(c83823us);
    }

    @Override // p000X.C4DW, p000X.InterfaceC39021mQ
    public JsonDeserializer AUC(C63872uv c63872uv) {
        return A00(c63872uv);
    }

    @Override // p000X.C4DW, p000X.InterfaceC39021mQ
    public JsonDeserializer AUI(Class cls) {
        HashMap map = this._classMappings;
        if (map == null) {
            return null;
        }
        JsonDeserializer jsonDeserializer = (JsonDeserializer) map.get(new RKO(cls));
        return (jsonDeserializer == null && this._hasEnumDeserializer && cls.isEnum()) ? (JsonDeserializer) this._classMappings.get(new RKO(Enum.class)) : jsonDeserializer;
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUQ(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC83623uT abstractC83623uT, C83603uR c83603uR) {
        return A00(c83603uR);
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUR(JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, AbstractC83623uT abstractC83623uT, C63862uu c63862uu) {
        return A00(c63862uu);
    }

    @Override // p000X.InterfaceC39021mQ
    public JsonDeserializer AUY(JsonDeserializer jsonDeserializer, AbstractC83623uT abstractC83623uT, AnonymousClass372 anonymousClass372) {
        return A00(anonymousClass372);
    }

    @Override // p000X.C4DW, p000X.InterfaceC39021mQ
    public JsonDeserializer AUa(Class cls) {
        HashMap map = this._classMappings;
        if (map == null) {
            return null;
        }
        return (JsonDeserializer) map.get(new RKO(cls));
    }
}

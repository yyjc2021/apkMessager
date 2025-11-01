package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.Serializable;
import java.util.HashMap;

/* renamed from: X.PKo */
/* loaded from: classes10.dex */
public final class C51885PKo extends RDI implements Serializable {
    public static final long serialVersionUID = 3;
    public HashMap _classMappings = null;
    public HashMap _interfaceMappings = null;
    public boolean _hasEnumSerializer = false;

    private JsonSerializer A00(RKO rko, Class cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            RKO.A00(rko, cls2);
            JsonSerializer jsonSerializer = (JsonSerializer) this._interfaceMappings.get(rko);
            if (jsonSerializer != null) {
                return jsonSerializer;
            }
            JsonSerializer jsonSerializerA00 = A00(rko, cls2);
            if (jsonSerializerA00 != null) {
                return jsonSerializerA00;
            }
        }
        return null;
    }

    @Override // p000X.RDI, p000X.InterfaceC39141my
    public JsonSerializer AU5(AnonymousClass373 anonymousClass373) {
        return AUZ(anonymousClass373);
    }

    @Override // p000X.RDI, p000X.InterfaceC39141my
    public JsonSerializer AUD(C63872uv c63872uv) {
        return AUZ(c63872uv);
    }

    @Override // p000X.RDI, p000X.InterfaceC39141my
    public JsonSerializer AUE(C83823us c83823us) {
        return AUZ(c83823us);
    }

    @Override // p000X.RDI, p000X.InterfaceC39141my
    public JsonSerializer AUS(JsonSerializer jsonSerializer, JsonSerializer jsonSerializer2, C38791m0 c38791m0, C38421lP c38421lP, AbstractC111145Jc abstractC111145Jc, C63862uu c63862uu) {
        return AUZ(c63862uu);
    }

    @Override // p000X.RDI, p000X.InterfaceC39141my
    public JsonSerializer AUT(C83603uR c83603uR) {
        return AUZ(c83603uR);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0072 A[ORIG_RETURN, RETURN] */
    @Override // p000X.RDI, p000X.InterfaceC39141my
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JsonSerializer AUZ(AbstractC38111ku abstractC38111ku) {
        JsonSerializer jsonSerializerA00;
        JsonSerializer jsonSerializerA002;
        Class superclass = abstractC38111ku._class;
        RKO rko = new RKO(superclass);
        if (superclass.isInterface()) {
            HashMap map = this._interfaceMappings;
            if (map == null || (jsonSerializerA00 = (JsonSerializer) map.get(rko)) == null) {
                if (this._interfaceMappings != null) {
                    return null;
                }
                jsonSerializerA00 = A00(rko, superclass);
                if (jsonSerializerA00 == null) {
                    if (superclass.isInterface()) {
                        return null;
                    }
                    do {
                        superclass = superclass.getSuperclass();
                        if (superclass == null) {
                            return null;
                        }
                        jsonSerializerA002 = A00(rko, superclass);
                    } while (jsonSerializerA002 == null);
                    return jsonSerializerA002;
                }
            }
        } else {
            HashMap map2 = this._classMappings;
            if (map2 != null) {
                jsonSerializerA00 = (JsonSerializer) map2.get(rko);
                if (jsonSerializerA00 == null) {
                    if (this._hasEnumSerializer && abstractC38111ku.A0a()) {
                        RKO.A00(rko, Enum.class);
                        JsonSerializer jsonSerializer = (JsonSerializer) this._classMappings.get(rko);
                        if (jsonSerializer != null) {
                            return jsonSerializer;
                        }
                    }
                    Class superclass2 = superclass;
                    do {
                        RKO.A00(rko, superclass2);
                        jsonSerializerA00 = (JsonSerializer) this._classMappings.get(rko);
                        if (jsonSerializerA00 != null) {
                            break;
                        }
                        superclass2 = superclass2.getSuperclass();
                    } while (superclass2 != null);
                    if (this._interfaceMappings != null) {
                    }
                }
            }
        }
        return jsonSerializerA00;
    }
}

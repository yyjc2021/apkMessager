package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.Serializable;

/* renamed from: X.3t5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83003t5 implements Serializable {
    public static final C83003t5 A00 = new C83003t5();
    public static final long serialVersionUID = 1;
    public final AbstractC38111ku rootType = null;
    public final JsonSerializer valueSerializer = null;
    public final AbstractC111145Jc typeSerializer = null;

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d9, code lost:
    
        if (r3.A0I(p000X.EnumC38901mB.WRAP_ROOT_VALUE) != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e4 A[PHI: r1 r2
      0x00e4: PHI (r1v2 X.1mM) = (r1v1 X.1mM), (r1v4 X.1mM) binds: [B:55:0x00d1, B:43:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r2v2 com.fasterxml.jackson.databind.JsonSerializer) = (r2v1 com.fasterxml.jackson.databind.JsonSerializer), (r2v0 com.fasterxml.jackson.databind.JsonSerializer) binds: [B:55:0x00d1, B:43:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C4MK c4mk, C4N8 c4n8, Object obj) {
        C38791m0 c38791m0;
        C38981mM c38981mM;
        boolean zA0I;
        AbstractC111145Jc abstractC111145Jc = this.typeSerializer;
        try {
            if (abstractC111145Jc == null) {
                JsonSerializer jsonSerializerA0O = this.valueSerializer;
                AbstractC38111ku abstractC38111ku = this.rootType;
                if (jsonSerializerA0O == null) {
                    if (abstractC38111ku == null) {
                        c4n8.A0d(c4mk, obj);
                        return;
                    }
                    c4n8.A00 = c4mk;
                    if (!abstractC38111ku._class.isAssignableFrom(obj.getClass())) {
                        c4n8.A0Y(abstractC38111ku, obj);
                    }
                    jsonSerializerA0O = c4n8.A0O(abstractC38111ku);
                    c38791m0 = c4n8._config;
                    c38981mM = c38791m0._rootName;
                    if (c38981mM == null) {
                    }
                    jsonSerializerA0O.A0D(c4mk, c4n8, obj);
                    return;
                }
                c4n8.A00 = c4mk;
                if (abstractC38111ku != null && !abstractC38111ku._class.isAssignableFrom(obj.getClass())) {
                    c4n8.A0Y(abstractC38111ku, obj);
                }
                c38791m0 = c4n8._config;
                c38981mM = c38791m0._rootName;
                if (c38981mM == null) {
                    if (c38791m0.A0I(EnumC38901mB.WRAP_ROOT_VALUE)) {
                        C38981mM c38981mMA00 = abstractC38111ku == null ? c38791m0._rootNames.A00(c38791m0, obj.getClass()) : c38791m0._rootNames.A00(c38791m0, abstractC38111ku._class);
                        C4N8.A04(c4mk, jsonSerializerA0O, c38981mMA00, c4n8, obj);
                        return;
                    }
                } else if (!c38981mM.A02()) {
                    C4N8.A04(c4mk, jsonSerializerA0O, c38981mM, c4n8, obj);
                    return;
                }
                jsonSerializerA0O.A0D(c4mk, c4n8, obj);
                return;
            }
            AbstractC38111ku abstractC38111ku2 = this.rootType;
            JsonSerializer jsonSerializerA0N = this.valueSerializer;
            c4n8.A00 = c4mk;
            if (abstractC38111ku2 != null && !abstractC38111ku2._class.isAssignableFrom(obj.getClass())) {
                c4n8.A0Y(abstractC38111ku2, obj);
            }
            if (jsonSerializerA0N == null) {
                jsonSerializerA0N = (abstractC38111ku2 == null || !abstractC38111ku2.A0c()) ? c4n8.A0N(null, obj.getClass()) : c4n8.A0I(null, abstractC38111ku2);
            }
            C38791m0 c38791m02 = c4n8._config;
            C38981mM c38981mM2 = c38791m02._rootName;
            if (c38981mM2 == null) {
                zA0I = c38791m02.A0I(EnumC38901mB.WRAP_ROOT_VALUE);
                if (zA0I) {
                    c4mk.A0m();
                    C38791m0 c38791m03 = c4n8._config;
                    Class<?> cls = obj.getClass();
                    C38981mM c38981mMA002 = c38791m03._rootName;
                    if (c38981mMA002 == null) {
                        c38981mMA002 = c38791m03._rootNames.A00(c38791m03, cls);
                    }
                    AnonymousClass447 c38491lW = c38981mMA002._encodedSimple;
                    if (c38491lW == null) {
                        c38491lW = new C38491lW(c38981mMA002._simpleName);
                        c38981mMA002._encodedSimple = c38491lW;
                    }
                    c4mk.A0y(c38491lW);
                }
            } else if (c38981mM2.A02()) {
                zA0I = false;
            } else {
                c4mk.A0m();
                c4mk.A16(c38981mM2._simpleName);
                zA0I = true;
            }
            jsonSerializerA0N.A0C(c4mk, c4n8, abstractC111145Jc, obj);
            if (zA0I) {
                c4mk.A0j();
            }
        } catch (Exception e) {
            throw C4N8.A03(c4mk, e);
        }
    }
}

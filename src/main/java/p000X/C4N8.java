package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.4N8, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4N8 extends AbstractC90784Lo implements Serializable {
    public static final long serialVersionUID = 1;
    public transient C4MK A00;
    public transient ArrayList A01;
    public transient Map A02;

    public static IOException A03(C4MK c4mk, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String strA0A = C38991mN.A0A(exc);
        if (strA0A == null) {
            strA0A = AbstractC10760Rg.A0k("[no message for ", AnonymousClass001.A0Y(exc), "]");
        }
        return new C79333mP(c4mk, strA0A, exc);
    }

    public static final void A04(C4MK c4mk, JsonSerializer jsonSerializer, C38981mM c38981mM, C4N8 c4n8, Object obj) throws IOException {
        try {
            c4mk.A0m();
            C38791m0 c38791m0 = c4n8._config;
            AnonymousClass447 c38491lW = c38981mM._encodedSimple;
            if (c38491lW == null) {
                String str = c38981mM._simpleName;
                if (c38791m0 == null) {
                    c38491lW = new C38491lW(str);
                } else {
                    C38801m1 c38801m1 = AbstractC63372to.A00;
                    c38491lW = new C38491lW(str);
                }
                c38981mM._encodedSimple = c38491lW;
            }
            c4mk.A0y(c38491lW);
            jsonSerializer.A0D(c4mk, c4n8, obj);
            c4mk.A0j();
        } catch (Exception e) {
            throw A03(c4mk, e);
        }
    }

    public C4N8 A0c(C38791m0 c38791m0, C4Ue c4Ue) {
        C90714Ld c90714Ld = (C90714Ld) this;
        return new C90714Ld(c90714Ld.mJsonLogger, c38791m0, c90714Ld, c4Ue, false);
    }

    public void A0d(C4MK c4mk, Object obj) {
        this.A00 = c4mk;
        try {
            if (obj == null) {
                this._nullValueSerializer.A0D(c4mk, this, null);
                return;
            }
            Class<?> cls = obj.getClass();
            JsonSerializer jsonSerializerA0R = A0R(cls);
            C38791m0 c38791m0 = this._config;
            C38981mM c38981mM = c38791m0._rootName;
            if (c38981mM == null) {
                if (c38791m0.A0I(EnumC38901mB.WRAP_ROOT_VALUE)) {
                    A04(c4mk, jsonSerializerA0R, c38791m0._rootNames.A00(c38791m0, cls), this, obj);
                    return;
                }
            } else if (!c38981mM.A02()) {
                A04(c4mk, jsonSerializerA0R, c38981mM, this, obj);
                return;
            }
            jsonSerializerA0R.A0D(c4mk, this, obj);
        } catch (Exception e) {
            throw A03(c4mk, e);
        }
    }
}

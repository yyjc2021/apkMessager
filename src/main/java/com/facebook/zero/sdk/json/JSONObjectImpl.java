package com.facebook.zero.sdk.json;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Iterator;
import p000X.AbstractC38141kx;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C30441Nv;
import p000X.C37991kY;
import p000X.C3CX;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes2.dex */
public final class JSONObjectImpl {

    @JsonProperty("node")
    public AbstractC38141kx nodeInner = C37991kY.A00().A0F("{}");

    public JSONObjectImpl A00(String str) {
        C24750yX.A0G(str, 0);
        AbstractC38141kx abstractC38141kxA0G = this.nodeInner.A0G(str);
        if (abstractC38141kxA0G == null) {
            throw C18O.A0P(str, " not found");
        }
        if (!abstractC38141kxA0G.A0Y()) {
            throw C18O.A0P(str, " is not of type JSONObject");
        }
        JSONObjectImpl jSONObjectImpl = new JSONObjectImpl();
        jSONObjectImpl.nodeInner = abstractC38141kxA0G;
        return jSONObjectImpl;
    }

    public C30441Nv A01() {
        C30441Nv c30441Nv = new C30441Nv();
        Iterator itA0P = this.nodeInner.A0P();
        while (itA0P.hasNext()) {
            c30441Nv.A00(itA0P.next());
        }
        return c30441Nv;
    }

    public C30441Nv A02(String str) {
        AbstractC38141kx abstractC38141kxA0G = this.nodeInner.A0G(str);
        if (abstractC38141kxA0G == null) {
            throw C18O.A0P(str, " not found");
        }
        if (!abstractC38141kxA0G.A0U()) {
            throw C18O.A0P(str, " not an array");
        }
        C30441Nv c30441Nv = new C30441Nv();
        Iterator it = abstractC38141kxA0G.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            AbstractC38141kx abstractC38141kx = (AbstractC38141kx) it.next();
            C24750yX.A0F(abstractC38141kx);
            C24750yX.A0G(abstractC38141kx, 1);
            C3CX c3cx = new C3CX();
            c3cx.A00 = abstractC38141kx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c30441Nv.A00(c3cx);
        }
        return c30441Nv;
    }

    public Long A03(String str) {
        AbstractC38141kx abstractC38141kxA0G = this.nodeInner.A0G(str);
        if (abstractC38141kxA0G == null) {
            throw C18O.A0P(str, " not found");
        }
        if (abstractC38141kxA0G.A0W()) {
            return Long.valueOf(abstractC38141kxA0G.A0A());
        }
        throw C18O.A0P(str, " not numeric");
    }

    public String A04(String str) {
        C24750yX.A0G(str, 0);
        AbstractC38141kx abstractC38141kxA0G = this.nodeInner.A0G(str);
        if (abstractC38141kxA0G == null) {
            throw C18O.A0P(str, " not found");
        }
        if (!abstractC38141kxA0G.A0c()) {
            throw C18O.A0P(str, " is not of type String");
        }
        String strA0L = abstractC38141kxA0G.A0L();
        C24750yX.A0C(strA0L);
        return strA0L;
    }

    public boolean A05(String str) {
        AbstractC38141kx abstractC38141kxA0G = this.nodeInner.A0G(str);
        if (abstractC38141kxA0G == null) {
            throw C18O.A0P(str, " not found");
        }
        if (abstractC38141kxA0G.A0Z()) {
            return abstractC38141kxA0G.A0R();
        }
        throw C18O.A0P(str, " is not of type Boolean");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.nodeInner, ((JSONObjectImpl) obj).nodeInner);
    }

    public int hashCode() {
        return this.nodeInner.hashCode();
    }

    public String toString() {
        return C24750yX.A03(this.nodeInner);
    }
}

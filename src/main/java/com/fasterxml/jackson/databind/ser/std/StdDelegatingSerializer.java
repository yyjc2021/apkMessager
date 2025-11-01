package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC90784Lo;
import p000X.C38991mN;
import p000X.C4MK;
import p000X.C79333mP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC55881Rrc;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC83163tP;

/* loaded from: classes10.dex */
public class StdDelegatingSerializer extends StdSerializer implements InterfaceC55745Rnp, InterfaceC83163tP {
    public final InterfaceC55881Rrc _converter;
    public final JsonSerializer _delegateSerializer;
    public final AbstractC38111ku _delegateType;

    public StdDelegatingSerializer(AbstractC38111ku abstractC38111ku, JsonSerializer jsonSerializer, InterfaceC55881Rrc interfaceC55881Rrc) {
        super(abstractC38111ku);
        this._converter = interfaceC55881Rrc;
        this._delegateType = abstractC38111ku;
        this._delegateSerializer = jsonSerializer;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        Object objAIO = this._converter.AIO(obj);
        if (objAIO == null) {
            abstractC90784Lo.A0W(c4mk);
            return;
        }
        JsonSerializer jsonSerializerA0S = this._delegateSerializer;
        if (jsonSerializerA0S == null) {
            jsonSerializerA0S = abstractC90784Lo.A0S(obj.getClass());
        }
        jsonSerializerA0S.A0C(c4mk, abstractC90784Lo, abstractC111145Jc, objAIO);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Object objAIO = this._converter.AIO(obj);
        if (objAIO == null) {
            abstractC90784Lo.A0W(c4mk);
            return;
        }
        JsonSerializer jsonSerializerA0S = this._delegateSerializer;
        if (jsonSerializerA0S == null) {
            jsonSerializerA0S = abstractC90784Lo.A0S(objAIO.getClass());
        }
        jsonSerializerA0S.A0D(c4mk, abstractC90784Lo, objAIO);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        Object objAIO = this._converter.AIO(obj);
        if (objAIO == null) {
            return true;
        }
        JsonSerializer jsonSerializer = this._delegateSerializer;
        return jsonSerializer == null ? obj == null : jsonSerializer.A0G(abstractC90784Lo, objAIO);
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C79333mP {
        JsonSerializer jsonSerializerA0K = this._delegateSerializer;
        AbstractC38111ku abstractC38111kuB3r = this._delegateType;
        if (jsonSerializerA0K == null) {
            if (abstractC38111kuB3r == null) {
                abstractC38111kuB3r = this._converter.B3r(abstractC90784Lo.A09());
            }
            if (abstractC38111kuB3r._class != Object.class) {
                jsonSerializerA0K = abstractC90784Lo.A0P(abstractC38111kuB3r);
            }
        }
        if (jsonSerializerA0K instanceof InterfaceC55745Rnp) {
            jsonSerializerA0K = abstractC90784Lo.A0K(interfaceC56093Rvi, jsonSerializerA0K);
        }
        if (jsonSerializerA0K == this._delegateSerializer && abstractC38111kuB3r == this._delegateType) {
            return this;
        }
        InterfaceC55881Rrc interfaceC55881Rrc = this._converter;
        C38991mN.A0G(StdDelegatingSerializer.class, this, "withDelegate");
        return new StdDelegatingSerializer(abstractC38111kuB3r, jsonSerializerA0K, interfaceC55881Rrc);
    }

    @Override // p000X.InterfaceC83163tP
    public void CsD(AbstractC90784Lo abstractC90784Lo) {
        Object obj = this._delegateSerializer;
        if (obj == null || !(obj instanceof InterfaceC83163tP)) {
            return;
        }
        ((InterfaceC83163tP) obj).CsD(abstractC90784Lo);
    }
}

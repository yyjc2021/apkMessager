package com.fasterxml.jackson.datatype.guava.ser;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import java.lang.reflect.Modifier;
import java.util.Map;
import p000X.AbstractC111145Jc;
import p000X.AbstractC38111ku;
import p000X.AbstractC41802Jnr;
import p000X.AbstractC90784Lo;
import p000X.C38101kt;
import p000X.C4MK;
import p000X.C4UL;
import p000X.C79333mP;
import p000X.C83603uR;
import p000X.EnumC39391nP;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class TableSerializer extends ContainerSerializer implements InterfaceC55745Rnp {
    public static final long serialVersionUID = 1;
    public JsonSerializer _columnSerializer;
    public InterfaceC56093Rvi _property;
    public MapSerializer _rowMapSerializer;
    public JsonSerializer _rowSerializer;
    public AbstractC38111ku _type;
    public JsonSerializer _valueSerializer;
    public AbstractC111145Jc _valueTypeSerializer;

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) throws Throwable {
        AbstractC41802Jnr abstractC41802Jnr = (AbstractC41802Jnr) obj;
        c4mk.A11(abstractC41802Jnr);
        C4UL c4ulA01 = abstractC111145Jc.A01(c4mk, abstractC111145Jc.A03(EnumC39391nP.A06, abstractC41802Jnr));
        this._rowMapSerializer.A0K(c4mk, abstractC90784Lo, abstractC41802Jnr.A04());
        abstractC111145Jc.A02(c4mk, c4ulA01);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws Throwable {
        AbstractC41802Jnr abstractC41802Jnr = (AbstractC41802Jnr) obj;
        c4mk.A13(abstractC41802Jnr);
        if (!abstractC41802Jnr.A05()) {
            this._rowMapSerializer.A0K(c4mk, abstractC90784Lo, abstractC41802Jnr.A04());
        }
        c4mk.A0j();
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ boolean A0G(AbstractC90784Lo abstractC90784Lo, Object obj) {
        return ((AbstractC41802Jnr) obj).A05();
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer A0J(AbstractC111145Jc abstractC111145Jc) {
        TableSerializer tableSerializer = new TableSerializer(this._handledType, false);
        tableSerializer._type = this._type;
        tableSerializer._property = this._property;
        tableSerializer._rowSerializer = this._rowSerializer;
        tableSerializer._columnSerializer = this._columnSerializer;
        tableSerializer._valueTypeSerializer = abstractC111145Jc;
        tableSerializer._valueSerializer = this._valueSerializer;
        tableSerializer._rowMapSerializer = this._rowMapSerializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tableSerializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) throws C79333mP {
        JsonSerializer jsonSerializerAJt;
        JsonSerializer jsonSerializerAJt2;
        JsonSerializer jsonSerializerAJt3;
        JsonSerializer jsonSerializer = this._valueSerializer;
        if (jsonSerializer == 0) {
            AbstractC38111ku abstractC38111kuA00 = AbstractC38111ku.A00(this._type, 2);
            jsonSerializerAJt = jsonSerializer;
            if (Modifier.isFinal(abstractC38111kuA00._class.getModifiers())) {
                jsonSerializerAJt = abstractC90784Lo.A0I(interfaceC56093Rvi, abstractC38111kuA00);
            }
        } else {
            boolean z = jsonSerializer instanceof InterfaceC55745Rnp;
            jsonSerializerAJt = jsonSerializer;
            if (z) {
                jsonSerializerAJt = ((InterfaceC55745Rnp) jsonSerializer).AJt(interfaceC56093Rvi, abstractC90784Lo);
            }
        }
        JsonSerializer jsonSerializer2 = this._rowSerializer;
        if (jsonSerializer2 == 0) {
            jsonSerializerAJt2 = abstractC90784Lo.A0G(interfaceC56093Rvi, AbstractC38111ku.A00(this._type, 0));
        } else {
            boolean z2 = jsonSerializer2 instanceof InterfaceC55745Rnp;
            jsonSerializerAJt2 = jsonSerializer2;
            if (z2) {
                jsonSerializerAJt2 = ((InterfaceC55745Rnp) jsonSerializer2).AJt(interfaceC56093Rvi, abstractC90784Lo);
            }
        }
        JsonSerializer jsonSerializer3 = this._columnSerializer;
        if (jsonSerializer3 == 0) {
            jsonSerializerAJt3 = abstractC90784Lo.A0G(interfaceC56093Rvi, AbstractC38111ku.A00(this._type, 1));
        } else {
            boolean z3 = jsonSerializer3 instanceof InterfaceC55745Rnp;
            jsonSerializerAJt3 = jsonSerializer3;
            if (z3) {
                jsonSerializerAJt3 = ((InterfaceC55745Rnp) jsonSerializer3).AJt(interfaceC56093Rvi, abstractC90784Lo);
            }
        }
        AbstractC111145Jc abstractC111145JcA04 = this._valueTypeSerializer;
        if (abstractC111145JcA04 != null) {
            abstractC111145JcA04 = abstractC111145JcA04.A04(interfaceC56093Rvi);
        }
        C38101kt c38101ktA09 = abstractC90784Lo.A09();
        TableSerializer tableSerializer = new TableSerializer(this._handledType, false);
        AbstractC38111ku abstractC38111ku = this._type;
        tableSerializer._type = abstractC38111ku;
        tableSerializer._property = interfaceC56093Rvi;
        tableSerializer._rowSerializer = jsonSerializerAJt2;
        tableSerializer._columnSerializer = jsonSerializerAJt3;
        tableSerializer._valueTypeSerializer = abstractC111145JcA04;
        tableSerializer._valueSerializer = jsonSerializerAJt;
        C83603uR c83603uRA0C = c38101ktA09.A0C(AbstractC38111ku.A00(abstractC38111ku, 1), AbstractC38111ku.A00(abstractC38111ku, 2), Map.class);
        tableSerializer._rowMapSerializer = MapSerializer.A01(c38101ktA09.A0C(AbstractC38111ku.A00(abstractC38111ku, 0), c83603uRA0C, Map.class), jsonSerializerAJt2, MapSerializer.A01(c83603uRA0C, jsonSerializerAJt3, jsonSerializerAJt, abstractC111145JcA04, null, null, null, false), null, null, null, null, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tableSerializer;
    }
}

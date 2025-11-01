package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC38111ku;
import p000X.AbstractC50874OgB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass581;
import p000X.C0RU;
import p000X.C18O;
import p000X.C38921mD;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C4MV;
import p000X.C79333mP;
import p000X.C83723uf;
import p000X.EnumC38931mE;
import p000X.InterfaceC89324Ep;

/* loaded from: classes3.dex */
public abstract class ContainerDeserializerBase extends StdDeserializer {
    public final AbstractC38111ku _containerType;
    public final InterfaceC89324Ep _nullProvider;
    public final boolean _skipNullValues;
    public final Boolean _unwrapSingle;

    /* JADX WARN: Illegal instructions before constructor call */
    public ContainerDeserializerBase(InterfaceC89324Ep interfaceC89324Ep, ContainerDeserializerBase containerDeserializerBase, Boolean bool) {
        AbstractC38111ku abstractC38111ku = containerDeserializerBase._containerType;
        super(abstractC38111ku);
        this._containerType = abstractC38111ku;
        this._nullProvider = interfaceC89324Ep;
        this._unwrapSingle = bool;
        this._skipNullValues = C18O.A1W(interfaceC89324Ep, C83723uf.A01);
    }

    public static void A06(C4MV c4mv, Object obj, String str, Throwable th) throws Throwable {
        while ((th instanceof InvocationTargetException) && th.getCause() != null) {
            th = th.getCause();
        }
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (th instanceof Error) {
            throw th;
        }
        if (c4mv != null && !c4mv.A0r(EnumC38931mE.A0R)) {
            C38991mN.A0H(th);
        }
        if ((th instanceof IOException) && !(th instanceof C79333mP)) {
            throw th;
        }
        if (str == null) {
            str = "N/A";
        }
        throw C79333mP.A02(obj, str, th);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public AnonymousClass581 A0T(String str) {
        JsonDeserializer jsonDeserializerA14 = A14();
        if (jsonDeserializerA14 != null) {
            return jsonDeserializerA14.A0T(str);
        }
        throw C18O.A0T("Cannot handle managed/back reference '%s': type: container deserializer of type %s returned null for 'getContentDeserializer()'", new Object[]{str, AnonymousClass001.A0Y(this)});
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) throws IOException {
        if (this instanceof EnumMapDeserializer) {
            return EnumMapDeserializer.A01(c4mv, (EnumMapDeserializer) this);
        }
        AbstractC50874OgB abstractC50874OgBA0l = A0l();
        if (abstractC50874OgBA0l == null || !abstractC50874OgBA0l.A0V()) {
            AbstractC38111ku abstractC38111ku = this._containerType;
            c4mv.A0C(abstractC38111ku, String.format("Cannot create empty instance of %s, no default Creator", abstractC38111ku));
            throw C0RU.createAndThrow();
        }
        try {
            return abstractC50874OgBA0l.A0A(c4mv);
        } catch (IOException e) {
            C38991mN.A0E(c4mv, e);
            throw C0RU.createAndThrow();
        }
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.TRUE;
    }

    public JsonDeserializer A14() {
        return this instanceof MapEntryDeserializer ? ((MapEntryDeserializer) this)._valueDeserializer : this instanceof MapDeserializer ? ((MapDeserializer) this)._valueDeserializer : this instanceof EnumMapDeserializer ? ((EnumMapDeserializer) this)._valueDeserializer : ((CollectionDeserializer) this)._valueDeserializer;
    }

    public ContainerDeserializerBase(AbstractC38111ku abstractC38111ku, InterfaceC89324Ep interfaceC89324Ep, Boolean bool) {
        super(abstractC38111ku);
        this._containerType = abstractC38111ku;
        this._unwrapSingle = bool;
        this._nullProvider = interfaceC89324Ep;
        this._skipNullValues = C18O.A1W(interfaceC89324Ep, C83723uf.A01);
    }
}

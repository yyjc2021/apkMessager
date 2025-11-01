package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C4MV;
import p000X.EnumC39391nP;

/* loaded from: classes2.dex */
public class UnsupportedTypeDeserializer extends StdDeserializer {
    public static final long serialVersionUID = 1;
    public final String _message;
    public final AbstractC38111ku _type;

    @NeverInline
    public UnsupportedTypeDeserializer(AbstractC38111ku abstractC38111ku, String str) {
        super(abstractC38111ku);
        this._type = abstractC38111ku;
        this._message = str;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        Object objA1o;
        if (abstractC78133k5.A2C() == EnumC39391nP.A07 && ((objA1o = abstractC78133k5.A1o()) == null || this._type._class.isAssignableFrom(objA1o.getClass()))) {
            return objA1o;
        }
        c4mv.A0C(this._type, this._message);
        throw C0RU.createAndThrow();
    }
}

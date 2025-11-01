package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import p000X.AbstractC38111ku;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C4MK;

/* loaded from: classes2.dex */
public class UnsupportedTypeSerializer extends StdSerializer {
    public static final long serialVersionUID = 1;
    public String _message;
    public AbstractC38111ku _type;

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        abstractC90784Lo.A0C(this._type, this._message);
        throw C0RU.createAndThrow();
    }
}

package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC38111ku;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.C184698mQ;
import p000X.ECF;
import p000X.EnumC83733ug;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class GuavaImmutableMapDeserializer extends GuavaMapDeserializer {
    public static final long serialVersionUID = 2;

    @NeverInline
    public GuavaImmutableMapDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC83613uS abstractC83613uS, InterfaceC89324Ep interfaceC89324Ep, AbstractC83623uT abstractC83623uT) {
        super(abstractC38111ku, interfaceC89324Ep, null);
        this._keyDeserializer = abstractC83613uS;
        this._valueDeserializer = jsonDeserializer;
        this._valueTypeDeserializer = abstractC83623uT;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC83733ug A0M() {
        return EnumC83733ug.CONSTANT;
    }

    public ImmutableMap.Builder A16() {
        return this instanceof ImmutableMapDeserializer ? ECF.A15() : new C184698mQ(4);
    }
}

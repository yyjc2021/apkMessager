package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC38111ku;
import p000X.AbstractC83623uT;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class LinkedHashMultisetDeserializer extends GuavaMultisetDeserializer {
    public static final long serialVersionUID = 1;

    @NeverInline
    public LinkedHashMultisetDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, AbstractC83623uT abstractC83623uT) {
        super(abstractC38111ku, null, null);
        this._valueTypeDeserializer = abstractC83623uT;
        this._valueDeserializer = jsonDeserializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}

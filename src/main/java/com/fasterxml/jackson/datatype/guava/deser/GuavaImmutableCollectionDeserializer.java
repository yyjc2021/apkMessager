package com.fasterxml.jackson.datatype.guava.deser;

import com.fasterxml.jackson.databind.JsonDeserializer;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC38111ku;
import p000X.AbstractC83623uT;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.EnumC83733ug;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class GuavaImmutableCollectionDeserializer extends GuavaCollectionDeserializer {
    public static final long serialVersionUID = 1;

    @NeverInline
    public GuavaImmutableCollectionDeserializer(AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, InterfaceC89324Ep interfaceC89324Ep, AbstractC83623uT abstractC83623uT, Boolean bool) {
        super(abstractC38111ku, interfaceC89324Ep, bool);
        this._valueTypeDeserializer = abstractC83623uT;
        this._valueDeserializer = jsonDeserializer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC83733ug A0M() {
        return EnumC83733ug.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0U(C4MV c4mv) {
        return A15();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.FALSE;
    }
}

package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.io.IOException;
import p000X.AbstractC78133k5;
import p000X.C39121mv;
import p000X.C4MV;
import p000X.EnumC39421nW;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class TokenBufferDeserializer extends StdScalarDeserializer {
    public static final long serialVersionUID = 1;

    public TokenBufferDeserializer() {
        super(C39121mv.class);
    }

    public static void A00(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IOException {
        new C39121mv(abstractC78133k5).A1O(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws IOException {
        C39121mv c39121mv = new C39121mv(abstractC78133k5);
        c39121mv.A1O(abstractC78133k5, c4mv);
        return c39121mv;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Untyped;
    }
}

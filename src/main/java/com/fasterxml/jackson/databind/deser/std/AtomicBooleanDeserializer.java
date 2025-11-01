package com.fasterxml.jackson.databind.deser.std;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC78133k5;
import p000X.C4MV;
import p000X.C4R4;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;

/* loaded from: classes2.dex */
public class AtomicBooleanDeserializer extends StdScalarDeserializer {
    public static final long serialVersionUID = 1;

    public AtomicBooleanDeserializer() {
        super(AtomicBoolean.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AtomicBoolean A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        boolean zBooleanValue;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A0D) {
            zBooleanValue = true;
        } else if (enumC39391nPA2C == EnumC39391nP.A08) {
            zBooleanValue = false;
        } else {
            Boolean boolA0n = A0n(abstractC78133k5, c4mv, AtomicBoolean.class);
            if (boolA0n == null) {
                return null;
            }
            zBooleanValue = boolA0n.booleanValue();
        }
        return new AtomicBoolean(zBooleanValue);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return new AtomicBoolean(false);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Boolean;
    }
}

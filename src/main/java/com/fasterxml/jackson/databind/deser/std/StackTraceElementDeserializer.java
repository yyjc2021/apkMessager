package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import p000X.AbstractC10760Rg;
import p000X.AbstractC38111ku;
import p000X.AbstractC76803hP;
import p000X.AbstractC78133k5;
import p000X.C0RU;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C53262Q9o;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class StackTraceElementDeserializer extends StdScalarDeserializer {
    public static final long serialVersionUID = 1;
    public JsonDeserializer _adapterDeserializer;

    @Deprecated
    public StackTraceElementDeserializer() {
        super(StackTraceElement.class);
        this._adapterDeserializer = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static StackTraceElementDeserializer A00(C4MV c4mv) {
        JsonDeserializer jsonDeserializerA0I = c4mv == null ? null : c4mv.A0I(AbstractC76803hP.A0D(c4mv._config, C53262Q9o.class));
        StackTraceElementDeserializer stackTraceElementDeserializer = new StackTraceElementDeserializer(StackTraceElement.class);
        stackTraceElementDeserializer._adapterDeserializer = jsonDeserializerA0I;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return stackTraceElementDeserializer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public StackTraceElement A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        AbstractC38111ku abstractC38111kuA0D;
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        if (enumC39391nPA2C == EnumC39391nP.A06 || enumC39391nPA2C == EnumC39391nP.A03) {
            JsonDeserializer jsonDeserializerA0J = this._adapterDeserializer;
            if (jsonDeserializerA0J != null || (jsonDeserializerA0J = c4mv.A0J((abstractC38111kuA0D = AbstractC76803hP.A0D(c4mv._config, C53262Q9o.class)))) != null) {
                jsonDeserializerA0J.A0P(abstractC78133k5, c4mv);
                return new StackTraceElement("", "", "", -1);
            }
            c4mv.A0C(abstractC38111kuA0D, AbstractC10760Rg.A0Z("Could not find JsonDeserializer for type ", C38991mN.A04(abstractC38111kuA0D)));
        } else if (enumC39391nPA2C == EnumC39391nP.A05 && c4mv.A0r(EnumC38931mE.A0M)) {
            abstractC78133k5.A22();
            StackTraceElement stackTraceElementA0P = A0P(abstractC78133k5, c4mv);
            if (abstractC78133k5.A22() == EnumC39391nP.A01) {
                return stackTraceElementA0P;
            }
            A0z(c4mv);
        } else {
            c4mv.A0Y(abstractC78133k5, this._valueClass);
        }
        throw C0RU.createAndThrow();
    }
}

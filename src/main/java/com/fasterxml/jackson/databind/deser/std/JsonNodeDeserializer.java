package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import p000X.AbstractC38141kx;
import p000X.AbstractC78133k5;
import p000X.AbstractC88674Bj;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C105504xM;
import p000X.C2L6;
import p000X.C38941mF;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C77173i9;
import p000X.C77853jY;
import p000X.EnumC39391nP;

/* loaded from: classes2.dex */
public class JsonNodeDeserializer extends BaseNodeDeserializer {
    public static final JsonNodeDeserializer A00 = new JsonNodeDeserializer();

    public final class ArrayDeserializer extends BaseNodeDeserializer {
        public static final ArrayDeserializer A00 = new ArrayDeserializer();
        public static final long serialVersionUID = 1;

        public ArrayDeserializer() {
            super(AnonymousClass001.A0K(), C77173i9.class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public C77173i9 A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
            if (!abstractC78133k5.A1W()) {
                c4mv.A0Y(abstractC78133k5, C77173i9.class);
                throw C0RU.createAndThrow();
            }
            C38941mF c38941mF = c4mv._config._nodeFactory;
            C77173i9 c77173i9 = new C77173i9(c38941mF);
            A18(abstractC78133k5, c4mv, new C77853jY(), c77173i9, c38941mF);
            return c77173i9;
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C4R4 {
            AbstractC88674Bj abstractC88674Bj = (AbstractC88674Bj) obj;
            if (!abstractC78133k5.A1W()) {
                c4mv.A0Y(abstractC78133k5, C77173i9.class);
                throw C0RU.createAndThrow();
            }
            A18(abstractC78133k5, c4mv, new C77853jY(), abstractC88674Bj, c4mv._config._nodeFactory);
            return abstractC88674Bj;
        }

        @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer
        public JsonDeserializer A14(boolean z, boolean z2) {
            return new ArrayDeserializer(this, z, z2);
        }
    }

    /* loaded from: classes3.dex */
    public final class ObjectDeserializer extends BaseNodeDeserializer {
        public static final ObjectDeserializer A00 = new ObjectDeserializer();
        public static final long serialVersionUID = 1;

        public ObjectDeserializer() {
            super(AnonymousClass001.A0K(), C2L6.class);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        public C2L6 A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
            C38941mF c38941mF = c4mv._config._nodeFactory;
            if (abstractC78133k5.A1X()) {
                C2L6 c2l6 = new C2L6(c38941mF);
                A18(abstractC78133k5, c4mv, new C77853jY(), c2l6, c38941mF);
                return c2l6;
            }
            if (abstractC78133k5.A1b(EnumC39391nP.A03)) {
                return A17(abstractC78133k5, c4mv, new C77853jY(), c38941mF);
            }
            if (abstractC78133k5.A1b(EnumC39391nP.A02)) {
                return new C2L6(c38941mF);
            }
            c4mv.A0Y(abstractC78133k5, C2L6.class);
            throw C0RU.createAndThrow();
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws C4R4 {
            C2L6 c2l6 = (C2L6) obj;
            if (abstractC78133k5.A1X() || abstractC78133k5.A1b(EnumC39391nP.A03)) {
                return A16(abstractC78133k5, c4mv, new C77853jY(), c2l6);
            }
            c4mv.A0Y(abstractC78133k5, C2L6.class);
            throw C0RU.createAndThrow();
        }
    }

    public JsonNodeDeserializer() {
        super(null, AbstractC38141kx.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public AbstractC38141kx A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        AbstractC88674Bj c2l6;
        C77853jY c77853jY = new C77853jY();
        C38941mF c38941mF = c4mv._config._nodeFactory;
        int iA14 = abstractC78133k5.A14();
        if (iA14 == 1) {
            c2l6 = new C2L6(c38941mF);
        } else {
            if (iA14 == 2) {
                return new C2L6(c38941mF);
            }
            if (iA14 != 3) {
                return iA14 != 5 ? A15(abstractC78133k5, c4mv) : A17(abstractC78133k5, c4mv, c77853jY, c38941mF);
            }
            c2l6 = new C77173i9(c38941mF);
        }
        A18(abstractC78133k5, c4mv, c77853jY, c2l6, c38941mF);
        return c2l6;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.BaseNodeDeserializer
    public JsonDeserializer A14(boolean z, boolean z2) {
        return new JsonNodeDeserializer(this, z, z2);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public Object AWl(C4MV c4mv) {
        return null;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer, p000X.InterfaceC89324Ep
    public /* bridge */ /* synthetic */ Object B2d(C4MV c4mv) {
        return C105504xM.A00;
    }
}

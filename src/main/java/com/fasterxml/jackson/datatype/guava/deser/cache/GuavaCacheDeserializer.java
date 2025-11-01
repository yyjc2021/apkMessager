package com.fasterxml.jackson.datatype.guava.deser.cache;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.datatype.guava.SimpleCacheDeserializer;
import p000X.AbstractC38111ku;
import p000X.AbstractC78133k5;
import p000X.AbstractC83613uS;
import p000X.AbstractC83623uT;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C31701Wa;
import p000X.C38991mN;
import p000X.C4MV;
import p000X.C63272te;
import p000X.C63862uu;
import p000X.C79333mP;
import p000X.C83703uc;
import p000X.C83723uf;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import p000X.InterfaceC89324Ep;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class GuavaCacheDeserializer extends StdDeserializer implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public JsonDeserializer elementDeserializer;
    public AbstractC83623uT elementTypeDeserializer;
    public AbstractC83613uS keyDeserializer;
    public InterfaceC89324Ep nullProvider;
    public boolean skipNullValues;
    public C63862uu type;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        if (r12.A22() == r4) goto L12;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0066 -> B:10:0x0046). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0071 -> B:10:0x0046). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0075 -> B:10:0x0046). Please report as a decompilation issue!!! */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C63272te A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
        Object objA0Q;
        C63272te c63272teA02 = new C31701Wa().A02();
        EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
        EnumC39391nP enumC39391nP = EnumC39391nP.A03;
        if (enumC39391nPA2C != enumC39391nP) {
            if (enumC39391nPA2C != EnumC39391nP.A02) {
                EnumC39391nP enumC39391nP2 = EnumC39391nP.A06;
                if (abstractC78133k5.A19() != enumC39391nP2) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("Expecting ");
                    sbA0k.append(enumC39391nP2);
                    sbA0k.append(" to start `Cache` value, found ");
                    String strA0b = AnonymousClass001.A0b(abstractC78133k5.A2C(), sbA0k);
                    C83703uc c83703ucA20 = abstractC78133k5.A20();
                    C79333mP c79333mP = new C79333mP(strA0b, (Throwable) null);
                    c79333mP._location = c83703ucA20;
                    c79333mP.A00 = abstractC78133k5;
                    throw c79333mP;
                }
            }
            return c63272teA02;
        }
        AbstractC83613uS abstractC83613uS = this.keyDeserializer;
        Object objA00 = abstractC83613uS != null ? abstractC83613uS.A00(c4mv, abstractC78133k5.A1p()) : abstractC78133k5.A1p();
        abstractC78133k5.A22();
        EnumC39391nP enumC39391nPA2C2 = abstractC78133k5.A2C();
        EnumC39391nP enumC39391nP3 = EnumC39391nP.A09;
        if (enumC39391nPA2C2 != enumC39391nP3) {
            AbstractC83623uT abstractC83623uT = this.elementTypeDeserializer;
            JsonDeserializer jsonDeserializer = this.elementDeserializer;
            objA0Q = abstractC83623uT != null ? jsonDeserializer.A0Q(abstractC78133k5, c4mv, abstractC83623uT) : jsonDeserializer.A0P(abstractC78133k5, c4mv);
        } else if (!this.skipNullValues) {
            objA0Q = this.nullProvider.B2d(c4mv);
        }
        if (objA0Q == null) {
            try {
                c63272teA02.Cju(objA00, null);
            } catch (NullPointerException unused) {
                c4mv.A0V(abstractC78133k5, enumC39391nP3, this._valueType, "Guava `Cache` of type %s does not accept `null` values", C38991mN.A07(c63272teA02));
                throw C0RU.createAndThrow();
            }
        } else {
            c63272teA02.Cju(objA00, objA0Q);
        }
    }

    private void A01(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C79333mP {
        A0P(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Map;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        AbstractC83613uS abstractC83613uSA0L = this.keyDeserializer;
        if (abstractC83613uSA0L == null) {
            abstractC83613uSA0L = c4mv.A0L(this.type._keyType);
        }
        JsonDeserializer jsonDeserializer = this.elementDeserializer;
        AbstractC38111ku abstractC38111ku = this.type._valueType;
        JsonDeserializer jsonDeserializerA0F = jsonDeserializer == null ? c4mv.A0F(interfaceC56093Rvi, abstractC38111ku) : c4mv.A0H(interfaceC56093Rvi, abstractC38111ku, jsonDeserializer);
        AbstractC83623uT abstractC83623uTA04 = this.elementTypeDeserializer;
        if (abstractC83623uTA04 != null) {
            abstractC83623uTA04 = abstractC83623uTA04.A04(interfaceC56093Rvi);
        }
        C63862uu c63862uu = this.type;
        InterfaceC89324Ep interfaceC89324EpA0k = A0k(interfaceC56093Rvi, c4mv, jsonDeserializerA0F);
        SimpleCacheDeserializer simpleCacheDeserializer = new SimpleCacheDeserializer(c63862uu);
        simpleCacheDeserializer.type = c63862uu;
        simpleCacheDeserializer.keyDeserializer = abstractC83613uSA0L;
        simpleCacheDeserializer.elementTypeDeserializer = abstractC83623uTA04;
        simpleCacheDeserializer.elementDeserializer = jsonDeserializerA0F;
        simpleCacheDeserializer.nullProvider = interfaceC89324EpA0k;
        simpleCacheDeserializer.skipNullValues = interfaceC89324EpA0k == null ? false : C18O.A1W(interfaceC89324EpA0k, C83723uf.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return simpleCacheDeserializer;
    }
}

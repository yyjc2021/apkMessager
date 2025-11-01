package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import redex.C$StoreFenceHelper;

/* renamed from: X.RhZ */
/* loaded from: classes10.dex */
public final class C55419RhZ extends C79L {
    public final AbstractC1518178l A00;
    public final C5I8 A01;

    public C55419RhZ(C5I4 c5i4, AbstractC1518178l abstractC1518178l) {
        C18P.A1I(abstractC1518178l, c5i4);
        this.A00 = abstractC1518178l;
        this.A01 = c5i4.A02;
    }

    @Override // p000X.C79L, kotlinx.serialization.encoding.Decoder
    public byte AMj() {
        int i;
        int i2;
        AbstractC1518178l abstractC1518178l = this.A00;
        String strA0B = abstractC1518178l.A0B();
        try {
            C24750yX.A0G(strA0B, 0);
            C0SZ c0szA01 = AbstractC17850l8.A01(strA0B, 10);
            if (c0szA01 == null || ((i2 = (i = c0szA01.A00) ^ Integer.MIN_VALUE) != -2147483393 && i2 >= -2147483393)) {
                AbstractC18180ln.A0i(strA0B);
                throw C0RU.createAndThrow();
            }
            byte b = (byte) i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return b;
        } catch (IllegalArgumentException unused) {
            AbstractC1518178l.A02(AbstractC10760Rg.A0y("Failed to parse type '", "UByte", "' for input '", strA0B, '\''), abstractC1518178l);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC56098Rvo
    public int AMp(SerialDescriptor serialDescriptor) {
        throw AnonymousClass001.A0P("unsupported");
    }

    @Override // p000X.C79L, kotlinx.serialization.encoding.Decoder
    public int AMz() {
        AbstractC1518178l abstractC1518178l = this.A00;
        String strA0B = abstractC1518178l.A0B();
        try {
            C24750yX.A0G(strA0B, 0);
            C0SZ c0szA01 = AbstractC17850l8.A01(strA0B, 10);
            if (c0szA01 != null) {
                return c0szA01.A00;
            }
            AbstractC18180ln.A0i(strA0B);
            throw C0RU.createAndThrow();
        } catch (IllegalArgumentException unused) {
            AbstractC1518178l.A02(AbstractC10760Rg.A0y("Failed to parse type '", "UInt", "' for input '", strA0B, '\''), abstractC1518178l);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C79L, kotlinx.serialization.encoding.Decoder
    public long AN3() {
        AbstractC1518178l abstractC1518178l = this.A00;
        String strA0B = abstractC1518178l.A0B();
        try {
            C24750yX.A0G(strA0B, 0);
            C0U4 c0u4A02 = AbstractC17850l8.A02(strA0B);
            if (c0u4A02 != null) {
                return c0u4A02.A00;
            }
            AbstractC18180ln.A0i(strA0B);
            throw C0RU.createAndThrow();
        } catch (IllegalArgumentException unused) {
            AbstractC1518178l.A02(AbstractC10760Rg.A0y("Failed to parse type '", "ULong", "' for input '", strA0B, '\''), abstractC1518178l);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C79L, kotlinx.serialization.encoding.Decoder
    public short ANA() {
        int i;
        int i2;
        AbstractC1518178l abstractC1518178l = this.A00;
        String strA0B = abstractC1518178l.A0B();
        try {
            C24750yX.A0G(strA0B, 0);
            C0SZ c0szA01 = AbstractC17850l8.A01(strA0B, 10);
            if (c0szA01 == null || ((i2 = (i = c0szA01.A00) ^ Integer.MIN_VALUE) != -2147418113 && i2 >= -2147418113)) {
                AbstractC18180ln.A0i(strA0B);
                throw C0RU.createAndThrow();
            }
            short s = (short) i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return s;
        } catch (IllegalArgumentException unused) {
            AbstractC1518178l.A02(AbstractC10760Rg.A0y("Failed to parse type '", "UShort", "' for input '", strA0B, '\''), abstractC1518178l);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC56098Rvo
    public C5I8 BDA() {
        return this.A01;
    }
}

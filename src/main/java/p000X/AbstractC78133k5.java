package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Iterator;
import java.util.regex.Pattern;

/* renamed from: X.3k5 */
/* loaded from: classes3.dex */
public abstract class AbstractC78133k5 implements Closeable {
    public static final C39351nL A01 = C39351nL.A00(EnumC39341nK.values());
    public int A00 = C38441lR.A02;

    public static C79393mV A0W(C4HR c4hr, String str) {
        C83703uc c83703ucA2E = c4hr.A2E();
        C79393mV c79393mV = new C79393mV(str, (Throwable) null);
        c79393mV._location = c83703ucA2E;
        c79393mV.A00 = c4hr;
        return c79393mV;
    }

    private double A13() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A13();
        }
        C4HR c4hr = (C4HR) this;
        EnumC39391nP enumC39391nP = c4hr.A01;
        if (enumC39391nP == null) {
            return 0.0d;
        }
        switch (enumC39391nP._id) {
            case 6:
                String strA24 = c4hr.A24();
                if (StrictModeDI.empty.equals(strA24)) {
                    return 0.0d;
                }
                c4hr.A02.A02(strA24.length());
                Pattern pattern = C83213tU.A03;
                String strTrim = strA24.trim();
                if (strTrim.isEmpty()) {
                    return 0.0d;
                }
                try {
                    return Double.parseDouble(strTrim);
                } catch (NumberFormatException unused) {
                    return 0.0d;
                }
            case 7:
            case 8:
                return c4hr.A1d();
            case 9:
                return 1.0d;
            case 10:
            case 11:
            default:
                return 0.0d;
            case 12:
                Object objA1o = c4hr.A1o();
                if (objA1o instanceof Number) {
                    return ((Number) objA1o).doubleValue();
                }
                return 0.0d;
        }
    }

    @Deprecated
    private void A1L(int i) {
        if (this instanceof AbstractC91864Qo) {
            ((AbstractC91864Qo) this).A00.A1L(i);
            return;
        }
        if (!(this instanceof AbstractC90564Kn)) {
            this.A00 = i;
            return;
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        int i2 = ((AbstractC78133k5) abstractC90564Kn).A00 ^ i;
        if (i2 != 0) {
            ((AbstractC78133k5) abstractC90564Kn).A00 = i;
            AbstractC90564Kn.A0z(abstractC90564Kn, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean A1T() {
        int iEquals;
        if (!(this instanceof C4HR)) {
            return ((AbstractC91864Qo) this).A00.A1T();
        }
        C4HR c4hr = (C4HR) this;
        EnumC39391nP enumC39391nP = c4hr.A01;
        if (enumC39391nP == null) {
            return false;
        }
        switch (enumC39391nP._id) {
            case 6:
                iEquals = "true".equals(c4hr.A24().trim());
                break;
            case 7:
                iEquals = c4hr.A1f();
                break;
            case 8:
            case 10:
            case 11:
            default:
                return false;
            case 9:
                return true;
            case 12:
                Object objA1o = c4hr.A1o();
                if (objA1o instanceof Boolean) {
                    return AnonymousClass001.A1U(objA1o);
                }
                return false;
        }
        return iEquals != 0;
    }

    public byte A11() throws C4Qv {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A11();
        }
        int iA1f = A1f();
        if (iA1f >= -128 && iA1f <= 255) {
            return (byte) iA1f;
        }
        throw new C4Qv(this, EnumC39391nP.A0B, Byte.TYPE, String.format("Numeric value (%s) out of range of Java byte", A24()));
    }

    public double A12() {
        return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A12() : A13();
    }

    public int A14() {
        EnumC39391nP enumC39391nP;
        if (this instanceof C4HR) {
            enumC39391nP = ((C4HR) this).A01;
        } else {
            AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
            if (!(abstractC91864Qo instanceof C871743r)) {
                return abstractC91864Qo.A00.A14();
            }
            enumC39391nP = ((C871743r) abstractC91864Qo).A01;
        }
        if (enumC39391nP == null) {
            return 0;
        }
        return enumC39391nP._id;
    }

    public int A15() {
        if (A22() == EnumC39391nP.A0B) {
            return A1f();
        }
        return -1;
    }

    public long A16() {
        if (!(this instanceof C4HR)) {
            return ((AbstractC91864Qo) this).A00.A16();
        }
        C4HR c4hr = (C4HR) this;
        EnumC39391nP enumC39391nP = c4hr.A01;
        if (enumC39391nP == EnumC39391nP.A0B || enumC39391nP == EnumC39391nP.A0A) {
            return c4hr.A1g();
        }
        if (enumC39391nP != null) {
            int i = enumC39391nP._id;
            if (i != 6) {
                switch (i) {
                    case 9:
                        return 1L;
                    case 12:
                        Object objA1o = c4hr.A1o();
                        if (objA1o instanceof Number) {
                            return AnonymousClass001.A07(objA1o);
                        }
                    case 10:
                    case 11:
                    default:
                        return 0L;
                }
            } else {
                String strA24 = c4hr.A24();
                if (!StrictModeDI.empty.equals(strA24)) {
                    return C83213tU.A07(strA24, 0L);
                }
            }
        }
        return 0L;
    }

    public C79393mV A17(Object obj, String str) {
        return A18(String.format(str, obj));
    }

    public C79393mV A18(String str) {
        C79393mV c79393mV = new C79393mV(this, str);
        c79393mV._requestPayload = null;
        return c79393mV;
    }

    public EnumC39391nP A19() {
        if (this instanceof C4HR) {
            return ((C4HR) this).A01;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        return abstractC91864Qo instanceof C871743r ? ((C871743r) abstractC91864Qo).A01 : abstractC91864Qo.A00.A19();
    }

    public C38551lc A1A() {
        return this instanceof C4HR ? ((C4HR) this).A02 : ((AbstractC91864Qo) this).A00.A1A();
    }

    public InterfaceC89754Go A1B() {
        if (this instanceof C4NF) {
            C4NF c4nf = (C4NF) this;
            C4NF.A00(c4nf);
            return ((AbstractC91864Qo) c4nf).A00.A1B();
        }
        AbstractC91914Qt abstractC91914QtA1k = A1k();
        if (abstractC91914QtA1k != null) {
            return abstractC91914QtA1k.A0A(this);
        }
        throw AnonymousClass001.A0P("No ObjectCodec defined for parser, needed for deserialization");
    }

    public Object A1C() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1C();
        }
        if (!(this instanceof AbstractC90564Kn)) {
            return A1n();
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        EnumC39391nP enumC39391nP = ((C4HR) abstractC90564Kn).A01;
        if (enumC39391nP != EnumC39391nP.A0B) {
            if (enumC39391nP != EnumC39391nP.A0A) {
                return abstractC90564Kn.A1n();
            }
            int i = abstractC90564Kn.A06;
            return (i & 16) != 0 ? AbstractC90564Kn.A0w(abstractC90564Kn) : (i & 8) != 0 ? Double.valueOf(AbstractC90564Kn.A0t(abstractC90564Kn)) : (i & 32) != 0 ? Float.valueOf(AbstractC90564Kn.A0u(abstractC90564Kn)) : abstractC90564Kn.A0Q.A07();
        }
        if (abstractC90564Kn.A06 == 0) {
            AbstractC90564Kn.A0y(abstractC90564Kn, 0);
        }
        int i2 = abstractC90564Kn.A06;
        if ((i2 & 1) != 0) {
            return Integer.valueOf(abstractC90564Kn.A07);
        }
        if ((i2 & 2) != 0) {
            return Long.valueOf(abstractC90564Kn.A0A);
        }
        if ((i2 & 4) != 0) {
            Object obj = abstractC90564Kn.A0E;
            return (obj == null && (obj = abstractC90564Kn.A0C) == null) ? AbstractC90564Kn.A0x(abstractC90564Kn) : obj;
        }
        C4HR.A0s();
        throw C0RU.createAndThrow();
    }

    public Object A1D() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1D();
        }
        return null;
    }

    public Object A1E() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1E();
        }
        return null;
    }

    public Object A1F(AbstractC64452vz abstractC64452vz) {
        if (this instanceof C4NF) {
            C4NF c4nf = (C4NF) this;
            C4NF.A00(c4nf);
            return ((AbstractC91864Qo) c4nf).A00.A1F(abstractC64452vz);
        }
        AbstractC91914Qt abstractC91914QtA1k = A1k();
        if (abstractC91914QtA1k == null) {
            throw AnonymousClass001.A0P("No ObjectCodec defined for parser, needed for deserialization");
        }
        if (abstractC91914QtA1k instanceof C83013t6) {
            C83013t6 c83013t6 = (C83013t6) abstractC91914QtA1k;
            C83013t6 c83013t6A06 = C83013t6.A06(c83013t6._config._base._typeFactory.A0A(abstractC64452vz._type), c83013t6);
            return C83013t6.A07(this, c83013t6A06, c83013t6A06._valueToUpdate);
        }
        C47P c47p = (C47P) abstractC91914QtA1k;
        AbstractC72713Vx abstractC72713Vx = C47P.A00;
        return c47p.A0J(this, c47p._deserializationConfig, C38101kt.A02(null, C38101kt.A07, c47p._typeFactory, abstractC64452vz._type));
    }

    public Object A1G(Class cls) {
        if (this instanceof C4NF) {
            C4NF c4nf = (C4NF) this;
            C4NF.A00(c4nf);
            return ((AbstractC91864Qo) c4nf).A00.A1G(cls);
        }
        AbstractC91914Qt abstractC91914QtA1k = A1k();
        if (abstractC91914QtA1k != null) {
            return abstractC91914QtA1k.A0B(this, cls);
        }
        throw AnonymousClass001.A0P("No ObjectCodec defined for parser, needed for deserialization");
    }

    public Iterator A1H(Class cls) {
        C39081mW c39081mW;
        JsonDeserializer jsonDeserializerA03;
        AbstractC38111ku abstractC38111kuA0A;
        Object obj;
        if (this instanceof C4NF) {
            C4NF c4nf = (C4NF) this;
            C4NF.A00(c4nf);
            return ((AbstractC91864Qo) c4nf).A00.A1H(cls);
        }
        AbstractC91914Qt abstractC91914QtA1k = A1k();
        if (abstractC91914QtA1k == null) {
            throw AnonymousClass001.A0P("No ObjectCodec defined for parser, needed for deserialization");
        }
        if (abstractC91914QtA1k instanceof C47P) {
            C47P c47p = (C47P) abstractC91914QtA1k;
            abstractC38111kuA0A = c47p._typeFactory.A0A(cls);
            obj = null;
            c39081mW = new C39081mW(this, c47p._deserializationConfig, c47p._deserializationContext);
            jsonDeserializerA03 = c47p.A0D(c39081mW, abstractC38111kuA0A);
        } else {
            C83013t6 c83013t6 = (C83013t6) abstractC91914QtA1k;
            C83013t6 c83013t6A06 = C83013t6.A06(AbstractC76803hP.A0D(c83013t6._config, cls), c83013t6);
            c39081mW = new C39081mW(this, c83013t6A06._config, c83013t6A06._context);
            jsonDeserializerA03 = C83013t6.A03(c39081mW, c83013t6A06);
            abstractC38111kuA0A = c83013t6A06._valueType;
            obj = c83013t6A06._valueToUpdate;
        }
        return new C4O4(this, c39081mW, abstractC38111kuA0A, jsonDeserializerA03, obj);
    }

    public short A1I() throws C4Qv {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1I();
        }
        int iA1f = A1f();
        if (iA1f >= -32768 && iA1f <= 32767) {
            return (short) iA1f;
        }
        throw new C4Qv(this, EnumC39391nP.A0B, Short.TYPE, String.format("Numeric value (%s) out of range of Java short", A24()));
    }

    public void A1J() {
        if (this instanceof C4HR) {
            C4HR c4hr = (C4HR) this;
            if (c4hr.A01 != null) {
                c4hr.A01 = null;
                return;
            }
            return;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        if (!(abstractC91864Qo instanceof C871743r)) {
            abstractC91864Qo.A00.A1J();
            return;
        }
        C871743r c871743r = (C871743r) abstractC91864Qo;
        if (c871743r.A01 != null) {
            c871743r.A01 = null;
        }
    }

    public void A1K() {
        if (A22() == EnumC39391nP.A03) {
            A22();
        }
    }

    public void A1M(int i, int i2) {
        if (this instanceof AbstractC91864Qo) {
            ((AbstractC91864Qo) this).A00.A1M(i, i2);
            return;
        }
        if (!(this instanceof AbstractC90564Kn)) {
            A1L((i & i2) | (this.A00 & (i2 ^ (-1))));
            return;
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        int i3 = ((AbstractC78133k5) abstractC90564Kn).A00;
        int i4 = (i & i2) | ((i2 ^ (-1)) & i3);
        int i5 = i3 ^ i4;
        if (i5 != 0) {
            ((AbstractC78133k5) abstractC90564Kn).A00 = i4;
            AbstractC90564Kn.A0z(abstractC90564Kn, i4, i5);
        }
    }

    public void A1N(Writer writer) {
    }

    public void A1O(Object obj) {
        if (this instanceof AbstractC90564Kn) {
            ((AbstractC90564Kn) this).A0B.A04 = obj;
            return;
        }
        if (this instanceof AbstractC91864Qo) {
            ((AbstractC91864Qo) this).A00.A1O(obj);
            return;
        }
        C47o c47oA1j = A1j();
        if (c47oA1j != null) {
            c47oA1j.A05(obj);
        }
    }

    public boolean A1P() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1P();
        }
        return false;
    }

    public boolean A1Q() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1Q();
        }
        return false;
    }

    public boolean A1R() throws C79393mV {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1R();
        }
        EnumC39391nP enumC39391nPA2C = A2C();
        if (enumC39391nPA2C == EnumC39391nP.A0D) {
            return true;
        }
        if (enumC39391nPA2C == EnumC39391nP.A08) {
            return false;
        }
        C79393mV c79393mV = new C79393mV(this, String.format("Current token (%s) not of boolean type", enumC39391nPA2C));
        c79393mV._requestPayload = null;
        throw c79393mV;
    }

    public boolean A1S() {
        return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1S() : A1T();
    }

    public boolean A1U() {
        if (this instanceof C4HR) {
            return ((C4HR) this).A01 != null;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        return abstractC91864Qo instanceof C871743r ? AnonymousClass001.A1S(((C871743r) abstractC91864Qo).A01) : abstractC91864Qo.A00.A1U();
    }

    public boolean A1V() {
        return this instanceof C4HR ? ((C4HR) this).A01 == EnumC39391nP.A0B : ((AbstractC91864Qo) this).A00.A1V();
    }

    public boolean A1W() {
        if (!(this instanceof AbstractC91864Qo)) {
            return ((C4HR) this).A01 == EnumC39391nP.A05;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        return abstractC91864Qo instanceof C871743r ? C18O.A1W(((C871743r) abstractC91864Qo).A01, EnumC39391nP.A05) : abstractC91864Qo.A00.A1W();
    }

    public boolean A1X() {
        if (this instanceof C4HR) {
            return ((C4HR) this).A01 == EnumC39391nP.A06;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        return abstractC91864Qo instanceof C871743r ? C18O.A1W(((C871743r) abstractC91864Qo).A01, EnumC39391nP.A06) : abstractC91864Qo.A00.A1X();
    }

    public boolean A1Y() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1Y();
        }
        return false;
    }

    public boolean A1Z(int i) {
        EnumC39391nP enumC39391nP;
        if (this instanceof C4HR) {
            enumC39391nP = ((C4HR) this).A01;
        } else {
            AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
            if (!(abstractC91864Qo instanceof C871743r)) {
                return abstractC91864Qo.A00.A1Z(i);
            }
            enumC39391nP = ((C871743r) abstractC91864Qo).A01;
        }
        return enumC39391nP != null && enumC39391nP._id == i;
    }

    public boolean A1a(EnumC38461lT enumC38461lT) {
        return (this.A00 & enumC38461lT._mask) != 0;
    }

    public boolean A1b(EnumC39391nP enumC39391nP) {
        if (this instanceof C4HR) {
            return ((C4HR) this).A01 == enumC39391nP;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        return abstractC91864Qo instanceof C871743r ? C18O.A1W(((C871743r) abstractC91864Qo).A01, enumC39391nP) : abstractC91864Qo.A00.A1b(enumC39391nP);
    }

    public boolean A1c(EnumC64502w5 enumC64502w5) {
        return (this.A00 & enumC64502w5._mappedFeature._mask) != 0;
    }

    public double A1d() {
        double dA0u;
        Number numberA0x;
        if (!(this instanceof AbstractC90564Kn)) {
            return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1d() : C4Qu.A01((C4Qu) this).A05();
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        int i = abstractC90564Kn.A06;
        if ((i & 8) == 0) {
            if (i == 0) {
                AbstractC90564Kn.A0y(abstractC90564Kn, 8);
            }
            int i2 = abstractC90564Kn.A06;
            if ((i2 & 8) == 0) {
                if ((i2 & 16) != 0) {
                    if (abstractC90564Kn.A0C == null) {
                        numberA0x = AbstractC90564Kn.A0w(abstractC90564Kn);
                        dA0u = numberA0x.doubleValue();
                    }
                    dA0u = AbstractC90564Kn.A0t(abstractC90564Kn);
                } else {
                    if ((i2 & 4) != 0) {
                        if (abstractC90564Kn.A0C == null) {
                            numberA0x = AbstractC90564Kn.A0x(abstractC90564Kn);
                            dA0u = numberA0x.doubleValue();
                        }
                    } else if ((i2 & 2) != 0) {
                        dA0u = abstractC90564Kn.A0A;
                    } else if ((i2 & 1) != 0) {
                        dA0u = abstractC90564Kn.A07;
                    } else {
                        if ((i2 & 32) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        if (abstractC90564Kn.A0C == null) {
                            dA0u = AbstractC90564Kn.A0u(abstractC90564Kn);
                        }
                    }
                    dA0u = AbstractC90564Kn.A0t(abstractC90564Kn);
                }
                abstractC90564Kn.A00 = dA0u;
                abstractC90564Kn.A06 |= 8;
            }
        }
        return abstractC90564Kn.A0C != null ? AbstractC90564Kn.A0t(abstractC90564Kn) : abstractC90564Kn.A00;
    }

    public float A1e() {
        float fA0t;
        Number numberA0x;
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1e();
        }
        if (this instanceof C4Qu) {
            return (float) C4Qu.A01((C4Qu) this).A05();
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        int i = abstractC90564Kn.A06;
        if ((i & 32) == 0) {
            if (i == 0) {
                AbstractC90564Kn.A0y(abstractC90564Kn, 32);
            }
            int i2 = abstractC90564Kn.A06;
            if ((i2 & 32) == 0) {
                if ((i2 & 16) != 0) {
                    if (abstractC90564Kn.A0C == null) {
                        numberA0x = AbstractC90564Kn.A0w(abstractC90564Kn);
                        fA0t = numberA0x.floatValue();
                    }
                    fA0t = AbstractC90564Kn.A0u(abstractC90564Kn);
                } else {
                    if ((i2 & 4) != 0) {
                        if (abstractC90564Kn.A0C == null) {
                            numberA0x = AbstractC90564Kn.A0x(abstractC90564Kn);
                            fA0t = numberA0x.floatValue();
                        }
                    } else if ((i2 & 2) != 0) {
                        fA0t = abstractC90564Kn.A0A;
                    } else if ((i2 & 1) != 0) {
                        fA0t = abstractC90564Kn.A07;
                    } else {
                        if ((i2 & 8) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        if (abstractC90564Kn.A0C == null) {
                            fA0t = (float) AbstractC90564Kn.A0t(abstractC90564Kn);
                        }
                    }
                    fA0t = AbstractC90564Kn.A0u(abstractC90564Kn);
                }
                abstractC90564Kn.A01 = fA0t;
                abstractC90564Kn.A06 |= 32;
            }
        }
        return AbstractC90564Kn.A0u(abstractC90564Kn);
    }

    public int A1f() {
        if (this instanceof AbstractC90564Kn) {
            AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
            int i = abstractC90564Kn.A06;
            if ((i & 1) == 0) {
                if (i == 0) {
                    return abstractC90564Kn.A2R();
                }
                abstractC90564Kn.A2a();
            }
            return abstractC90564Kn.A07;
        }
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1f();
        }
        C4Qu c4Qu = (C4Qu) this;
        AbstractC38141kx abstractC38141kxA01 = C4Qu.A01(c4Qu);
        if (abstractC38141kxA01.A0T()) {
            return abstractC38141kxA01.A07();
        }
        c4Qu.A2N(((C4HR) c4Qu).A01, c4Qu.A24());
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0043  */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.math.BigInteger] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.math.BigInteger] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.math.BigInteger] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.4Qu] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.3k5, X.4HR] */
    /* JADX WARN: Type inference failed for: r5v4, types: [X.4Kn] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A1g() {
        ?? r5;
        int iCompareTo;
        long jLongValue;
        BigDecimal bigDecimal;
        if (this instanceof AbstractC90564Kn) {
            r5 = (AbstractC90564Kn) this;
            int i = r5.A06;
            if ((i & 2) == 0) {
                if (i == 0) {
                    AbstractC90564Kn.A0y(r5, 2);
                }
                int i2 = r5.A06;
                if ((i2 & 2) == 0) {
                    if ((i2 & 1) != 0) {
                        jLongValue = r5.A07;
                    } else if ((i2 & 4) != 0) {
                        ?? A0x = AbstractC90564Kn.A0x(r5);
                        if (C4HR.A0B.compareTo(A0x) <= 0) {
                            iCompareTo = C4HR.A09.compareTo(A0x);
                            bigDecimal = A0x;
                            if (iCompareTo >= 0) {
                                jLongValue = bigDecimal.longValue();
                            }
                        }
                    } else if ((i2 & 8) != 0) {
                        double dA0t = AbstractC90564Kn.A0t(r5);
                        if (dA0t >= -9.223372036854776E18d && dA0t <= 9.223372036854776E18d) {
                            jLongValue = (long) dA0t;
                        }
                    } else {
                        if ((i2 & 16) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        BigDecimal bigDecimalA0w = AbstractC90564Kn.A0w(r5);
                        if (C4HR.A07.compareTo(bigDecimalA0w) <= 0) {
                            iCompareTo = C4HR.A05.compareTo(bigDecimalA0w);
                            bigDecimal = bigDecimalA0w;
                            if (iCompareTo >= 0) {
                            }
                        }
                    }
                    r5.A0A = jLongValue;
                    r5.A06 |= 2;
                }
            }
            return r5.A0A;
        }
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1g();
        }
        r5 = (C4Qu) this;
        C4IQ c4iq = (C4IQ) C4Qu.A01(r5);
        if (c4iq.A0h()) {
            return c4iq.A0B();
        }
        r5.A2O(r5.A24());
        throw C0RU.createAndThrow();
    }

    @Deprecated
    public C83703uc A1h() {
        return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1h() : C83703uc.A01;
    }

    public EnumC39101mb A1i() {
        if (!(this instanceof AbstractC90564Kn)) {
            return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1i() : C4Qu.A01((C4Qu) this).Bmu();
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        if (abstractC90564Kn.A06 == 0) {
            AbstractC90564Kn.A0y(abstractC90564Kn, 0);
        }
        EnumC39391nP enumC39391nP = ((C4HR) abstractC90564Kn).A01;
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A0B;
        int i = abstractC90564Kn.A06;
        return enumC39391nP == enumC39391nP2 ? (i & 1) != 0 ? EnumC39101mb.INT : (i & 2) != 0 ? EnumC39101mb.LONG : EnumC39101mb.BIG_INTEGER : (i & 16) != 0 ? EnumC39101mb.BIG_DECIMAL : (i & 32) != 0 ? EnumC39101mb.FLOAT : EnumC39101mb.DOUBLE;
    }

    public C47o A1j() {
        if (this instanceof AbstractC90564Kn) {
            return ((AbstractC90564Kn) this).A0B;
        }
        if (!(this instanceof AbstractC91864Qo)) {
            return ((C4Qu) this).A01;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        if (!(abstractC91864Qo instanceof C871743r)) {
            return abstractC91864Qo.A00.A1j();
        }
        C871743r c871743r = (C871743r) abstractC91864Qo;
        C91904Qs c91904Qs = c871743r.A04;
        return c91904Qs == null ? c871743r.A05 : c91904Qs;
    }

    public AbstractC91914Qt A1k() {
        return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1k() : ((C4Qu) this).A00;
    }

    public C39351nL A1l() {
        return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1l() : A01;
    }

    public Integer A1m() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1m();
        }
        EnumC39101mb enumC39101mbA1i = A1i();
        return enumC39101mbA1i == EnumC39101mb.BIG_DECIMAL ? C0RG.A0N : enumC39101mbA1i == EnumC39101mb.DOUBLE ? C0RG.A0C : enumC39101mbA1i == EnumC39101mb.FLOAT ? C0RG.A01 : C0RG.A0Y;
    }

    public Number A1n() {
        if (!(this instanceof AbstractC90564Kn)) {
            return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1n() : C4Qu.A01((C4Qu) this).A0J();
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        if (abstractC90564Kn.A06 == 0) {
            AbstractC90564Kn.A0y(abstractC90564Kn, 0);
        }
        EnumC39391nP enumC39391nP = ((C4HR) abstractC90564Kn).A01;
        EnumC39391nP enumC39391nP2 = EnumC39391nP.A0B;
        int i = abstractC90564Kn.A06;
        if (enumC39391nP == enumC39391nP2) {
            if ((i & 1) != 0) {
                return Integer.valueOf(abstractC90564Kn.A07);
            }
            if ((i & 2) != 0) {
                return Long.valueOf(abstractC90564Kn.A0A);
            }
            if ((i & 4) != 0) {
                return AbstractC90564Kn.A0x(abstractC90564Kn);
            }
        } else {
            if ((i & 16) != 0) {
                return AbstractC90564Kn.A0w(abstractC90564Kn);
            }
            if ((i & 32) != 0) {
                return Float.valueOf(AbstractC90564Kn.A0u(abstractC90564Kn));
            }
            if ((i & 8) != 0) {
                return Double.valueOf(AbstractC90564Kn.A0t(abstractC90564Kn));
            }
        }
        C4HR.A0s();
        throw C0RU.createAndThrow();
    }

    public Object A1o() {
        AbstractC38141kx abstractC38141kxA00;
        if (!(this instanceof C4Qu)) {
            if (this instanceof AbstractC91864Qo) {
                return ((AbstractC91864Qo) this).A00.A1o();
            }
            return null;
        }
        C4Qu c4Qu = (C4Qu) this;
        if (c4Qu.A02 || (abstractC38141kxA00 = C4Qu.A00(c4Qu)) == null) {
            return null;
        }
        EnumC56012eo enumC56012eoA0I = abstractC38141kxA00.A0I();
        if (enumC56012eoA0I == EnumC56012eo.POJO) {
            return ((C83183tR) abstractC38141kxA00)._value;
        }
        if (enumC56012eoA0I == EnumC56012eo.BINARY) {
            return ((C4Rn) abstractC38141kxA00)._data;
        }
        return null;
    }

    public String A1p() {
        if (this instanceof C4Qu) {
            C4Qu c4Qu = (C4Qu) this;
            AbstractC91894Qr abstractC91894Qr = c4Qu.A01;
            EnumC39391nP enumC39391nP = ((C4HR) c4Qu).A01;
            if (enumC39391nP == EnumC39391nP.A06 || enumC39391nP == EnumC39391nP.A05) {
                abstractC91894Qr = abstractC91894Qr.A02;
            }
            if (abstractC91894Qr != null) {
                return abstractC91894Qr.A01;
            }
            return null;
        }
        if (!(this instanceof AbstractC91864Qo)) {
            return A1q();
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        if (!(abstractC91864Qo instanceof C871743r)) {
            return abstractC91864Qo.A00.A1p();
        }
        C871743r c871743r = (C871743r) abstractC91864Qo;
        C91904Qs c91904Qs = c871743r.A04;
        if (c91904Qs == null) {
            c91904Qs = c871743r.A05;
        }
        EnumC39391nP enumC39391nP2 = c871743r.A01;
        if (enumC39391nP2 != EnumC39391nP.A06 && enumC39391nP2 != EnumC39391nP.A05) {
            return c91904Qs.A01;
        }
        C91904Qs c91904Qs2 = c91904Qs.A05;
        if (c91904Qs2 != null) {
            return c91904Qs2.A03();
        }
        return null;
    }

    @Deprecated
    public String A1q() {
        C39381nO c39381nO;
        if (this instanceof AbstractC90564Kn) {
            AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
            EnumC39391nP enumC39391nP = ((C4HR) abstractC90564Kn).A01;
            if ((enumC39391nP != EnumC39391nP.A06 && enumC39391nP != EnumC39391nP.A05) || (c39381nO = abstractC90564Kn.A0B.A06) == null) {
                c39381nO = abstractC90564Kn.A0B;
            }
            return c39381nO.A05;
        }
        if (!(this instanceof AbstractC91864Qo)) {
            return A1p();
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        if (!(abstractC91864Qo instanceof C871743r)) {
            return abstractC91864Qo.A00.A1q();
        }
        C871743r c871743r = (C871743r) abstractC91864Qo;
        C91904Qs c91904Qs = c871743r.A04;
        if (c91904Qs == null) {
            c91904Qs = c871743r.A05;
        }
        EnumC39391nP enumC39391nP2 = c871743r.A01;
        if (enumC39391nP2 != EnumC39391nP.A06 && enumC39391nP2 != EnumC39391nP.A05) {
            return c91904Qs.A01;
        }
        C91904Qs c91904Qs2 = c91904Qs.A05;
        if (c91904Qs2 == null) {
            return null;
        }
        return c91904Qs2.A03();
    }

    public BigDecimal A1r() {
        long j;
        BigDecimal bigDecimalValueOf;
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1r();
        }
        if (this instanceof C4Qu) {
            return C4Qu.A01((C4Qu) this).A0M();
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        int i = abstractC90564Kn.A06;
        if ((i & 16) == 0) {
            if (i == 0) {
                AbstractC90564Kn.A0y(abstractC90564Kn, 16);
            }
            int i2 = abstractC90564Kn.A06;
            if ((i2 & 16) == 0) {
                if ((i2 & 8) != 0) {
                    String strA24 = abstractC90564Kn.A0C;
                    if (strA24 == null) {
                        strA24 = abstractC90564Kn.A24();
                    }
                    bigDecimalValueOf = C83213tU.A09(strA24, abstractC90564Kn.A1c(EnumC64502w5.A02));
                } else if ((i2 & 4) != 0) {
                    bigDecimalValueOf = new BigDecimal(AbstractC90564Kn.A0x(abstractC90564Kn));
                } else {
                    if ((i2 & 2) != 0) {
                        j = abstractC90564Kn.A0A;
                    } else {
                        if ((i2 & 1) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        j = abstractC90564Kn.A07;
                    }
                    bigDecimalValueOf = BigDecimal.valueOf(j);
                }
                abstractC90564Kn.A0D = bigDecimalValueOf;
                abstractC90564Kn.A06 |= 16;
            }
        }
        return AbstractC90564Kn.A0w(abstractC90564Kn);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BigInteger A1s() {
        BigDecimal bigDecimalA0w;
        BigInteger bigInteger;
        long j;
        if (!(this instanceof AbstractC90564Kn)) {
            return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A1s() : C4Qu.A01((C4Qu) this).A0N();
        }
        AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
        int i = abstractC90564Kn.A06;
        if ((i & 4) == 0) {
            if (i == 0) {
                AbstractC90564Kn.A0y(abstractC90564Kn, 4);
            }
            int i2 = abstractC90564Kn.A06;
            if ((i2 & 4) == 0) {
                if ((i2 & 16) != 0) {
                    bigDecimalA0w = AbstractC90564Kn.A0w(abstractC90564Kn);
                    ((C4HR) abstractC90564Kn).A02.A01(bigDecimalA0w.scale());
                    bigInteger = bigDecimalA0w.toBigInteger();
                    abstractC90564Kn.A0E = bigInteger;
                    abstractC90564Kn.A06 |= 4;
                } else {
                    if ((i2 & 2) != 0) {
                        j = abstractC90564Kn.A0A;
                    } else if ((i2 & 1) != 0) {
                        j = abstractC90564Kn.A07;
                    } else {
                        if ((i2 & 8) == 0) {
                            C4HR.A0s();
                            throw C0RU.createAndThrow();
                        }
                        if (abstractC90564Kn.A0C == null) {
                            bigDecimalA0w = BigDecimal.valueOf(AbstractC90564Kn.A0t(abstractC90564Kn));
                        }
                        ((C4HR) abstractC90564Kn).A02.A01(bigDecimalA0w.scale());
                        bigInteger = bigDecimalA0w.toBigInteger();
                        abstractC90564Kn.A0E = bigInteger;
                        abstractC90564Kn.A06 |= 4;
                    }
                    bigInteger = BigInteger.valueOf(j);
                    abstractC90564Kn.A0E = bigInteger;
                    abstractC90564Kn.A06 |= 4;
                }
            }
        }
        return AbstractC90564Kn.A0x(abstractC90564Kn);
    }

    public void A1t(AbstractC91914Qt abstractC91914Qt) {
        if (this instanceof AbstractC91864Qo) {
            ((AbstractC91864Qo) this).A00.A1t(abstractC91914Qt);
        } else {
            ((C4Qu) this).A00 = abstractC91914Qt;
        }
    }

    public boolean A1u() {
        if (!(this instanceof AbstractC91864Qo)) {
            if (this instanceof C4Qu) {
                return false;
            }
            AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
            EnumC39391nP enumC39391nP = ((C4HR) abstractC90564Kn).A01;
            if (enumC39391nP == EnumC39391nP.A0C) {
                return true;
            }
            if (enumC39391nP == EnumC39391nP.A03) {
                return abstractC90564Kn.A0F;
            }
            return false;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        boolean z = abstractC91864Qo instanceof C871743r;
        AbstractC91864Qo abstractC91864Qo2 = abstractC91864Qo;
        if (z) {
            C871743r c871743r = (C871743r) abstractC91864Qo;
            EnumC39391nP enumC39391nP2 = c871743r.A01;
            abstractC91864Qo2 = c871743r;
            if (enumC39391nP2 == EnumC39391nP.A03) {
                return false;
            }
        }
        return abstractC91864Qo2.A00.A1u();
    }

    public boolean A1v() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1v();
        }
        if (!(this instanceof C4Qu)) {
            AbstractC90564Kn abstractC90564Kn = (AbstractC90564Kn) this;
            return ((C4HR) abstractC90564Kn).A01 == EnumC39391nP.A0A && abstractC90564Kn.A0G;
        }
        C4Qu c4Qu = (C4Qu) this;
        if (c4Qu.A02) {
            return false;
        }
        AbstractC38141kx abstractC38141kxA00 = C4Qu.A00(c4Qu);
        if (abstractC38141kxA00 instanceof C4IQ) {
            return ((C4IQ) abstractC38141kxA00).A0i();
        }
        return false;
    }

    public int A1w() {
        String strA1p;
        if (!(this instanceof C4Qu)) {
            AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
            boolean z = abstractC91864Qo instanceof C871743r;
            AbstractC91864Qo abstractC91864Qo2 = abstractC91864Qo;
            if (z) {
                C871743r c871743r = (C871743r) abstractC91864Qo;
                EnumC39391nP enumC39391nP = c871743r.A01;
                abstractC91864Qo2 = c871743r;
                if (enumC39391nP == EnumC39391nP.A03) {
                    strA1p = c871743r.A1p();
                }
            }
            return abstractC91864Qo2.A00.A1w();
        }
        strA1p = A24();
        return strA1p.length();
    }

    public int A1x() {
        if (this instanceof C4Qu) {
            return 0;
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        boolean z = abstractC91864Qo instanceof C871743r;
        AbstractC91864Qo abstractC91864Qo2 = abstractC91864Qo;
        if (z) {
            C871743r c871743r = (C871743r) abstractC91864Qo;
            EnumC39391nP enumC39391nP = c871743r.A01;
            abstractC91864Qo2 = c871743r;
            if (enumC39391nP == EnumC39391nP.A03) {
                return 0;
            }
        }
        return abstractC91864Qo2.A00.A1x();
    }

    public int A1y() {
        if (!(this instanceof C4HR)) {
            return ((AbstractC91864Qo) this).A00.A1y();
        }
        C4HR c4hr = (C4HR) this;
        EnumC39391nP enumC39391nP = c4hr.A01;
        return (enumC39391nP == EnumC39391nP.A0B || enumC39391nP == EnumC39391nP.A0A) ? c4hr.A1f() : c4hr.A2D();
    }

    public int A1z(C38301lD c38301lD, OutputStream outputStream) throws IOException {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A1z(c38301lD, outputStream);
        }
        byte[] bArrA29 = A29(c38301lD);
        if (bArrA29 == null) {
            return 0;
        }
        int length = bArrA29.length;
        outputStream.write(bArrA29, 0, length);
        return length;
    }

    public C83703uc A20() {
        return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A20() : C83703uc.A01;
    }

    public C83703uc A21() {
        return this instanceof AbstractC91864Qo ? ((AbstractC91864Qo) this).A00.A21() : C83703uc.A01;
    }

    /* JADX WARN: Path cross not found for [B:592:0x01ce, B:654:?], limit reached: 215 */
    /* JADX WARN: Path cross not found for [B:603:0x01f6, B:545:0x0136], limit reached: 215 */
    /* JADX WARN: Path cross not found for [B:643:0x0205, B:649:0x0195], limit reached: 215 */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x015a A[PHI: r7
      0x015a: PHI (r7v7 X.4Qs) = (r7v2 X.4Qs), (r7v8 X.4Qs) binds: [B:567:0x0181, B:554:0x0158] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x0253 A[EDGE_INSN: B:642:0x0253->B:625:0x0253 BREAK  A[LOOP:3: B:570:0x0189->B:651:0x0189], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:654:? A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:567:0x0181 -> B:555:0x015a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:567:0x0181 -> B:570:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:569:0x0184 -> B:570:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:587:0x01bd -> B:556:0x015e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:591:0x01cc -> B:570:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:593:0x01d5 -> B:570:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:604:0x0202 -> B:570:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:615:0x0226 -> B:556:0x015e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC39391nP A22() {
        EnumC39391nP enumC39391nPA22;
        C111175Jf c111175Jf;
        Integer num;
        C91904Qs c91904QsA08;
        boolean z;
        C91904Qs c91904QsA07;
        C111175Jf c111175Jf2;
        AbstractC78133k5 abstractC78133k5;
        Integer num2;
        EnumC39391nP enumC39391nPA19;
        EnumC39391nP enumC39391nPA222;
        AbstractC91894Qr abstractC91894QrA09;
        if (this instanceof C4NF) {
            C4NF c4nf = (C4NF) this;
            if (c4nf instanceof C871643q) {
                if (c4nf.A00 >= 0) {
                    enumC39391nPA19 = ((AbstractC91864Qo) c4nf).A00.A22();
                    if (c4nf.A00 < 0) {
                    }
                }
                return null;
            }
            enumC39391nPA19 = ((AbstractC91864Qo) c4nf).A00.A22();
            if (enumC39391nPA19 == EnumC39391nP.A05 || enumC39391nPA19 == EnumC39391nP.A06) {
                c4nf.A00++;
            }
            if (enumC39391nPA19 == EnumC39391nP.A01 || enumC39391nPA19 == EnumC39391nP.A02) {
                c4nf.A00--;
                return enumC39391nPA19;
            }
        } else {
            if (this instanceof C4Qu) {
                C4Qu c4Qu = (C4Qu) this;
                EnumC39391nP enumC39391nPA06 = c4Qu.A01.A06();
                ((C4HR) c4Qu).A01 = enumC39391nPA06;
                if (c4Qu.A03 && enumC39391nPA06 != null) {
                    C38551lc c38551lc = ((C4HR) c4Qu).A02;
                    long j = ((C4HR) c4Qu).A00 + 1;
                    ((C4HR) c4Qu).A00 = j;
                    c38551lc.A07(j);
                }
                EnumC39391nP enumC39391nP = ((C4HR) c4Qu).A01;
                if (enumC39391nP == null) {
                    c4Qu.A02 = true;
                    return null;
                }
                int iOrdinal = enumC39391nP.ordinal();
                if (iOrdinal == 1) {
                    abstractC91894QrA09 = c4Qu.A01.A09();
                } else {
                    if (iOrdinal != 3) {
                        if (iOrdinal == 2 || iOrdinal == 4) {
                            abstractC91894QrA09 = c4Qu.A01.A02;
                        }
                        return ((C4HR) c4Qu).A01;
                    }
                    abstractC91894QrA09 = c4Qu.A01.A08();
                }
                c4Qu.A01 = abstractC91894QrA09;
                return ((C4HR) c4Qu).A01;
            }
            if (!(this instanceof C4R1)) {
                C871743r c871743r = (C871743r) this;
                EnumC39391nP enumC39391nP2 = c871743r.A01;
                if (enumC39391nP2 != null && c871743r.A04 == null && enumC39391nP2._isScalar && !c871743r.A05.A03 && c871743r.A06 == C0RG.A00 && c871743r.A02 == C111175Jf.A00) {
                    c871743r.A01 = null;
                    return null;
                }
                C91904Qs c91904Qs = c871743r.A04;
                if (c91904Qs != null) {
                    do {
                        enumC39391nPA22 = c91904Qs.A06();
                        if (enumC39391nPA22 == null) {
                            C91904Qs c91904Qs2 = c871743r.A05;
                            if (c91904Qs == c91904Qs2) {
                                c871743r.A04 = null;
                                boolean z2 = ((C47o) c91904Qs).A02 == 1;
                                AbstractC78133k5 abstractC78133k52 = ((AbstractC91864Qo) c871743r).A00;
                                if (z2) {
                                    enumC39391nPA19 = abstractC78133k52.A19();
                                    c871743r.A01 = enumC39391nPA19;
                                    if (enumC39391nPA19 == EnumC39391nP.A01) {
                                        C91904Qs c91904Qs3 = c91904Qs2.A05;
                                        c871743r.A05 = c91904Qs3;
                                        c871743r.A02 = c91904Qs3.A00;
                                        return enumC39391nPA19;
                                    }
                                } else {
                                    enumC39391nPA22 = abstractC78133k52.A2C();
                                    if (enumC39391nPA22 == EnumC39391nP.A02) {
                                        C91904Qs c91904Qs4 = c91904Qs2.A05;
                                        c871743r.A05 = c91904Qs4;
                                        c871743r.A02 = c91904Qs4.A00;
                                    }
                                    if (enumC39391nPA22 == EnumC39391nP.A03) {
                                        enumC39391nPA22 = ((AbstractC91864Qo) c871743r).A00.A22();
                                        if (enumC39391nPA22 != null) {
                                            int i = enumC39391nPA22._id;
                                            if (i != 1) {
                                                if (i != 2) {
                                                    if (i != 3) {
                                                        if (i != 4) {
                                                            if (i == 5) {
                                                                abstractC78133k5 = ((AbstractC91864Qo) c871743r).A00;
                                                                String strA1p = abstractC78133k5.A1p();
                                                                c91904QsA08 = c871743r.A05;
                                                                c91904QsA08.A01 = strA1p;
                                                                c91904QsA08.A02 = true;
                                                                c111175Jf2 = c91904QsA08.A00;
                                                                if (c111175Jf2 != C111175Jf.A00) {
                                                                    if (c111175Jf2 != null) {
                                                                        c871743r.A02 = c111175Jf2;
                                                                        if (c871743r.A06 != C0RG.A00) {
                                                                            enumC39391nPA22 = C871743r.A00(c871743r, c91904QsA08);
                                                                        }
                                                                        if (enumC39391nPA22 == null) {
                                                                        }
                                                                    }
                                                                    abstractC78133k5.A22();
                                                                    ((AbstractC91864Qo) c871743r).A00.A2B();
                                                                }
                                                                c871743r.A02 = c111175Jf2;
                                                            } else {
                                                                C111175Jf c111175Jf3 = c871743r.A02;
                                                                if (c111175Jf3 != C111175Jf.A00) {
                                                                    if (c111175Jf3 != null) {
                                                                        c871743r.A05.A09();
                                                                        if (c871743r.A00 == 0) {
                                                                            c871743r.A00 = 1;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        while (true) {
                                                            enumC39391nPA22 = ((AbstractC91864Qo) c871743r).A00.A22();
                                                            if (enumC39391nPA22 != null) {
                                                                int i2 = enumC39391nPA22._id;
                                                                if (i2 != 1) {
                                                                    if (i2 != 2) {
                                                                        if (i2 != 3) {
                                                                            if (i2 != 4) {
                                                                                if (i2 != 5) {
                                                                                    break;
                                                                                }
                                                                                abstractC78133k5 = ((AbstractC91864Qo) c871743r).A00;
                                                                                String strA1p2 = abstractC78133k5.A1p();
                                                                                C91904Qs c91904Qs5 = c871743r.A05;
                                                                                c91904Qs5.A01 = strA1p2;
                                                                                c91904Qs5.A02 = true;
                                                                                c111175Jf2 = c91904Qs5.A00;
                                                                                if (c111175Jf2 != C111175Jf.A00) {
                                                                                    if (c111175Jf2 == null) {
                                                                                        break;
                                                                                    }
                                                                                    c871743r.A02 = c111175Jf2;
                                                                                    if (c871743r.A06 != C0RG.A00) {
                                                                                        enumC39391nPA22 = C871743r.A00(c871743r, c91904Qs5);
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    c111175Jf = c871743r.A02;
                                                                    C111175Jf c111175Jf4 = C111175Jf.A00;
                                                                    if (c111175Jf != c111175Jf4) {
                                                                        if (c111175Jf == null) {
                                                                            break;
                                                                        }
                                                                        C91904Qs c91904Qs6 = c871743r.A05;
                                                                        c91904Qs6.A09();
                                                                        c871743r.A02 = c111175Jf;
                                                                        if (c111175Jf == c111175Jf4 || (num2 = c871743r.A06) == C0RG.A0C) {
                                                                            break;
                                                                        }
                                                                        C91904Qs c91904QsA082 = c91904Qs6.A08(c111175Jf, false);
                                                                        c871743r.A05 = c91904QsA082;
                                                                        if (num2 == C0RG.A01) {
                                                                            enumC39391nPA22 = C871743r.A00(c871743r, c91904QsA082);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        break;
                                                                    }
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                    C111175Jf c111175Jf5 = c871743r.A02;
                                                    C111175Jf c111175Jf6 = C111175Jf.A00;
                                                    if (c111175Jf5 != c111175Jf6) {
                                                        if (c111175Jf5 != null) {
                                                            C91904Qs c91904Qs7 = c871743r.A05;
                                                            c91904Qs7.A09();
                                                            c871743r.A02 = c111175Jf5;
                                                            if (c111175Jf5 != c111175Jf6 && (num = c871743r.A06) != C0RG.A0C) {
                                                                c91904QsA08 = c91904Qs7.A07(c111175Jf5, false);
                                                                c871743r.A05 = c91904QsA08;
                                                                if (num == C0RG.A01) {
                                                                    while (true) {
                                                                        enumC39391nPA22 = ((AbstractC91864Qo) c871743r).A00.A22();
                                                                        if (enumC39391nPA22 != null) {
                                                                        }
                                                                    }
                                                                }
                                                                if (enumC39391nPA22 == null) {
                                                                }
                                                            }
                                                        }
                                                        ((AbstractC91864Qo) c871743r).A00.A2B();
                                                        while (true) {
                                                            enumC39391nPA22 = ((AbstractC91864Qo) c871743r).A00.A22();
                                                            if (enumC39391nPA22 != null) {
                                                            }
                                                        }
                                                    }
                                                    c91904QsA07 = c871743r.A05.A07(c111175Jf5, true);
                                                    c871743r.A05 = c91904QsA07;
                                                }
                                                C91904Qs c91904Qs8 = c871743r.A05;
                                                z = c91904Qs8.A03;
                                                C91904Qs c91904Qs9 = c91904Qs8.A05;
                                                c871743r.A05 = c91904Qs9;
                                                c871743r.A02 = c91904Qs9.A00;
                                                if (!z) {
                                                }
                                            } else {
                                                c111175Jf = c871743r.A02;
                                                C111175Jf c111175Jf7 = C111175Jf.A00;
                                                if (c111175Jf != c111175Jf7) {
                                                    if (c111175Jf != null) {
                                                        C91904Qs c91904Qs10 = c871743r.A05;
                                                        c91904Qs10.A09();
                                                        c871743r.A02 = c111175Jf;
                                                        if (c111175Jf != c111175Jf7 && (num = c871743r.A06) != C0RG.A0C) {
                                                            c91904QsA08 = c91904Qs10.A08(c111175Jf, false);
                                                            c871743r.A05 = c91904QsA08;
                                                            if (num == C0RG.A01) {
                                                            }
                                                            if (enumC39391nPA22 == null) {
                                                            }
                                                        }
                                                    }
                                                    ((AbstractC91864Qo) c871743r).A00.A2B();
                                                    while (true) {
                                                        enumC39391nPA22 = ((AbstractC91864Qo) c871743r).A00.A22();
                                                        if (enumC39391nPA22 != null) {
                                                        }
                                                    }
                                                    C91904Qs c91904Qs82 = c871743r.A05;
                                                    z = c91904Qs82.A03;
                                                    C91904Qs c91904Qs92 = c91904Qs82.A05;
                                                    c871743r.A05 = c91904Qs92;
                                                    c871743r.A02 = c91904Qs92.A00;
                                                    if (!z) {
                                                    }
                                                }
                                                c91904QsA07 = c871743r.A05.A08(c111175Jf, true);
                                                c871743r.A05 = c91904QsA07;
                                            }
                                        }
                                    }
                                }
                            } else {
                                C91904Qs c91904Qs11 = c91904Qs2.A05;
                                if (c91904Qs11 == c91904Qs) {
                                    c91904Qs = c91904Qs2;
                                } else {
                                    while (true) {
                                        if (c91904Qs11 != null) {
                                            C91904Qs c91904Qs12 = c91904Qs11.A05;
                                            if (c91904Qs12 == c91904Qs) {
                                                break;
                                            }
                                            c91904Qs11 = c91904Qs12;
                                        } else {
                                            c91904Qs11 = null;
                                            break;
                                        }
                                    }
                                    c91904Qs = c91904Qs11;
                                }
                                c871743r.A04 = c91904Qs;
                            }
                        }
                    } while (c91904Qs != null);
                    throw c871743r.A18("Unexpected problem: chain of filtered context broken");
                }
                c871743r.A01 = enumC39391nPA22;
                return enumC39391nPA22;
            }
            C4R1 c4r1 = (C4R1) this;
            AbstractC78133k5 abstractC78133k53 = ((AbstractC91864Qo) c4r1).A00;
            if (abstractC78133k53 == null) {
                return null;
            }
            enumC39391nPA19 = abstractC78133k53.A22();
            if (enumC39391nPA19 == null) {
                do {
                    int i3 = c4r1.A00;
                    AbstractC78133k5[] abstractC78133k5Arr = c4r1.A01;
                    if (i3 >= abstractC78133k5Arr.length) {
                        return null;
                    }
                    c4r1.A00 = i3 + 1;
                    AbstractC78133k5 abstractC78133k54 = abstractC78133k5Arr[i3];
                    ((AbstractC91864Qo) c4r1).A00 = abstractC78133k54;
                    enumC39391nPA222 = abstractC78133k54.A22();
                } while (enumC39391nPA222 == null);
                return enumC39391nPA222;
            }
        }
        return enumC39391nPA19;
    }

    public Object A23() {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A23();
        }
        return null;
    }

    public String A24() {
        if (!(this instanceof C4Qu)) {
            AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
            boolean z = abstractC91864Qo instanceof C871743r;
            AbstractC91864Qo abstractC91864Qo2 = abstractC91864Qo;
            if (z) {
                C871743r c871743r = (C871743r) abstractC91864Qo;
                EnumC39391nP enumC39391nP = c871743r.A01;
                abstractC91864Qo2 = c871743r;
                if (enumC39391nP == EnumC39391nP.A03) {
                    return c871743r.A1p();
                }
            }
            return abstractC91864Qo2.A00.A24();
        }
        C4Qu c4Qu = (C4Qu) this;
        EnumC39391nP enumC39391nP2 = ((C4HR) c4Qu).A01;
        if (enumC39391nP2 == null) {
            return null;
        }
        switch (enumC39391nP2.ordinal()) {
            case 5:
                return c4Qu.A01.A01;
            case 6:
                AbstractC38141kx abstractC38141kxA00 = C4Qu.A00(c4Qu);
                if (abstractC38141kxA00 != null && abstractC38141kxA00.A0I() == EnumC56012eo.BINARY) {
                    return abstractC38141kxA00.A0L();
                }
                break;
            case 7:
                return C4Qu.A00(c4Qu).A0K();
            case 8:
            case 9:
                return String.valueOf(C4Qu.A00(c4Qu).A0J());
        }
        return ((C4HR) c4Qu).A01._serialized;
    }

    public String A25() {
        if (!(this instanceof AbstractC91864Qo)) {
            return ((C4HR) this).A2F();
        }
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        boolean z = abstractC91864Qo instanceof C871743r;
        AbstractC91864Qo abstractC91864Qo2 = abstractC91864Qo;
        if (z) {
            C871743r c871743r = (C871743r) abstractC91864Qo;
            EnumC39391nP enumC39391nP = c871743r.A01;
            abstractC91864Qo2 = c871743r;
            if (enumC39391nP == EnumC39391nP.A03) {
                return c871743r.A1p();
            }
        }
        return abstractC91864Qo2.A00.A25();
    }

    public String A26() {
        if (A22() == EnumC39391nP.A03) {
            return A1p();
        }
        return null;
    }

    public String A27() {
        if (A22() == EnumC39391nP.A0C) {
            return A24();
        }
        return null;
    }

    public void A28(OutputStream outputStream) {
    }

    public byte[] A29(C38301lD c38301lD) {
        if (this instanceof AbstractC91864Qo) {
            return ((AbstractC91864Qo) this).A00.A29(c38301lD);
        }
        AbstractC38141kx abstractC38141kxA00 = C4Qu.A00((C4Qu) this);
        if (abstractC38141kxA00 != null) {
            return abstractC38141kxA00 instanceof C2R9 ? ((C2R9) abstractC38141kxA00).A0h(c38301lD) : abstractC38141kxA00.A0g();
        }
        return null;
    }

    public char[] A2A() {
        String strA1p;
        if (!(this instanceof C4Qu)) {
            AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
            boolean z = abstractC91864Qo instanceof C871743r;
            AbstractC91864Qo abstractC91864Qo2 = abstractC91864Qo;
            if (z) {
                C871743r c871743r = (C871743r) abstractC91864Qo;
                EnumC39391nP enumC39391nP = c871743r.A01;
                abstractC91864Qo2 = c871743r;
                if (enumC39391nP == EnumC39391nP.A03) {
                    strA1p = c871743r.A1p();
                }
            }
            return abstractC91864Qo2.A00.A2A();
        }
        strA1p = A24();
        return strA1p.toCharArray();
    }

    public abstract AbstractC78133k5 A2B();

    public EnumC39391nP A2C() {
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        return abstractC91864Qo instanceof C871743r ? ((C871743r) abstractC91864Qo).A01 : abstractC91864Qo.A00.A2C();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC91864Qo abstractC91864Qo = (AbstractC91864Qo) this;
        if (!(abstractC91864Qo instanceof C4R1)) {
            if ((abstractC91864Qo instanceof C871643q) || (abstractC91864Qo instanceof C871543p)) {
                return;
            }
            abstractC91864Qo.A00.close();
            return;
        }
        C4R1 c4r1 = (C4R1) abstractC91864Qo;
        while (true) {
            ((AbstractC91864Qo) c4r1).A00.close();
            int i = c4r1.A00;
            AbstractC78133k5[] abstractC78133k5Arr = c4r1.A01;
            if (i >= abstractC78133k5Arr.length) {
                return;
            }
            c4r1.A00 = i + 1;
            ((AbstractC91864Qo) c4r1).A00 = abstractC78133k5Arr[i];
        }
    }
}

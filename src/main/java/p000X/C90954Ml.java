package p000X;

import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;

@JacksonStdImpl
/* renamed from: X.4Ml */
/* loaded from: classes3.dex */
public class C90954Ml extends AbstractC83613uS implements Serializable {
    public static final long serialVersionUID = 1;
    public final FromStringDeserializer _deser;
    public final Class _keyClass;
    public final int _kind;

    public C90954Ml(FromStringDeserializer fromStringDeserializer, Class cls, int i) {
        this._kind = i;
        this._keyClass = cls;
        this._deser = fromStringDeserializer;
    }

    public Object A01(C4MV c4mv, String str) throws Throwable {
        if (!(this instanceof C91964Rd)) {
            try {
                switch (this._kind) {
                    case 1:
                        if ("true".equals(str)) {
                            return Boolean.TRUE;
                        }
                        if ("false".equals(str)) {
                            return Boolean.FALSE;
                        }
                        c4mv.A0l(this._keyClass, str, "value not 'true' or 'false'", new Object[0]);
                        throw C0RU.createAndThrow();
                    case 2:
                        int iA03 = C83213tU.A03(str);
                        if (iA03 >= -128 && iA03 <= 255) {
                            return Byte.valueOf((byte) iA03);
                        }
                        c4mv.A0l(this._keyClass, str, "overflow, value cannot be represented as 8-bit value", new Object[0]);
                        throw C0RU.createAndThrow();
                    case 3:
                        int iA032 = C83213tU.A03(str);
                        if (iA032 >= -32768 && iA032 <= 32767) {
                            return Short.valueOf((short) iA032);
                        }
                        c4mv.A0l(this._keyClass, str, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                        throw C0RU.createAndThrow();
                    case 4:
                        if (str.length() == 1) {
                            return Character.valueOf(str.charAt(0));
                        }
                        c4mv.A0l(this._keyClass, str, "can only convert 1-character Strings", new Object[0]);
                        throw C0RU.createAndThrow();
                    case 5:
                        return Integer.valueOf(C83213tU.A03(str));
                    case 6:
                        return Long.valueOf(C83213tU.A06(str));
                    case 7:
                        Pattern pattern = C83213tU.A03;
                        return Float.valueOf((float) Double.parseDouble(str));
                    case 8:
                        Pattern pattern2 = C83213tU.A03;
                        return Double.valueOf(Double.parseDouble(str));
                    case 9:
                        return this._deser.A16(c4mv, str);
                    case 10:
                        return c4mv.A0U(str);
                    case 11:
                        Date dateA0U = c4mv.A0U(str);
                        TimeZone timeZone = c4mv._config._base._timeZone;
                        if (timeZone == null) {
                            timeZone = C38361lJ.A00;
                        }
                        Calendar calendar = Calendar.getInstance(timeZone);
                        calendar.setTime(dateA0U);
                        return calendar;
                    case 12:
                        return UUID.fromString(str);
                    case 13:
                        return URI.create(str);
                    case 14:
                        return new URL(str);
                    case 15:
                        try {
                            return c4mv._config._base._typeFactory.A0F(str);
                        } catch (Exception unused) {
                            c4mv.A0l(this._keyClass, str, "unable to parse key as Class", new Object[0]);
                            break;
                        }
                    case 16:
                        return this._deser.A16(c4mv, str);
                    case 17:
                        C38301lD c38301lD = c4mv._config._base._defaultBase64;
                        C8R0 c8r0 = new C8R0((C39311nH) null);
                        c38301lD.A07(c8r0, str);
                        return c8r0.A05();
                    default:
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Internal error: unknown key type ");
                        throw AnonymousClass001.A0P(AnonymousClass001.A0b(this._keyClass, sbA0k));
                }
            } catch (IllegalArgumentException | MalformedURLException | Exception e) {
                c4mv.A0l(this._keyClass, str, "problem: %s", C38991mN.A0A(e));
            }
            throw C0RU.createAndThrow();
        }
        C91964Rd c91964Rd = (C91964Rd) this;
        C1084557k c1084557k = c91964Rd._factory;
        if (c1084557k != null) {
            try {
                return c1084557k.A0K(str);
            } catch (Exception e2) {
                e = e2;
                C39001mO[] c39001mOArr = C38991mN.A01;
                while (e.getCause() != null) {
                    e = e.getCause();
                }
                String message = e.getMessage();
                C38991mN.A0H(e);
                if (e instanceof Error) {
                    throw e;
                }
                throw new IllegalArgumentException(message, e);
            }
        }
        C4XS c4xs = c91964Rd._byEnumNamingResolver;
        if (c4xs == null) {
            if (c4mv.A0r(EnumC38931mE.A0I)) {
                c4xs = c91964Rd._byToStringResolver;
                if (c4xs == null) {
                    synchronized (c91964Rd) {
                        c4xs = c91964Rd._byToStringResolver;
                        if (c4xs == null) {
                            c4xs = C4XS.A01(c4mv._config, c91964Rd._byNameResolver._enumClass);
                            c91964Rd._byToStringResolver = c4xs;
                        }
                    }
                }
            } else {
                c4xs = c91964Rd._byNameResolver;
            }
        }
        Enum enumA04 = c4xs.A04(str);
        if (enumA04 == null) {
            if (c4mv._config._datatypeFeatures.A00(EnumC38761lx.READ_ENUM_KEYS_USING_INDEX)) {
                c4xs = c91964Rd._byIndexResolver;
                if (c4xs == null) {
                    synchronized (c91964Rd) {
                        try {
                            c4xs = c91964Rd._byIndexResolver;
                            if (c4xs == null) {
                                C38921mD c38921mD = c4mv._config;
                                Class cls = c91964Rd._byNameResolver._enumClass;
                                AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
                                boolean zA09 = c38921mD.A09(EnumC38841m5.A01);
                                Enum[] enumArrA02 = C4XS.A02(cls);
                                HashMap mapA0w = AnonymousClass001.A0w();
                                int length = enumArrA02.length;
                                while (true) {
                                    length--;
                                    if (length < 0) {
                                        break;
                                    }
                                    mapA0w.put(String.valueOf(length), enumArrA02[length]);
                                }
                                c4xs = new C4XS(cls, abstractC72713VxA02 != null ? abstractC72713VxA02.A0Z(cls) : null, mapA0w, enumArrA02, zA09, false);
                                c91964Rd._byIndexResolver = c4xs;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                enumA04 = c4xs.A04(str);
            }
        }
        if (enumA04 != null) {
            return enumA04;
        }
        Enum r1 = c91964Rd._enumDefaultValue;
        if (r1 != null && c4mv.A0r(EnumC38931mE.A0K)) {
            return r1;
        }
        if (c4mv.A0r(EnumC38931mE.A0J)) {
            return enumA04;
        }
        c4mv.A0l(c91964Rd._keyClass, str, "not one of the values accepted for Enum class: %s", c4xs._enumsById.keySet());
        throw C0RU.createAndThrow();
    }
}

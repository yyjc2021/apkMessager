package com.fasterxml.jackson.databind.deser.std;

import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Currency;
import java.util.IllformedLocaleException;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p000X.AbstractC10760Rg;
import p000X.AbstractC38111ku;
import p000X.AbstractC76793hO;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18N;
import p000X.C38291lC;
import p000X.C38301lD;
import p000X.C38991mN;
import p000X.C39001mO;
import p000X.C39311nH;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C8R0;
import p000X.C91974Ri;
import p000X.EnumC38731lu;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public abstract class FromStringDeserializer extends StdScalarDeserializer {

    /* loaded from: classes10.dex */
    public class Std extends FromStringDeserializer {
        public static final long serialVersionUID = 1;
        public int _kind;

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object A0U(C4MV c4mv) {
            int i = this._kind;
            return i != 3 ? i != 8 ? B2d(c4mv) : Locale.ROOT : URI.create("");
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        public Object A14(C4MV c4mv) {
            return A0U(c4mv);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        public Object A16(C4MV c4mv, String str) throws Throwable {
            Class cls;
            String strA0Z;
            switch (this._kind) {
                case 1:
                    return AnonymousClass001.A0G(str);
                case 2:
                    return new URL(str);
                case 3:
                    return URI.create(str);
                case 4:
                    try {
                        return c4mv._config._base._typeFactory.A0F(str);
                    } catch (Exception e) {
                        e = e;
                        Class cls2 = this._valueClass;
                        C39001mO[] c39001mOArr = C38991mN.A01;
                        while (e.getCause() != null) {
                            e = e.getCause();
                        }
                        c4mv.A0o(cls2, e);
                        throw C0RU.createAndThrow();
                    }
                case 5:
                    return c4mv.A09().A09(str);
                case 6:
                    try {
                        return Currency.getInstance(str);
                    } catch (IllegalArgumentException unused) {
                        cls = this._valueClass;
                        strA0Z = "Unrecognized currency";
                        break;
                    }
                case 7:
                    try {
                        return Pattern.compile(str);
                    } catch (PatternSyntaxException e2) {
                        cls = this._valueClass;
                        strA0Z = AbstractC10760Rg.A0Z("Invalid Pattern, problem: ", e2.getDescription());
                        break;
                    }
                case 8:
                    int length = str.length();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            i = -1;
                        } else {
                            char cCharAt = str.charAt(i);
                            if (cCharAt != '_' && cCharAt != '-') {
                                i++;
                            }
                        }
                    }
                    if (i < 0) {
                        return new Locale(str);
                    }
                    String strSubstring = str.substring(0, i);
                    String strA0W = AnonymousClass001.A0W(i, str);
                    int length2 = strA0W.length();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            i2 = -1;
                        } else {
                            char cCharAt2 = strA0W.charAt(i2);
                            if (cCharAt2 != '_' && cCharAt2 != '-') {
                                i2++;
                            }
                        }
                    }
                    if (i2 < 0) {
                        return new Locale(strSubstring, strA0W);
                    }
                    String strSubstring2 = strA0W.substring(0, i2);
                    int iIndexOf = strA0W.indexOf("_#");
                    if (iIndexOf < 0) {
                        return new Locale(strSubstring, strSubstring2, AnonymousClass001.A0W(i2, strA0W));
                    }
                    String strSubstring3 = "";
                    if (iIndexOf > 0 && iIndexOf > i2) {
                        try {
                            strSubstring3 = strA0W.substring(i2 + 1, iIndexOf);
                        } catch (IllformedLocaleException unused2) {
                            return new Locale(strSubstring, strSubstring2, "");
                        }
                    }
                    String strSubstring4 = strA0W.substring(iIndexOf + 2);
                    int iIndexOf2 = strSubstring4.indexOf(95);
                    if (iIndexOf2 < 0) {
                        int iIndexOf3 = strSubstring4.indexOf(45);
                        return iIndexOf3 < 0 ? new Locale.Builder().setLanguage(strSubstring).setRegion(strSubstring2).setVariant(strSubstring3).setScript(strSubstring4).build() : new Locale.Builder().setLanguage(strSubstring).setRegion(strSubstring2).setVariant(strSubstring3).setExtension(strSubstring4.charAt(0), AnonymousClass001.A0W(iIndexOf3, strSubstring4)).build();
                    }
                    int length3 = strSubstring4.length();
                    Locale.Builder script = new Locale.Builder().setLanguage(strSubstring).setRegion(strSubstring2).setVariant(strSubstring3).setScript(strSubstring4.substring(0, iIndexOf2));
                    int i3 = iIndexOf2 + 1;
                    if (i3 < length3) {
                        script = script.setExtension(strSubstring4.charAt(i3), strSubstring4.substring(Math.min(length3, iIndexOf2 + 3)));
                    }
                    return script.build();
                case 9:
                    return Charset.forName(str);
                case 10:
                    return TimeZone.getTimeZone(str);
                case 11:
                    return InetAddress.getByName(str);
                case 12:
                    if (str.startsWith("[")) {
                        int iLastIndexOf = str.lastIndexOf(93);
                        if (iLastIndexOf == -1) {
                            throw new C91974Ri(c4mv.A00, InetSocketAddress.class, str, "Bracketed IPv6 address must contain closing bracket");
                        }
                        int iIndexOf4 = str.indexOf(58, iLastIndexOf);
                        return new InetSocketAddress(str.substring(0, iLastIndexOf + 1), iIndexOf4 > -1 ? Integer.parseInt(AnonymousClass001.A0W(iIndexOf4, str)) : 0);
                    }
                    int iIndexOf5 = str.indexOf(58);
                    if (iIndexOf5 >= 0) {
                        int i4 = iIndexOf5 + 1;
                        if (str.indexOf(58, i4) < 0) {
                            return new InetSocketAddress(str.substring(0, iIndexOf5), Integer.parseInt(str.substring(i4)));
                        }
                    }
                    return new InetSocketAddress(str, 0);
                default:
                    throw AnonymousClass001.A0T(AbstractC76793hO.A00(122));
            }
            c4mv.A0m(cls, str, strA0Z, new Object[0]);
            throw C0RU.createAndThrow();
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
        public boolean A17() {
            return this._kind != 7;
        }
    }

    public class StringBufferDeserializer extends FromStringDeserializer {
        public StringBufferDeserializer() {
            super(StringBuffer.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA25 = abstractC78133k5.A25();
            return strA25 != null ? new StringBuffer(strA25) : super.A0P(abstractC78133k5, c4mv);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object A0U(C4MV c4mv) {
            return new StringBuffer();
        }
    }

    public class StringBuilderDeserializer extends FromStringDeserializer {
        public StringBuilderDeserializer() {
            super(StringBuilder.class);
        }

        @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
        public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String strA25 = abstractC78133k5.A25();
            return strA25 != null ? new StringBuilder(strA25) : super.A0P(abstractC78133k5, c4mv);
        }

        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        public Object A0U(C4MV c4mv) {
            return AnonymousClass001.A0k();
        }
    }

    public static FromStringDeserializer A01(Class cls) {
        int i;
        if (cls == File.class) {
            i = 1;
        } else if (cls == URL.class) {
            i = 2;
        } else if (cls == URI.class) {
            i = 3;
        } else if (cls == Class.class) {
            i = 4;
        } else if (cls == AbstractC38111ku.class) {
            i = 5;
        } else if (cls == Currency.class) {
            i = 6;
        } else if (cls == Pattern.class) {
            i = 7;
        } else if (cls == Locale.class) {
            i = 8;
        } else if (cls == Charset.class) {
            i = 9;
        } else if (cls == TimeZone.class) {
            i = 10;
        } else if (cls == InetAddress.class) {
            i = 11;
        } else {
            if (cls != InetSocketAddress.class) {
                if (cls == StringBuilder.class) {
                    return new StringBuilderDeserializer();
                }
                if (cls == StringBuffer.class) {
                    return new StringBufferDeserializer();
                }
                return null;
            }
            i = 12;
        }
        Std std = new Std(cls);
        std._kind = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return std;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws C4R4 {
        String strA25 = abstractC78133k5.A25();
        if (strA25 == null) {
            EnumC39391nP enumC39391nPA2C = abstractC78133k5.A2C();
            if (enumC39391nPA2C != EnumC39391nP.A06) {
                if (enumC39391nPA2C == EnumC39391nP.A05) {
                    return A0s(abstractC78133k5, c4mv);
                }
                if (enumC39391nPA2C == EnumC39391nP.A07) {
                    Object objA1o = abstractC78133k5.A1o();
                    if (objA1o == null) {
                        return null;
                    }
                    return !this._valueClass.isAssignableFrom(objA1o.getClass()) ? A15(c4mv, objA1o) : objA1o;
                }
            }
            c4mv.A0Y(abstractC78133k5, this._valueClass);
        } else {
            if (!strA25.isEmpty()) {
                if (A17()) {
                    String strTrim = strA25.trim();
                    if (strTrim == strA25 || !strTrim.isEmpty()) {
                        strA25 = strTrim;
                    }
                }
                try {
                    return A16(c4mv, strA25);
                } catch (IllegalArgumentException | MalformedURLException e) {
                    String message = e.getMessage();
                    C91974Ri c91974RiA0Q = c4mv.A0Q(this._valueClass, strA25, message != null ? AbstractC10760Rg.A0k("not a valid textual representation", C18M.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), message) : "not a valid textual representation");
                    c91974RiA0Q.initCause(e);
                    throw c91974RiA0Q;
                }
            }
            EnumC38731lu enumC38731luA0O = c4mv.A0O(A0V(), this._valueClass, C0RG.A1O);
            if (enumC38731luA0O != EnumC38731lu.Fail) {
                return enumC38731luA0O == EnumC38731lu.AsNull ? B2d(c4mv) : enumC38731luA0O == EnumC38731lu.AsEmpty ? A0U(c4mv) : A14(c4mv);
            }
            c4mv.A0e(this, "Cannot coerce empty String (\"\") to %s (but could if enabling coercion using `CoercionConfig`)", A0v());
        }
        throw C0RU.createAndThrow();
    }

    public Object A14(C4MV c4mv) {
        return B2d(c4mv);
    }

    public Object A15(C4MV c4mv, Object obj) throws C4R4 {
        c4mv.A0e(this, "Don't know how to convert embedded Object of type %s into %s", AnonymousClass001.A0Y(obj), this._valueClass.getName());
        throw C0RU.createAndThrow();
    }

    public Object A16(C4MV c4mv, String str) throws C91974Ri {
        String strReplace;
        C38301lD c38301lD;
        if (!(this instanceof UUIDDeserializer)) {
            return this instanceof StringBuilderDeserializer ? new StringBuilder(str) : new StringBuffer(str);
        }
        UUIDDeserializer uUIDDeserializer = (UUIDDeserializer) this;
        int length = str.length();
        if (length != 36) {
            if (length == 24) {
                strReplace = str.replace('-', '+').replace('_', '/');
                c38301lD = C38291lC.A01;
            } else if (length == 22) {
                strReplace = str.replace('+', '-').replace('/', '_');
                c38301lD = C38291lC.A02;
            }
            C8R0 c8r0 = new C8R0((C39311nH) null);
            c38301lD.A07(c8r0, strReplace);
            return UUIDDeserializer.A03(c4mv, uUIDDeserializer, c8r0.A05());
        }
        if (str.charAt(8) == '-' && str.charAt(13) == '-' && str.charAt(18) == '-' && str.charAt(23) == '-') {
            return new UUID((((((UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 0) << 24) + (UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 2) << 16)) + (UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 4) << 8)) + UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 6)) << 32) + ((((UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 9) << 8) + UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 11)) << 16) | ((UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 14) << 8) + UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 16))), ((((((UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 28) << 24) + (UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 30) << 16)) + (UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 32) << 8)) + UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 34)) << 32) >>> 32) | ((((UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 24) << 8) + UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 26)) | (((UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 19) << 8) + UUIDDeserializer.A00(c4mv, uUIDDeserializer, str, 21)) << 16)) << 32));
        }
        c4mv.A0m(uUIDDeserializer.A0Y(), str, "UUID has to be represented by standard 36-char representation", C18N.A1Z());
        throw C0RU.createAndThrow();
    }

    public boolean A17() {
        return true;
    }
}

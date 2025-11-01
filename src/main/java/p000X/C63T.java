package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.base.Absent;
import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Joiner;
import com.google.common.base.Optional;
import com.google.common.collect.EmptyImmutableListMultimap;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultimap;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.63T, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C63T {
    public static final CharMatcher A06;
    public static final CharMatcher A07;
    public static final CharMatcher A08;
    public static final Joiner.MapJoiner A09;
    public static final C63T A0A;
    public static final C63T A0B;
    public static final C63T A0C;
    public static final C63T A0D;
    public static final C63T A0E;
    public static final C63T A0F;
    public static final C63T A0G;
    public static final C63T A0H;
    public static final C63T A0I;
    public static final C63T A0J;
    public static final C63T A0K;
    public static final C63T A0L;
    public static final C63T A0M;
    public static final C63T A0N;
    public static final C63T A0O;
    public static final C63T A0P;
    public static final C63T A0Q;
    public static final C63T A0R;
    public static final C63T A0S;
    public static final C63T A0T;
    public static final C63T A0U;
    public static final C63T A0V;
    public static final C63T A0W;
    public static final C63T A0X;
    public static final C63T A0Y;
    public static final C63T A0Z;
    public static final C63T A0a;
    public static final C63T A0b;
    public static final C63T A0c;
    public static final C63T A0d;
    public static final C63T A0e;
    public static final C63T A0f;
    public static final C63T A0g;
    public static final C63T A0h;
    public static final C63T A0i;
    public static final C63T A0j;
    public static final C63T A0k;
    public static final C63T A0l;
    public static final C63T A0m;
    public static final C63T A0n;
    public static final C63T A0o;
    public static final C63T A0p;
    public static final C63T A0q;
    public static final C63T A0r;
    public static final C63T A0s;
    public static final C63T A0t;
    public static final C63T A0u;
    public static final C63T A0v;
    public static final C63T A0w;
    public static final C63T A0x;
    public static final C63T A0y;
    public static final C63T A0z;
    public static final C63T A10;
    public static final C63T A11;
    public static final C63T A12;
    public static final C63T A13;
    public static final C63T A14;
    public static final C63T A15;
    public static final C63T A16;
    public static final C63T A17;
    public static final C63T A18;
    public static final C63T A19;
    public static final C63T A1A;
    public static final C63T A1B;
    public static final C63T A1C;
    public static final C63T A1D;
    public static final C63T A1E;
    public static final C63T A1F;
    public static final C63T A1G;
    public static final C63T A1H;
    public static final C63T A1I;
    public static final C63T A1J;
    public static final C63T A1K;
    public static final C63T A1L;
    public static final C63T A1M;
    public static final C63T A1N;
    public static final C63T A1O;
    public static final C63T A1P;
    public static final C63T A1Q;
    public static final C63T A1R;
    public static final C63T A1S;
    public static final C63T A1T;
    public static final C63T A1U;
    public static final C63T A1V;
    public static final C63T A1W;
    public static final C63T A1X;
    public static final C63T A1Y;
    public static final C63T A1Z;
    public static final C63T A1a;
    public static final C63T A1b;
    public static final C63T A1c;
    public static final C63T A1d;
    public static final C63T A1e;
    public static final C63T A1f;
    public static final C63T A1g;
    public static final C63T A1h;
    public static final C63T A1i;
    public static final C63T A1j;
    public static final C63T A1k;
    public static final C63T A1l;
    public static final C63T A1m;
    public static final C63T A1n;
    public static final C63T A1o;
    public static final C63T A1p;
    public static final C63T A1q;
    public static final C63T A1r;
    public static final C63T A1s;
    public static final C63T A1t;
    public static final C63T A1u;
    public static final C63T A1v;
    public static final C63T A1w;
    public static final C63T A1x;
    public static final C63T A1y;
    public static final C63T A1z;
    public static final C63T A20;
    public static final C63T A21;
    public static final C63T A22;
    public static final Map A23;
    public static final ImmutableListMultimap A24 = ImmutableListMultimap.A03(Ascii.toLowerCase(StandardCharsets.UTF_8.name()));
    public ImmutableListMultimap A00;
    public String A01;
    public String A02;
    public int A03;
    public Optional A04;
    public String A05;

    static {
        CharMatcher charMatcher = CharMatcher.Ascii.INSTANCE;
        CharMatcher charMatcherAnd = charMatcher.and(CharMatcher.JavaIsoControl.INSTANCE.negate());
        CharMatcher.IsNot isNot = new CharMatcher.IsNot();
        isNot.match = ' ';
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A08 = charMatcherAnd.and(isNot).and(CharMatcher.anyOf("()<>@,;:\\\"/[]?=").negate());
        A07 = charMatcher.and(CharMatcher.anyOf("\"\\\r").negate());
        A06 = CharMatcher.anyOf(" \t\r\n");
        A23 = AnonymousClass001.A0w();
        A0G = A00("*", "*");
        A0F = A00("text", "*");
        A0E = A00("image", "*");
        A0C = A00("audio", "*");
        A0H = A00("video", "*");
        A0B = A00("application", "*");
        A0D = A00("font", "*");
        A0Q = A01("text", "cache-manifest");
        A0T = A01("text", "css");
        A0U = A01("text", "csv");
        A0l = A01("text", "html");
        A0n = A01("text", "calendar");
        A12 = A01("text", "markdown");
        A1R = A01("text", "plain");
        A1f = A01("text", "javascript");
        A1j = A01("text", "tab-separated-values");
        A1k = A01("text", "vcard");
        A1v = A01("text", "vnd.wap.wml");
        A20 = A01("text", "xml");
        A1o = A01("text", "vtt");
        A0O = A00("image", "bmp");
        A0S = A00("image", "x-canon-crw");
        A0h = A00("image", "gif");
        A0m = A00("image", "vnd.microsoft.icon");
        A0s = A00("image", "jpeg");
        A1S = A00("image", "png");
        A1V = A00("image", "vnd.adobe.photoshop");
        A1d = A01("image", "svg+xml");
        A1i = A00("image", "tiff");
        A1t = A00("image", "webp");
        A0k = A00("image", "heif");
        A0r = A00("image", "jp2");
        A18 = A00("audio", "mp4");
        A1A = A00("audio", "mpeg");
        A1F = A00("audio", "ogg");
        A1r = A00("audio", "webm");
        A0y = A00("audio", "l16");
        A0z = A00("audio", "l24");
        A0N = A00("audio", "basic");
        A0A = A00("audio", "aac");
        A1n = A00("audio", "vorbis");
        A1u = A00("audio", "x-ms-wma");
        A1q = A00("audio", "x-ms-wax");
        A1l = A00("audio", "vnd.rn-realaudio");
        A1m = A00("audio", "vnd.wave");
        A19 = A00("video", "mp4");
        A1B = A00("video", "mpeg");
        A1H = A00("video", "ogg");
        A1W = A00("video", "quicktime");
        A1s = A00("video", "webm");
        A1w = A00("video", "x-ms-wmv");
        A0Y = A00("video", "x-flv");
        A1h = A00("video", "3gpp");
        A1g = A00("video", "3gpp2");
        A0L = A01("application", "xml");
        A0M = A01("application", "atom+xml");
        A0P = A00("application", "x-bzip2");
        A0V = A01("application", "dart");
        A0J = A00("application", "vnd.apple.pkpass");
        A0W = A00("application", "vnd.ms-fontobject");
        A0X = A00("application", "epub+zip");
        A0f = A00("application", "x-www-form-urlencoded");
        A0v = A00("application", "pkcs12");
        A0K = A00("application", "binary");
        A0R = A00("application", "cbor");
        A0g = A00("application", "geo+json");
        A0i = A00("application", "x-gzip");
        A0j = A00("application", "hal+json");
        A0o = A01("application", "javascript");
        A0p = A00("application", "jose");
        A0q = A00("application", "jose+json");
        A0t = A01("application", "json");
        A0u = A00("application", "jwt");
        A10 = A01("application", "manifest+json");
        A0w = A00("application", "vnd.google-earth.kml+xml");
        A0x = A00("application", "vnd.google-earth.kmz");
        A11 = A00("application", "mbox");
        A0I = A00("application", "x-apple-aspen-config");
        A14 = A00("application", "vnd.ms-excel");
        A15 = A00("application", "vnd.ms-outlook");
        A16 = A00("application", "vnd.ms-powerpoint");
        A17 = A00("application", "msword");
        A13 = A00("application", "dash+xml");
        A1p = A00("application", "wasm");
        A1C = A00("application", "x-nacl");
        A1D = A00("application", "x-pnacl");
        A1E = A00("application", "octet-stream");
        A1G = A00("application", "ogg");
        A1I = A00("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
        A1J = A00("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
        A1K = A00("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        A1L = A00("application", "vnd.oasis.opendocument.graphics");
        A1M = A00("application", "vnd.oasis.opendocument.presentation");
        A1N = A00("application", "vnd.oasis.opendocument.spreadsheet");
        A1O = A00("application", "vnd.oasis.opendocument.text");
        A1P = A01("application", "opensearchdescription+xml");
        A1Q = A00("application", "pdf");
        A1T = A00("application", "postscript");
        A1U = A00("application", "protobuf");
        A1X = A01("application", "rdf+xml");
        A1Y = A01("application", "rtf");
        A1Z = A00("application", "font-sfnt");
        A1a = A00("application", "x-shockwave-flash");
        A1b = A00("application", "vnd.sketchup.skp");
        A1c = A01("application", "soap+xml");
        A1e = A00("application", "x-tar");
        A1x = A00("application", "font-woff");
        A1y = A00("application", "font-woff2");
        A1z = A01("application", "xhtml+xml");
        A21 = A01("application", "xrd+xml");
        A22 = A00("application", ServerW3CShippingAddressConstants.POSTAL_CODE);
        A0Z = A00("font", "collection");
        A0a = A00("font", "otf");
        A0b = A00("font", "sfnt");
        A0c = A00("font", "ttf");
        A0d = A00("font", "woff");
        A0e = A00("font", "woff2");
        Joiner joiner = new Joiner("; ");
        Joiner.MapJoiner mapJoiner = new Joiner.MapJoiner();
        mapJoiner.joiner = joiner;
        mapJoiner.keyValueSeparator = InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A09 = mapJoiner;
    }

    public static C63T A00(String type, String subtype) {
        EmptyImmutableListMultimap emptyImmutableListMultimapA00 = ImmutableListMultimap.A00();
        C63T c63t = new C63T();
        c63t.A02 = type;
        c63t.A01 = subtype;
        c63t.A00 = emptyImmutableListMultimapA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A23.put(c63t, c63t);
        c63t.A04 = Absent.INSTANCE;
        return c63t;
    }

    public static C63T A01(String type, String subtype) {
        ImmutableListMultimap immutableListMultimap = A24;
        C63T c63t = new C63T();
        c63t.A02 = type;
        c63t.A01 = subtype;
        c63t.A00 = immutableListMultimap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A23.put(c63t, c63t);
        c63t.A04 = Optional.m407of(StandardCharsets.UTF_8);
        return c63t;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C63T) {
                C63T c63t = (C63T) obj;
                if (this.A02.equals(c63t.A02) && this.A01.equals(c63t.A01)) {
                    if (new C1284363e(new C1284263d(new C51024Oii(4)), ((ImmutableMultimap) this.A00).A01).equals(new C1284363e(new C1284263d(new C51024Oii(4)), ((ImmutableMultimap) c63t.A00).A01))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A03;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(new Object[]{this.A02, this.A01, new C1284363e(new C1284263d(new C51024Oii(4)), ((ImmutableMultimap) this.A00).A01)});
        this.A03 = iHashCode;
        return iHashCode;
    }

    public String toString() {
        String str = this.A05;
        if (str != null) {
            return str;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        sbA0k.append('/');
        sbA0k.append(this.A01);
        ImmutableListMultimap immutableListMultimap = this.A00;
        if (!immutableListMultimap.isEmpty()) {
            sbA0k.append("; ");
            C1284263d c1284263d = new C1284263d(new C51024Oii(3));
            C7MR c7mr = new C7MR();
            c7mr.A01 = immutableListMultimap;
            c7mr.A00 = c1284263d;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A09.appendTo(sbA0k, c7mr.AS3().iterator());
        }
        String string = sbA0k.toString();
        this.A05 = string;
        return string;
    }
}

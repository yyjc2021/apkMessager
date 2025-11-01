package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.GBf */
/* loaded from: classes7.dex */
public final class C34182GBf {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public C0M4 A0M;
    public C0M4 A0N;
    public C0M4 A0O;
    public C0M4 A0P;
    public C0M4 A0Q;
    public C0M4 A0R;
    public C0M4 A0S;
    public C0M4 A0T;
    public C0M4 A0U;
    public C0M4 A0V;
    public C0M4 A0W;
    public C0M4 A0X;
    public C0M4 A0Y;
    public C0M4 A0Z;
    public C0M4 A0a;
    public C0M4 A0b;
    public C0M4 A0c;
    public C0M4 A0d;
    public C0M4 A0e;
    public C0M4 A0f;
    public C0M4 A0g;
    public C0M4 A0h;
    public C0M4 A0i;
    public C0M4 A0j;
    public C0M4 A0k;
    public C0M4 A0l;
    public C0M4 A0m;
    public C0M4 A0n;
    public C0M4 A0o;
    public C0M4 A0p;
    public C0M4 A0q;
    public C0M4 A0r;
    public C0M4 A0s;
    public C0M4 A0t;
    public C0M4 A0u;
    public C0M4 A0v;
    public C0M4 A0w;
    public C0M4 A0x;
    public C0M4 A0y;
    public C0M4 A0z;
    public C0M4 A10;
    public C0M4 A11;
    public C0M4 A12;
    public C0M4 A13;
    public C0M4 A14;
    public C0M4 A15;
    public Set A16;

    public static final C34182GBf A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C34182GBf c34182GBf = new C34182GBf();
        c34182GBf.A11 = AbstractC93744aC.A0G();
        c34182GBf.A15 = C271918d.A00(147487);
        c34182GBf.A14 = C271818c.A00(147877);
        c34182GBf.A0A = C271918d.A00(100235);
        c34182GBf.A0C = C271918d.A00(100265);
        c34182GBf.A09 = C271918d.A00(100234);
        c34182GBf.A0F = C271918d.A00(100282);
        c34182GBf.A01 = C271918d.A00(100461);
        c34182GBf.A13 = C271818c.A00(68094);
        c34182GBf.A00 = fbUserSession;
        C19p c19pA0C = C18O.A0C();
        C1CL.A00(fbUserSession);
        FbUserSession fbUserSessionA06 = c19pA0C.A06(C1CL.A00(fbUserSession));
        Context contextA00 = FbInjector.A00();
        Integer num = C1C7.A00;
        c34182GBf.A12 = new C29931Lm(contextA00, fbUserSessionA06, 100856);
        c34182GBf.A0E = ECK.A0J(fbUserSession, 100237);
        c34182GBf.A0I = ECK.A0J(fbUserSession, 100853);
        c34182GBf.A0K = ECK.A0J(fbUserSession, 100411);
        c34182GBf.A0T = ECK.A0J(fbUserSession, 100433);
        c34182GBf.A0U = ECK.A0J(fbUserSession, 100239);
        c34182GBf.A0h = ECK.A0J(fbUserSession, 100246);
        c34182GBf.A0n = ECK.A0J(fbUserSession, 100258);
        c34182GBf.A0o = ECK.A0J(fbUserSession, 100257);
        c34182GBf.A0Y = ECK.A0J(fbUserSession, 100255);
        c34182GBf.A0p = ECF.A0J(fbUserSession, 100277);
        c34182GBf.A0d = ECF.A0J(fbUserSession, 100855);
        c34182GBf.A02 = ECK.A0J(fbUserSession, 100261);
        c34182GBf.A0S = ECK.A0J(fbUserSession, 100268);
        c34182GBf.A0W = ECK.A0J(fbUserSession, 100263);
        c34182GBf.A0R = ECK.A0J(fbUserSession, 100269);
        c34182GBf.A0V = ECK.A0J(fbUserSession, 100270);
        c34182GBf.A0X = ECK.A0J(fbUserSession, 100359);
        c34182GBf.A0D = ECK.A0J(fbUserSession, 100245);
        c34182GBf.A07 = ECK.A0J(fbUserSession, 100259);
        c34182GBf.A04 = ECK.A0J(fbUserSession, 100225);
        c34182GBf.A08 = ECF.A0J(fbUserSession, 100857);
        c34182GBf.A0q = ECK.A0J(fbUserSession, 100248);
        c34182GBf.A0r = ECK.A0J(fbUserSession, 100247);
        c34182GBf.A0b = ECK.A0J(fbUserSession, 100232);
        c34182GBf.A0M = ECK.A0J(fbUserSession, 100414);
        c34182GBf.A0i = ECF.A0J(fbUserSession, 100751);
        c34182GBf.A10 = ECK.A0J(fbUserSession, 101083);
        c34182GBf.A0y = ECK.A0J(fbUserSession, 100229);
        c34182GBf.A0w = ECK.A0J(fbUserSession, 100230);
        c34182GBf.A0z = ECK.A0J(fbUserSession, 100231);
        c34182GBf.A0l = ECK.A0J(fbUserSession, 100276);
        c34182GBf.A0f = ECK.A0J(fbUserSession, 100226);
        c34182GBf.A0k = ECK.A0J(fbUserSession, 100279);
        c34182GBf.A0N = ECF.A0J(fbUserSession, 100116);
        c34182GBf.A0m = ECK.A0J(fbUserSession, 100278);
        c34182GBf.A0L = ECK.A0J(fbUserSession, 100417);
        c34182GBf.A0P = ECK.A0J(fbUserSession, 100748);
        c34182GBf.A0v = ECK.A0J(fbUserSession, 100333);
        c34182GBf.A0t = ECK.A0J(fbUserSession, 100332);
        c34182GBf.A0O = ECF.A0J(fbUserSession, 100262);
        c34182GBf.A0J = ECK.A0J(fbUserSession, 100415);
        c34182GBf.A0e = ECK.A0J(fbUserSession, 100421);
        c34182GBf.A0s = ECK.A0J(fbUserSession, 100266);
        c34182GBf.A0Q = ECK.A0J(fbUserSession, 100233);
        c34182GBf.A0c = ECF.A0J(fbUserSession, 100854);
        c34182GBf.A0H = ECF.A0J(fbUserSession, 100267);
        c34182GBf.A16 = C1C7.A06(FbInjector.A00(), null, fbUserSession, 377);
        c34182GBf.A06 = ECK.A0J(fbUserSession, 100236);
        c34182GBf.A0g = ECK.A0J(fbUserSession, 100353);
        c34182GBf.A0j = ECK.A0J(fbUserSession, 100280);
        c34182GBf.A0a = ECK.A0J(fbUserSession, 100566);
        c34182GBf.A0G = ECK.A0J(fbUserSession, 100355);
        c34182GBf.A0Z = ECK.A0J(fbUserSession, 100228);
        c34182GBf.A0B = ECK.A0J(fbUserSession, 100281);
        c34182GBf.A0x = ECK.A0J(fbUserSession, 100238);
        c34182GBf.A0u = ECK.A0J(fbUserSession, 100354);
        c34182GBf.A05 = ECK.A0J(fbUserSession, 100460);
        c34182GBf.A03 = ECK.A0J(fbUserSession, 100227);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c34182GBf;
    }

    public C0M4 A01(int i) {
        switch (i) {
            case 7:
                return this.A0E;
            case 8:
                return this.A0I;
            case 10:
                return this.A0K;
            case 11:
                return this.A0h;
            case 12:
                return this.A0p;
            case 14:
                return this.A0o;
            case 15:
                return this.A0n;
            case 17:
                return this.A0U;
            case 20:
                return this.A0d;
            case 23:
                return this.A0T;
            case 24:
                return this.A02;
            case 25:
                return this.A0S;
            case 26:
                return this.A0W;
            case 27:
                return this.A0X;
            case 28:
                return this.A0V;
            case 29:
                return this.A0R;
            case 30:
                return this.A0D;
            case 32:
                return this.A04;
            case 34:
                return this.A07;
            case 47:
                return this.A0r;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return this.A0q;
            case 52:
                return this.A0b;
            case 54:
                return this.A08;
            case 55:
                return this.A0M;
            case 57:
                return this.A10;
            case 58:
                return this.A0l;
            case 61:
                return this.A0f;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return this.A0N;
            case 64:
                return this.A0m;
            case 65:
                return this.A0k;
            case 67:
                return this.A0L;
            case 70:
                return this.A0i;
            case 73:
                return this.A0P;
            case 74:
                return this.A0v;
            case 77:
                return this.A0a;
            case 78:
                return this.A0G;
            case 80:
                return this.A0t;
            case 82:
                return this.A0j;
            case 83:
                return this.A0x;
            case 84:
                return this.A0e;
            case 86:
                return this.A0Y;
            case 89:
                return this.A0Z;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return this.A0y;
            case 91:
                return this.A0B;
            case 92:
                return this.A0A;
            case 93:
                return this.A0O;
            case 94:
                return this.A0C;
            case 95:
                return this.A0J;
            case 98:
                return this.A09;
            case 99:
                return this.A0z;
            case 100:
                return this.A0s;
            case 103:
                return this.A0F;
            case 105:
                return this.A0Q;
            case 106:
                return this.A03;
            case 107:
                return this.A05;
            case 110:
                return this.A0u;
            case 115:
                return this.A0g;
            case 117:
                return this.A12;
            case 122:
                return this.A0c;
            case 124:
                return this.A0w;
            case 137:
                return this.A0H;
            case 140:
                return this.A06;
            default:
                for (FVk fVk : this.A16) {
                    if (i == fVk.A01.intValue()) {
                        return fVk.A00;
                    }
                }
                return null;
        }
    }
}

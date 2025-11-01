package p000X;

import android.util.Base64;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Ascii;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QbO */
/* loaded from: classes10.dex */
public abstract class AbstractC53792QbO {
    public static C6OY A00(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < list.size(); i++) {
            String strA0w = C18N.A0w(list, i);
            String[] strArrSplit = strA0w.split(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, 2);
            if (strArrSplit.length != 2) {
                AbstractC50865Og0.A1V("Failed to parse Vorbis comment: ", strA0w, "VorbisUtil");
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    C6OJ c6ojA0P = AbstractC50865Og0.A0P(Base64.decode(strArrSplit[1], 0));
                    int iA06 = c6ojA0P.A06();
                    String strA03 = AbstractC116985ea.A03(c6ojA0P.A0Q(StandardCharsets.US_ASCII, c6ojA0P.A06()));
                    String strA0Q = c6ojA0P.A0Q(StandardCharsets.UTF_8, c6ojA0P.A06());
                    int iA062 = c6ojA0P.A06();
                    int iA063 = c6ojA0P.A06();
                    int iA064 = c6ojA0P.A06();
                    int iA065 = c6ojA0P.A06();
                    int iA066 = c6ojA0P.A06();
                    byte[] bArr = new byte[iA066];
                    c6ojA0P.A0a(bArr, 0, iA066);
                    C54205QyJ c54205QyJ = new C54205QyJ();
                    c54205QyJ.A03 = iA06;
                    c54205QyJ.A06 = strA03;
                    c54205QyJ.A05 = strA0Q;
                    c54205QyJ.A04 = iA062;
                    c54205QyJ.A02 = iA063;
                    c54205QyJ.A01 = iA064;
                    c54205QyJ.A00 = iA065;
                    c54205QyJ.A07 = bArr;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c54205QyJ);
                } catch (RuntimeException e) {
                    AbstractC116545dq.A06("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                String str = strArrSplit[0];
                String str2 = strArrSplit[1];
                C54196QyA c54196QyA = new C54196QyA();
                c54196QyA.A00 = Ascii.toUpperCase(str);
                c54196QyA.A01 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c54196QyA);
            }
        }
        if (arrayListA0t.isEmpty()) {
            return null;
        }
        return new C6OY(arrayListA0t);
    }

    public static C52357Plu A01(C6OJ c6oj, boolean z, boolean z2) throws C152217Ae {
        if (z) {
            A02(c6oj, 3, false);
        }
        int iA0J = (int) c6oj.A0J();
        Charset charset = StandardCharsets.UTF_8;
        c6oj.A0Q(charset, iA0J);
        long jA0J = c6oj.A0J();
        String[] strArr = new String[(int) jA0J];
        for (int i = 0; i < jA0J; i++) {
            strArr[i] = c6oj.A0Q(charset, (int) c6oj.A0J());
        }
        if (z2 && (c6oj.A0B() & 1) == 0) {
            throw C152217Ae.A00("framing bit expected to be set");
        }
        C52357Plu c52357Plu = new C52357Plu();
        c52357Plu.A00 = strArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52357Plu;
    }

    public static boolean A02(C6OJ c6oj, int i, boolean z) throws C152217Ae {
        String string;
        StringBuilder sbA0k;
        int iA05 = c6oj.A05();
        if (iA05 < 7) {
            if (!z) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("too short header: ");
                sbA0k.append(iA05);
                string = sbA0k.toString();
            }
            return false;
        }
        if (c6oj.A0B() != i) {
            if (!z) {
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("expected header type ");
                C18N.A1Q(sbA0k, i);
                string = sbA0k.toString();
            }
        } else {
            if (c6oj.A0B() == 118 && c6oj.A0B() == 111 && c6oj.A0B() == 114 && c6oj.A0B() == 98 && c6oj.A0B() == 105 && c6oj.A0B() == 115) {
                return true;
            }
            if (!z) {
                string = "expected characters 'vorbis'";
            }
        }
        return false;
        throw C152217Ae.A00(string);
    }
}

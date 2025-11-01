package p000X;

import java.net.ProtocolException;
import redex.C$StoreFenceHelper;

/* renamed from: X.QNk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53545QNk {
    public int A00;
    public String A01;
    public PhG A02;

    public static C53545QNk A00(String str) throws ProtocolException, NumberFormatException {
        PhG phG;
        int i;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException(AbstractC10760Rg.A0Z("Unexpected status line: ", str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                phG = PhG.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException(AbstractC10760Rg.A0Z("Unexpected status line: ", str));
                }
                phG = PhG.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                throw new ProtocolException(AbstractC10760Rg.A0Z("Unexpected status line: ", str));
            }
            phG = PhG.HTTP_1_0;
            i = 4;
        }
        int length = str.length();
        int i2 = i + 3;
        if (length < i2) {
            throw new ProtocolException(AbstractC10760Rg.A0Z("Unexpected status line: ", str));
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (length <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException(AbstractC10760Rg.A0Z("Unexpected status line: ", str));
                }
                strSubstring = str.substring(i + 4);
            }
            C53545QNk c53545QNk = new C53545QNk();
            c53545QNk.A02 = phG;
            c53545QNk.A00 = i3;
            c53545QNk.A01 = strSubstring;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c53545QNk;
        } catch (NumberFormatException unused) {
            throw new ProtocolException(AbstractC10760Rg.A0Z("Unexpected status line: ", str));
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02 == PhG.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sbA0k.append(' ');
        sbA0k.append(this.A00);
        String str = this.A01;
        if (str != null) {
            sbA0k.append(' ');
            sbA0k.append(str);
        }
        return sbA0k.toString();
    }
}

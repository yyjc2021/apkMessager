package p000X;

import com.google.common.base.CharMatcher;
import com.google.common.base.Objects;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.3uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C83803uq implements Serializable {
    public static final long serialVersionUID = 0;
    public boolean hasBracketlessColons;
    public String host;
    public int port;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C83803uq A00(String hostPortString) {
        boolean z;
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        Preconditions.checkNotNull(hostPortString);
        int i = -1;
        if (!hostPortString.startsWith("[")) {
            int iIndexOf = hostPortString.indexOf(58);
            if (iIndexOf >= 0) {
                int i2 = iIndexOf + 1;
                if (hostPortString.indexOf(58, i2) == -1) {
                    strSubstring2 = hostPortString.substring(0, iIndexOf);
                    strSubstring = hostPortString.substring(i2);
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            strSubstring = null;
            strSubstring2 = hostPortString;
            if (!Platform.stringIsNullOrEmpty(strSubstring)) {
            }
            C83803uq c83803uq = new C83803uq();
            c83803uq.host = strSubstring2;
            c83803uq.port = i;
            c83803uq.hasBracketlessColons = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c83803uq;
        }
        Preconditions.checkArgument(AnonymousClass001.A1P(hostPortString.charAt(0), 91), "Bracketed host-port string must start with a bracket: %s", hostPortString);
        int iIndexOf2 = hostPortString.indexOf(58);
        int iLastIndexOf = hostPortString.lastIndexOf(93);
        if (iIndexOf2 > -1) {
            boolean z2 = iLastIndexOf > iIndexOf2;
            Preconditions.checkArgument(z2, "Invalid bracketed host/port: %s", hostPortString);
            String strSubstring4 = hostPortString.substring(1, iLastIndexOf);
            int i3 = iLastIndexOf + 1;
            int length = hostPortString.length();
            if (i3 == length) {
                strSubstring3 = "";
            } else {
                Preconditions.checkArgument(AnonymousClass001.A1P(hostPortString.charAt(i3), 58), "Only a colon may follow a close bracket: %s", hostPortString);
                int i4 = iLastIndexOf + 2;
                while (i4 < length) {
                    Preconditions.checkArgument(Character.isDigit(hostPortString.charAt(i4)), "Port must be numeric: %s", hostPortString);
                    i4++;
                }
                strSubstring3 = hostPortString.substring(i4);
            }
            String[] strArr = {strSubstring4, strSubstring3};
            strSubstring2 = strArr[0];
            strSubstring = strArr[1];
        }
        if (!Platform.stringIsNullOrEmpty(strSubstring)) {
            Preconditions.checkArgument(!strSubstring.startsWith("+") && CharMatcher.Ascii.INSTANCE.matchesAllOf(strSubstring), "Unparseable port number: %s", hostPortString);
            try {
                i = Integer.parseInt(strSubstring);
                if (i >= 0) {
                    boolean z3 = i <= 65535;
                    Preconditions.checkArgument(z3, "Port number out of range: %s", hostPortString);
                }
            } catch (NumberFormatException unused) {
                throw AbstractC10760Rg.A04("Unparseable port number: ", hostPortString);
            }
        }
        C83803uq c83803uq2 = new C83803uq();
        c83803uq2.host = strSubstring2;
        c83803uq2.port = i;
        c83803uq2.hasBracketlessColons = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c83803uq2;
        z = false;
        if (!Platform.stringIsNullOrEmpty(strSubstring)) {
        }
        C83803uq c83803uq22 = new C83803uq();
        c83803uq22.host = strSubstring2;
        c83803uq22.port = i;
        c83803uq22.hasBracketlessColons = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c83803uq22;
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof C83803uq) {
                C83803uq c83803uq = (C83803uq) other;
                if (!Objects.equal(this.host, c83803uq.host) || this.port != c83803uq.port) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1a(this.host, this.port));
    }

    public String toString() {
        String str = this.host;
        StringBuilder sbA0l = AnonymousClass001.A0l(str.length() + 8);
        if (str.indexOf(58) >= 0) {
            sbA0l.append('[');
            sbA0l.append(str);
            sbA0l.append(']');
        } else {
            sbA0l.append(str);
        }
        int i = this.port;
        if (i >= 0) {
            sbA0l.append(':');
            sbA0l.append(i);
        }
        return sbA0l.toString();
    }
}

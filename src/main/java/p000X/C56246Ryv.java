package p000X;

import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.phonenumbers.PhoneNumberUtil;

/* renamed from: X.Ryv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56246Ryv implements PhoneNumberUtil.SimpleCharMap {

    /* renamed from: $t */
    public final int f3264$t;

    public C56246Ryv(int i) {
        this.f3264$t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0071 A[FALL_THROUGH, PHI: r3
      0x0071: PHI (r3v9 char) = 
      (r3v0 char)
      (r3v1 char)
      (r3v2 char)
      (r3v3 char)
      (r3v4 char)
      (r3v4 char)
      (r3v4 char)
      (r3v5 char)
      (r3v5 char)
      (r3v6 char)
      (r3v7 char)
      (r3v8 char)
      (r3v10 char)
     binds: [B:40:0x006f, B:19:0x0038, B:21:0x0042, B:23:0x004a, B:25:0x004e, B:27:0x0052, B:31:0x005a, B:33:0x005e, B:35:0x0064, B:12:0x0024, B:14:0x0028, B:16:0x002c, B:7:0x0010] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.facebook.phonenumbers.PhoneNumberUtil.SimpleCharMap
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public char get(char c, char c2) {
        char c3;
        switch (this.f3264$t) {
            case 0:
                c3 = c;
                return (c < '0' || c > '9') ? c2 : c3;
            case 1:
                switch (c) {
                    case 'A':
                    case 'B':
                    case 'C':
                        return '2';
                    case 'D':
                    case 'E':
                    case 'F':
                        return '3';
                    case 'G':
                    case 'H':
                    case 'I':
                        return '4';
                    case 'J':
                    case 'K':
                    case 'L':
                        return '5';
                    case 'M':
                    case 'N':
                    case 'O':
                        return '6';
                    case 'P':
                    case 'Q':
                    case 'R':
                    case 'S':
                        return '7';
                    case 'T':
                    case 'U':
                    case 'V':
                        return '8';
                    case 'W':
                    case 'X':
                    case 'Y':
                    case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                        return '9';
                    default:
                        return c2;
                }
            case 2:
                c3 = PhoneNumberUtil.ALPHA_MAPPINGS.get(c, '\ud800');
                if (c3 == '\ud800') {
                    char c4 = PhoneNumberUtil.ASCII_DIGIT_MAPPINGS.get(c, '\ud800');
                    return c4 != '\ud800' ? c4 : c2;
                }
            case 3:
                c3 = PhoneNumberUtil.ASCII_DIGIT_MAPPINGS.get(c, '\ud800');
                if (c3 == '\ud800') {
                    c3 = '*';
                    if (c != '*') {
                        c3 = '+';
                        if (c != '+') {
                            return c2;
                        }
                    }
                }
            case 4:
                PhoneNumberUtil.SimpleCharMap simpleCharMap = PhoneNumberUtil.ALPHA_MAPPINGS;
                c3 = simpleCharMap.get(c, '\ud800');
                if (c3 == '\ud800' && (c3 = simpleCharMap.get(Character.toUpperCase(c), '\ud800')) == '\ud800' && (c3 = PhoneNumberUtil.ASCII_DIGIT_MAPPINGS.get(c, '\ud800')) == '\ud800') {
                    c3 = ' ';
                    if (c != ' ' && c != '\u2060') {
                        if (c == '\u2212') {
                            return '-';
                        }
                        if (c != '\u3000') {
                            c3 = '/';
                            switch (c) {
                                case '-':
                                    return '-';
                                case '.':
                                    return '.';
                                default:
                                    switch (c) {
                                        case '\u2010':
                                        case '\u2011':
                                        case '\u2012':
                                        case '\u2013':
                                        case '\u2014':
                                        case '\u2015':
                                            return '-';
                                        default:
                                            switch (c) {
                                                case '\uff0d':
                                                    return '-';
                                                case '\uff0e':
                                                    return '.';
                                                case '\uff0f':
                                                    break;
                                                default:
                                                    return c2;
                                            }
                                    }
                                case '/':
                                    break;
                            }
                        }
                    }
                }
            default:
                return (char) 0;
        }
    }
}

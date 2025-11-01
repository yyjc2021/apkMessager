package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.privacy.e2ee.EncryptedBlob;

/* renamed from: X.GFy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34275GFy {
    public static final int A00(int i) {
        if (i == 1) {
            return 7;
        }
        int i2 = 3;
        if (i != 2) {
            if (i == 3) {
                return 5;
            }
            i2 = 4;
            if (i == 4) {
                return 6;
            }
            if (i == 5) {
                return 8;
            }
            if (i != 7) {
                switch (i) {
                    case 100:
                        return 2;
                    case 101:
                        return 1;
                    case 102:
                        return 9;
                    case 103:
                        return 10;
                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                        return 11;
                    case 105:
                        return 12;
                    case 106:
                        return 13;
                    case 107:
                        return 14;
                    case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                        return 15;
                    case 109:
                        return 16;
                    case 110:
                        return 17;
                    default:
                        return 18;
                }
            }
        }
        return i2;
    }

    public static final int A01(FL5 fl5) {
        switch (fl5.ordinal()) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            default:
                return 7;
        }
    }
}

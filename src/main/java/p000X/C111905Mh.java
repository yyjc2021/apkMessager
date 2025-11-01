package p000X;

import java.io.IOException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111905Mh {
    public C111915Mi A00;
    public String[] A01;

    public static C111905Mh A00(String str, String str2) {
        return A01(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[Catch: IOException -> 0x0070, TryCatch #0 {IOException -> 0x0070, blocks: (B:2:0x0000, B:4:0x000b, B:6:0x001c, B:8:0x0024, B:20:0x0042, B:18:0x003a, B:19:0x003d, B:22:0x0047, B:23:0x004a, B:24:0x0059), top: B:30:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C111905Mh A01(String... strArr) {
        String str;
        try {
            int length = strArr.length;
            C111865Md[] c111865MdArr = new C111865Md[length];
            C5MX c5mx = new C5MX();
            for (int i = 0; i < length; i++) {
                String str2 = strArr[i];
                String[] strArr2 = C7BF.A04;
                c5mx.DME(34);
                int length2 = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length2; i3++) {
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt < '\u0080') {
                        str = strArr2[cCharAt];
                        if (str != null) {
                            if (i2 < i3) {
                                c5mx.A0G(str2, i2, i3);
                            }
                            c5mx.DMf(str);
                            i2 = i3 + 1;
                        }
                    } else {
                        if (cCharAt == '\u2028') {
                            str = "\\u2028";
                        } else if (cCharAt == '\u2029') {
                            str = "\\u2029";
                        }
                        if (i2 < i3) {
                        }
                        c5mx.DMf(str);
                        i2 = i3 + 1;
                    }
                }
                if (i2 < length2) {
                    c5mx.A0G(str2, i2, length2);
                }
                c5mx.DME(34);
                c5mx.readByte();
                c111865MdArr[i] = c5mx.A08();
            }
            String[] strArr3 = (String[]) strArr.clone();
            C111915Mi c111915MiA00 = C111915Mi.A00(c111865MdArr);
            C111905Mh c111905Mh = new C111905Mh();
            c111905Mh.A01 = strArr3;
            c111905Mh.A00 = c111915MiA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c111905Mh;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}

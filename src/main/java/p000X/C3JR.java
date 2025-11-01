package p000X;

import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.3JR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3JR {
    public int A00;
    public short A01;
    public String[] A02;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        r0 = p000X.C18O.A1b(r4, r4.size());
        r1 = new p000X.C3JR();
        r1.A02 = r0;
        r1.A01 = r3;
        r1.A00 = r2 - r8;
        redex.C$StoreFenceHelper.DUMMY_VOLATILE = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3JR A00(byte[] bArr, int i) {
        int i2;
        if (bArr == null) {
            throw AnonymousClass001.A0R("bytes may not be null");
        }
        int length = bArr.length;
        if (length < 1) {
            throw AnonymousClass001.A0L("insufficient data");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i3 = i;
        while (true) {
            byte b = bArr[i3];
            short s = 0;
            if (b == 0) {
                i2 = i3 + 1;
                break;
            }
            int i4 = b & 192;
            int i5 = b & 63;
            if (i4 != 0) {
                s = (short) (((((byte) i5) << 8) & 65280) | (bArr[i3 + 1] & 255));
                i2 = i3 + 2;
                break;
            }
            byte b2 = (byte) i5;
            int i6 = i3 + 1;
            if (length < i6 + b2 + 1) {
                throw AnonymousClass001.A0L("bytes is incomplete");
            }
            sbA0k.setLength(0);
            while (s < b2) {
                sbA0k.append((char) bArr[i6 + s]);
                s = (byte) (s + 1);
            }
            i3 = i6 + b2;
            C18N.A1L(sbA0k, arrayListA0t);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DnsQname{qname=");
        sbA0k.append(Arrays.toString(this.A02));
        sbA0k.append(", pointer=");
        sbA0k.append((int) this.A01);
        sbA0k.append(", numberOfBytes=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}

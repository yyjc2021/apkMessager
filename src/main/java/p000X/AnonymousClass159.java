package p000X;

import java.io.DataOutputStream;
import java.io.IOException;

/* renamed from: X.159, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass159 {
    public static int A02(DataOutputStream dataOutputStream, int i) throws IOException {
        int i2 = 0;
        do {
            int i3 = i % 128;
            i /= 128;
            if (i > 0) {
                i3 |= 128;
            }
            dataOutputStream.writeByte(i3);
            i2++;
        } while (i > 0);
        return i2;
    }

    public static int A00(C262514j c262514j) {
        int i = c262514j.A05 ? 128 : 0;
        if (c262514j.A04) {
            i |= 64;
        }
        if (c262514j.A07) {
            i |= 32;
        }
        int i2 = ((c262514j.A02 & 3) << 3) | i;
        if (c262514j.A06) {
            i2 |= 4;
        }
        return c262514j.A03 ? i2 | 2 : i2;
    }

    public static int A01(C262614k c262614k) {
        int i = c262614k.A02.mValue << 4;
        if (c262614k.A03) {
            i |= 8;
        }
        int i2 = i | (c262614k.A00 << 1);
        return c262614k.A04 ? i2 | 1 : i2;
    }
}

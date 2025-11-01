package p000X;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* renamed from: X.05d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C062205d {
    public final C062305e A00 = new C062305e();
    public final C062405f A01 = new C062405f();
    public final C062105c A02;

    public int A00(String str, String str2, int i, int i2) {
        if (i == 0) {
            throw AnonymousClass001.A0L("EventId 0 is reserved for internal purpose and can't be used");
        }
        if (str2 == null) {
            throw AnonymousClass001.A0L("value can't be null - it is reserved to NOT_FOUND");
        }
        C062305e c062305e = this.A00;
        c062305e.A01 = i;
        c062305e.A00 = i2;
        C062405f c062405f = this.A01;
        int iA00 = C062405f.A00(c062405f, str);
        ByteBuffer byteBufferEncode = StandardCharsets.UTF_8.encode(str2);
        if (byteBufferEncode != null) {
            if (byteBufferEncode.limit() > 50) {
                iA00 |= 4;
            }
            int iMin = Math.min(byteBufferEncode.limit(), 50);
            c062405f.A02 = iMin;
            byteBufferEncode.get(c062405f.A04, 0, iMin);
        } else {
            c062405f.A02 = 0;
        }
        this.A02.A02(c062305e, c062405f, null);
        return iA00;
    }

    public String toString() {
        C062105c c062105c = this.A02;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        do {
            sbA0k.append("{");
            int i2 = 0;
            while (true) {
                int i3 = c062105c.A01;
                if (i2 >= i3) {
                    break;
                }
                ByteBuffer byteBuffer = c062105c.A04;
                byteBuffer.position(((i * i3) + i2) * c062105c.A00);
                AnonymousClass100 anonymousClass100 = c062105c.A02;
                anonymousClass100.Cko(byteBuffer);
                if (anonymousClass100.isEmpty()) {
                    sbA0k.append("<empty> ");
                } else {
                    AnonymousClass101 anonymousClass101 = c062105c.A03;
                    anonymousClass101.Cko(byteBuffer);
                    sbA0k.append(anonymousClass100);
                    sbA0k.append('=');
                    sbA0k.append(anonymousClass101);
                    sbA0k.append(' ');
                }
                i2++;
            }
            sbA0k.append("}\n");
            i++;
        } while (i < 3);
        return sbA0k.toString();
    }

    public C062205d(ByteBuffer byteBuffer) {
        this.A02 = new C062105c(new C062305e(), new C062405f(), byteBuffer, 102);
    }
}

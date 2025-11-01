package p000X;

import java.nio.charset.Charset;

/* loaded from: classes9.dex */
public abstract class L78 {
    public void A01(CharSequence charSequence, Charset charset) {
        A02(charSequence.toString().getBytes(charset));
    }

    public void A02(byte[] bytes) {
        A06(bytes, 0, bytes.length);
    }

    public abstract AbstractC63062tG A03();

    public abstract void A04(byte b);

    public abstract void A05(long l);

    public abstract void A06(byte[] bytes, int off, int len);
}

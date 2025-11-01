package p000X;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import redex.C$StoreFenceHelper;

/* renamed from: X.QDh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53351QDh {
    public static final PoB A00;
    public static final ByteBuffer A01;
    public static final Charset A02 = Charset.forName("US-ASCII");
    public static final Charset A03 = Charset.forName("UTF-8");
    public static final Charset A04 = Charset.forName("ISO-8859-1");
    public static final byte[] A05;

    static {
        byte[] bArr = new byte[0];
        A05 = bArr;
        A01 = ByteBuffer.wrap(bArr);
        PoB poB = new PoB();
        poB.A01 = bArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            int i = poB.A00;
            if (i > 0) {
                poB.A00 = i;
            } else {
                poB.A00 = 0;
            }
            A00 = poB;
        } catch (AbstractC52129Pcd e) {
            throw new IllegalArgumentException(e);
        }
    }
}

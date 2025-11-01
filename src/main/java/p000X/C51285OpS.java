package p000X;

import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.OpS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51285OpS implements Closeable {
    public boolean A00;
    public String[] A01;
    public final DataInputStream A02;
    public final Map A03;

    public C51285OpS(DataInputStream dataInputStream, Map map) {
        this.A02 = dataInputStream;
        this.A03 = map;
    }

    public static S1x A00(C51285OpS c51285OpS) throws IOException {
        S1x s1xA00;
        S1x s1xA002;
        DataInputStream dataInputStream = c51285OpS.A02;
        byte b = dataInputStream.readByte();
        String str = null;
        switch (b) {
            case 12:
                s1xA00 = null;
                str = c51285OpS.A01[dataInputStream.readShort()];
                s1xA002 = null;
                break;
            case 13:
            case 14:
            case 15:
                s1xA002 = A00(c51285OpS);
                if (b != 13) {
                    s1xA00 = null;
                    break;
                } else {
                    s1xA00 = A00(c51285OpS);
                    break;
                }
            default:
                s1xA002 = null;
                s1xA00 = null;
                break;
        }
        return new S1x(s1xA002, s1xA00, str, b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A02.close();
    }
}

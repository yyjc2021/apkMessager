package p000X;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.2Dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC48762Dc {
    public static final boolean A00(byte[] bArr, int i, byte[] bArr2) {
        C24750yX.A0G(bArr2, 1);
        int length = bArr2.length;
        if (length + i <= bArr.length) {
            Iterable c066307b = new C066307b(0, length - 1);
            if (!(c066307b instanceof Collection) || !((Collection) c066307b).isEmpty()) {
                Iterator it = c066307b.iterator();
                while (it.hasNext()) {
                    int iA00 = ((AbstractC09700Me) it).A00();
                    if (bArr[i + iA00] != bArr2[iA00]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final byte[] A01(String str) {
        try {
            Charset charsetForName = Charset.forName("ASCII");
            C24750yX.A0C(charsetForName);
            byte[] bytes = str.getBytes(charsetForName);
            C24750yX.A0C(bytes);
            return bytes;
        } catch (UnsupportedEncodingException e) {
            throw C18N.A0r("ASCII not found!", e);
        }
    }
}

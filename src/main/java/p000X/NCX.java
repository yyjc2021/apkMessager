package p000X;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class NCX {
    public static NCX A01;
    public final LinkedList A00 = C18N.A11();

    public static synchronized NCX A00() {
        NCX ncx;
        ncx = A01;
        if (ncx == null) {
            ncx = new NCX();
            A01 = ncx;
        }
        return ncx;
    }
}

package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public class Pd3 extends IOException {
    public static final long serialVersionUID = -1616151763072450476L;
    public InterfaceC56192Rxq unfinishedMessage;
    public boolean wasThrownFromInputStream;

    public static PTD A00() {
        PTD ptd = new PTD("Protocol message tag had invalid wire type.");
        ptd.unfinishedMessage = null;
        return ptd;
    }

    public static Pd3 A01(String str) {
        Pd3 pd3 = new Pd3(str);
        pd3.unfinishedMessage = null;
        return pd3;
    }
}

package p000X;

import java.io.IOException;

/* loaded from: classes10.dex */
public class Pd2 extends IOException {
    public static final long serialVersionUID = -1616151763072450476L;
    public InterfaceC56191Rxp unfinishedMessage;
    public boolean wasThrownFromInputStream;

    public static C51970PQf A00() {
        C51970PQf c51970PQf = new C51970PQf("Protocol message tag had invalid wire type.");
        c51970PQf.unfinishedMessage = null;
        return c51970PQf;
    }

    public static Pd2 A01(String str) {
        Pd2 pd2 = new Pd2(str);
        pd2.unfinishedMessage = null;
        return pd2;
    }
}

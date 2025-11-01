package p000X;

import com.google.repack.protobuf.MessageLite;
import java.io.IOException;

/* loaded from: classes10.dex */
public class Pd4 extends IOException {
    public static final long serialVersionUID = -1616151763072450476L;
    public MessageLite unfinishedMessage;
    public boolean wasThrownFromInputStream;

    public static Pa2 A00() {
        Pa2 pa2 = new Pa2("Protocol message tag had invalid wire type.");
        pa2.unfinishedMessage = null;
        return pa2;
    }

    public static Pd4 A01(String str) {
        Pd4 pd4 = new Pd4(str);
        pd4.unfinishedMessage = null;
        return pd4;
    }
}

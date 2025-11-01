package p000X;

import android.media.MediaFormat;
import java.io.IOException;

/* loaded from: classes10.dex */
public abstract class Q8W {
    public static final RBH A00(InterfaceC55877RrW interfaceC55877RrW, String str) {
        String string;
        C24750yX.A0G(str, 1);
        InterfaceC56002Ru5 interfaceC56002Ru5AJ6 = interfaceC55877RrW.AJ6();
        try {
            interfaceC56002Ru5AJ6.CyG(str);
            C52552PpL c52552PpLA00 = AbstractC53951Qji.A00(interfaceC56002Ru5AJ6);
            if (c52552PpLA00 != null) {
                MediaFormat mediaFormat = c52552PpLA00.A01;
                RBH rbh = new RBH();
                if (mediaFormat.containsKey("channel-count")) {
                    rbh.A00 = mediaFormat.getInteger("channel-count");
                    if (mediaFormat.containsKey("sample-rate")) {
                        rbh.A01 = mediaFormat.getInteger("sample-rate");
                        if (mediaFormat.containsKey("mime") && (string = mediaFormat.getString("mime")) != null) {
                            rbh.A02 = string;
                            return rbh;
                        }
                    }
                }
            }
            return null;
        } catch (P6E | IOException unused) {
            return null;
        } finally {
            interfaceC56002Ru5AJ6.release();
        }
    }
}

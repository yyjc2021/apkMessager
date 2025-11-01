package p000X;

import android.media.MediaFormat;
import android.os.Build;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;

/* loaded from: classes10.dex */
public abstract class Q8X {
    public static final RBG A00(InterfaceC55877RrW interfaceC55877RrW, String str) {
        String string;
        C24750yX.A0G(str, 1);
        InterfaceC56002Ru5 interfaceC56002Ru5AJ6 = interfaceC55877RrW.AJ6();
        try {
            interfaceC56002Ru5AJ6.CyG(str);
            MediaFormat mediaFormat = AbstractC53951Qji.A01(interfaceC56002Ru5AJ6).A01;
            RBG rbg = new RBG();
            if (mediaFormat.containsKey(Property.ICON_TEXT_FIT_HEIGHT)) {
                rbg.A04 = mediaFormat.getInteger(Property.ICON_TEXT_FIT_HEIGHT);
                if (mediaFormat.containsKey(Property.ICON_TEXT_FIT_WIDTH)) {
                    rbg.A06 = mediaFormat.getInteger(Property.ICON_TEXT_FIT_WIDTH);
                    if (mediaFormat.containsKey("frame-rate")) {
                        rbg.A03 = (Build.VERSION.SDK_INT < 29 || mediaFormat.getValueTypeForKey("frame-rate") != 3) ? mediaFormat.getInteger("frame-rate") : (int) mediaFormat.getFloat("frame-rate", 0.0f);
                        if (mediaFormat.containsKey("durationUs")) {
                            rbg.A07 = mediaFormat.getLong("durationUs");
                            if (mediaFormat.containsKey("rotation-degrees")) {
                                rbg.A05 = mediaFormat.getInteger("rotation-degrees");
                            } else if (mediaFormat.containsKey("rotation")) {
                                rbg.A05 = mediaFormat.getInteger("rotation");
                            } else {
                                rbg.A05 = 0;
                            }
                            if (mediaFormat.containsKey("mime") && (string = mediaFormat.getString("mime")) != null) {
                                rbg.A08 = string;
                                if (mediaFormat.containsKey("profile")) {
                                    rbg.A02 = mediaFormat.getInteger("profile");
                                    if (mediaFormat.containsKey("color-transfer")) {
                                        mediaFormat.getInteger("color-range");
                                        rbg.A01 = mediaFormat.getInteger("color-transfer");
                                        rbg.A00 = mediaFormat.getInteger("color-standard");
                                    } else {
                                        rbg.A01 = 3;
                                        rbg.A00 = 1;
                                    }
                                    return rbg;
                                }
                            }
                        }
                    }
                }
            }
            return null;
        } catch (P6E | P6I | IOException unused) {
            return null;
        } finally {
            interfaceC56002Ru5AJ6.release();
        }
    }
}

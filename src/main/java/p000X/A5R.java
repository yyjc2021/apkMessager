package p000X;

import android.media.AudioRecord;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public abstract class A5R {
    public static String A00;
    public static List A01;
    public static final int[] A02 = {8000, 11025, 16000, 22050, 32000, 37800, 44056, 44100, 47250, 48000, 50000, 50400, 88200, 96000, 176400, 192000, 352800, 2822400, 5644800};
    public static final short[] A04 = {3, 2, 4};
    public static final short[] A03 = {16, 12};

    public static int A00(int i) {
        int i2 = 1;
        if (i != 1 && i != 2) {
            if (i != 3) {
                i2 = 4;
                if (i != 4) {
                    if (i != 13) {
                        if (i == 21) {
                            return 3;
                        }
                        if (i != 22) {
                            throw AbstractC10760Rg.A03("Bad audio format ", i);
                        }
                    }
                }
            }
            return i2;
        }
        return 2;
    }

    public static String A01(List list) {
        String str = A00;
        if (str != null) {
            return str;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            sbA0k.append("(");
            sbA0k.append(iArr[0]);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append(iArr[1]);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append(iArr[2]);
            sbA0k.append(");");
        }
        String string = sbA0k.toString();
        A00 = string;
        return string;
    }

    public static List A02() {
        if (A01 == null) {
            A01 = AnonymousClass001.A0t();
            short[] sArr = A03;
            int i = 0;
            do {
                short s = sArr[i];
                short[] sArr2 = A04;
                int i2 = 0;
                do {
                    short s2 = sArr2[i2];
                    int[] iArr = A02;
                    int i3 = 0;
                    do {
                        int i4 = iArr[i3];
                        if (AudioRecord.getMinBufferSize(i4, s, s2) >= 0) {
                            A01.add(new int[]{i4, s, s2});
                        }
                        i3++;
                    } while (i3 < 19);
                    i2++;
                } while (i2 < 3);
                i++;
            } while (i < 2);
        }
        return A01;
    }
}

package p000X;

import android.app.Activity;
import com.facebook.common.dextricks.StringTreeSet;
import java.lang.ref.WeakReference;
import java.nio.MappedByteBuffer;

/* renamed from: X.0tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22750tt {
    public final /* synthetic */ C22800u2 A00;

    public C22750tt(C22800u2 c22800u2) {
        this.A00 = c22800u2;
    }

    public void A00(Activity activity, int i, int i2) throws Throwable {
        C20430po c20430po;
        C22800u2 c22800u2 = this.A00;
        C20650qH c20650qH = c22800u2.A0C;
        if (c20650qH != null) {
            int i3 = i2;
            synchronized (c20650qH) {
                C12460a5 c12460a5 = c20650qH.A0D;
                char cA00 = c12460a5 != null ? c12460a5.A00(AnonymousClass001.A0X(activity)) : '!';
                Character ch = c20650qH.A08;
                if (ch != null && ch.charValue() == cA00 && c20650qH.A04 == i && c20650qH.A03 == i2) {
                    C20650qH.A00(c20650qH);
                } else {
                    c20650qH.A08 = Character.valueOf(cA00);
                    c20650qH.A04 = i;
                    c20650qH.A03 = i2;
                    if (i2 > 127) {
                        i3 = StringTreeSet.OFFSET_BASE_ENCODING;
                    }
                    C20650qH.A02(c20650qH, C0RG.A0N, (byte) cA00, (byte) i, (byte) i3);
                }
            }
        }
        WeakReference weakReference = c22800u2.A03;
        if (weakReference == null || activity != weakReference.get() || (c20430po = c22800u2.A00) == null) {
            return;
        }
        synchronized (c20430po.A02) {
            MappedByteBuffer mappedByteBuffer = c20430po.A01.A00;
            mappedByteBuffer.put(200, (byte) (i + 48));
            if (i2 > 127) {
                i2 = StringTreeSet.OFFSET_BASE_ENCODING;
            }
            mappedByteBuffer.put(204, (byte) i2);
            C20430po.A02(c20430po);
        }
        c22800u2.A0A.A0A(C19700oY.A00(), EnumC20320pd.CRITICAL_REPORT, c22800u2, C0RG.A00);
    }
}

package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import java.io.File;

/* loaded from: classes10.dex */
public abstract class Q8Z {
    public static final C53734QZx A00(Context context, File file, boolean z) {
        C53733QZw c53733QZwA04 = AbstractC54083QoE.A04(context, Uri.fromFile(file).toString(), z);
        if (c53733QZwA04 == null) {
            return null;
        }
        RectF rectF = C53734QZx.A0P;
        C53868Qhf c53868Qhf = C53868Qhf.A06;
        C24750yX.A0D(c53868Qhf);
        C53734QZx c53734QZx = new C53734QZx();
        int i = c53733QZwA04.A05;
        c53734QZx.A08 = i;
        int i2 = c53733QZwA04.A03;
        c53734QZx.A06 = i2;
        int i3 = c53733QZwA04.A04;
        c53734QZx.A07 = i3;
        c53734QZx.A02 = (int) c53868Qhf.A00;
        c53734QZx.A03 = c53868Qhf.A02;
        c53734QZx.A0J = null;
        c53734QZx.A0C = i;
        c53734QZx.A0A = i2;
        c53734QZx.A0B = i3;
        c53734QZx.A01 = (int) c53733QZwA04.A06;
        return c53734QZx;
    }
}

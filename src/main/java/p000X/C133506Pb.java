package p000X;

import android.media.AudioAttributes;
import android.os.Build;

/* renamed from: X.6Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133506Pb {
    public final AudioAttributes A00;

    public C133506Pb(C132346Kn c132346Kn) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(0).setFlags(0).setUsage(c132346Kn.A01);
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            AbstractC133516Pc.A00(usage);
            if (i >= 32) {
                C7B4.A01(usage);
                C7B4.A00(usage);
            }
        }
        this.A00 = usage.build();
    }
}

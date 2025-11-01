package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.os.Build;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.5VF */
/* loaded from: classes4.dex */
public final class C5VF {
    public int A00;
    public int A01;
    public int A02;
    public PendingIntent A03;
    public PendingIntent A04;
    public IconCompat A05;
    public String A06;

    public static Notification.BubbleMetadata A00(C5VF c5vf) {
        if (c5vf == null) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return GEH.A00(c5vf);
        }
        if (i == 29) {
            return GEG.A00(c5vf);
        }
        return null;
    }

    public static C5VF A01(Notification.BubbleMetadata bubbleMetadata) {
        if (bubbleMetadata == null) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return GEH.A01(bubbleMetadata);
        }
        if (i == 29) {
            return GEG.A01(bubbleMetadata);
        }
        return null;
    }
}

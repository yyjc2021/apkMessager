package p000X;

import android.media.CamcorderProfile;
import android.media.EncoderProfiles;
import android.os.Build;
import android.util.Log;

/* renamed from: X.Psn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52752Psn {
    public int A00;
    public int A01;

    public EncoderProfiles A00() {
        if (Build.VERSION.SDK_INT >= 31) {
            return CamcorderProfile.getAll(Integer.toString(this.A01), this.A00);
        }
        Log.w("VideoCaptureProfile", "Warning EncoderProfiles is not available, use VideoCaptureProfile.getCamcorderProfile().");
        return null;
    }
}

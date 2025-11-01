package p000X;

import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.google.android.gms.common.Feature;
import java.util.Arrays;

/* renamed from: X.3Cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C68733Cu {
    public Feature A00;
    public C33591cI A01;

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C68733Cu)) {
            return false;
        }
        C68733Cu c68733Cu = (C68733Cu) obj;
        return AbstractC94814cG.A01(this.A01, c68733Cu.A01) && AbstractC94814cG.A01(this.A00, c68733Cu.A00);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.A01, this.A00});
    }

    public final String toString() {
        C7TJ c7tjA00 = AbstractC94814cG.A00(this);
        c7tjA00.A00(this.A01, "key");
        c7tjA00.A00(this.A00, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE);
        return c7tjA00.toString();
    }
}

package p000X;

import android.app.NotificationChannel;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.util.Arrays;

/* renamed from: X.7TN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7TN {
    public NotificationChannel A00;
    public String A01;

    public final String A00() {
        int importance = this.A00.getImportance();
        return importance != -1000 ? importance != 0 ? importance != 1 ? importance != 2 ? (importance == 3 || importance != 4) ? "high" : "urgent" : SmartCaptureQpl.ANNOTATION_KEY_MEDIUM : "low" : "none" : "unspecified";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7TN)) {
            return false;
        }
        String id = this.A00.getId();
        if (id == null) {
            throw AnonymousClass001.A0P("We assigned this, it should not be null");
        }
        String id2 = ((C7TN) obj).A00.getId();
        if (id2 != null) {
            return id.equals(id2);
        }
        throw AnonymousClass001.A0P("We assigned this, it should not be null");
    }

    public int hashCode() {
        String id = this.A00.getId();
        if (id != null) {
            return Arrays.hashCode(new Object[]{id});
        }
        throw AnonymousClass001.A0P("We assigned this, it should not be null");
    }
}

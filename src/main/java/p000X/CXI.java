package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* loaded from: classes6.dex */
public final class CXI {
    public Uri A00;
    public Uri A01;
    public Object A02;
    public String A03;
    public String A04;

    public long A00() {
        if (this.A02 instanceof ThreadThemeInfo) {
            return Long.parseLong(this.A03);
        }
        return 0L;
    }
}

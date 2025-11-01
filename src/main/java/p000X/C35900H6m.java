package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.common.util.TriState;
import java.util.Locale;

/* renamed from: X.H6m */
/* loaded from: classes7.dex */
public final class C35900H6m implements InterfaceC44360KvO {
    @Override // p000X.InterfaceC44360KvO
    public TriState BYZ(Intent intent) {
        Uri data = intent.getData();
        if (data != null) {
            String string = data.toString();
            if (!C53A.A02(data)) {
                Locale locale = Locale.ROOT;
                if (string.toLowerCase(locale).contains("CaptivePortal".toLowerCase(locale))) {
                    return TriState.YES;
                }
            }
        }
        return TriState.UNSET;
    }
}

package p000X;

import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.6ZI, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ZI {
    public boolean A00 = false;
    public final View A01;
    public final ThreadKey A02;
    public final C134346Si A03;
    public final MigColorScheme A04;

    public C6ZI(View view, C134346Si c134346Si, C181718gu c181718gu) {
        MigColorScheme migColorScheme;
        this.A03 = c134346Si;
        this.A01 = view;
        if (c181718gu != null) {
            this.A02 = c181718gu.A03;
            migColorScheme = c181718gu.A06;
        } else {
            migColorScheme = null;
        }
        this.A04 = migColorScheme;
    }
}

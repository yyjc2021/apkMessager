package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.theme.threadthemeinfo.ThreadThemeInfoData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;

/* renamed from: X.8eW */
/* loaded from: classes5.dex */
public final class C180628eW {
    public ThreadThemeInfoData A00;
    public Object A01;
    public final Context A02;
    public final FbUserSession A03;
    public final ThreadKey A05;
    public final ThreadViewSurfaceOptions A07;
    public final C4H2 A04 = C1Y9.A02;
    public final C1YE A06 = C1YE.A01;

    public C180628eW(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadViewSurfaceOptions threadViewSurfaceOptions) {
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A05 = threadKey;
        this.A07 = threadViewSurfaceOptions;
    }
}

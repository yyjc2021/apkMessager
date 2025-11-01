package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.colorscheme.ThemeForcedColorScheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.plugins.defaults.colorscheme.UserSelectedThreadViewColorScheme;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayloadMap;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8ft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181218ft {
    public ThemeForcedColorScheme A00;
    public UserSelectedThreadViewColorScheme A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public final Context A05;
    public final C4H2 A06 = C1Y9.A02;
    public final C1YE A07 = C1YE.A01;
    public final ThreadViewSurfaceOptions A08;
    public final CompositeThreadThemeInfo A09;
    public final FbUserSession A0A;
    public final ThreadKey A0B;
    public final ThreadThemePayloadMap A0C;

    public C181218ft(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadViewSurfaceOptions threadViewSurfaceOptions, CompositeThreadThemeInfo compositeThreadThemeInfo, ThreadThemePayloadMap threadThemePayloadMap) {
        this.A0A = fbUserSession;
        this.A05 = context;
        this.A0B = threadKey;
        this.A09 = compositeThreadThemeInfo;
        this.A0C = threadThemePayloadMap;
        this.A08 = threadViewSurfaceOptions;
    }

    public static boolean A00(C181218ft c181218ft) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c181218ft.A04 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c181218ft.A07;
            c1ye.A02("messaging.threadview.defaults.colorscheme.UserSelectedThreadViewColorScheme");
            try {
                try {
                    Boolean boolBZU = c181218ft.A06.BZU("com.facebook.messaging.threadview.plugins.defaults.ThreadviewDefaultsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8ZS.A00 != i || (bool = C8ZS.A01) == null) ? C8ZS.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c181218ft.A05;
                        C24750yX.A0G(context, 1);
                        UserSelectedThreadViewColorScheme userSelectedThreadViewColorScheme = new UserSelectedThreadViewColorScheme();
                        userSelectedThreadViewColorScheme.A00 = C273318u.A01(context, 66153);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c181218ft.A01 = userSelectedThreadViewColorScheme;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c181218ft.A04 = obj;
                } catch (Exception e) {
                    c181218ft.A04 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c181218ft.A04 != C1Y5.A03;
    }
}

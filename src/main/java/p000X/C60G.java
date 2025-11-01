package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import kotlin.Deprecated;

/* renamed from: X.60G, reason: invalid class name */
/* loaded from: classes4.dex */
public interface C60G {
    public static final C60H A00 = C60H.A00;
    public static final C60G A01 = new C60I();

    void A3U();

    void A3V();

    void CZe();

    void CZg();

    void CZn();

    void CZs();

    void Ca6();

    void Crr();

    void CxR(ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo);

    void D1S(MontageBucketInfo montageBucketInfo);

    void D51(boolean z);

    void D5Q(ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, Capabilities capabilities, String str, boolean z);

    @Deprecated(message = "Use setThreadData() instead.")
    void DAj();

    boolean isInitialized();

    void onPause();

    void onResume();
}

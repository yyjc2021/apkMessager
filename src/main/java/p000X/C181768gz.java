package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.8gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181768gz {
    public final C84583wT A00;
    public final ThreadViewColorScheme A01;
    public final ThreadThemeInfo A02;
    public final ThreadKey A03;
    public final C126735xu A04;

    public C181768gz(C84583wT c84583wT, ThreadKey threadKey, C126735xu c126735xu, ThreadViewColorScheme threadViewColorScheme, ThreadThemeInfo threadThemeInfo) {
        C24750yX.A0G(threadViewColorScheme, 3);
        C24750yX.A0G(c84583wT, 4);
        C24750yX.A0G(c126735xu, 5);
        this.A02 = threadThemeInfo;
        this.A03 = threadKey;
        this.A01 = threadViewColorScheme;
        this.A00 = c84583wT;
        this.A04 = c126735xu;
    }
}

package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.5Wh */
/* loaded from: classes4.dex */
public final class C113965Wh {
    public static final ThreadThemeInfo A00(MigColorScheme migColorScheme, CompositeThreadThemeInfo compositeThreadThemeInfo) {
        if (migColorScheme == null) {
            ThreadThemeInfo threadThemeInfoA00 = compositeThreadThemeInfo.A00();
            C24750yX.A0C(threadThemeInfoA00);
            return threadThemeInfoA00;
        }
        C33291be c33291be = new C33291be();
        ThreadThemeInfo threadThemeInfoA002 = compositeThreadThemeInfo.A00();
        C24750yX.A0C(threadThemeInfoA002);
        c33291be.A01 = threadThemeInfoA002;
        ThreadThemeInfo threadThemeInfo = compositeThreadThemeInfo.A00;
        if (threadThemeInfo == null) {
            threadThemeInfo = threadThemeInfoA002;
        }
        c33291be.A00 = threadThemeInfo;
        return (ThreadThemeInfo) migColorScheme.CsK(c33291be.A00());
    }
}

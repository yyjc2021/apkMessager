package com.facebook.messaging.threadview.plugins.debugtools.lifecyclereporter;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import java.text.DateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C6X4;
import p000X.InterfaceC165037nE;
import p000X.InterfaceC17960lN;

/* loaded from: classes4.dex */
public final class LifecycleBugReporterImplementation {
    public C6X4 A00;
    public final InterfaceC165037nE A01;
    public final FbUserSession A02;

    public LifecycleBugReporterImplementation(FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC165037nE, 2);
        this.A02 = fbUserSession;
        this.A01 = interfaceC165037nE;
    }

    public static final void A00(LifecycleBugReporterImplementation lifecycleBugReporterImplementation, String str) {
        C6X4 c6x4 = lifecycleBugReporterImplementation.A00;
        if (c6x4 == null) {
            C24750yX.A0O("lifecycleBugReporter");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(str, 0);
        String str2 = DateFormat.getTimeInstance(1, Locale.US).format(new Date(((InterfaceC17960lN) c6x4.A00.A00.get()).now()));
        C24750yX.A0C(str2);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s : %s", str2, str);
        List list = c6x4.A01;
        if (strLocaleSafe == null) {
            C24750yX.A0F(strLocaleSafe);
        }
        list.add(strLocaleSafe);
        while (list.size() > 200) {
            if (!list.isEmpty()) {
                list.remove(0);
            }
        }
    }
}

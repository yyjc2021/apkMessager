package com.facebook.messaging.payments.plugins.core.threadsettingsrow;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import p000X.A7y;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C182898j8;
import p000X.C18N;
import p000X.C1C7;
import p000X.C1DO;
import p000X.C272118f;
import p000X.C2N6;
import p000X.C33901cz;
import p000X.C35533Gtw;
import p000X.C3KK;
import p000X.C46802MQq;
import p000X.EnumC34141dR;
import p000X.FND;
import p000X.GE9;
import p000X.GL2;
import p000X.GS9;
import p000X.InterfaceC30126E9m;
import p000X.InterfaceC88924Cq;

/* loaded from: classes9.dex */
public abstract class ThreadSettingsPaymentsRow {
    public static C35533Gtw A00(FbUserSession fbUserSession, InterfaceC30126E9m interfaceC30126E9m, C33901cz c33901cz) {
        Object objA01 = C272118f.A01(49324);
        C46802MQq c46802MQq = (C46802MQq) c33901cz.A02(null, C46802MQq.class);
        String str = c46802MQq == null ? null : c46802MQq.A00;
        Preconditions.checkNotNull(str);
        GS9 gs9A00 = GS9.A00();
        C46802MQq c46802MQq2 = (C46802MQq) c33901cz.A02(null, C46802MQq.class);
        String str2 = c46802MQq2 == null ? null : c46802MQq2.A01;
        Preconditions.checkNotNull(str2);
        gs9A00.A05(str2);
        GS9 gs9A04 = gs9A00.A04(FND.A26);
        gs9A04.A00 = -1756239942L;
        EnumC34141dR enumC34141dRA00 = C3KK.A00(str);
        C2N6.A07(enumC34141dRA00, "migButtonIconName");
        GS9.A02(enumC34141dRA00, null, gs9A04);
        gs9A04.A05 = new GL2(null, null, C3KK.A01(str), null, null);
        return C35533Gtw.A00(new A7y(fbUserSession, interfaceC30126E9m, objA01, str, 0), gs9A04);
    }

    public static boolean A01(FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities, C33901cz c33901cz) {
        C182898j8 c182898j8 = (C182898j8) AbstractC272018e.A05(68409);
        GE9 ge9 = (GE9) C1C7.A04(fbUserSession, 81932);
        C0M4 c0m4 = c182898j8.A00.A00;
        if (C18N.A1X((InterfaceC88924Cq) c0m4.get(), 36312651411494270L)) {
            if ((!C18N.A1V(C1DO.A0A, (InterfaceC88924Cq) c0m4.get(), 36312651411428733L) || ge9.A05(threadKey)) && threadSummary != null) {
                C46802MQq c46802MQq = (C46802MQq) c33901cz.A01(C46802MQq.class);
                if (!TextUtils.isEmpty(c46802MQq == null ? null : c46802MQq.A00)) {
                    C46802MQq c46802MQq2 = (C46802MQq) c33901cz.A01(C46802MQq.class);
                    if (!TextUtils.isEmpty(c46802MQq2 == null ? null : c46802MQq2.A01)) {
                        return capabilities.A00(0);
                    }
                }
            }
        }
        return false;
    }
}

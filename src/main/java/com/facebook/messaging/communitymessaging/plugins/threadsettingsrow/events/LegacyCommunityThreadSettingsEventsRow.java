package com.facebook.messaging.communitymessaging.plugins.threadsettingsrow.events;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;
import p000X.C24750yX;
import p000X.C33901cz;
import p000X.EnumC28011By;
import p000X.InterfaceC30127E9n;

/* loaded from: classes7.dex */
public final class LegacyCommunityThreadSettingsEventsRow {
    public Context A00;
    public FbUserSession A01;
    public ThreadSummary A02;
    public InterfaceC30127E9n A03;
    public C33901cz A04;

    public static final boolean A00(ThreadSummary threadSummary, C33901cz c33901cz) {
        EnumC28011By enumC28011By;
        C24750yX.A0G(c33901cz, 2);
        List list = (List) c33901cz.A02("event_list", null);
        return (list == null || threadSummary == null || (enumC28011By = threadSummary.A0c) == null || enumC28011By != EnumC28011By.A0E || list.isEmpty()) ? false : true;
    }
}

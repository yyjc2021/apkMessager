package com.facebook.messaging.inbox.fragment.plugins.core.scrolllogger;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import p000X.AbstractC882949k;
import p000X.C03R;
import p000X.C05A;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC17960lN;
import p000X.MDq;

/* loaded from: classes4.dex */
public final class InboxFragmentScrollingLoggerPluginImplementation {
    public Map A00;
    public final FbUserSession A01;
    public final C273418w A02;

    public InboxFragmentScrollingLoggerPluginImplementation(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(131160);
    }

    public static final Map A00(RecyclerView recyclerView, InboxFragmentScrollingLoggerPluginImplementation inboxFragmentScrollingLoggerPluginImplementation) {
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        C24750yX.A0K(abstractC882949k, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
        return C05A.A0D(new C03R("si", String.valueOf(linearLayoutManager.A1r())), new C03R("ei", String.valueOf(linearLayoutManager.A1t())), new C03R(MDq.__redex_internal_original_name, String.valueOf(recyclerView.computeVerticalScrollOffset())), new C03R("t", String.valueOf(((InterfaceC17960lN) inboxFragmentScrollingLoggerPluginImplementation.A02.A00.get()).now())));
    }
}

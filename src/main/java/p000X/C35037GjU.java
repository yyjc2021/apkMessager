package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.groups.plugins.leavegroup.threadsettingsclick.ThreadSettingsLeaveGroupClickHandler;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.GjU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35037GjU implements InterfaceC36337HOm {

    /* renamed from: $t */
    public final int f1846$t;
    public final Object A00;
    public final Object A01;

    public C35037GjU(ThreadSettingsLeaveGroupClickHandler threadSettingsLeaveGroupClickHandler, ThreadSummary threadSummary, int i) {
        this.f1846$t = i;
        this.A01 = threadSettingsLeaveGroupClickHandler;
        this.A00 = threadSummary;
    }

    @Override // p000X.InterfaceC36337HOm
    public void CBa() {
        ThreadSettingsLeaveGroupClickHandler threadSettingsLeaveGroupClickHandler = (ThreadSettingsLeaveGroupClickHandler) this.A01;
        ThreadSummary threadSummary = (ThreadSummary) this.A00;
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(threadSettingsLeaveGroupClickHandler.A03);
        ThreadKey threadKey = threadSummary.A0g;
        C22724AqU.A01(c22724AqUA0S, new CommunityMessagingLoggerModel(null, null, String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null), AbstractC22353AkE.A0y(threadSummary), C18O.A0g(threadSummary.A0i), null, "leave_chat_button", "thread_settings", "thread_leave_failed", null, null, null), null);
    }

    @Override // p000X.InterfaceC36337HOm
    public void CBc() {
        ((ThreadSettingsLeaveGroupClickHandler) this.A01).A0A.CBZ();
    }
}

package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.groupsremediation.plugins.groupblockeemessagesread.GroupBlockeeMessagesReadLogging;

/* loaded from: classes5.dex */
public final class ASZ implements Runnable {
    public static final String __redex_internal_original_name = "GroupBlockeeMessagesReadLogging$onThreadClosed$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ GroupBlockeeMessagesReadLogging A01;

    public ASZ(ThreadKey threadKey, GroupBlockeeMessagesReadLogging groupBlockeeMessagesReadLogging) {
        this.A01 = groupBlockeeMessagesReadLogging;
        this.A00 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GroupBlockeeMessagesReadLogging groupBlockeeMessagesReadLogging = this.A01;
        ThreadKey threadKey = this.A00;
        C182558iW c182558iW = (C182558iW) C273418w.A0D(groupBlockeeMessagesReadLogging.A06);
        new C8iY(null, c182558iW.A00, c182558iW.A01, threadKey, 244).A01(new C21186ABq(threadKey, groupBlockeeMessagesReadLogging));
    }
}

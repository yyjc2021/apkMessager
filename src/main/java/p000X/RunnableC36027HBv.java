package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.standalonecommunitiesfolderitem.CommunitiesChatsDrawerFolderItem;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.HBv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36027HBv implements Runnable {
    public static final String __redex_internal_original_name = "CommunityChatsFolderNewBadgeNuxController$incrementNuxImpressions$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C32701FYi A01;

    public RunnableC36027HBv(C32701FYi c32701FYi, int i) {
        this.A01 = c32701FYi;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32701FYi c32701FYi = this.A01;
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c32701FYi.A01);
        C28061Ce c28061Ce = C1DM.A6u;
        int iA05 = C18N.A05(fbSharedPreferencesA0B, c28061Ce.A06("community_chat_folder_new_nux_impression_ct").A06(((FbUserSessionImpl) c32701FYi.A00).A00)) + this.A00;
        C48c c48cA0A = C273418w.A0A(c32701FYi.A01);
        c48cA0A.Ck8(c28061Ce.A06("community_chat_folder_new_nux_impression_ct").A06(((FbUserSessionImpl) c32701FYi.A00).A00), iA05);
        c48cA0A.commit();
        C33733Fui c33733Fui = (C33733Fui) c32701FYi.A03.get();
        if (c33733Fui != null) {
            boolean zA1W = AbstractC22357AkI.A1W(iA05, 3);
            CommunitiesChatsDrawerFolderItem communitiesChatsDrawerFolderItem = c33733Fui.A00;
            if (communitiesChatsDrawerFolderItem.A0A.getAndSet(zA1W) != zA1W) {
                communitiesChatsDrawerFolderItem.A09.Blu();
            }
        }
    }
}

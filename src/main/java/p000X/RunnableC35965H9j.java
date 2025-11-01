package p000X;

import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.standalonecommunitiesfolderitem.CommunitiesChatsDrawerFolderItem;

/* renamed from: X.H9j, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35965H9j implements Runnable {
    public static final String __redex_internal_original_name = "CommunityChatsFolderNewBadgeNuxController$subscribe$1";
    public final /* synthetic */ C32701FYi A00;

    public RunnableC35965H9j(C32701FYi c32701FYi) {
        this.A00 = c32701FYi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32701FYi c32701FYi = this.A00;
        int iA05 = C18N.A05(C273418w.A0B(c32701FYi.A01), C1DM.A6u.A06("community_chat_folder_new_nux_impression_ct").A06(((FbUserSessionImpl) c32701FYi.A00).A00));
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

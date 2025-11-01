package p000X;

import com.facebook.messaging.archivedchats.plugins.archivedchats.archivedchatsitem.ArchivedChatsSetting;
import com.facebook.messaging.navigation.plugins.drawerfoldersections.chatsfoldersection.ChatsDrawerFolderImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.homedrawer.folderitem.MessageRequestsFolderItem;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mesetting.pendingchatssetting.PendingChatsSetting;

/* renamed from: X.Git */
/* loaded from: classes7.dex */
public final class C35001Git implements C4FL {

    /* renamed from: $t */
    public final int f1839$t;
    public final Object A00;

    public C35001Git(Object obj, int i) {
        this.f1839$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4FL
    public final void Br1() {
        HNK hnk;
        InterfaceC36308HNj interfaceC36308HNj;
        switch (this.f1839$t) {
            case 0:
                interfaceC36308HNj = ((GKJ) this.A00).A05;
                interfaceC36308HNj.DJE();
                return;
            case 1:
                interfaceC36308HNj = ((ArchivedChatsSetting) this.A00).A05;
                interfaceC36308HNj.DJE();
                return;
            case 2:
                C124345tK c124345tK = ((C114155Xi) this.A00).A09;
                if (c124345tK != null) {
                    c124345tK.A00();
                    return;
                }
                return;
            case 3:
                NQ2 nq2 = ((EW5) this.A00).A03;
                if (nq2 == null) {
                    C24750yX.A0O("surfaceHelper");
                    throw C0RU.createAndThrow();
                }
                nq2.A0C();
                return;
            case 4:
                hnk = ((ChatsDrawerFolderImplementation) this.A00).A05;
                break;
            case 5:
                C30605EVv.A03((C30605EVv) this.A00);
                return;
            case 6:
                hnk = ((MessageRequestsFolderItem) this.A00).A05;
                break;
            default:
                interfaceC36308HNj = ((PendingChatsSetting) this.A00).A07;
                interfaceC36308HNj.DJE();
                return;
        }
        hnk.Blu();
    }
}

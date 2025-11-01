package p000X;

import com.facebook.messaging.communitymessaging.plugins.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class ELS implements C0U1 {

    /* renamed from: $t */
    public final int f1682$t;
    public final Object A00;

    @NeverInline
    public ELS(Object obj, int i) {
        this.f1682$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0U1
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        switch (this.f1682$t) {
            case 0:
                QH3 qh3 = (QH3) obj;
                if (qh3 == null) {
                    qh3 = new QH3(-3);
                }
                ((C52747Psh) this.A00).A00(qh3);
                break;
            case 1:
                ((InterfaceC89424Fb) this.A00).DGA(obj);
                break;
            case 2:
                LLK.A0H((LLK) this.A00, AnonymousClass001.A1U(obj));
                break;
            default:
                Number number = (Number) obj;
                if (number != null) {
                    CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = (CommunityMessagingFolderSubheaderImplementation) this.A00;
                    communityMessagingFolderSubheaderImplementation.A0E.set(number.longValue());
                    communityMessagingFolderSubheaderImplementation.A0C.set(true);
                    AbstractC165627oS.A0N().A06(new H9k(communityMessagingFolderSubheaderImplementation));
                    if (communityMessagingFolderSubheaderImplementation.A05.A00 == null) {
                        C18960nH.A0G("CommunityMessagingFolderSubheaderImplementation", "Unexpectedly trying to update presence logic when component tree is null!");
                        break;
                    }
                }
                break;
        }
    }
}

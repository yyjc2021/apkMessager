package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelediting.channeleditingoperation.ChatChannelEditingImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.communitymessaging.CommunityMessagingThreadSummary;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Dxf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29746Dxf extends C0RQ implements Function1 {
    public final /* synthetic */ String $channelCategoryName;
    public final /* synthetic */ String $channelDescription;
    public final /* synthetic */ String $channelName;
    public final /* synthetic */ Long $communityId;
    public final /* synthetic */ String $groupId;
    public final /* synthetic */ String $parentSurface;
    public final /* synthetic */ C34820Gfu $progressIndicator;
    public final /* synthetic */ String $surface;
    public final /* synthetic */ ThreadSummary $threadSummary;
    public final /* synthetic */ ChatChannelEditingImplementation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29746Dxf(C34820Gfu c34820Gfu, ChatChannelEditingImplementation chatChannelEditingImplementation, ThreadSummary threadSummary, Long l, String str, String str2, String str3, String str4, String str5, String str6) {
        super(1);
        this.this$0 = chatChannelEditingImplementation;
        this.$channelName = str;
        this.$channelDescription = str2;
        this.$channelCategoryName = str3;
        this.$groupId = str4;
        this.$communityId = l;
        this.$threadSummary = threadSummary;
        this.$parentSurface = str5;
        this.$surface = str6;
        this.$progressIndicator = c34820Gfu;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ThreadKey threadKey;
        CommunityMessagingThreadSummary communityMessagingThreadSummary = (CommunityMessagingThreadSummary) obj;
        String str = this.$channelName;
        String str2 = this.$channelDescription;
        String str3 = this.$channelCategoryName;
        String str4 = this.$groupId;
        Long l = this.$communityId;
        ThreadSummary threadSummary = this.$threadSummary;
        String str5 = this.$parentSurface;
        String str6 = this.$surface;
        if (str != null) {
            ChatChannelEditingImplementation.A00(threadSummary, l, str4, str5, str6, "chat_name_text_box");
        }
        if (str2 != null) {
            ChatChannelEditingImplementation.A00(threadSummary, l, str4, str5, str6, "chat_description_text_box");
        }
        if (str3 != null) {
            ChatChannelEditingImplementation.A00(threadSummary, l, str4, str5, str6, C24750yX.areEqual(str6, "chat_creation_sheet") ? "select_category" : "change_category");
        }
        this.$progressIndicator.DDQ();
        if (communityMessagingThreadSummary.A07) {
            this.this$0.A03.CXq(null);
            FbUserSession fbUserSession = this.this$0.A02;
            ThreadSummary threadSummary2 = this.$threadSummary;
            if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null) {
                ((C1OF) C272118f.A01(16587)).A09(fbUserSession, threadKey, "ChatChannelEditingImplementation");
            }
        } else {
            String strA0t = communityMessagingThreadSummary.A04;
            if (strA0t == null) {
                strA0t = C18N.A0t(this.this$0.A00, 2132021914);
            }
            String strA0t2 = communityMessagingThreadSummary.A02;
            if (strA0t2 == null) {
                strA0t2 = C18N.A0t(this.this$0.A00, 2132021913);
            }
            this.this$0.A03.C4c(strA0t, strA0t2);
        }
        return C0Es.A00;
    }
}

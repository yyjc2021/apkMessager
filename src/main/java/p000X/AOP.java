package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation;
import com.facebook.messaging.model.messages.Message;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AOP implements C4LW {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ LastMessageQuickReplyDataLoaderImplementation A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ Message A04;
    public final /* synthetic */ ImmutableList A05;
    public final /* synthetic */ ImmutableList A06;

    public AOP(FbUserSession fbUserSession, FbUserSession fbUserSession2, LastMessageQuickReplyDataLoaderImplementation lastMessageQuickReplyDataLoaderImplementation, Message message, Message message2, ImmutableList immutableList, ImmutableList immutableList2) {
        this.A02 = lastMessageQuickReplyDataLoaderImplementation;
        this.A00 = fbUserSession;
        this.A05 = immutableList;
        this.A03 = message;
        this.A01 = fbUserSession2;
        this.A06 = immutableList2;
        this.A04 = message2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        ImmutableList immutableList;
        LastMessageQuickReplyDataLoaderImplementation lastMessageQuickReplyDataLoaderImplementation = this.A02;
        C0M4 c0m4 = lastMessageQuickReplyDataLoaderImplementation.A03.A00;
        c0m4.get();
        ImmutableList immutableListA00 = C183658kb.A00(null, null, this.A06);
        c0m4.get();
        C137466cK c137466cK = new C137466cK(this.A04.A0V, immutableListA00);
        C137476cL c137476cL = lastMessageQuickReplyDataLoaderImplementation.A06;
        c137476cL.A01(c137466cK);
        if (c137466cK.A01 == null || (immutableList = c137466cK.A00) == null || immutableList.isEmpty()) {
            return;
        }
        c137476cL.A00();
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        ImmutableList immutableList;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        C58462jc c58462jc = abstractC1519679d != null ? (C58462jc) abstractC1519679d.A03 : null;
        LastMessageQuickReplyDataLoaderImplementation lastMessageQuickReplyDataLoaderImplementation = this.A02;
        C0M4 c0m4 = lastMessageQuickReplyDataLoaderImplementation.A03.A00;
        c0m4.get();
        ImmutableList immutableListA00 = C183658kb.A00(null, c58462jc, this.A05);
        c0m4.get();
        C137466cK c137466cK = new C137466cK(this.A03.A0V, immutableListA00);
        C137476cL c137476cL = lastMessageQuickReplyDataLoaderImplementation.A06;
        c137476cL.A01(c137466cK);
        if (c137466cK.A01 == null || (immutableList = c137466cK.A00) == null || immutableList.isEmpty()) {
            return;
        }
        c137476cL.A00();
    }
}

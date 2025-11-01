package p000X;

import com.facebook.graphservice.tree.TreeJNI;

/* renamed from: X.Dc6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28516Dc6 implements C4LW {

    /* renamed from: $t */
    public final int f1384$t;

    public C28516Dc6(int i) {
        this.f1384$t = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        String str3;
        String str4;
        switch (this.f1384$t) {
            case 0:
                C24750yX.A0G(th, 0);
                str3 = "AiBotImmersivePreviewFetchService";
                str4 = "Failed to interrupt AI group activity";
                C18960nH.A0Q(str3, th, str4);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                str3 = "ThreadSettingsAiGroupActivityChatResetRow";
                str4 = "Failed to reset activity chat";
                C18960nH.A0Q(str3, th, str4);
                break;
            case 5:
                C24750yX.A0G(th, 0);
                str = "MessengerScreenTimeMutationHandler";
                str2 = "GraphQL error: Failed to send screen time mutation";
                C18960nH.A0H(str, str2, th);
                break;
            case 7:
                C24750yX.A0G(th, 0);
                str = "MsgrQuicksnapReplyComposerMessageSender";
                str2 = "Send  message failure";
                C18960nH.A0H(str, str2, th);
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str;
        String str2;
        HT4 ht4;
        TreeJNI treeJNIA0L;
        HT4 ht42;
        TreeJNI treeJNIA0L2;
        switch (this.f1384$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (treeJNIA0L2 = ht42.A0L(1532884515, C23437B8g.class, 1808057616)) == null || !AbstractC22353AkE.A1X(treeJNIA0L2)) {
                    str = "AiBotImmersivePreviewFetchService";
                    str2 = "Failed to interrupt AI group activity";
                    break;
                } else {
                    return;
                }
                break;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null || (treeJNIA0L = ht4.A0L(-1345234942, C23433B8c.class, -1966091224)) == null || !AbstractC22353AkE.A1X(treeJNIA0L)) {
                    str = "ThreadSettingsAiGroupActivityChatResetRow";
                    str2 = "Failed to reset activity chat";
                    break;
                } else {
                    return;
                }
                break;
            default:
                return;
        }
        C18960nH.A0E(str, str2);
    }
}

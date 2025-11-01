package p000X;

/* loaded from: classes7.dex */
public final class H8A implements C4LW {

    /* renamed from: $t */
    public final int f2030$t;

    public H8A(int i) {
        this.f2030$t = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        String str;
        String str2;
        switch (this.f2030$t) {
            case 0:
                C24750yX.A0G(th, 0);
                th.getMessage();
                return;
            case 1:
            case 2:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
                return;
            case 3:
                C24750yX.A0G(th, 0);
                str = "ThreadViewFriendingUtil";
                str2 = "SGF QP Failed to update recommended user";
                break;
            case 4:
                C24750yX.A0G(th, 0);
                str = "MontageGqlReactionHandler";
                str2 = "GQL - reactToStory failed";
                break;
            case 5:
                C24750yX.A0G(th, 0);
                str = GmX.A07;
                str2 = "GQL -  mark story read/seen failed";
                break;
            case 10:
                C24750yX.A0G(th, 0);
                str = "SearchServerWarmUp";
                str2 = "Messenger Search: on Warmup RealtimeSearch Ping Failure";
                break;
            case 11:
                C24750yX.A0G(th, 0);
                C18960nH.A0P(C34637Gcn.__redex_internal_original_name, "Failed to send message %s", th.getMessage());
                return;
        }
        C18960nH.A0H(str, str2, th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}

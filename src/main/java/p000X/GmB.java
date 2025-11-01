package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemClicked;
import com.facebook.messaging.analytics.ttrc.surface.search.event.OnSearchItemThreadKeyResolve;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GmB implements InterfaceC36295HMw {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ OnSearchItemClicked A02;
    public final /* synthetic */ GroupInviteLinkData A03;
    public final /* synthetic */ ThreadSummary A04;
    public final /* synthetic */ C30229EEa A05;
    public final /* synthetic */ C30246EEu A06;
    public final /* synthetic */ EnumC28021Bz A07;

    public GmB(OnSearchItemClicked onSearchItemClicked, GroupInviteLinkData groupInviteLinkData, ThreadSummary threadSummary, C30229EEa c30229EEa, C30246EEu c30246EEu, EnumC28021Bz enumC28021Bz, int i, int i2) {
        this.A05 = c30229EEa;
        this.A06 = c30246EEu;
        this.A02 = onSearchItemClicked;
        this.A04 = threadSummary;
        this.A00 = i;
        this.A01 = i2;
        this.A07 = enumC28021Bz;
        this.A03 = groupInviteLinkData;
    }

    @Override // p000X.InterfaceC36295HMw
    public void CZh(ThreadKey threadKey) {
        String str;
        C30229EEa c30229EEa = this.A05;
        C69593Gl c69593Gl = c30229EEa.A0K;
        if (c69593Gl != null) {
            if (threadKey == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String strA0g = C18O.A0g(threadKey);
            C64492w3 c64492w3 = c69593Gl.A00;
            c64492w3.A0A.A01 = true;
            C41321rL c41321rL = c64492w3.A0F;
            FbUserSession fbUserSession = c64492w3.A03;
            C24750yX.areEqual(strA0g, c41321rL.A02(fbUserSession) == null ? "" : String.valueOf(c41321rL.A02(fbUserSession)));
        }
        C30246EEu c30246EEu = this.A06;
        C51b c51b = c30246EEu.A08;
        if (c51b == C51b.A0V && (str = (String) c30246EEu.A08(EF0.A00)) != null) {
            ((C22833AsR) C272118f.A01(82512)).A04(Long.parseLong(str), "pymk_messenger_universal_search", null);
        }
        if (c51b == C51b.A0Q) {
            ((G8B) AbstractC272018e.A05(98605)).A00(C0RG.A00);
        }
        C32689FWt c32689FWt = (C32689FWt) c30246EEu.A07(C35402GrS.A00, threadKey);
        OnSearchItemClicked onSearchItemClicked = this.A02;
        OnSearchItemThreadKeyResolve onSearchItemThreadKeyResolve = new OnSearchItemThreadKeyResolve("search/item_click/thread_key_resolve");
        onSearchItemThreadKeyResolve.A00 = onSearchItemClicked;
        onSearchItemThreadKeyResolve.A01 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC875945w interfaceC875945w = C25W.A00;
        if (interfaceC875945w != null) {
            interfaceC875945w.Cjl(onSearchItemThreadKeyResolve);
        }
        ThreadSummary threadSummary = this.A04;
        if (threadSummary != null && threadSummary.A0i.A04 == -12) {
            c30229EEa.A1B.C6Y(threadSummary);
            return;
        }
        User user = (User) c30246EEu.A08(EFD.A00);
        String str2 = c30229EEa.A0f;
        if (str2 == null || str2.length() == 0) {
            C34206GCk c34206GCk = c30229EEa.A1E;
            if (c34206GCk.A03) {
                C41321rL c41321rLA0R = ECH.A0R(c30229EEa.A16);
                FbUserSession fbUserSession2 = c30229EEa.A05;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c41321rLA0R.A0E(fbUserSession2)) {
                    c34206GCk.A02 = true;
                }
            }
        }
        Go3 go3 = c30229EEa.A1B;
        String str3 = c30229EEa.A0f;
        String str4 = (str3 == null || str3.length() == 0) ? "null_state" : "search";
        if (c32689FWt == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        go3.Bxo(c32689FWt, this.A03, threadSummary, c51b, this.A07, user, str4, this.A00, this.A01);
    }
}

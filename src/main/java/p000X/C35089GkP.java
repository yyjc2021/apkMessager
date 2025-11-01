package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.GkP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35089GkP implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f1858$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C35089GkP(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f1858$t = i;
        this.A03 = obj;
        this.A05 = obj2;
        this.A00 = obj3;
        this.A02 = obj6;
        this.A01 = obj5;
        this.A04 = obj4;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) {
        ThreadParticipant threadParticipantA08;
        User userA0i = user;
        switch (this.f1858$t) {
            case 0:
                if (user != null) {
                    new C27551CxK((Context) this.A03, (FbUserSession) this.A05, null, FNA.A0D, EnumC32502FMu.A0J, new C28230DRc((C36624HaZ) this.A04, (InterfaceC44543KyP) this.A01), AbstractC33444Fpj.A00(user), null).A00(((LD7) ((AbstractC36523HXa) this.A00)).A02, (InterfaceC875145m) ((C03G) this.A02).element);
                    return;
                }
                return;
            case 1:
                if (user != null) {
                    ThreadSummary threadSummary = (ThreadSummary) this.A05;
                    if (threadSummary == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (!threadSummary.A0i.A1F() || threadSummary.A1B.size() != 2 || (threadParticipantA08 = ((C2NJ) AbstractC165617oR.A0o(this.A04)).A08(threadSummary)) == null) {
                        EVc eVc = (EVc) this.A02;
                        SetNicknameLiveDialogFragment setNicknameLiveDialogFragmentA00 = AbstractC33062FjJ.A00(threadSummary, user, null);
                        eVc.A03 = setNicknameLiveDialogFragmentA00;
                        C24750yX.A0F(setNicknameLiveDialogFragmentA00);
                        setNicknameLiveDialogFragmentA00.A0x((C0X0) this.A01, "set_nickname");
                        return;
                    }
                    UserKey userKey = threadParticipantA08.A05.A0G;
                    C2BR c2br = (C2BR) this.A03;
                    C24750yX.A0F(userKey);
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    Fragment fragment = (Fragment) this.A02;
                    C2BT c2btA00 = c2br.A00(fragment.requireContext(), fbUserSession, userKey);
                    Lifecycle lifecycle = fragment.getLifecycle();
                    C24750yX.A0C(lifecycle);
                    c2btA00.A00 = lifecycle;
                    c2btA00.A02(new C35085GkJ(0, fragment, threadSummary, this.A01, userA0i));
                    return;
                }
                return;
            default:
                if (user == null) {
                    userA0i = AbstractC22355AkG.A0i(AbstractC22352AkD.A0g(), ((UserKey) this.A05).f3830id);
                }
                C273418w.A0J((C273418w) this.A03, ED8.A00(this.A01, this.A00, 20), ((C112695Px) AbstractC165617oR.A0o(this.A04)).A04((FbUserSession) this.A02, userA0i, false));
                return;
        }
    }
}

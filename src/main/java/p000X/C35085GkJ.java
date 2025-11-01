package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.threadsettings.nicknames.SetNicknameLiveDialogFragment;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* renamed from: X.GkJ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35085GkJ implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f1856$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C35085GkJ(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f1856$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
        this.A03 = obj4;
    }

    @Override // p000X.InterfaceC75793dd
    public void CQL(User user) throws NumberFormatException {
        switch (this.f1856$t) {
            case 0:
                if (user != null) {
                    EVc eVc = (EVc) this.A01;
                    SetNicknameLiveDialogFragment setNicknameLiveDialogFragmentA00 = AbstractC33062FjJ.A00((ThreadSummary) this.A02, (User) this.A03, user);
                    eVc.A03 = setNicknameLiveDialogFragmentA00;
                    C24750yX.A0F(setNicknameLiveDialogFragmentA00);
                    setNicknameLiveDialogFragmentA00.A0x((C0X0) this.A00, "set_nickname");
                    return;
                }
                return;
            case 1:
                if (user != null) {
                    C27795D4p c27795D4p = C27795D4p.A00;
                    B3j b3j = (B3j) this.A03;
                    Context contextRequireContext = b3j.requireContext();
                    FbUserSession fbUserSession = b3j.A00;
                    if (fbUserSession == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    c27795D4p.A01(contextRequireContext, (View) this.A01, b3j.getParentFragmentManager(), fbUserSession, (ThreadSummary) this.A02, user);
                    return;
                }
                return;
            default:
                if (user != null) {
                    C34424GQq c34424GQq = (C34424GQq) C273318u.A05((Context) this.A01, 99573);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                    FNA fna = FNA.A0C;
                    AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) this.A00;
                    c34424GQq.A06(((LD7) abstractC36523HXa).A02, fbUserSession2, (ThreadSummary) this.A03, fna, abstractC36523HXa.A02.A01, user, true);
                    return;
                }
                return;
        }
    }
}

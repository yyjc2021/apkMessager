package p000X;

import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class GvV implements InterfaceC36350HPb {
    public final /* synthetic */ C135646Xp A00;

    public GvV(C135646Xp c135646Xp) {
        this.A00 = c135646Xp;
    }

    @Override // p000X.InterfaceC36350HPb
    public void onFailure(Throwable th) {
        String str;
        Long lA0g;
        C135646Xp c135646Xp = this.A00;
        User user = c135646Xp.A02;
        C135646Xp.A00(c135646Xp).A02("failure", c135646Xp.A03, "block", c135646Xp.A0I, (user == null || (str = user.A17) == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? -1L : lA0g.longValue());
    }

    @Override // p000X.InterfaceC36350HPb
    public void onSuccess() {
        String str;
        Long lA0g;
        C135646Xp c135646Xp = this.A00;
        User user = c135646Xp.A02;
        long jLongValue = (user == null || (str = user.A17) == null || (lA0g = AbstractC18180ln.A0g(str)) == null) ? -1L : lA0g.longValue();
        C135646Xp.A01(AbstractC93754aD.A0M(c135646Xp.A09), c135646Xp, "BLOCKED");
        C135646Xp.A00(c135646Xp).A02("success", c135646Xp.A03, "block", c135646Xp.A0I, jLongValue);
    }
}

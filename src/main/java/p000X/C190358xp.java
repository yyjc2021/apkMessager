package p000X;

import com.facebook.user.model.User;

/* renamed from: X.8xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190358xp implements C4LW {

    /* renamed from: $t */
    public final int f578$t;

    public C190358xp(int i) {
        this.f578$t = i;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f578$t) {
            case 5:
                C24750yX.A0G(th, 0);
                C18960nH.A0H(AbstractC93724aA.A00(268), "amendAck Exception", th);
                break;
            case 6:
                C24750yX.A0G(th, 0);
                C17000jT.A04(Thread.currentThread(), th);
                break;
        }
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        switch (this.f578$t) {
            case 3:
                AbstractC171517zU.A01 = (User) obj;
                break;
            case 5:
                String.valueOf(obj);
                break;
        }
    }
}

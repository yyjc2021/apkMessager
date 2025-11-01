package p000X;

import com.facebook.messaging.lockchat.AuthLockChatActivity;

/* loaded from: classes9.dex */
public final class LK4 extends AbstractC57294Skh {
    public final /* synthetic */ InterfaceC50418ORt A00;
    public final /* synthetic */ C34300GHe A01;

    public LK4(InterfaceC50418ORt interfaceC50418ORt, C34300GHe c34300GHe) {
        this.A00 = interfaceC50418ORt;
        this.A01 = c34300GHe;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0057  */
    @Override // p000X.AbstractC57294Skh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(int i, CharSequence charSequence) throws Throwable {
        boolean z;
        String str;
        C24750yX.A0G(charSequence, 1);
        if (i != 10) {
            if (i != 7 && i != 13) {
                return;
            }
            C48701NLn c48701NLn = this.A01.A00;
            if (c48701NLn != null) {
                c48701NLn.A01();
            }
        }
        InterfaceC50418ORt interfaceC50418ORt = this.A00;
        String string = charSequence.toString();
        AuthLockChatActivity authLockChatActivity = (AuthLockChatActivity) interfaceC50418ORt;
        C24750yX.A0G(string, 1);
        C18960nH.A0E("AuthLockChatActivity", AbstractC10760Rg.A0D(i, string));
        if (i == 10) {
            authLockChatActivity.finish();
            return;
        }
        if (authLockChatActivity.A01 == null) {
            str = "authenticator";
        } else {
            if (authLockChatActivity.A00 != null) {
                Integer num = authLockChatActivity.A02;
                if (num != null) {
                    z = num.intValue() == 1;
                }
                C34300GHe.A00(authLockChatActivity, z);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC57294Skh
    public void A02(C57118Sel c57118Sel) {
        AuthLockChatActivity authLockChatActivity = (AuthLockChatActivity) this.A00;
        AuthLockChatActivity.A1B(authLockChatActivity, authLockChatActivity.A02);
        AuthLockChatActivity.A1A(authLockChatActivity);
        AbstractC44814L6t.A1B(authLockChatActivity);
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;

/* loaded from: classes6.dex */
public final class BRQ extends C0JW {
    public final int A00;
    public final EnumC131656Hr A01;
    public final EnumC56827SXp A02;
    public final ThreadKey A03;
    public final NavigationTrigger A04;
    public final EnumC53342Zk A05;
    public final User A06;
    public final C0K4 A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final Context A0B;
    public final FbUserSession A0C;

    public BRQ(Context context, EnumC131656Hr enumC131656Hr, EnumC56827SXp enumC56827SXp, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, EnumC53342Zk enumC53342Zk, User user, int i, boolean z, boolean z2, boolean z3) {
        AbstractC93764aE.A0k(2, context, navigationTrigger, user);
        C24750yX.A0G(enumC131656Hr, 10);
        this.A0C = fbUserSession;
        this.A0B = context;
        this.A04 = navigationTrigger;
        this.A06 = user;
        this.A09 = z;
        this.A03 = threadKey;
        this.A05 = enumC53342Zk;
        this.A08 = z2;
        this.A00 = i;
        this.A01 = enumC131656Hr;
        this.A02 = enumC56827SXp;
        this.A0A = z3;
        this.A07 = AnonymousClass016.A01(C29681Dwa.A01(this, 21));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BRQ) {
                BRQ brq = (BRQ) obj;
                if (!C24750yX.areEqual(this.A0C, brq.A0C) || !C24750yX.areEqual(this.A0B, brq.A0B) || !C24750yX.areEqual(this.A04, brq.A04) || !C24750yX.areEqual(this.A06, brq.A06) || this.A09 != brq.A09 || !C24750yX.areEqual(this.A03, brq.A03) || this.A05 != brq.A05 || this.A08 != brq.A08 || this.A00 != brq.A00 || this.A01 != brq.A01 || this.A02 != brq.A02 || this.A0A != brq.A0A) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((AnonymousClass002.A03(this.A01, (AbstractC56782gY.A01(AnonymousClass002.A03(this.A05, (AbstractC56782gY.A01(AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A0B, C18N.A06(this.A0C)))), this.A09) + AnonymousClass001.A00(this.A03)) * 31), this.A08) + this.A00) * 31) + AbstractC93734aB.A02(this.A02)) * 31, this.A0A);
    }
}

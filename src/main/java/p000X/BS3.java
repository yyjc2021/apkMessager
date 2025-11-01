package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class BS3 extends C0JW {
    public final int A00;
    public final Context A01;
    public final EnumC131656Hr A02;
    public final EnumC56827SXp A03;
    public final P1N A04;
    public final ThreadKey A05;
    public final NavigationTrigger A06;
    public final User A07;
    public final EnumC51172Oe A08;
    public final boolean A09;
    public final boolean A0A;
    public final C0K4 A0B;

    public BS3(Context context, EnumC131656Hr enumC131656Hr, EnumC56827SXp enumC56827SXp, P1N p1n, ThreadKey threadKey, NavigationTrigger navigationTrigger, User user, EnumC51172Oe enumC51172Oe, int i, boolean z, boolean z2) {
        C18O.A1M(enumC131656Hr, 2, user);
        AbstractC22360AkL.A1P(enumC51172Oe, navigationTrigger);
        this.A01 = context;
        this.A02 = enumC131656Hr;
        this.A03 = enumC56827SXp;
        this.A07 = user;
        this.A05 = threadKey;
        this.A08 = enumC51172Oe;
        this.A06 = navigationTrigger;
        this.A0A = z;
        this.A09 = z2;
        this.A00 = i;
        this.A04 = p1n;
        this.A0B = AnonymousClass016.A01(C29681Dwa.A01(this, 20));
    }

    @NeverInline
    public static long A00(BS3 bs3) {
        String str = bs3.A07.A17;
        C24750yX.A0C(str);
        return Long.parseLong(str);
    }

    @NeverInline
    public final EnumC53342Zk A01() {
        int iOrdinal = this.A08.ordinal();
        return iOrdinal != 15 ? iOrdinal != 0 ? EnumC53342Zk.A03 : EnumC53342Zk.A0G : EnumC53342Zk.A0H;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BS3) {
                BS3 bs3 = (BS3) obj;
                if (!C24750yX.areEqual(this.A01, bs3.A01) || this.A02 != bs3.A02 || this.A03 != bs3.A03 || !C24750yX.areEqual(this.A07, bs3.A07) || !C24750yX.areEqual(this.A05, bs3.A05) || this.A08 != bs3.A08 || !C24750yX.areEqual(this.A06, bs3.A06) || this.A0A != bs3.A0A || this.A09 != bs3.A09 || this.A00 != bs3.A00 || !C24750yX.areEqual(this.A04, bs3.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AbstractC56782gY.A01(AnonymousClass002.A03(this.A06, AnonymousClass002.A03(this.A08, (AnonymousClass002.A03(this.A07, (AnonymousClass002.A03(this.A02, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A05)) * 31)), this.A0A), this.A09) + this.A00) * 31) + AbstractC93734aB.A02(this.A04);
    }
}

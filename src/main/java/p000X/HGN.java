package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGN implements Callable {

    /* renamed from: $t */
    public final int f2065$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public HGN(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2065$t = i;
        this.A00 = obj4;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A04 = str;
        this.A01 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        ImmutableList immutableListM410of;
        String strA0f;
        switch (this.f2065$t) {
            case 0:
                C32880Fdu c32880Fdu = (C32880Fdu) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                ImmutableList immutableList = (ImmutableList) this.A03;
                ImmutableCollection immutableCollection = (ImmutableCollection) this.A02;
                String str = this.A04;
                ImmutableList.Builder builder = ImmutableList.builder();
                if (str != null) {
                    C34968GiM c34968GiM = new C34968GiM();
                    c34968GiM.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) c34968GiM);
                }
                for (int i = 0; i < immutableList.size(); i++) {
                    User user = (User) immutableList.get(i);
                    builder.add((Object) c32880Fdu.A00(fbUserSession, EnumC32537FOn.A0P, user, null, GDZ.A00(user, immutableCollection), true));
                }
                return builder.build();
            case 1:
                C1738589w c1738589w = (C1738589w) this.A00;
                String str2 = c1738589w.A06;
                if (str2 != null && str2.equals("FILE") && ((GLG) c1738589w.A00.get()).A02()) {
                    c1738589w.A04.A03((ThreadKey) this.A03);
                }
                String str3 = c1738589w.A06;
                if (str3 != null && str3.equals(AbstractC22351AkC.A00(43)) && C18N.A1X(C1CO.A08(), 36322121810463313L)) {
                    c1738589w.A04.A03((ThreadKey) this.A03);
                }
                C1738689x c1738689x = c1738589w.A04;
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                ThreadKey threadKey = (ThreadKey) this.A03;
                String str4 = this.A04;
                String str5 = c1738589w.A06;
                Object obj = this.A01;
                C24750yX.A0G(fbUserSession2, 0);
                C35934H7y c35934H7y = new C35934H7y(C1738689x.A00(c1738689x), c1738689x, threadKey, obj, fbUserSession2, str5, 0);
                C64352vo c64352voA00 = C64352vo.A00(82);
                c64352voA00.A08("thread_id", C18O.A0g(threadKey));
                c64352voA00.A08("fbid", str4);
                C84793wt c84793wtA01 = C1738689x.A01(c64352voA00, threadKey, c1738689x);
                AbstractC93734aB.A1N(c84793wtA01, 3859739090723409L);
                return C2AA.A00(c35934H7y, ECG.A0A(fbUserSession2, c84793wtA01), C1E5.A01);
            default:
                C32807FcR c32807FcR = (C32807FcR) this.A03;
                C118305hR c118305hR = (C118305hR) C273418w.A0D(c32807FcR.A06);
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                C472926b c472926b = (C472926b) C273418w.A0D(c32807FcR.A05);
                ImmutableCollection immutableCollection2 = (ImmutableCollection) this.A02;
                C473126d c473126dA00 = c472926b.A00("invited_users");
                c473126dA00.A06 = UserKey.A03(immutableCollection2);
                ImmutableList immutableListA00 = c118305hR.A00(fbUserSession3, c473126dA00);
                FyN fyN = (FyN) C273418w.A0D(c32807FcR.A04);
                EnumC36231hP enumC36231hP = EnumC36231hP.A0L;
                C24750yX.A0G(immutableListA00, 1);
                AnonymousClass649 anonymousClass649 = (AnonymousClass649) AbstractC272018e.A05(49319);
                C273418w.A0G(fyN.A00);
                C36171hI c36171hIA00 = AnonymousClass649.A00(fbUserSession3, AbstractC48232An.A00, anonymousClass649, enumC36231hP, null, immutableListA00);
                ImmutableList immutableList2 = c36171hIA00.A00;
                C24750yX.A0B(immutableList2);
                ImmutableList immutableList3 = c36171hIA00.A01;
                C24750yX.A0B(immutableList3);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                String str6 = this.A04;
                FOT fot = (FOT) this.A01;
                if (immutableList2.isEmpty() || immutableList3.isEmpty() || immutableList2.size() != immutableList3.size()) {
                    immutableListM410of = ImmutableList.m410of();
                } else {
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    C273418w c273418wA01 = AbstractC29061Hl.A01(c32807FcR.A02.A00.A00, fbUserSession3, 65744);
                    if (C24750yX.areEqual(((FbUserSessionImpl) fbUserSession3).A00, str6)) {
                        strA0f = ((Context) c32807FcR.A01.get()).getString(2132032727);
                    } else {
                        User userA0f = ECI.A0f((C48332Ba) C273418w.A0D(c273418wA01), str6);
                        strA0f = userA0f != null ? C18O.A0f((Context) c32807FcR.A01.get(), userA0f.A0a.firstName, 2132032726) : null;
                    }
                    int size = immutableList2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        User user2 = (User) immutableList2.get(i2);
                        C24750yX.A0F(user2);
                        ThreadKey threadKeyA02 = ECH.A0N(c32807FcR.A07).A02(AbstractC22358AkJ.A0B(user2));
                        if (threadKeyA02 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        String str7 = ((RankingLoggingItem) immutableList3.get(i2)).A03;
                        EL0 el0 = EL0.A11;
                        C51b c51b = C51b.A0T;
                        GsP gsP = new GsP();
                        gsP.A06 = user2;
                        gsP.A02 = threadKeyA02;
                        gsP.A01 = fot;
                        gsP.A07 = str7;
                        gsP.A08 = strA0f;
                        gsP.A09 = "invited_users";
                        gsP.A00 = 0.0f;
                        gsP.A05 = el0;
                        gsP.A04 = c51b;
                        gsP.A03 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builder2.add((Object) gsP);
                    }
                    immutableListM410of = builder2.build();
                }
                C24750yX.A0C(immutableListM410of);
                return immutableListM410of;
        }
    }
}

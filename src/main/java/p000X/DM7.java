package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.polling.plugins.core.voterslistdataprovider.PollVotersListDataProviderImplementation;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class DM7 implements U9W {

    /* renamed from: $t */
    public final int f1247$t;
    public final Object A00;

    public DM7(Object obj, int i) {
        this.f1247$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U9W
    public void CXo(C2C1 c2c1) throws Resources.NotFoundException {
        String str;
        switch (this.f1247$t) {
            case 0:
                PollVotersListDataProviderImplementation pollVotersListDataProviderImplementation = (PollVotersListDataProviderImplementation) this.A00;
                C27463CvX c27463CvX = pollVotersListDataProviderImplementation.A04;
                FbUserSession fbUserSession = pollVotersListDataProviderImplementation.A01;
                ImmutableList immutableList = c2c1.A02;
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator<E> it = immutableList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    User user = (User) next;
                    if (user != null) {
                        Resources resourcesA0F = C18N.A0F(pollVotersListDataProviderImplementation.A00);
                        String strA0z = AbstractC22353AkE.A0z(user);
                        if (strA0z == null || strA0z.length() == 0) {
                            strA0z = AbstractC93744aC.A0k(resourcesA0F, 2132026132);
                        }
                        C27628Cyu c27628Cyu = (C27628Cyu) AbstractC29061Hl.A06(fbUserSession, 69553);
                        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                        c1083656wA0c.A00 = i;
                        c1083656wA0c.A08 = c27628Cyu.A03(user);
                        c1083656wA0c.A08(strA0z);
                        if (user.A0X != C1CR.A05 || (str = user.A1S) == null || str.equals(strA0z)) {
                            str = null;
                        }
                        c1083656wA0c.A07(str);
                        c1083656wA0c.A05(pollVotersListDataProviderImplementation.A05);
                        AbstractC22354AkF.A1V(c1083656wA0c, builder);
                    }
                    i = i2;
                }
                c27463CvX.A00(C1C4.A01(builder));
                return;
            case 1:
                C4GG c4ggA0e = C18N.A0e(c2c1.A02);
                while (c4ggA0e.hasNext()) {
                    User userA0Z = C18N.A0Z(c4ggA0e);
                    Map map = (Map) this.A00;
                    UserKey userKey = userA0Z.A0n;
                    if (!map.containsKey(userKey)) {
                        Name name = userA0Z.A0a;
                        if (name == null) {
                            throw AnonymousClass001.A0O();
                        }
                        map.put(userKey, name);
                    }
                }
                return;
            default:
                ((InterfaceC89104Dm) this.A00).CsZ(E2L.A00, c2c1.A02);
                return;
        }
    }

    @Override // p000X.U9W
    public void onFailure(Throwable th) {
        switch (this.f1247$t) {
            case 0:
                C24750yX.A0G(th, 0);
                C18960nH.A0J(C23365B5l.__redex_internal_original_name, "Failed to fetch users", th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A09("SafetyWarningContentHelper", "Failed to fetch users", th);
                break;
            default:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A06("CastToFriendsRepository", "Failed to fetch users", th);
                ((InterfaceC89104Dm) this.A00).CsZ(E2K.A00, C17700kr.A00);
                break;
        }
    }
}

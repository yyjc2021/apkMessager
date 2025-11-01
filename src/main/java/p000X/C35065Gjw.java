package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.model.threads.ThreadJoinRequest;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Gjw */
/* loaded from: classes7.dex */
public final class C35065Gjw implements U9U {

    /* renamed from: $t */
    public final int f1848$t;
    public final Object A00;

    public C35065Gjw(Object obj, int i) {
        this.f1848$t = i;
        this.A00 = obj;
    }

    @Override // p000X.U9U
    public void onFailure(Throwable th) {
        String str;
        String str2;
        switch (this.f1848$t) {
            case 0:
                str = "ThreadMediatorLiveData";
                str2 = "User repository failed to fetch users";
                break;
            case 1:
                C0NH c0nh = ((F0B) this.A00).A04;
                if (c0nh != null) {
                    c0nh.DBI("all_contacts_fragment", "Fetching users from repository failed");
                    return;
                }
                return;
            case 2:
                EWI ewi = (EWI) this.A00;
                if (C2TH.A04(ewi.A0C)) {
                    AnonymousClass066.A00(ewi.A01);
                    if (C18N.A1X(C1CO.A08(), 36318990779824920L)) {
                        ECJ.A18(ewi);
                    }
                }
                C18960nH.A0I(EWI.__redex_internal_original_name, "Failed to fetch inviter names", th);
                return;
            case 3:
                str = "AdditionalActionsComponentHandler";
                str2 = "User repository failed to fetch user";
                break;
            case 4:
                C18960nH.A0F("FRXFragmentLauncher", "User repository failed to fetch users");
                ((InterfaceC36286HMm) this.A00).onResult(null);
                return;
            case 5:
                ((HP5) this.A00).C4R();
                return;
            case 6:
                C4Q.A00((C4Q) this.A00, null);
                return;
            default:
                return;
        }
        C18960nH.A0F(str, str2);
    }

    @Override // p000X.U9U
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        int i;
        int i2;
        HashSet hashSet;
        HashSet hashSet2;
        switch (this.f1848$t) {
            case 0:
                ImmutableList immutableList = (ImmutableList) obj;
                C24750yX.A0G(immutableList, 0);
                C23112AxO c23112AxO = (C23112AxO) this.A00;
                c23112AxO.A02 = immutableList;
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    User userA0Z = C18N.A0Z(it);
                    C23112AxO.A01(c23112AxO, new UserDataModel(userA0Z, userA0Z != null ? "SUCCESS" : "DATA_NOT_EXIST"));
                }
                C23112AxO.A00(c23112AxO);
                return;
            case 1:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                C24750yX.A0G(immutableCollection, 0);
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                boolean z = false;
                while (c4ggA0e.hasNext()) {
                    User userA0Z2 = C18N.A0Z(c4ggA0e);
                    String str = userA0Z2.A17;
                    C2MA c2maA02 = userA0Z2.A02();
                    C2MA c2ma = C2MA.NOT_BLOCKED;
                    Object obj2 = this.A00;
                    if (c2maA02 != c2ma) {
                        F0B f0b = (F0B) obj2;
                        HashSet hashSet3 = f0b.A0L;
                        if (hashSet3 == null || hashSet3.isEmpty() || ((hashSet = f0b.A0L) != null && !hashSet.contains(str))) {
                            HashSet hashSet4 = f0b.A0L;
                            if (hashSet4 != null) {
                                hashSet4.add(str);
                            }
                            z = true;
                        }
                    } else {
                        F0B f0b2 = (F0B) obj2;
                        HashSet hashSet5 = f0b2.A0L;
                        if (hashSet5 == null || hashSet5.isEmpty() || ((hashSet2 = f0b2.A0L) != null && !hashSet2.contains(str))) {
                            HashSet hashSet6 = f0b2.A0L;
                            if (hashSet6 != null) {
                                hashSet6.remove(str);
                            }
                            z = true;
                        }
                    }
                }
                if (z) {
                    F0B.A02((F0B) this.A00);
                    return;
                }
                return;
            case 2:
                Map map = (Map) obj;
                EWI ewi = (EWI) this.A00;
                ThreadSummary threadSummary = ewi.A0C;
                Preconditions.checkNotNull(threadSummary);
                ImmutableList immutableList2 = threadSummary.Aqk().A06.A02.A00;
                Map map2 = ewi.A0W;
                map2.clear();
                C4GG it2 = immutableList2.iterator();
                while (it2.hasNext()) {
                    ThreadJoinRequest threadJoinRequest = (ThreadJoinRequest) it2.next();
                    UserKey userKey = threadJoinRequest.A02;
                    if (userKey != null && ((i = threadJoinRequest.A00) == 0 || i == 1)) {
                        String strA0c = AnonymousClass001.A0c(userKey, map);
                        if (AbstractC29281Ij.A09(strA0c)) {
                            ECJ.A18(ewi);
                            return;
                        }
                        int i3 = threadJoinRequest.A00;
                        if (i3 == 0) {
                            i2 = 2132023397;
                        } else if (i3 == 1) {
                            i2 = 2132023399;
                        }
                        String strA0q = AbstractC22356AkH.A0q(ewi, strA0c, i2);
                        if (strA0q != null) {
                            map2.put(threadJoinRequest.A03, strA0q);
                        }
                    }
                }
                ECJ.A18(ewi);
                return;
            case 3:
                User user = (User) obj;
                C24750yX.A0G(user, 0);
                C34445GSt.A06((C34445GSt) this.A00, user);
                return;
            case 4:
                C24750yX.A0G(obj, 0);
                ((InterfaceC36286HMm) this.A00).onResult(obj);
                return;
            case 5:
                ImmutableList immutableList3 = (ImmutableList) obj;
                C24750yX.A0G(immutableList3, 0);
                ((HP5) this.A00).CZp(immutableList3);
                return;
            case 6:
                User user2 = (User) obj;
                C24750yX.A0G(user2, 0);
                C4Q.A00((C4Q) this.A00, user2);
                return;
            case 7:
                User user3 = (User) obj;
                C24750yX.A0G(user3, 0);
                C32947Ffn c32947Ffn = (C32947Ffn) this.A00;
                AbstractC272018e.A05(82146);
                FbUserSession fbUserSession = c32947Ffn.A01;
                C24750yX.A0G(fbUserSession, 1);
                if (!user3.A0r.A00(66)) {
                    if (!((FbSharedPreferences) C272118f.A01(65663)).Ac7(AbstractC22356AkH.A0a(C28061Ce.A01, AbstractC28041Cc.A0B.A06("restrict/").A06("restrict_nux_shown"), fbUserSession), false)) {
                        EVV evv = c32947Ffn.A07;
                        if (evv != null) {
                            evv.A06.getValue();
                            GGI.A00(evv.requireView(), new C35605Gvg(evv, user3, 1), user3);
                            return;
                        }
                        return;
                    }
                }
                c32947Ffn.A00(user3);
                EVV evv2 = c32947Ffn.A07;
                if (evv2 != null) {
                    evv2.A1X();
                    return;
                }
                return;
            default:
                return;
        }
    }
}

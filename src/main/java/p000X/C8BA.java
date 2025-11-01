package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.8BA */
/* loaded from: classes5.dex */
public final class C8BA {
    public C48147Mug A00;
    public String A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;

    public C8BA(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A06 = C273318u.A00(69335);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = C273318u.A01(contextA00, 66827);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A03 = C273318u.A01(contextA002, 68616);
        this.A05 = C273318u.A00(131615);
        this.A07 = C273518x.A00(3);
    }

    public static final boolean A00(FbUserSession fbUserSession, ThreadKey threadKey, C8BA c8ba) {
        if (!threadKey.A1F()) {
            return false;
        }
        C0M4 c0m4 = c8ba.A05.A00;
        C118945is c118945is = (C118945is) c0m4.get();
        String strA0z = threadKey.A0z();
        C24750yX.A0C(strA0z);
        if (!c118945is.A01(fbUserSession, strA0z, 0)) {
            C118945is c118945is2 = (C118945is) c0m4.get();
            String strA0z2 = threadKey.A0z();
            C24750yX.A0C(strA0z2);
            if (!c118945is2.A01(fbUserSession, strA0z2, 1)) {
                C118945is c118945is3 = (C118945is) c0m4.get();
                String strA0z3 = threadKey.A0z();
                C24750yX.A0C(strA0z3);
                if (!c118945is3.A01(fbUserSession, strA0z3, 2)) {
                    C118945is c118945is4 = (C118945is) c0m4.get();
                    String strA0z4 = threadKey.A0z();
                    C24750yX.A0C(strA0z4);
                    if (!c118945is4.A01(fbUserSession, strA0z4, 3)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean A01(ThreadKey threadKey, List list) {
        C78353kW c78353kW;
        String str;
        if (threadKey == null) {
            c78353kW = C78343kV.A03;
            str = "Continuing call flow because ThreadKey is null";
        } else if (threadKey.A15()) {
            c78353kW = C78343kV.A03;
            str = "Continuing call flow because ThreadKey type is invalid";
        } else {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            final LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            C1915490r c1915490r = (C1915490r) this.A03.A00.get();
            final Set setA0x = AbstractC12100Xa.A0x(C18O.A0w(AbstractC93754aD.A0q(C273418w.A0B(c1915490r.A00), C1915490r.A00(c1915490r)), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0));
            C114305Yu c114305Yu = (C114305Yu) this.A04.A00.get();
            ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new UserKey(EnumC27841Bf.FACEBOOK, (String) it.next()));
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
            C24750yX.A0C(immutableListCopyOf);
            c114305Yu.A00(immutableListCopyOf).A01(new U9W() { // from class: X.90s
                @Override // p000X.U9W
                public void CXo(C2C1 c2c1) {
                    C4GG c4ggA0e = C18N.A0e(c2c1.A02);
                    while (c4ggA0e.hasNext()) {
                        User user = (User) c4ggA0e.next();
                        Set set = setA0x;
                        String str2 = user.A17;
                        if (!set.contains(str2)) {
                            if (user.A0r.A00(71)) {
                                Set set2 = linkedHashSet;
                                C24750yX.A0C(str2);
                                set2.add(str2);
                            }
                            if (!user.A1h) {
                                Set set3 = linkedHashSet2;
                                C24750yX.A0C(str2);
                                set3.add(str2);
                            }
                        }
                    }
                }

                @Override // p000X.U9W
                public void onFailure(Throwable th) {
                    AbstractC165617oR.A0W(th).A09("JoinerTransparencyController", "Failed to fetch user", th);
                }
            });
            if (!linkedHashSet.isEmpty() && !linkedHashSet2.isEmpty()) {
                if (!threadKey.A1C()) {
                    return true;
                }
                C273418w.A0G(this.A06);
                C1BN.A0A();
                return C18N.A1X(C1CO.A08(), 36318286405252821L);
            }
            c78353kW = C78343kV.A03;
            str = "Continuing call flow because no participants should be included in safety notice";
        }
        c78353kW.A05("JoinerTransparencyController", str, new Object[0]);
        return false;
    }
}

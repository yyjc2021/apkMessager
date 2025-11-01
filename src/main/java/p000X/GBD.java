package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.navigation.tabbar.state.NavigationConfig;
import com.facebook.navigation.tabbar.state.TabTag;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GBD {
    public FbUserSession A00;
    public C0M4 A01;
    public C273418w A02;
    public C273418w A03;
    public NavigationConfig A04;
    public ImmutableList A05;
    public ArrayList A06;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(GBD gbd) {
        NavigationConfig navigationConfig;
        NavigationConfig navigationConfig2;
        ImmutableList immutableList;
        C48c c48cA0A;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        synchronized (gbd) {
            navigationConfig = gbd.A04;
            if (navigationConfig == null || C273418w.A0K(gbd.A03)) {
                navigationConfig = (NavigationConfig) AbstractC272018e.A05(99105);
                if (((FbUserSessionImpl) gbd.A00).A04) {
                    C273418w.A06(gbd.A02).DBI("tabs", "NavigationConfig accessed with no user ID available.");
                } else {
                    gbd.A04 = navigationConfig;
                    if (navigationConfig != null) {
                        C0M4 c0m4 = gbd.A01;
                        if (c0m4.get() != null && (navigationConfig2 = gbd.A04) != null && (immutableList = navigationConfig2.A01) != null) {
                            HashSet hashSetA0x = AnonymousClass001.A0x();
                            C4GG c4ggA0e = C18N.A0e(immutableList);
                            while (c4ggA0e.hasNext()) {
                                hashSetA0x.add(String.valueOf(((TabTag) c4ggA0e.next()).A05));
                            }
                            ImmutableSet immutableSetA08 = ImmutableSet.A08(((C34086G4a) c0m4.get()).A03);
                            C24750yX.A0C(immutableSetA08);
                            Iterator<E> it = immutableSetA08.iterator();
                            while (it.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                if (!hashSetA0x.contains(strA0h)) {
                                    C34086G4a c34086G4a = (C34086G4a) c0m4.get();
                                    long j = Long.parseLong(strA0h);
                                    synchronized (c34086G4a) {
                                        FbUserSession fbUserSession = c34086G4a.A00;
                                        if (!((FbUserSessionImpl) fbUserSession).A04) {
                                            c34086G4a.A03.remove(String.valueOf(j));
                                            Set set = c34086G4a.A03;
                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                            Iterator it2 = set.iterator();
                                            boolean z = true;
                                            while (it2.hasNext()) {
                                                String strA0h2 = AnonymousClass001.A0h(it2);
                                                if (z) {
                                                    sbA0k.append(strA0h2);
                                                    z = false;
                                                } else {
                                                    sbA0k.append(AbstractC10760Rg.A0N(strA0h2, ','));
                                                }
                                            }
                                            String strA03 = C24750yX.A03(sbA0k);
                                            if (strA03.length() == 0) {
                                                c48cA0A = C273418w.A0A(c34086G4a.A02);
                                                c48cA0A.Co4(C18O.A0K(AbstractC48516N8h.A00(((FbUserSessionImpl) fbUserSession).A00), "hidden_tab"));
                                            } else {
                                                c48cA0A = C273418w.A0A(c34086G4a.A02);
                                                c48cA0A.CkF(C18O.A0K(AbstractC48516N8h.A00(((FbUserSessionImpl) fbUserSession).A00), "hidden_tab"), strA03);
                                            }
                                            c48cA0A.commit();
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        ImmutableList immutableList2 = navigationConfig.A01;
        if (immutableList2 != null) {
            int size = immutableList2.size();
            for (int i = 0; i < size; i++) {
                TabTag tabTag = (TabTag) immutableList2.get(i);
                if (!((C34086G4a) gbd.A01.get()).A03.contains(String.valueOf(tabTag.A05))) {
                    builderA0x.add((Object) tabTag);
                }
            }
        }
        synchronized (gbd) {
            gbd.A05 = builderA0x.build();
        }
    }

    public final TabTag A01(long j) {
        ImmutableList immutableList;
        synchronized (this) {
            if (this.A05.isEmpty()) {
                A00(this);
            }
            immutableList = this.A05;
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            TabTag tabTag = (TabTag) c4ggA0e.next();
            if (tabTag.A05 == j) {
                return tabTag;
            }
        }
        return null;
    }
}

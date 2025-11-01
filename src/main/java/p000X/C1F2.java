package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.inject.FbInjector;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/* renamed from: X.1F2 */
/* loaded from: classes2.dex */
public final class C1F2 {
    public static final C1F3 A0C = new C1F3();
    public C1JN A00;
    public C29581Jz A01;
    public final C1F9 A02;
    public final C1F1 A03;
    public final C28501Ey A04;
    public final InterfaceC056402f A05;
    public final Map A06;
    public final boolean A07;
    public final boolean A08;
    public final C0M4 A09;
    public final Random A0A;
    public volatile String A0B;

    public C1F2(C1F1 c1f1, C28501Ey c28501Ey, InterfaceC056402f interfaceC056402f, C0M4 c0m4, Random random, Set set, boolean z) {
        C24750yX.A0G(random, 2);
        C24750yX.A0G(interfaceC056402f, 3);
        C24750yX.A0G(c28501Ey, 5);
        this.A09 = c0m4;
        this.A0A = random;
        this.A05 = interfaceC056402f;
        this.A03 = c1f1;
        this.A04 = c28501Ey;
        this.A02 = new C1F9(this, c1f1, interfaceC056402f);
        this.A06 = new HashMap();
        for (Object obj : set) {
            this.A06.put(new String[]{"perf"}[0], obj);
        }
        this.A07 = z;
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        this.A08 = C16320gt.A01(contextA00).A7x;
    }

    public final void A00(String str, String str2, String str3) {
        boolean zA0V = C24750yX.A0V(str, str2);
        C06F c06fAQD = this.A05.AQD();
        c06fAQD.A06();
        try {
            AbstractC38141kx abstractC38141kxA0F = ((C47P) this.A09.get()).A0F(str2);
            C24750yX.A0F(abstractC38141kxA0F);
            if (abstractC38141kxA0F.A0U()) {
                HashSet hashSet = new HashSet(abstractC38141kxA0F.A08());
                Iterator it = abstractC38141kxA0F.iterator();
                C24750yX.A0C(it);
                while (it.hasNext()) {
                    hashSet.add(((AbstractC38141kx) it.next()).A0L());
                }
                c06fAQD.A0B("__fs_policy_blacklisted_events__", hashSet);
                if (this.A08) {
                    C1F1 c1f1 = this.A03;
                    ((AbstractC63022tC) c1f1).A00 = c1f1.A00.getStringSet("__fs_policy_blacklisted_events__", Collections.emptySet());
                }
            } else {
                Iterator itA0Q = abstractC38141kxA0F.A0Q();
                while (itA0Q.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA0Q);
                    if (C24750yX.areEqual(entryA13.getKey(), "blacklist")) {
                        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) entryA13.getValue();
                        if (abstractC38141kx != null && abstractC38141kx.A0U() == zA0V) {
                            HashSet hashSet2 = new HashSet(abstractC38141kx.A08());
                            Iterator it2 = abstractC38141kx.iterator();
                            C24750yX.A0C(it2);
                            while (it2.hasNext()) {
                                hashSet2.add(((AbstractC38141kx) it2.next()).A0L());
                            }
                            c06fAQD.A0B("__fs_policy_blacklisted_events__", hashSet2);
                            if (this.A08) {
                                C1F1 c1f12 = this.A03;
                                ((AbstractC63022tC) c1f12).A00 = c1f12.A00.getStringSet("__fs_policy_blacklisted_events__", Collections.emptySet());
                            }
                        }
                    } else {
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        AbstractC38141kx abstractC38141kx2 = (AbstractC38141kx) entryA13.getValue();
                        C4DO c4do = (C4DO) this.A06.get(strA0j);
                        if (c4do == null || this.A07 || !c4do.BQ6(abstractC38141kx2, str3)) {
                            if (abstractC38141kx2.A0Y()) {
                                C1F3 c1f3 = A0C;
                                C24750yX.A0F(strA0j);
                                C1F3.A00(c1f3, c06fAQD, abstractC38141kx2, strA0j);
                            } else {
                                c06fAQD.A08(strA0j, abstractC38141kx2.A06());
                            }
                        }
                    }
                }
            }
            c06fAQD.A0A("__fs_policy_config_checksum__", str);
            if (str3 != null) {
                c06fAQD.A0A(AbstractC56222fA.A0L.A01(), str3);
            } else {
                c06fAQD.A07(AbstractC56222fA.A0L.A01());
            }
            c06fAQD.A0D();
        } catch (IOException e) {
            C18960nH.A0S("AnalyticsLoggingPolicy", e, str2);
        }
    }

    public final synchronized boolean A01() {
        boolean zIsEmpty;
        if (this.A08) {
            String str = this.A0B;
            if (str != null) {
                int length = str.length();
                zIsEmpty = false;
                if (length == 0) {
                    zIsEmpty = true;
                }
            } else {
                zIsEmpty = true;
            }
        }
        zIsEmpty = TextUtils.isEmpty(this.A03.A00.getString("__fs_policy_config_checksum__", ""));
        return !zIsEmpty;
    }
}

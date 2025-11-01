package com.facebook.sync;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.sync.SyncInitializer;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C08100Dq;
import p000X.C09a;
import p000X.C0M4;
import p000X.C187698sN;
import p000X.C187928so;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BV;
import p000X.C1Dq;
import p000X.C1E5;
import p000X.C1TD;
import p000X.C23940wd;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C30203ECw;
import p000X.C4G6;
import p000X.C4GG;
import p000X.C79a;
import p000X.C96584fj;
import p000X.C96624fn;
import p000X.EnumC96604fl;

/* loaded from: classes4.dex */
public final class SyncInitializer {
    public C96584fj A00;
    public boolean A01;
    public final C0M4 A03 = AbstractC93744aC.A0F();
    public final C0M4 A05 = C271918d.A00(65738);
    public final C0M4 A04 = C271818c.A00(16736);
    public final C0M4 A06 = new C27801Bb(FbInjector.A00(), 65619);
    public final C0M4 A02 = C271918d.A00(100546);
    public final C4G6 A09 = new ArrayListMultimap();
    public final C4G6 A08 = new ArrayListMultimap();
    public final Map A0A = AnonymousClass001.A0w();
    public final C0M4 A07 = C271918d.A00(100477);
    public final Set A0B = C272118f.A02(344);

    public static void A00(final FbUserSession fbUserSession, final EnumC96604fl enumC96604fl, final SyncInitializer syncInitializer, final String str, final Collection collection) {
        ((C96624fn) syncInitializer.A07.get()).A00.BYx().addListener(new Runnable() { // from class: X.4ft
            public static final String __redex_internal_original_name = "SyncInitializer$$ExternalSyntheticLambda2";

            @Override // java.lang.Runnable
            public final void run() {
                SyncInitializer syncInitializer2 = syncInitializer;
                String str2 = str;
                FbUserSession fbUserSession2 = fbUserSession;
                Collection<C79a> collection2 = collection;
                EnumC96604fl enumC96604fl2 = enumC96604fl;
                C96694fu c96694fu = (C96694fu) syncInitializer2.A02.get();
                String strA0Z = AbstractC10760Rg.A0Z("ensure_sync_start_from_", str2);
                MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) c96694fu.A00.A00.get();
                C24750yX.A0G(strA0Z, 0);
                MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, strA0Z);
                if (((C96624fn) syncInitializer2.A07.get()).A00()) {
                    for (C79a c79a : collection2) {
                        if (c79a.isEnabled()) {
                            c79a.ARp(fbUserSession2, enumC96604fl2, str2);
                        }
                    }
                }
            }
        }, C1E5.A01);
    }

    public synchronized void A01() {
        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
        if (!this.A01) {
            this.A01 = true;
            C18960nH.A03(SyncInitializer.class, "Start regular sync initialization");
            Set<C79a> set = this.A0B;
            for (C79a c79a : set) {
                C4GG it = ImmutableList.m410of().iterator();
                while (it.hasNext()) {
                    this.A09.Cjv(it.next(), c79a);
                }
                C4GG it2 = c79a.BHV().iterator();
                while (it2.hasNext()) {
                    this.A08.Cjv(it2.next(), c79a);
                }
            }
            this.A00 = new C96584fj(this);
            C18N.A0Q(this.A03).CmY(this.A00, this.A09.keySet());
            ((C1BV) this.A05.get()).A00(this.A00, C1TD.A04(this.A08.keySet()));
            C08100Dq c08100Dq = new C08100Dq(new C187928so(this, 1));
            C09a.A00();
            C23940wd.A04(FbInjector.A00(), c08100Dq);
            C0M4 c0m4 = this.A06;
            C1Dq.A01(C1Dq.A00(c0m4.get()), new C187698sN(fbUserSessionA02, this, 8), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
            for (C79a c79a2 : set) {
                String strB9A = c79a2.B9A();
                if (strB9A != null) {
                    Map map = this.A0A;
                    if (map.containsKey(strB9A)) {
                        throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("Multiple handlers for the same refresh action: ", strB9A));
                    }
                    map.put(strB9A, c79a2);
                }
            }
            C1Dq c1DqA00 = C1Dq.A00(c0m4.get());
            C30203ECw c30203ECw = new C30203ECw(this, fbUserSessionA02, 11);
            Map map2 = this.A0A;
            if (!map2.isEmpty()) {
                Iterator itA0v = C18O.A0v(map2);
                while (itA0v.hasNext()) {
                    c1DqA00.A05(c30203ECw, AnonymousClass001.A0h(itA0v));
                }
                c1DqA00.A02().Cm1();
            }
            A00(fbUserSessionA02, EnumC96604fl.NORMAL, this, "init", set);
        }
    }
}

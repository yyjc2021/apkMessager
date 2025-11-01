package com.facebook.appperf.messagequeue.apps;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import p000X.AbstractC12780am;
import p000X.AbstractC12800ao;
import p000X.AbstractC12820aq;
import p000X.AbstractC12840as;
import p000X.AbstractC272018e;
import p000X.C056602h;
import p000X.C0LM;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C12970b5;
import p000X.C13320be;
import p000X.C13830cU;
import p000X.C13860cX;
import p000X.C13870cY;
import p000X.C19p;
import p000X.C1CO;
import p000X.C1YV;
import p000X.C21070r1;
import p000X.C22580tc;
import p000X.C24310xY;
import p000X.C272118f;
import p000X.InterfaceC24090wu;
import p000X.InterfaceC88924Cq;
import p000X.InterfaceC90234Iy;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class M4aMessageQueueDoctorInitializer extends C0LM {
    public final C0M4 A01 = C1CO.A01();
    public final C0M4 A00 = new C056602h(new C22580tc(this, 0));

    @Override // p000X.C0LM
    public C21070r1 A07() {
        C24310xY c24310xYA00;
        synchronized (C24310xY.class) {
            c24310xYA00 = C24310xY.A04.A00();
        }
        if (c24310xYA00 != null) {
            return c24310xYA00.A00;
        }
        return null;
    }

    @Override // p000X.C0LM
    public void A0A(List list) {
        C272118f.A01(280);
        if (C12970b5.A00()) {
            C13860cX c13860cXA00 = C13860cX.A00();
            C13830cU c13830cU = c13860cXA00.A00;
            if (c13830cU == null) {
                ConcurrentHashMap concurrentHashMap = c13860cXA00.A01;
                c13830cU = new C13830cU();
                c13830cU.A04 = false;
                c13830cU.A05 = false;
                c13830cU.A00 = 0L;
                c13830cU.A01 = null;
                c13830cU.A03 = concurrentHashMap;
                c13830cU.A02 = new C13320be();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c13860cXA00.A00 = c13830cU;
            }
            list.add(c13830cU);
        }
    }

    public /* synthetic */ Boolean A0B() {
        return Boolean.valueOf(((MobileConfigUnsafeContext) ((InterfaceC88924Cq) this.A01.get())).Ac4(36317294270951722L));
    }

    public M4aMessageQueueDoctorInitializer() {
        C0LM.A00 = C0LM.A00;
    }

    public static C0NX A00() {
        return new C1YV((LightweightQuickPerformanceLogger) C272118f.A01(131128), new Random(), 1, 8000);
    }

    @Override // p000X.C0LM
    public AbstractC12780am A02() {
        final FbUserSession fbUserSessionA00 = C19p.A00((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return new AbstractC12780am(fbUserSessionA00) { // from class: X.0Pq
            public final FbUserSession A00;
            public final InterfaceC90164Io A01 = C1CO.A08();

            @Override // p000X.AbstractC12780am
            public int A00() {
                return (int) ((MobileConfigUnsafeContext) this.A01).AxI(36598769246278314L);
            }

            @Override // p000X.AbstractC12780am
            public boolean A01() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294268985617L);
            }

            @Override // p000X.AbstractC12780am
            public boolean A02() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294269509911L);
            }

            @Override // p000X.AbstractC12780am
            public boolean A03() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294268264714L);
            }

            @Override // p000X.AbstractC12780am
            public boolean A04() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294267347202L);
            }

            @Override // p000X.AbstractC12780am
            public boolean A05() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294271017259L);
            }

            @Override // p000X.AbstractC12780am
            public boolean A06() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294267609347L);
            }

            {
                this.A00 = fbUserSessionA00;
            }
        };
    }

    @Override // p000X.C0LM
    public AbstractC12820aq A03() {
        final FbUserSession fbUserSessionA00 = C19p.A00((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return new AbstractC12820aq(fbUserSessionA00) { // from class: X.0b1
            public final FbUserSession A00;
            public final InterfaceC90164Io A01 = C1CO.A08();

            @Override // p000X.AbstractC12820aq
            public int A00() {
                return (int) ((MobileConfigUnsafeContext) this.A01).AxI(36598769246999211L);
            }

            @Override // p000X.AbstractC12820aq
            public long A01() {
                return ((MobileConfigUnsafeContext) this.A01).AxI(36598769245491880L);
            }

            @Override // p000X.AbstractC12820aq
            public boolean A02() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294269640984L);
            }

            @Override // p000X.AbstractC12820aq
            public boolean A03() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294269378837L);
            }

            @Override // p000X.AbstractC12820aq
            public boolean A04() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294268723471L);
            }

            {
                this.A00 = fbUserSessionA00;
            }
        };
    }

    @Override // p000X.C0LM
    public AbstractC12840as A04() {
        final FbUserSession fbUserSessionA00 = C19p.A00((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return new AbstractC12840as(fbUserSessionA00) { // from class: X.0az
            public final FbUserSession A00;
            public final InterfaceC90164Io A01 = C1CO.A08();

            @Override // p000X.AbstractC12840as
            public long A00() {
                return ((MobileConfigUnsafeContext) this.A01).AxI(36598769244443300L);
            }

            @Override // p000X.AbstractC12840as
            public long A01() {
                return ((MobileConfigUnsafeContext) this.A01).AxI(36598769244246691L);
            }

            @Override // p000X.AbstractC12840as
            public long A02() {
                return ((MobileConfigUnsafeContext) this.A01).AxI(36598769244639910L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A05() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294271148333L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A06() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294267674884L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A08() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294268199177L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A09() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270755111L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0A() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270492963L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0B() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270427426L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0C() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294268920080L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0D() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270820648L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0E() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270886185L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0F() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294271082796L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0G() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270230816L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0H() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294269116690L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0I() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294269313300L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0J() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270099743L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0K() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270558500L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0L() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270034206L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0P() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294267281665L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0Q() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294269772058L);
            }

            {
                this.A00 = fbUserSessionA00;
            }
        };
    }

    @Override // p000X.C0LM
    public AbstractC12840as A05() {
        C19p.A00((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return new AbstractC12840as() { // from class: X.0b7
            public final InterfaceC90164Io A00 = C1CO.A08();

            @Override // p000X.AbstractC12840as
            public long A00() {
                return ((MobileConfigUnsafeContext) this.A00).AxI(36598769245885097L);
            }

            @Override // p000X.AbstractC12840as
            public long A01() {
                return ((MobileConfigUnsafeContext) this.A00).AxI(36598769244115618L);
            }

            @Override // p000X.AbstractC12840as
            public long A02() {
                return ((MobileConfigUnsafeContext) this.A00).AxI(36598769243919009L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A04() {
                return ((MobileConfigUnsafeContext) this.A00).Ac4(36317294269903132L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0M() {
                return ((MobileConfigUnsafeContext) this.A00).Ac4(36317294268395787L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0N() {
                return ((MobileConfigUnsafeContext) this.A00).Ac4(36317294269444374L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0O() {
                return ((MobileConfigUnsafeContext) this.A00).Ac4(36317294268002566L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0P() {
                return ((MobileConfigUnsafeContext) this.A00).Ac4(36317294269247763L);
            }

            @Override // p000X.AbstractC12840as
            public boolean A0Q() {
                return ((MobileConfigUnsafeContext) this.A00).Ac4(36317294269968669L);
            }
        };
    }

    @Override // p000X.C0LM
    public AbstractC12800ao A06() {
        final FbUserSession fbUserSessionA00 = C19p.A00((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        return new AbstractC12800ao(fbUserSessionA00) { // from class: X.0b2
            public final FbUserSession A00;
            public final InterfaceC90164Io A01 = C1CO.A08();

            @Override // p000X.AbstractC12800ao
            public boolean A00() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270689574L);
            }

            @Override // p000X.AbstractC12800ao
            public boolean A01() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294268133640L);
            }

            @Override // p000X.AbstractC12800ao
            public boolean A02() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294270624037L);
            }

            @Override // p000X.AbstractC12800ao
            public boolean A03() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294269837595L);
            }

            {
                this.A00 = fbUserSessionA00;
            }
        };
    }

    @Override // p000X.C0LM
    public InterfaceC24090wu A08() {
        return (InterfaceC24090wu) C272118f.A01(114757);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0b6] */
    @Override // p000X.C0LM
    public void A09(List list) {
        final FbUserSession fbUserSessionA00 = C19p.A00((InterfaceC90234Iy) AbstractC272018e.A05(65552));
        ?? r1 = new Object(fbUserSessionA00) { // from class: X.0b6
            public final FbUserSession A00;
            public final InterfaceC90164Io A01 = C1CO.A08();

            public long A00() {
                return ((MobileConfigUnsafeContext) this.A01).AxI(36598769245360807L);
            }

            public boolean A01() {
                return ((MobileConfigUnsafeContext) this.A01).Ac4(36317294268592398L);
            }

            {
                this.A00 = fbUserSessionA00;
            }
        };
        if (r1.A01()) {
            C0NX c0nxA00 = A00();
            C13870cY c13870cY = new C13870cY();
            c13870cY.A00 = r1.A00();
            c13870cY.A01 = c0nxA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list.add(c13870cY);
        }
    }
}

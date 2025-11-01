package com.facebook.inspiration.composer.sprouts.framework.ranking;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stash.core.Stash;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC35491g3;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass062;
import p000X.AnonymousClass469;
import p000X.C03G;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C18O;
import p000X.C18P;
import p000X.C1FJ;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30364EJw;
import p000X.C30773Ebk;
import p000X.C32854FdR;
import p000X.C34865Ggg;
import p000X.C50366OOc;
import p000X.C50722Lj;
import p000X.C51155Ol7;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C95214d3;
import p000X.CallableC44966LEp;
import p000X.ECH;
import p000X.EnumC52209Pfy;
import p000X.FJ2;
import p000X.FQQ;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC90234Iy;
import p000X.RunnableC36009HBd;

/* loaded from: classes7.dex */
public final class InspirationSproutSurfaceDiskStorage {
    public FbUserSession A00;
    public Stash A01;
    public ImmutableList A02;
    public AnonymousClass469 A03;
    public final C273418w A05 = AbstractC93754aD.A0Q(65552);
    public final C273418w A04 = AbstractC93734aB.A0W();
    public final C0K4 A07 = AnonymousClass016.A00(C0RG.A0C, new C50366OOc(this, 41));
    public final AtomicBoolean A06 = AbstractC93744aC.A10();

    private final Stash A00() {
        Stash stashA0C;
        FbUserSession fbUserSessionA01 = AbstractC35491g3.A01((InterfaceC90234Iy) C273418w.A0D(this.A05));
        if (this.A01 == null || !C24750yX.areEqual(this.A00, fbUserSessionA01)) {
            synchronized (this) {
                if (!((C32854FdR) AbstractC93754aD.A0l(98728)).A00()) {
                    throw new FQQ();
                }
                C50722Lj c50722Lj = (C50722Lj) C272118f.A01(67578);
                this.A00 = fbUserSessionA01;
                stashA0C = c50722Lj.A0C(fbUserSessionA01, 1072552487);
            }
            this.A01 = stashA0C;
        }
        Stash stash = this.A01;
        C24750yX.A0K(stash, "null cannot be cast to non-null type com.facebook.stash.core.Stash");
        return stash;
    }

    public static final ImmutableList A01(String str) {
        EnumC52209Pfy enumC52209PfyValueOf;
        if (str.length() == 0) {
            return null;
        }
        List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (C24750yX.areEqual(strA0h, "TEXT_BACKGROUND")) {
                enumC52209PfyValueOf = EnumC52209Pfy.A0A;
            } else if (C24750yX.areEqual(strA0h, "TRENDING_MUSIC")) {
                enumC52209PfyValueOf = EnumC52209Pfy.A09;
            } else {
                try {
                    enumC52209PfyValueOf = EnumC52209Pfy.valueOf(strA0h);
                } catch (IllegalArgumentException unused) {
                }
                if (enumC52209PfyValueOf != null) {
                }
            }
            arrayListA0t.add(enumC52209PfyValueOf);
        }
        return ImmutableList.copyOf((Collection) arrayListA0t);
    }

    public static final AnonymousClass469 A02(InspirationSproutSurfaceDiskStorage inspirationSproutSurfaceDiskStorage) {
        AnonymousClass469 anonymousClass469A0p = inspirationSproutSurfaceDiskStorage.A03;
        if (anonymousClass469A0p == null) {
            if (!((C32854FdR) AbstractC93754aD.A0l(98728)).A00()) {
                throw new FQQ();
            }
            anonymousClass469A0p = ECH.A0p(C273318u.A00(16447));
            inspirationSproutSurfaceDiskStorage.A03 = anonymousClass469A0p;
        }
        C24750yX.A0K(anonymousClass469A0p, "null cannot be cast to non-null type com.google.common.util.concurrent.ListeningExecutorService");
        return anonymousClass469A0p;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 com.facebook.inspiration.composer.sprouts.framework.ranking.InspirationSproutSurfaceDiskStorage) */
    public static final synchronized String A03(InspirationSproutSurfaceDiskStorage inspirationSproutSurfaceDiskStorage, String str) {
        String str2;
        synchronized (inspirationSproutSurfaceDiskStorage) {
            str2 = null;
            try {
                byte[] resourceToMemory = inspirationSproutSurfaceDiskStorage.A00().readResourceToMemory(str);
                if (resourceToMemory != null) {
                    str2 = new String(resourceToMemory, AnonymousClass062.A05);
                }
            } catch (IOException e) {
                InterfaceC09250Jq interfaceC09250JqA04 = ((C51155Ol7) C272118f.A01(99493)).A04("inspiration_sprouts_secondary_storage_read_failed", "InspirationSproutSurfaceDiskStorage", null, null);
                if (interfaceC09250JqA04 != null) {
                    interfaceC09250JqA04.CxF(e);
                    interfaceC09250JqA04.report();
                }
            }
        }
        return str2;
    }

    public static final void A04(FbUserSession fbUserSession, InspirationSproutSurfaceDiskStorage inspirationSproutSurfaceDiskStorage) throws NumberFormatException {
        String strA03;
        long j = -1;
        try {
            strA03 = A03(inspirationSproutSurfaceDiskStorage, "homebase_ranking_time");
        } catch (NumberFormatException unused) {
        }
        if (strA03 != null) {
            j = Long.parseLong(strA03);
            if (j != -1 && C18P.A0P().now() - j < 86400000) {
                inspirationSproutSurfaceDiskStorage.A06.set(false);
                return;
            }
        }
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C30773Ebk.class, null, "RankedHomebaseSproutsQuery", null, "fbandroid", null, -1592846730, 0, 3763449420L, 3763449420L, false, true));
        C03G c03g = new C03G();
        Executor executorA1F = AbstractC93734aB.A1F(16422);
        ((C95214d3) AbstractC93754aD.A0l(49455)).A09(fbUserSession, new C30364EJw(inspirationSproutSurfaceDiskStorage, 2), new C34865Ggg(0, fbUserSession, inspirationSproutSurfaceDiskStorage, c03g), c84793wtA0F, "InspirationSproutSurfaceDiskStorage_subscription_key", executorA1F);
    }

    public static final void A05(InspirationSproutSurfaceDiskStorage inspirationSproutSurfaceDiskStorage, String str) {
        C273418w.A07(inspirationSproutSurfaceDiskStorage.A04).A00();
        inspirationSproutSurfaceDiskStorage.A00().write("homebase_ranking_info", AbstractC93744aC.A1Z(str, AnonymousClass062.A05));
    }

    public final void A06() throws NumberFormatException {
        if (((C32854FdR) AbstractC93754aD.A0l(98728)).A00()) {
            FbUserSession fbUserSessionA01 = AbstractC35491g3.A01((InterfaceC90234Iy) C273418w.A0D(this.A05));
            if (this.A02 == null) {
                if (C273418w.A07(this.A04).A0A()) {
                    A02(this).submit(new RunnableC36009HBd(fbUserSessionA01, this));
                    return;
                }
                String strA03 = A03(this, "homebase_ranking_info");
                this.A02 = strA03 == null ? null : A01(strA03);
                A04(fbUserSessionA01, this);
            }
        }
    }

    public final void A07(FbUserSession fbUserSession, String str) {
        int iA04 = AbstractC93754aD.A04(fbUserSession, str, 0);
        try {
            if (C273418w.A07(this.A04).A0A()) {
                C24750yX.A0F(A02(this).submit(new CallableC44966LEp(fbUserSession, this, str, iA04)));
            } else {
                A05(this, str);
                C24750yX.A0C(C1FJ.A01);
            }
        } catch (FQQ e) {
            new FJ2().setException(e);
        }
    }
}

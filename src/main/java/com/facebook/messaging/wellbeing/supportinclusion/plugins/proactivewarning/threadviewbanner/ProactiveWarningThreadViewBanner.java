package com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C118945is;
import p000X.C141496jf;
import p000X.C141526ji;
import p000X.C18P;
import p000X.C23005AvJ;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C476427v;
import p000X.C82h;
import p000X.InterfaceC165037nE;

/* loaded from: classes6.dex */
public final class ProactiveWarningThreadViewBanner {
    public C82h A00;
    public C23005AvJ A01;
    public C141526ji A02;
    public C141496jf A03;
    public boolean A04;
    public boolean A05;
    public final FbUserSession A06;
    public final C476427v A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C118945is A0F;
    public final InterfaceC165037nE A0G;
    public final ExecutorService A0H;
    public final Context A0I;
    public volatile boolean A0J;

    public ProactiveWarningThreadViewBanner(Context context, FbUserSession fbUserSession, InterfaceC165037nE interfaceC165037nE) {
        C18P.A1I(context, interfaceC165037nE);
        this.A0I = context;
        this.A0G = interfaceC165037nE;
        this.A06 = fbUserSession;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 83185);
        this.A09 = C273318u.A01(context, 83191);
        this.A0E = C273518x.A00(68374);
        this.A0A = C273518x.A00(67545);
        this.A0H = (ExecutorService) C272118f.A01(16422);
        this.A07 = (C476427v) C272118f.A01(67668);
        this.A0F = (C118945is) AbstractC272018e.A05(131615);
        this.A0D = C273318u.A00(67134);
        this.A0C = C273318u.A01(context, 66758);
        this.A0B = C273318u.A01(context, 83186);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.threadviewbanner.ProactiveWarningThreadViewBanner) */
    public static final synchronized void A00(ProactiveWarningThreadViewBanner proactiveWarningThreadViewBanner) {
        synchronized (proactiveWarningThreadViewBanner) {
            C23005AvJ c23005AvJ = proactiveWarningThreadViewBanner.A01;
            if (c23005AvJ != null) {
                proactiveWarningThreadViewBanner.A07.A02(c23005AvJ);
            }
            proactiveWarningThreadViewBanner.A01 = null;
        }
    }
}

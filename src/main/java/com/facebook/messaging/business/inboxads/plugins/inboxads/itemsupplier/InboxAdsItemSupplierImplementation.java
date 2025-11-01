package com.facebook.messaging.business.inboxads.plugins.inboxads.itemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.business.inboxads.common.InboxAdsItem;
import com.facebook.messaging.business.inboxads.plugins.inboxads.itemsupplier.InboxAdsItemSupplierImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AnonymousClass001;
import p000X.AnonymousClass280;
import p000X.C119635kV;
import p000X.C122025oq;
import p000X.C124695ty;
import p000X.C125205uu;
import p000X.C125245uy;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1I7;
import p000X.C1IT;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29321Iv;
import p000X.C35611gH;
import p000X.C36781iM;
import p000X.C36831iR;
import p000X.C36851iT;
import p000X.C36901iY;
import p000X.C36941id;
import p000X.C36971ig;
import p000X.C36981ii;
import p000X.C37001ik;
import p000X.C37011il;
import p000X.C465523b;
import p000X.C48Q;
import p000X.C4G2;
import p000X.C4GG;
import p000X.C4MP;
import p000X.C62112rg;
import p000X.EnumC28211Dd;
import p000X.InterfaceC140006gt;

/* loaded from: classes2.dex */
public final class InboxAdsItemSupplierImplementation {
    public C37011il A00;
    public ImmutableList A01;
    public boolean A02;
    public final FbUserSession A03;
    public final MessagingPerformanceLogger A04;
    public final C36831iR A05;
    public final C36941id A06;
    public final C36901iY A07;
    public final C36971ig A08;
    public final C36781iM A09;
    public final C36981ii A0A;
    public final C36851iT A0B;
    public final Context A0C;
    public final C1I7 A0D;
    public final C29321Iv A0E;
    public final C1IT A0F;
    public final C35611gH A0G;

    public InboxAdsItemSupplierImplementation(Context context, final FbUserSession fbUserSession, C35611gH c35611gH) {
        C24750yX.A0G(c35611gH, 1);
        C24750yX.A0G(context, 2);
        this.A0G = c35611gH;
        this.A0C = context;
        this.A03 = fbUserSession;
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(16938));
        try {
            C36781iM c36781iM = new C36781iM(fbUserSession, context);
            AbstractC272018e.A0D();
            this.A09 = c36781iM;
            this.A05 = (C36831iR) C272118f.A01(65892);
            this.A0B = (C36851iT) C1C7.A01(null, null, fbUserSession, 115245);
            this.A07 = (C36901iY) AbstractC272018e.A08(context, null, 67039);
            ImmutableList immutableList = InboxAdsItem.A01;
            C24750yX.A0D(immutableList);
            this.A01 = immutableList;
            this.A0F = (C1IT) C272118f.A01(67028);
            this.A0E = (C29321Iv) C272118f.A01(67031);
            this.A0D = (C1I7) AbstractC272018e.A05(67032);
            this.A04 = (MessagingPerformanceLogger) C272118f.A01(66918);
            this.A06 = (C36941id) C272118f.A01(115249);
            this.A08 = (C36971ig) AbstractC272018e.A08(context, null, 67041);
            this.A0A = new C36981ii(this);
            final C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16752);
            ((C48Q) this.A09).A01 = new C4G2() { // from class: X.1ij
                @Override // p000X.C4G2
                public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
                    String message;
                    Throwable th = (Throwable) obj2;
                    C24750yX.A0G(th, 1);
                    InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation = this;
                    inboxAdsItemSupplierImplementation.A05.A08(C0RG.A0j, "", th.getMessage());
                    inboxAdsItemSupplierImplementation.A04.A0h("ads_load_failed");
                    String message2 = th.getMessage();
                    C36941id c36941id = inboxAdsItemSupplierImplementation.A06;
                    if (message2 != null) {
                        message = th.getMessage();
                        if (message == null) {
                            throw AnonymousClass001.A0O();
                        }
                    } else {
                        message = "on_load_failed";
                    }
                    InterfaceC140006gt interfaceC140006gt = c36941id.A00;
                    if (interfaceC140006gt != null) {
                        interfaceC140006gt.ATA(message);
                        c36941id.A00 = null;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:6:0x0013  */
                @Override // p000X.C4G2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
                    boolean z;
                    C122025oq c122025oq = (C122025oq) obj2;
                    C24750yX.A0G(c122025oq, 1);
                    C122015op c122015op = c122025oq.A00;
                    EnumC94414bQ enumC94414bQ = c122015op.A01;
                    if (enumC94414bQ != EnumC94414bQ.A05) {
                        z = enumC94414bQ == EnumC94414bQ.A04;
                    }
                    InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation = this;
                    long jNow = ((InterfaceC17960lN) inboxAdsItemSupplierImplementation.A08.A00.A00.get()).now() - c122015op.A00;
                    C36941id c36941id = inboxAdsItemSupplierImplementation.A06;
                    InterfaceC140006gt interfaceC140006gt = c36941id.A00;
                    if (interfaceC140006gt != null) {
                        if (z) {
                            interfaceC140006gt.AD1(jNow, "inbox_ads_query", true, C273418w.A01(c36941id.A01));
                        } else {
                            interfaceC140006gt.BlB("inbox_ads_query", true);
                        }
                    }
                    inboxAdsItemSupplierImplementation.A04.A0h("ads_load_end");
                }

                @Override // p000X.C4G2
                public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
                }

                @Override // p000X.C4G2
                public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
                    C122025oq c122025oq = (C122025oq) obj2;
                    C24750yX.A0G(c122025oq, 1);
                    ((AnonymousClass280) c273418wA02.get()).A02 = c122025oq;
                    InboxAdsItemSupplierImplementation.A00(fbUserSession, this, "Inbox ads changed");
                }
            };
            this.A07.A01 = new C37001ik(this);
            this.A00 = new C37011il(fbUserSession, this);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation, String str) {
        boolean z;
        ImmutableList immutableListA00;
        C122025oq c122025oq;
        AnonymousClass280 anonymousClass280 = (AnonymousClass280) AbstractC29061Hl.A06(fbUserSession, 16752);
        C124695ty c124695ty = (C124695ty) anonymousClass280.A04.get();
        if (c124695ty.A00 != -1) {
            z = C18P.A0E(c124695ty.A01) - c124695ty.A00 < C18N.A0B(C1CO.A08(), 36592206544175719L);
        }
        if (!z) {
            if (!((C465523b) anonymousClass280.A06.get()).A02() && (c122025oq = anonymousClass280.A02) != null) {
                anonymousClass280.A01 = c122025oq;
            }
            C122025oq c122025oq2 = anonymousClass280.A02;
            C122025oq c122025oq3 = anonymousClass280.A01;
            if (c122025oq2 == c122025oq3) {
                anonymousClass280.A02 = null;
            }
            if (c122025oq3 != null) {
                immutableListA00 = c122025oq3.A00();
                if (((C36851iT) anonymousClass280.A07.get()).A07) {
                    C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00((C36831iR) anonymousClass280.A05.get()), "inbox_ad_unit_hidden_for_zero_rating");
                    if (c62112rgA0A.isSampled()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        if (immutableListA00 != null) {
                            Iterator<E> it = immutableListA00.iterator();
                            while (it.hasNext()) {
                                InboxAdsItem inboxAdsItem = (InboxAdsItem) it.next();
                                if (sbA0k.length() > 0) {
                                    sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                }
                                sbA0k.append(inboxAdsItem.A00.A0F);
                            }
                        }
                        c62112rgA0A.A7f("client_tokens", sbA0k.toString());
                        c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_inbox_ads");
                        c62112rgA0A.Beo();
                    }
                }
            }
            C24750yX.A0C(immutableListA00);
            if (immutableListA00.equals(inboxAdsItemSupplierImplementation.A01)) {
                if (!immutableListA00.isEmpty()) {
                    C24750yX.A0C(((InboxAdsItem) immutableListA00.get(0)).A00.A0E);
                }
                inboxAdsItemSupplierImplementation.A01 = immutableListA00;
                C4GG it2 = immutableListA00.iterator();
                C24750yX.A0C(it2);
                while (it2.hasNext()) {
                    InboxAdsItem inboxAdsItem2 = (InboxAdsItem) it2.next();
                    C36831iR c36831iR = inboxAdsItemSupplierImplementation.A05;
                    String str2 = inboxAdsItem2.A00.A0F;
                    C24750yX.A0C(str2);
                    c36831iR.A09(str2, -1);
                }
                inboxAdsItemSupplierImplementation.A0G.A00("MESSENGER_ADS", str);
                return;
            }
            return;
        }
        anonymousClass280.A01 = null;
        immutableListA00 = InboxAdsItem.A01;
        C24750yX.A0C(immutableListA00);
        if (immutableListA00.equals(inboxAdsItemSupplierImplementation.A01)) {
        }
    }

    public static final void A01(final InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation, final boolean z) {
        boolean zA06 = inboxAdsItemSupplierImplementation.A0E.A06();
        C36941id c36941id = inboxAdsItemSupplierImplementation.A06;
        C36971ig c36971ig = inboxAdsItemSupplierImplementation.A08;
        C24750yX.A0G(c36971ig, 1);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310731571528987L)) {
            long jA00 = c36971ig.A00();
            InterfaceC140006gt interfaceC140006gt = c36941id.A00;
            boolean zA1S = AnonymousClass001.A1S(interfaceC140006gt);
            if (interfaceC140006gt != null) {
                interfaceC140006gt.Bdj("overlap");
                c36941id.A00 = null;
            }
            C125245uy c125245uyA02 = ((C125205uu) C273418w.A0D(c36941id.A02)).A02(523838724);
            c36941id.A00 = c125245uyA02;
            c125245uyA02.Bib("after_an_overlap", zA1S);
            c125245uyA02.A7P("inbox_ads_query", TimeUnit.MINUTES, jA00);
            c125245uyA02.BiZ("inbox_ads_init", jA00);
        }
        if (!zA06) {
            A02(inboxAdsItemSupplierImplementation, z);
            return;
        }
        C1IT c1it = inboxAdsItemSupplierImplementation.A0F;
        C1I7 c1i7 = inboxAdsItemSupplierImplementation.A0D;
        c1i7.A01 = new Runnable() { // from class: X.282
            public static final String __redex_internal_original_name = "InboxAdsItemSupplierImplementation$startLoad$1";

            @Override // java.lang.Runnable
            public final void run() {
                InboxAdsItemSupplierImplementation.A02(this.A00, z);
            }
        };
        c1i7.A03("InboxAdsLoader");
        c1i7.A02("ForNonUiThread");
        c1it.A03(c1i7.A01(), "ReplaceExisting");
    }

    @NeverInline
    public static final void A02(InboxAdsItemSupplierImplementation inboxAdsItemSupplierImplementation, boolean z) {
        inboxAdsItemSupplierImplementation.A04.A0h("ads_load_begin");
        InterfaceC140006gt interfaceC140006gt = inboxAdsItemSupplierImplementation.A06.A00;
        if (interfaceC140006gt != null) {
            interfaceC140006gt.markerPoint("inbox_ads_fetch_start");
        }
        inboxAdsItemSupplierImplementation.A09.A06(new C119635kV(z ? EnumC28211Dd.A02 : EnumC28211Dd.A05));
    }
}

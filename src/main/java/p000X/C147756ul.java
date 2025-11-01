package p000X;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.composer.sticker.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.sticker.event.FetchSelectedPackEvent;
import com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent;
import com.facebook.xapp.messaging.composer.sticker.event.RemoveRecentStickerEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerStoreClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerTagClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.UpdateFavoriteTab;
import com.facebook.xapp.messaging.composer.sticker.event.UpdateSelectedTab;
import com.facebook.xapp.messaging.composer.sticker.event.UpdateStickerTabData;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* renamed from: X.6ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C147756ul implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final int A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final C113775Vj A05;
    public final C146646su A06;
    public final AnonymousClass799 A07;
    public final InterfaceC30135E9v A08;
    public final InterfaceC163037jn A09;
    public final C146906tL A0A;
    public final C146906tL A0B;
    public final C146906tL A0C;
    public final C146906tL A0D;
    public final C146906tL A0E;
    public final C146906tL A0F;
    public final C146906tL A0G = new C146906tL();
    public final C146616sr A0H;
    public final InterfaceC163957lL A0I;
    public final AbstractC22426AlQ A0J;
    public final AbstractC22426AlQ A0K;
    public final InterfaceC146526si A0L;
    public final InterfaceC146526si A0M;
    public final InterfaceC146526si A0N;
    public final InterfaceC146526si A0O;
    public final InterfaceC146526si A0P;
    public final EC8 A0Q;
    public final EC8 A0R;
    public final InterfaceC163137jx A0S;
    public final C147696uf A0T;
    public final String A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;

    public C147756ul(C147476uI c147476uI) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = false;
        this.A0D = c146906tL;
        this.A0B = new C146906tL();
        this.A0A = new C146906tL();
        C146906tL c146906tL2 = new C146906tL();
        c146906tL2.A00 = false;
        this.A0C = c146906tL2;
        C146906tL c146906tL3 = new C146906tL();
        c146906tL3.A00 = false;
        this.A0E = c146906tL3;
        this.A0F = new C146906tL();
        this.A05 = c147476uI.A03;
        this.A08 = c147476uI.A06;
        InterfaceC146526si interfaceC146526si = c147476uI.A0C;
        Object obj = interfaceC146526si;
        if (interfaceC146526si != null) {
            this.A0L = interfaceC146526si;
            boolean z = c147476uI.A0N;
            Object objValueOf = Boolean.valueOf(z);
            obj = objValueOf;
            if (objValueOf != null) {
                this.A0W = z;
                boolean z2 = c147476uI.A0P;
                Object objValueOf2 = Boolean.valueOf(z2);
                obj = objValueOf2;
                if (objValueOf2 != null) {
                    this.A0Y = z2;
                    EC8 ec8 = c147476uI.A0H;
                    obj = ec8;
                    if (ec8 != null) {
                        this.A0Q = ec8;
                        this.A06 = c147476uI.A04;
                        this.A04 = c147476uI.A02;
                        this.A0K = c147476uI.A0B;
                        this.A0J = c147476uI.A0A;
                        this.A09 = c147476uI.A07;
                        FbUserSession fbUserSession = c147476uI.A01;
                        obj = fbUserSession;
                        if (fbUserSession != null) {
                            this.A03 = fbUserSession;
                            this.A0T = c147476uI.A0K;
                            this.A0O = c147476uI.A0F;
                            this.A0I = c147476uI.A09;
                            EC8 ec82 = c147476uI.A0I;
                            obj = ec82;
                            if (ec82 != null) {
                                this.A0R = ec82;
                                InterfaceC146526si interfaceC146526si2 = c147476uI.A0G;
                                obj = interfaceC146526si2;
                                if (interfaceC146526si2 != null) {
                                    this.A0P = interfaceC146526si2;
                                    this.A0H = c147476uI.A08;
                                    AnonymousClass799 anonymousClass799 = c147476uI.A05;
                                    obj = anonymousClass799;
                                    if (anonymousClass799 != null) {
                                        this.A07 = anonymousClass799;
                                        this.A0S = c147476uI.A0J;
                                        boolean z3 = c147476uI.A0O;
                                        Object objValueOf3 = Boolean.valueOf(z3);
                                        obj = objValueOf3;
                                        if (objValueOf3 != null) {
                                            this.A0X = z3;
                                            int i = c147476uI.A00;
                                            Object objValueOf4 = Integer.valueOf(i);
                                            obj = objValueOf4;
                                            if (objValueOf4 != null) {
                                                this.A02 = i;
                                                InterfaceC146526si interfaceC146526si3 = c147476uI.A0D;
                                                obj = interfaceC146526si3;
                                                if (interfaceC146526si3 != null) {
                                                    this.A0M = interfaceC146526si3;
                                                    InterfaceC146526si interfaceC146526si4 = c147476uI.A0E;
                                                    obj = interfaceC146526si4;
                                                    if (interfaceC146526si4 != null) {
                                                        this.A0N = interfaceC146526si4;
                                                        boolean z4 = c147476uI.A0M;
                                                        Object objValueOf5 = Boolean.valueOf(z4);
                                                        obj = objValueOf5;
                                                        if (objValueOf5 != null) {
                                                            this.A0V = z4;
                                                            this.A0U = c147476uI.A0L;
                                                            this.A00 = null;
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Preconditions.checkNotNull(obj);
        throw C0RU.createAndThrow();
    }

    private void A00() {
        LifecycleOwner lifecycleOwnerBjK;
        Lifecycle lifecycle;
        if (this.A01) {
            return;
        }
        EC8 ec8 = this.A0R;
        EC8 ec82 = this.A0Q;
        C147696uf c147696uf = this.A0T;
        InterfaceC163137jx interfaceC163137jx = this.A0S;
        final FbUserSession fbUserSession = this.A03;
        C146906tL c146906tL = this.A0B;
        C146906tL c146906tL2 = this.A0A;
        C146906tL c146906tL3 = this.A0F;
        C146906tL c146906tL4 = this.A0G;
        C146906tL c146906tL5 = this.A0E;
        C146906tL c146906tL6 = this.A0D;
        InterfaceC163037jn interfaceC163037jn = AbstractC147486uJ.A00;
        C24750yX.A0G(ec8, 1);
        C24750yX.A0G(ec82, 2);
        C24750yX.A0G(interfaceC163137jx, 4);
        C24750yX.A0G(fbUserSession, 5);
        C24750yX.A0G(c146906tL, 6);
        C24750yX.A0G(c146906tL2, 7);
        C24750yX.A0G(c146906tL3, 8);
        C24750yX.A0G(c146906tL4, 9);
        C24750yX.A0G(c146906tL5, 10);
        C24750yX.A0G(c146906tL6, 11);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16421);
        AbstractC272018e.A05(67594);
        c146906tL.A00 = new C167927tO(ec8, executorService, C167917tN.A00);
        c146906tL2.A00 = new C167927tO(ec82, executorService, C167937tP.A00);
        final C167947tQ c167947tQ = new C167947tQ();
        c146906tL3.A00 = new InterfaceC22131AgH(c167947tQ) { // from class: X.7tS
            public final InterfaceC22131AgH A00;

            {
                this.A00 = c167947tQ;
            }

            @Override // p000X.InterfaceC22131AgH
            public void ATd(ComposerEvent composerEvent, InterfaceC146526si interfaceC146526si, InterfaceC146526si interfaceC146526si2, EC8 ec83, EC8 ec84, WeakReference weakReference) {
                this.A00.ATd(composerEvent, interfaceC146526si, interfaceC146526si2, ec83, ec84, weakReference);
            }

            @Override // p000X.InterfaceC22131AgH
            public void ATq(ListenableFuture listenableFuture, Integer num, String str, WeakReference weakReference) {
                C18Q.A0W(str, num, listenableFuture);
                this.A00.ATq(listenableFuture, num, str, weakReference);
            }
        };
        c146906tL5.A00 = false;
        c146906tL4.A00 = C1C7.A02(null, fbUserSession, 67595);
        c146906tL6.A00 = false;
        if (c147696uf != null && (lifecycleOwnerBjK = interfaceC163137jx.BjK()) != null && (lifecycle = lifecycleOwnerBjK.getLifecycle()) != null) {
            lifecycle.addObserver(c147696uf);
        }
        final C273418w c273418wA00 = C273518x.A00(65663);
        final C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66663);
        final C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 66705);
        ((Executor) C272118f.A01(16422)).execute(new Runnable() { // from class: X.7tV
            public static final String __redex_internal_original_name = "StickerPluginSpecKt$deleteStickerCacheIfNeeded$1";

            @Override // java.lang.Runnable
            public final void run() {
                long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36593714067605236L);
                C273418w c273418w = c273418wA00;
                InterfaceC163037jn interfaceC163037jn2 = AbstractC147486uJ.A00;
                C0M4 c0m4 = c273418w.A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                C28051Cd c28051Cd = AbstractC106674zi.A0A;
                if (fbSharedPreferences.AxM(c28051Cd, 0L) != jAxI) {
                    ((C139266fc) C273418w.A0D(c273418wA02)).A07();
                    C140156h9 c140156h9 = ((C142846m9) C273418w.A0D(c273418wA022)).A01;
                    SQLiteDatabase sQLiteDatabase = c140156h9.get();
                    AbstractC058503g.A01(sQLiteDatabase, 721035552);
                    try {
                        c140156h9.A00.AFI();
                        if (sQLiteDatabase.isOpen()) {
                            sQLiteDatabase.setTransactionSuccessful();
                        }
                        if (sQLiteDatabase.isOpen()) {
                            AbstractC058503g.A03(sQLiteDatabase, -161352589);
                        }
                        C48c c48cA0U = C18P.A0U(c0m4);
                        c48cA0U.CkB(c28051Cd, jAxI);
                        c48cA0U.commit();
                    } catch (Throwable th) {
                        if (sQLiteDatabase.isOpen()) {
                            AbstractC058503g.A03(sQLiteDatabase, -1924993642);
                        }
                        throw th;
                    }
                }
            }
        });
        this.A01 = true;
    }

    public static void A01(ThreadKey threadKey, C146646su c146646su, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C70H c70h, C167927tO c167927tO, C167927tO c167927tO2) throws ExecutionException, InterruptedException {
        boolean zAreEqual;
        ImmutableList immutableList = c70h.A02;
        C24750yX.A0C(immutableList);
        AbstractC22426AlQ abstractC22426AlQ = (AbstractC22426AlQ) AbstractC12100Xa.A0a(immutableList, c70h.A00);
        if (abstractC22426AlQ != null) {
            if (threadKey != null) {
                zAreEqual = C24750yX.areEqual(c146646su != null ? Boolean.valueOf(c146646su.A02(threadKey, capabilities)) : null, true);
            } else {
                zAreEqual = false;
            }
            if (abstractC22426AlQ instanceof C147676ud) {
                Bundle bundle = Bundle.EMPTY;
                C24750yX.A0D(bundle);
                Object obj = c167927tO2.AWD(bundle).get();
                C24750yX.A0C(obj);
                AbstractC147486uJ.A0A(interfaceC1518978u, c70h, AbstractC147486uJ.A02(threadKey, c146646su, capabilities, (List) obj));
                return;
            }
            if (abstractC22426AlQ instanceof C25841CGj) {
                Bundle bundle2 = Bundle.EMPTY;
                C24750yX.A0D(bundle2);
                Object obj2 = c167927tO.AWD(bundle2).get();
                C24750yX.A0C(obj2);
                AbstractC147486uJ.A0B(interfaceC1518978u, c70h, AbstractC147486uJ.A02(threadKey, c146646su, capabilities, (List) obj2), zAreEqual);
                return;
            }
            if (abstractC22426AlQ instanceof C25844CGm) {
                List list = ((C25844CGm) abstractC22426AlQ).A01;
                if (list == null) {
                    list = C17700kr.A00;
                }
                AbstractC147486uJ.A0C(interfaceC1518978u, c70h, list, zAreEqual);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, StickerClickEvent.class, StickerTagClickEvent.class, UpdateSelectedTab.class, UpdateFavoriteTab.class, FetchSelectedPackEvent.class, StickerStoreClickEvent.class, OpenToStickerPackEvent.class, BackPressEvent.class, DrawerExpandStatusChangedEvent.class, RemoveRecentStickerEvent.class, ActivateEvent.class, ActivateStickers.class, ActivityResultEvent.class, UpdateStickerTabData.class, AfterSoftInputClosedEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "StickerPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException {
        ComposerEvent composerEventA00;
        String str;
        Boolean bool;
        C6FP c6fp;
        Long lValueOf;
        C141366jS c141366jS;
        if (composerEvent instanceof ActivateStickers) {
            A00();
            C70H c70h = (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class);
            InterfaceC146526si interfaceC146526si = this.A0L;
            InterfaceC146526si interfaceC146526si2 = this.A0P;
            EC8 ec8 = this.A0R;
            EC8 ec82 = this.A0Q;
            InterfaceC22131AgH interfaceC22131AgH = (InterfaceC22131AgH) this.A0F.A00;
            ActivateStickers activateStickers = (ActivateStickers) composerEvent;
            String str2 = this.A0U;
            C146906tL c146906tL = this.A0C;
            C146906tL c146906tL2 = this.A0E;
            C146906tL c146906tL3 = this.A0D;
            boolean z = this.A0X;
            C146906tL c146906tL4 = this.A0B;
            C146906tL c146906tL5 = this.A0A;
            InterfaceC163037jn interfaceC163037jn = AbstractC147486uJ.A00;
            C24750yX.A0G(c137236bs, 0);
            AbstractC93764aE.A0k(2, c70h, interfaceC146526si, interfaceC146526si2);
            AbstractC93764aE.A14(ec8, ec82, interfaceC22131AgH);
            C24750yX.A0G(activateStickers, 8);
            AbstractC93764aE.A15(c146906tL, c146906tL2, c146906tL3);
            C24750yX.A0G(c146906tL4, 14);
            C24750yX.A0G(c146906tL5, 15);
            C146906tL.A01(c146906tL3, activateStickers.A01);
            if (z) {
                C167927tO c167927tO = (C167927tO) c146906tL4.A00;
                if (c167927tO != null) {
                    c167927tO.A01 = null;
                    c167927tO.A02.set(false);
                }
                C167927tO c167927tO2 = (C167927tO) c146906tL5.A00;
                if (c167927tO2 != null) {
                    c167927tO2.A01 = null;
                    c167927tO2.A02.set(false);
                }
            }
            if (c70h.A05) {
                composerEventA00 = activateStickers.A00;
                if (composerEventA00 == null) {
                    return;
                }
            } else {
                c146906tL.A00 = false;
                c146906tL2.A00 = false;
                AbstractC93754aD.A1I(c137236bs, C80L.A07);
                ComposerEvent composerEvent2 = activateStickers.A00;
                if (c70h.A08) {
                    interfaceC22131AgH.ATd(composerEvent2, interfaceC146526si, interfaceC146526si2, ec8, ec82, AbstractC93734aB.A1C(c137236bs));
                } else {
                    if (z) {
                        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c137236bs);
                        Integer num = C0RG.A0C;
                        Bundle bundle = Bundle.EMPTY;
                        C24750yX.A0D(bundle);
                        interfaceC22131AgH.ATq(ec8.AWD(bundle), num, "recent_stickers_id", weakReferenceA1C);
                    }
                    if (composerEvent2 != null) {
                        AbstractC167517se.A02(c137236bs, composerEvent2);
                    }
                }
                C70G c70g = new C70G(c70h);
                c70g.A05 = true;
                String strA0e = C18O.A0e();
                c70g.A03 = strA0e;
                C2N6.A07(strA0e, "stickerImpressionId");
                interfaceC1518978u.Cvj(new C70H(c70g));
                COQ coq = COQ.A08;
                ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "composer_surface", (Object) "row_selector");
                C24750yX.A0C(immutableMapM424of);
                AbstractC167517se.A02(c137236bs, new StickerLoggingEvent(coq, immutableMapM424of));
                C155007Lv c155007Lv = new C155007Lv();
                c155007Lv.A00();
                c155007Lv.A01(str2 != null ? str2.hashCode() : 0);
                Integer num2 = C0RG.A01;
                C24750yX.A0G(num2, 0);
                c155007Lv.A00 = num2;
                composerEventA00 = new C1516973w(c155007Lv);
            }
        } else {
            if (composerEvent instanceof FetchSelectedPackEvent) {
                A00();
                AbstractC147486uJ.A06(this.A03, c137236bs, (FetchSelectedPackEvent) composerEvent, (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class));
                return;
            }
            if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
                A00();
                boolean z2 = this.A0Y;
                DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                C70H c70h2 = (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class);
                C70B c70b = (C70B) interfaceC1518978u.AWb(C70B.class);
                C146906tL c146906tL6 = this.A0D;
                InterfaceC163037jn interfaceC163037jn2 = AbstractC147486uJ.A00;
                C24750yX.A0G(c137236bs, 0);
                C18O.A1M(drawerExpandStatusChangedEvent, 3, c70h2);
                C24750yX.A0G(c146906tL6, 6);
                if (!c70h2.A05 || c70h2.A07 == drawerExpandStatusChangedEvent.isExpanded || !C24750yX.areEqual(c146906tL6.A00, true)) {
                    return;
                }
                ImmutableList immutableListA01 = AbstractC147486uJ.A01(c70h2, drawerExpandStatusChangedEvent.isExpanded);
                C70G c70g2 = new C70G(c70h2);
                c70g2.A02 = immutableListA01;
                C2N6.A07(immutableListA01, "stickerTabs");
                c70g2.A07 = drawerExpandStatusChangedEvent.isExpanded;
                interfaceC1518978u.Cvj(new C70H(c70g2));
                if (!drawerExpandStatusChangedEvent.isExpanded) {
                    AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                    AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
                } else if (c70b != null) {
                    interfaceC1518978u.Cvj(new C70B(c70b.A00, c70b.A01, true, c70b.A03));
                }
                if (z2) {
                    return;
                } else {
                    composerEventA00 = new UpdateSoftInputMode(drawerExpandStatusChangedEvent.isExpanded ? 48 : 16);
                }
            } else {
                if (composerEvent instanceof ActivateEvent) {
                    A00();
                    AbstractC147486uJ.A0G(interfaceC1518978u, c137236bs, this.A0E, this.A0C, this.A0D, (C70H) interfaceC1518978u.AW9(C70H.class), this.A0U, this.A0Y);
                    return;
                }
                if (composerEvent instanceof AfterSoftInputClosedEvent) {
                    A00();
                    C70B c70b2 = (C70B) interfaceC1518978u.AWb(C70B.class);
                    InterfaceC163037jn interfaceC163037jn3 = AbstractC147486uJ.A00;
                    if (c70b2 != null) {
                        interfaceC1518978u.Cvj(new C70B(c70b2.A00, c70b2.A01, false, c70b2.A03));
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof BackPressEvent) {
                    A00();
                    InterfaceC30135E9v interfaceC30135E9v = this.A08;
                    boolean z3 = this.A0Y;
                    String str3 = this.A0U;
                    C70H c70h3 = (C70H) interfaceC1518978u.AW9(C70H.class);
                    C146906tL c146906tL7 = this.A0E;
                    C146906tL c146906tL8 = this.A0C;
                    C146906tL c146906tL9 = this.A0D;
                    InterfaceC163037jn interfaceC163037jn4 = AbstractC147486uJ.A00;
                    C24750yX.A0G(c137236bs, 0);
                    C24750yX.A0G(c70h3, 5);
                    C24750yX.A0G(c146906tL7, 6);
                    C24750yX.A0G(c146906tL8, 7);
                    C24750yX.A0G(c146906tL9, 8);
                    if ((c70h3.A05 && c70h3.A07 && interfaceC30135E9v != null && interfaceC30135E9v.AGj()) || AbstractC147486uJ.A0G(interfaceC1518978u, c137236bs, c146906tL7, c146906tL8, c146906tL9, c70h3, str3, z3)) {
                        AbstractC167517se.A00(c137236bs);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof UpdateSelectedTab) {
                    A00();
                    AbstractC147486uJ.A05(this.A03, interfaceC1518978u, c137236bs, (UpdateSelectedTab) composerEvent, this.A0H, (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class), (InterfaceC22131AgH) this.A0F.A00, (C167977tT) this.A0G.A00, (C167927tO) this.A0B.A00, (C167927tO) this.A0A.A00, this.A0N, this.A0M, this.A0O, this.A0W);
                    return;
                }
                if ((composerEvent instanceof DataSourceComposerEvent) && (((DataSourceComposerEvent) composerEvent).A00 instanceof Capabilities)) {
                    A00();
                    C70H c70h4 = (C70H) interfaceC1518978u.AW9(C70H.class);
                    ThreadKey threadKey = this.A04;
                    C146646su c146646su = this.A06;
                    C167927tO c167927tO3 = (C167927tO) this.A0B.A00;
                    C167927tO c167927tO4 = (C167927tO) this.A0A.A00;
                    InterfaceC163037jn interfaceC163037jn5 = AbstractC147486uJ.A00;
                    C24750yX.A0G(capabilities, 1);
                    C24750yX.A0G(c70h4, 2);
                    C24750yX.A0G(c167927tO3, 5);
                    C24750yX.A0G(c167927tO4, 6);
                    if (c70h4.A05) {
                        A01(threadKey, c146646su, capabilities, interfaceC1518978u, c70h4, c167927tO3, c167927tO4);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof UpdateStickerTabData) {
                    A00();
                    AbstractC147486uJ.A04(this.A03, this.A04, this.A06, capabilities, interfaceC1518978u, c137236bs, (UpdateStickerTabData) composerEvent, this.A0H, (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class), (InterfaceC22131AgH) this.A0F.A00, (C167977tT) this.A0G.A00, this.A0K, this.A0J, (C167927tO) this.A0B.A00, (C167927tO) this.A0A.A00, this.A0N, this.A0M, this.A0O, this.A0U, this.A0V, this.A0W);
                    return;
                }
                if (composerEvent instanceof UpdateFavoriteTab) {
                    A00();
                    C147696uf c147696uf = this.A0T;
                    Object obj = this.A0F.A00;
                    Object obj2 = this.A0A.A00;
                    InterfaceC163037jn interfaceC163037jn6 = AbstractC147486uJ.A00;
                    AbstractC93764aE.A0j(0, c137236bs, obj, obj2);
                    if (c147696uf != null) {
                        c147696uf.A00 = new C187348rc(12, obj2, c137236bs, obj);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof StickerClickEvent) {
                    A00();
                    FbUserSession fbUserSession = this.A03;
                    StickerClickEvent stickerClickEvent = (StickerClickEvent) composerEvent;
                    C167927tO c167927tO5 = (C167927tO) this.A0B.A00;
                    C113775Vj c113775Vj = this.A05;
                    int i = this.A02;
                    InterfaceC30135E9v interfaceC30135E9v2 = this.A08;
                    C70H c70h5 = (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class);
                    ThreadKey threadKey2 = this.A04;
                    InterfaceC163037jn interfaceC163037jn7 = this.A09;
                    C146906tL c146906tL10 = this.A0C;
                    InterfaceC163037jn interfaceC163037jn8 = AbstractC147486uJ.A00;
                    C24750yX.A0G(c137236bs, 0);
                    AbstractC93764aE.A0j(1, fbUserSession, stickerClickEvent, c167927tO5);
                    AbstractC93744aC.A1L(c70h5, 7, c146906tL10);
                    AbstractC272018e.A05(69268);
                    Sticker sticker = stickerClickEvent.A00;
                    if (!C174048Ar.A01(sticker)) {
                        c167927tO5.add(sticker);
                    }
                    Integer num3 = C0RG.A01;
                    AbstractC167517se.A02(c137236bs, C7VP.A00(num3));
                    long jA00 = AbstractC09130Jc.A00();
                    String strValueOf = String.valueOf(jA00);
                    String strA01 = c113775Vj != null ? c113775Vj.A01(i) : null;
                    C24750yX.A0G(strValueOf, 2);
                    boolean zA00 = AbstractC184588mE.A00(sticker);
                    AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                    anonymousClass813.A03(zA00 ? C18M.A00(174) : "sticker");
                    Integer num4 = C0RG.A15;
                    anonymousClass813.A04(AbstractC147366u7.A00(num4));
                    anonymousClass813.A00 = 1;
                    Long lValueOf2 = Long.valueOf(jA00);
                    anonymousClass813.A02(lValueOf2);
                    AbstractC93764aE.A10(c137236bs, anonymousClass813, strValueOf);
                    if (threadKey2 != null && interfaceC163037jn7 != null) {
                        interfaceC163037jn7.DCQ(threadKey2, lValueOf2);
                    }
                    boolean z4 = false;
                    if (zA00) {
                        bool = false;
                        C118365ha c118365ha = new C118365ha();
                        c118365ha.A0A = strValueOf;
                        c118365ha.A09 = strA01;
                        C130776Dg c130776Dg = new C130776Dg();
                        c130776Dg.A0K = false;
                        c130776Dg.A0C = num3;
                        c130776Dg.A0M = true;
                        c130776Dg.A0F = "image/webp";
                        c130776Dg.A01(String.valueOf(sticker.A07));
                        c130776Dg.A01 = 512;
                        c130776Dg.A02 = 512;
                        str = sticker.A0D;
                        c130776Dg.A0E = str;
                        c118365ha.A00 = AbstractC93734aB.A0y(new Photo(c130776Dg));
                        c6fp = c118365ha;
                    } else {
                        C6FP c6fp2 = new C6FP();
                        str = sticker.A0D;
                        c6fp2.A05(str);
                        c6fp2.A00 = sticker;
                        c6fp2.A0A = strValueOf;
                        c6fp2.A09 = strA01;
                        if (threadKey2 != null && threadKey2.A1T()) {
                            z4 = true;
                        }
                        c6fp2.A01 = Boolean.valueOf(z4);
                        bool = null;
                        c6fp = c6fp2;
                    }
                    boolean zA01 = sticker.A01();
                    Integer numA00 = !zA01 ? null : C7VH.A00(fbUserSession);
                    if (zA01) {
                        AbstractC272018e.A05(68513);
                        lValueOf = (!C157607aJ.A00(fbUserSession) || (c141366jS = ((AvatarConfigRepository) C1C7.A05(fbUserSession, 67685)).A00) == null) ? null : Long.valueOf(c141366jS.A02);
                    } else {
                        lValueOf = null;
                    }
                    c6fp.A01(C5WU.A00, new StickerPackMetadata(bool, numA00, lValueOf, sticker.A0F, str, null, false));
                    String strA00 = AbstractC147366u7.A00(num4);
                    AbstractC167517se.A02(c137236bs, AbstractC1519979g.A00(c6fp, strA00, strA00));
                    if (!C24750yX.areEqual(c146906tL10.A00, true)) {
                        c146906tL10.A00 = true;
                    }
                    if (c70h5.A05 && c70h5.A07 && interfaceC30135E9v2 != null) {
                        interfaceC30135E9v2.AGj();
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof ActivityResultEvent) {
                    A00();
                    AbstractC147486uJ.A07((ActivityResultEvent) composerEvent, c137236bs, (InterfaceC22131AgH) this.A0F.A00, this.A0R);
                    return;
                }
                if (composerEvent instanceof StickerStoreClickEvent) {
                    A00();
                    AnonymousClass799 anonymousClass799 = this.A07;
                    C70H c70h6 = (C70H) InterfaceC1518978u.A00(interfaceC1518978u, C70H.class);
                    InterfaceC163037jn interfaceC163037jn9 = AbstractC147486uJ.A00;
                    C24750yX.A0G(c137236bs, 0);
                    C18O.A1M(anonymousClass799, 2, c70h6);
                    C70G c70g3 = new C70G(c70h6);
                    c70g3.A05 = false;
                    c70g3.A08 = true;
                    interfaceC1518978u.Cvj(new C70H(c70g3));
                    AbstractC167517se.A02(c137236bs, DeactivateAllEvent.A03);
                    Bundle bundle2 = Bundle.EMPTY;
                    C24750yX.A0D(bundle2);
                    anonymousClass799.A00(bundle2);
                    return;
                }
                if (composerEvent instanceof StickerTagClickEvent) {
                    A00();
                    AbstractC147486uJ.A0D(c137236bs, this.A0E, (StickerTagClickEvent) composerEvent);
                    return;
                }
                if (composerEvent instanceof OpenToStickerPackEvent) {
                    A00();
                    InterfaceC21900AcK interfaceC21900AcKAW9 = interfaceC1518978u.AW9(C70H.class);
                    Preconditions.checkNotNull(interfaceC21900AcKAW9);
                    AbstractC147486uJ.A08(this.A07, interfaceC1518978u, c137236bs, (OpenToStickerPackEvent) composerEvent, (C70H) interfaceC21900AcKAW9, this.A0I);
                    return;
                }
                if (!(composerEvent instanceof RemoveRecentStickerEvent)) {
                    return;
                }
                A00();
                RemoveRecentStickerEvent removeRecentStickerEvent = (RemoveRecentStickerEvent) composerEvent;
                C167927tO c167927tO6 = (C167927tO) this.A0B.A00;
                InterfaceC163037jn interfaceC163037jn10 = AbstractC147486uJ.A00;
                AbstractC93764aE.A13(c137236bs, removeRecentStickerEvent, c167927tO6);
                c167927tO6.Co0(removeRecentStickerEvent.A00);
                composerEventA00 = C7VQ.A00(C0RG.A0C, removeRecentStickerEvent.A01, removeRecentStickerEvent.A02);
            }
        }
        AbstractC167517se.A02(c137236bs, composerEventA00);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}

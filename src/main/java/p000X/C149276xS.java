package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.emoji.event.FetchRecentEmojisEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.rowselector.event.ActivateRowSelectorPluginEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.composer.suggested.event.ActivateSuggested;
import com.facebook.xapp.messaging.composer.suggested.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedGifClickEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedRecentStickerQueryFinishedEvent;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedStickerClickEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;

/* renamed from: X.6xS */
/* loaded from: classes4.dex */
public final class C149276xS implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final int A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final C113775Vj A05;
    public final InterfaceC30135E9v A06;
    public final EC8 A0A;
    public final EC8 A0B;
    public final String A0C;
    public final boolean A0D;
    public final C146906tL A08 = new C146906tL();
    public final C146906tL A07 = new C146906tL();
    public final C146906tL A09 = new C146906tL();

    public C149276xS(C149246xP c149246xP) {
        EC8 ec8 = c149246xP.A06;
        Preconditions.checkNotNull(ec8);
        this.A0B = ec8;
        this.A05 = c149246xP.A03;
        this.A06 = c149246xP.A04;
        Boolean boolValueOf = Boolean.valueOf(c149246xP.A08);
        Preconditions.checkNotNull(boolValueOf);
        this.A0D = boolValueOf.booleanValue();
        Integer numValueOf = Integer.valueOf(c149246xP.A00);
        Preconditions.checkNotNull(numValueOf);
        this.A02 = numValueOf.intValue();
        this.A04 = c149246xP.A02;
        this.A0A = c149246xP.A05;
        FbUserSession fbUserSession = c149246xP.A01;
        Preconditions.checkNotNull(fbUserSession);
        this.A03 = fbUserSession;
        this.A0C = c149246xP.A07;
        this.A00 = null;
    }

    private void A00() {
        if (this.A01) {
            return;
        }
        EC8 ec8 = this.A0B;
        EC8 ec82 = this.A0A;
        C146906tL c146906tL = this.A09;
        C146906tL c146906tL2 = this.A08;
        C146906tL c146906tL3 = this.A07;
        C24750yX.A0G(ec8, 1);
        C24750yX.A0G(c146906tL, 3);
        C24750yX.A0G(c146906tL2, 4);
        C24750yX.A0G(c146906tL3, 5);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16421);
        c146906tL.A00 = new C80F();
        c146906tL2.A00 = new C167927tO(ec8, executorService, C160717fx.A00);
        c146906tL3.A00 = ec82 != null ? new C167927tO(ec82, executorService, E30.A00) : null;
        this.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DrawerExpandStatusChangedEvent.class, ActivateEvent.class, AfterSoftInputClosedEvent.class, SuggestedRecentStickerQueryFinishedEvent.class, ActivityResultEvent.class, SuggestedGifClickEvent.class, SuggestedStickerClickEvent.class, BackPressEvent.class, ActivateSuggested.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "SuggestedPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v32, types: [X.7aj] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v36, types: [X.7aj] */
    /* JADX WARN: Type inference failed for: r1v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v40, types: [X.7aj] */
    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
        String str;
        C6FP c6fp;
        ComposerEvent composerEventA00;
        boolean z;
        C157847aj c157847aj;
        InterfaceC21900AcK c70b;
        C157847aj c157847aj2;
        if (!(composerEvent instanceof ActivateSuggested)) {
            if (composerEvent instanceof ActivateEvent) {
                A00();
                C80G.A00(interfaceC1518978u, c137236bs, (C1509770r) interfaceC1518978u.AW9(C1509770r.class), this.A0C, this.A0D);
                return;
            }
            if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
                A00();
                boolean z2 = this.A0D;
                DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                C1509770r c1509770r = (C1509770r) interfaceC1518978u.AW9(C1509770r.class);
                C70B c70b2 = (C70B) interfaceC1518978u.AWb(C70B.class);
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(drawerExpandStatusChangedEvent, 3);
                C24750yX.A0G(c1509770r, 4);
                if (!c1509770r.A01) {
                    return;
                }
                boolean z3 = c1509770r.A02;
                boolean z4 = drawerExpandStatusChangedEvent.isExpanded;
                if (z3 == z4) {
                    return;
                }
                if (!z4) {
                    AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                    AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
                } else if (c70b2 != null) {
                    C70B.A00(interfaceC1518978u, c70b2);
                }
                if (!z2) {
                    AbstractC93744aC.A1K(c137236bs, drawerExpandStatusChangedEvent.isExpanded ? 48 : 16);
                }
                C157847aj c157847aj3 = new C157847aj(c1509770r);
                c157847aj3.A02 = drawerExpandStatusChangedEvent.isExpanded;
                c157847aj2 = c157847aj3;
            } else {
                if (composerEvent instanceof AfterSoftInputClosedEvent) {
                    A00();
                    C24750yX.A0G(interfaceC1518978u, 1);
                    C70B c70b3 = (C70B) interfaceC1518978u.AWb(C70B.class);
                    if (c70b3 != null) {
                        c70b = new C70B(c70b3.A00, c70b3.A01, false, c70b3.A03);
                        interfaceC1518978u.Cvj(c70b);
                        return;
                    }
                    return;
                }
                if (composerEvent instanceof ActivityResultEvent) {
                    A00();
                    ActivityResultEvent activityResultEvent = (ActivityResultEvent) composerEvent;
                    interfaceC1518978u.AW9(C1509770r.class);
                    AnonymousClass704 anonymousClass704 = (AnonymousClass704) interfaceC1518978u.AW9(AnonymousClass704.class);
                    C24750yX.A0G(c137236bs, 0);
                    z = true;
                    C24750yX.A0G(activityResultEvent, 1);
                    C24750yX.A0G(anonymousClass704, 4);
                    if (activityResultEvent.A01 != -1 || activityResultEvent.A00 != 7378) {
                        return;
                    }
                    if (!anonymousClass704.A02) {
                        AbstractC167517se.A02(c137236bs, ActivateRowSelectorPluginEvent.A03);
                    }
                    C1509770r c1509770r2 = (C1509770r) interfaceC1518978u.AWb(C1509770r.class);
                    C157847aj c157847aj4 = c1509770r2 != null ? new C157847aj(c1509770r2) : new Object();
                    c157847aj4.A01 = true;
                    c157847aj = c157847aj4;
                } else if (composerEvent instanceof SuggestedRecentStickerQueryFinishedEvent) {
                    A00();
                    interfaceC1518978u.AW9(C1509770r.class);
                    String str2 = this.A0C;
                    z = false;
                    C24750yX.A0G(c137236bs, 0);
                    C154997Lu c154997Lu = new C154997Lu();
                    c154997Lu.A00();
                    c154997Lu.A01(str2 != null ? str2.hashCode() : 0);
                    AbstractC167517se.A02(c137236bs, new C1517073x(c154997Lu));
                    C1509770r c1509770r3 = (C1509770r) interfaceC1518978u.AWb(C1509770r.class);
                    C157847aj c157847aj5 = c1509770r3 != null ? new C157847aj(c1509770r3) : new Object();
                    c157847aj5.A01 = true;
                    c157847aj = c157847aj5;
                } else {
                    if (composerEvent instanceof BackPressEvent) {
                        A00();
                        InterfaceC30135E9v interfaceC30135E9v = this.A06;
                        boolean z5 = this.A0D;
                        String str3 = this.A0C;
                        C1509770r c1509770r4 = (C1509770r) interfaceC1518978u.AW9(C1509770r.class);
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(c1509770r4, 5);
                        if ((c1509770r4.A01 && c1509770r4.A02 && interfaceC30135E9v != null && interfaceC30135E9v.AGj()) || C80G.A00(interfaceC1518978u, c137236bs, c1509770r4, str3, z5)) {
                            AbstractC167517se.A00(c137236bs);
                            return;
                        }
                        return;
                    }
                    if (composerEvent instanceof SuggestedGifClickEvent) {
                        A00();
                        SuggestedGifClickEvent suggestedGifClickEvent = (SuggestedGifClickEvent) composerEvent;
                        C113775Vj c113775Vj = this.A05;
                        int i = this.A02;
                        C80F c80f = (C80F) this.A09.A00;
                        C167927tO c167927tO = (C167927tO) this.A07.A00;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(suggestedGifClickEvent, 1);
                        C24750yX.A0G(c80f, 4);
                        if (c167927tO != null) {
                            c167927tO.add(suggestedGifClickEvent.A01);
                        }
                        COP cop = COP.A06;
                        ImmutableMap immutableMap = RegularImmutableMap.A03;
                        C24750yX.A0C(immutableMap);
                        AbstractC167517se.A02(c137236bs, C7VK.A00(cop, suggestedGifClickEvent.A00, immutableMap, suggestedGifClickEvent.A02, suggestedGifClickEvent.A03, -1));
                        String strA0j = AbstractC93744aC.A0j();
                        String strA01 = c113775Vj != null ? c113775Vj.A01(i) : null;
                        C24750yX.A0G(strA0j, 2);
                        MessengerExternalMediaResource messengerExternalMediaResource = suggestedGifClickEvent.A01;
                        C118365ha c118365haA00 = c80f.A00(messengerExternalMediaResource);
                        AbstractC167517se.A02(c137236bs, C7VP.A00(C0RG.A0C));
                        boolean z6 = C80G.A00;
                        AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                        anonymousClass813.A03("gif");
                        anonymousClass813.A04(AbstractC147366u7.A00(C0RG.A1G));
                        Long lA0g = AbstractC18180ln.A0g(strA0j);
                        if (z6) {
                            anonymousClass813.A02(lA0g);
                            anonymousClass813.A00 = 1;
                            new C29698Dwr(messengerExternalMediaResource.A00, 7).invoke(anonymousClass813);
                            AbstractC93764aE.A10(c137236bs, anonymousClass813, strA0j);
                        } else {
                            anonymousClass813.A02(lA0g);
                            AbstractC93764aE.A10(c137236bs, anonymousClass813, strA0j);
                        }
                        c118365haA00.A09 = strA01;
                        c118365haA00.A0A = strA0j;
                        composerEventA00 = AbstractC1519979g.A00(c118365haA00, AbstractC147366u7.A00(C0RG.A00), null);
                    } else {
                        if (!(composerEvent instanceof SuggestedStickerClickEvent)) {
                            return;
                        }
                        A00();
                        SuggestedStickerClickEvent suggestedStickerClickEvent = (SuggestedStickerClickEvent) composerEvent;
                        C113775Vj c113775Vj2 = this.A05;
                        int i2 = this.A02;
                        C167927tO c167927tO2 = (C167927tO) this.A08.A00;
                        ThreadKey threadKey = this.A04;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(suggestedStickerClickEvent, 1);
                        C24750yX.A0G(c167927tO2, 4);
                        String strValueOf = String.valueOf(AbstractC09130Jc.A00());
                        Boolean bool = null;
                        String strA012 = c113775Vj2 != null ? c113775Vj2.A01(i2) : null;
                        C24750yX.A0G(strValueOf, 2);
                        Sticker sticker = suggestedStickerClickEvent.A00;
                        boolean zA00 = AbstractC184588mE.A00(sticker);
                        c167927tO2.add(sticker);
                        Integer num = C0RG.A01;
                        AbstractC167517se.A02(c137236bs, C7VP.A00(num));
                        boolean z7 = C80G.A00;
                        String strA00 = C18M.A00(174);
                        AnonymousClass813 anonymousClass8132 = new AnonymousClass813();
                        if (z7) {
                            if (!zA00) {
                                strA00 = "sticker";
                            }
                            anonymousClass8132.A03(strA00);
                            anonymousClass8132.A04(AbstractC147366u7.A00(C0RG.A1O));
                            anonymousClass8132.A01(strValueOf.hashCode());
                            anonymousClass8132.A00 = 1;
                            anonymousClass8132.A02(AbstractC18180ln.A0g(strValueOf));
                            AbstractC167517se.A02(c137236bs, new C1513872m(anonymousClass8132));
                        } else {
                            if (!zA00) {
                                strA00 = "sticker";
                            }
                            anonymousClass8132.A03(strA00);
                            anonymousClass8132.A04(AbstractC147366u7.A00(C0RG.A1O));
                            AbstractC93764aE.A0z(c137236bs, anonymousClass8132, strValueOf);
                        }
                        if (zA00) {
                            bool = false;
                            C118365ha c118365ha = new C118365ha();
                            c118365ha.A0A = strValueOf;
                            c118365ha.A09 = strA012;
                            C130776Dg c130776Dg = new C130776Dg();
                            c130776Dg.A0K = false;
                            c130776Dg.A0C = num;
                            c130776Dg.A0M = true;
                            c130776Dg.A0F = "image/webp";
                            c130776Dg.A01(String.valueOf(sticker.A07));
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
                            c6fp2.A09 = strA012;
                            c6fp2.A01 = Boolean.valueOf(threadKey != null && threadKey.A1T());
                            c6fp = c6fp2;
                        }
                        c6fp.A01(C5WU.A00, new StickerPackMetadata(bool, null, null, sticker.A0F, str, null, false));
                        composerEventA00 = AbstractC1519979g.A00(c6fp, AbstractC147366u7.A00(C0RG.A00), null);
                    }
                }
                c157847aj.A04 = z;
                c157847aj2 = c157847aj;
            }
            c70b = new C1509770r(c157847aj2);
            interfaceC1518978u.Cvj(c70b);
            return;
        }
        A00();
        C1509770r c1509770r5 = (C1509770r) interfaceC1518978u.AW9(C1509770r.class);
        FbUserSession fbUserSession = this.A03;
        String str4 = this.A0C;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c1509770r5, 2);
        C24750yX.A0G(fbUserSession, 3);
        if (c1509770r5.A01) {
            return;
        }
        C1509770r c1509770r6 = (C1509770r) interfaceC1518978u.AWb(C1509770r.class);
        C157847aj c157847aj6 = c1509770r6 != null ? new C157847aj(c1509770r6) : new Object();
        c157847aj6.A01 = true;
        interfaceC1518978u.Cvj(new C1509770r(c157847aj6));
        C80G.A00 = C18N.A1X(C1CO.A08(), 36322894905101821L);
        AbstractC167517se.A02(c137236bs, FetchRecentEmojisEvent.A00);
        COQ coq = COQ.A0B;
        ImmutableMap immutableMap2 = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap2);
        AbstractC167517se.A02(c137236bs, new StickerLoggingEvent(coq, immutableMap2));
        C155007Lv c155007Lv = new C155007Lv();
        c155007Lv.A00();
        c155007Lv.A01(C18P.A06(str4));
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 0);
        c155007Lv.A00 = num2;
        composerEventA00 = new C1516973w(c155007Lv);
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

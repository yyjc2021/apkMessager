package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.gif.event.ActivateGif;
import com.facebook.xapp.messaging.composer.gif.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifClickEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifImpressionEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifLongPressEvent;
import com.facebook.xapp.messaging.composer.gif.event.GifTabTapEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchOnRanQueryEvent;
import com.facebook.xapp.messaging.contentsearch.events.ContentSearchStartedEvent;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;

/* renamed from: X.6uH */
/* loaded from: classes4.dex */
public final class C147466uH implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final int A02;
    public final FbUserSession A03;
    public final C113775Vj A04;
    public final InterfaceC30135E9v A05;
    public final EAP A06;
    public final C146906tL A07;
    public final C146906tL A08;
    public final C146906tL A09;
    public final C146906tL A0A;
    public final EC8 A0B;
    public final C147136ti A0C;
    public final String A0D;
    public final String A0E;
    public final boolean A0F;

    public C147466uH(C147446uF c147446uF) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = false;
        this.A0A = c146906tL;
        this.A07 = new C146906tL();
        C146906tL c146906tL2 = new C146906tL();
        c146906tL2.A00 = false;
        this.A09 = c146906tL2;
        this.A08 = new C146906tL();
        C147136ti c147136ti = c147446uF.A06;
        Preconditions.checkNotNull(c147136ti);
        this.A0C = c147136ti;
        this.A04 = c147446uF.A02;
        this.A05 = c147446uF.A03;
        Boolean boolValueOf = Boolean.valueOf(c147446uF.A09);
        Preconditions.checkNotNull(boolValueOf);
        this.A0F = boolValueOf.booleanValue();
        String str = c147446uF.A08;
        Preconditions.checkNotNull(str);
        this.A0E = str;
        Integer numValueOf = Integer.valueOf(c147446uF.A00);
        Preconditions.checkNotNull(numValueOf);
        this.A02 = numValueOf.intValue();
        this.A06 = c147446uF.A04;
        this.A0B = c147446uF.A05;
        FbUserSession fbUserSession = c147446uF.A01;
        Preconditions.checkNotNull(fbUserSession);
        this.A03 = fbUserSession;
        this.A0D = c147446uF.A07;
        this.A00 = null;
    }

    private void A00() {
        if (this.A01) {
            return;
        }
        EC8 ec8 = this.A0B;
        C146906tL c146906tL = this.A08;
        C146906tL c146906tL2 = this.A07;
        C146906tL c146906tL3 = this.A0A;
        C24750yX.A0G(c146906tL, 2);
        C24750yX.A0G(c146906tL2, 3);
        C24750yX.A0G(c146906tL3, 4);
        c146906tL.A00 = new C80F();
        c146906tL2.A00 = ec8 != null ? new C167927tO(ec8, (ExecutorService) C272118f.A01(16421), C29948E2p.A00) : null;
        c146906tL3.A00 = C18N.A0g();
        this.A01 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(GifImpressionEvent.class, ContentSearchOnRanQueryEvent.class, GifTabTapEvent.class, PauseActivityEvent.class, GifLongPressEvent.class, AfterSoftInputClosedEvent.class, GifClickEvent.class, BackPressEvent.class, ActivateGif.class, DrawerExpandStatusChangedEvent.class, ContentSearchStartedEvent.class, ActivateEvent.class, AnonymousClass755.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "GifPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws ExecutionException, InterruptedException, TimeoutException {
        ComposerEvent composerEventA00;
        InterfaceC21900AcK c70b;
        boolean z;
        C7YR c7yr;
        COP cop;
        COP cop2;
        String str;
        COS cos;
        String str2;
        int i;
        ImmutableMap immutableMap;
        if (!(composerEvent instanceof ActivateGif)) {
            if (composerEvent instanceof ActivateEvent) {
                A00();
                AbstractC147456uG.A00(interfaceC1518978u, c137236bs, (C70E) interfaceC1518978u.AW9(C70E.class), this.A0A, this.A09, this.A0C, this.A0D, this.A0F);
                return;
            }
            if (composerEvent instanceof GifTabTapEvent) {
                A00();
                GifTabTapEvent gifTabTapEvent = (GifTabTapEvent) composerEvent;
                C147136ti c147136ti = this.A0C;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(gifTabTapEvent, 1);
                C24750yX.A0G(c147136ti, 2);
                cop2 = COP.A07;
                str = null;
                cos = gifTabTapEvent.A00;
                immutableMap = RegularImmutableMap.A03;
                str2 = "";
            } else {
                if (!(composerEvent instanceof GifLongPressEvent)) {
                    if (composerEvent instanceof GifImpressionEvent) {
                        A00();
                        GifImpressionEvent gifImpressionEvent = (GifImpressionEvent) composerEvent;
                        C147136ti c147136ti2 = this.A0C;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(gifImpressionEvent, 1);
                        C24750yX.A0G(c147136ti2, 2);
                        cop2 = COP.A03;
                        str = null;
                        cos = gifImpressionEvent.A01;
                        str2 = gifImpressionEvent.A03;
                        i = gifImpressionEvent.A00;
                        immutableMap = RegularImmutableMap.A03;
                        composerEventA00 = C7VK.A00(cop2, cos, immutableMap, str2, str, i);
                        AbstractC167517se.A02(c137236bs, composerEventA00);
                        return;
                    }
                    if (composerEvent instanceof GifClickEvent) {
                        A00();
                        GifClickEvent gifClickEvent = (GifClickEvent) composerEvent;
                        C147136ti c147136ti3 = this.A0C;
                        C113775Vj c113775Vj = this.A04;
                        String str3 = this.A0E;
                        int i2 = this.A02;
                        C80F c80f = (C80F) this.A08.A00;
                        C167927tO c167927tO = (C167927tO) this.A07.A00;
                        C146906tL c146906tL = this.A09;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(gifClickEvent, 1);
                        C24750yX.A0G(c147136ti3, 2);
                        C24750yX.A0G(str3, 4);
                        C24750yX.A0G(c80f, 6);
                        C24750yX.A0G(c146906tL, 8);
                        MessengerExternalMediaResource messengerExternalMediaResource = gifClickEvent.A01;
                        C118365ha c118365haA00 = c80f.A00(messengerExternalMediaResource);
                        if (c167927tO != null) {
                            c167927tO.add(messengerExternalMediaResource);
                        }
                        AbstractC167517se.A02(c137236bs, C7VK.A00(COP.A06, gifClickEvent.A00, RegularImmutableMap.A03, gifClickEvent.A02, gifClickEvent.A03, -1));
                        AbstractC167517se.A02(c137236bs, C7VP.A00(C0RG.A0C));
                        String strA0j = AbstractC93744aC.A0j();
                        String strA01 = c113775Vj != null ? c113775Vj.A01(i2) : null;
                        C24750yX.A0G(strA0j, 2);
                        c118365haA00.A09 = strA01;
                        c118365haA00.A0A = strA0j;
                        AnonymousClass813 anonymousClass813 = new AnonymousClass813();
                        anonymousClass813.A03("gif");
                        anonymousClass813.A04(str3);
                        anonymousClass813.A00 = 1;
                        new C29698Dwr(messengerExternalMediaResource.A00, 7).invoke(anonymousClass813);
                        AbstractC93764aE.A0z(c137236bs, anonymousClass813, strA0j);
                        AbstractC167517se.A02(c137236bs, new SendMessageEvent(c118365haA00, str3, null));
                        C146906tL.A01(c146906tL, true);
                        return;
                    }
                    if (composerEvent instanceof ContentSearchOnRanQueryEvent) {
                        A00();
                        ContentSearchOnRanQueryEvent contentSearchOnRanQueryEvent = (ContentSearchOnRanQueryEvent) composerEvent;
                        C147136ti c147136ti4 = this.A0C;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(contentSearchOnRanQueryEvent, 1);
                        C24750yX.A0G(c147136ti4, 2);
                        Integer num = contentSearchOnRanQueryEvent.A00;
                        Integer num2 = C0RG.A01;
                        if (num != num2) {
                            return;
                        }
                        C80L c80l = C80L.A06;
                        C24750yX.A0G(num2, 1);
                        composerEventA00 = new ComposeMessageUserFlowEvent(c80l, C0RG.A0Y, num2);
                    } else if (composerEvent instanceof AnonymousClass755) {
                        A00();
                        AnonymousClass755 anonymousClass755 = (AnonymousClass755) composerEvent;
                        C147136ti c147136ti5 = this.A0C;
                        String str4 = this.A0D;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(anonymousClass755, 1);
                        C24750yX.A0G(c147136ti5, 2);
                        Integer num3 = anonymousClass755.A01;
                        Integer num4 = C0RG.A01;
                        if (num3 != num4) {
                            return;
                        }
                        boolean z2 = anonymousClass755.A04;
                        C80L c80l2 = C80L.A06;
                        if (z2) {
                            C24750yX.A0G(num4, 1);
                            AbstractC167517se.A02(c137236bs, new ComposeMessageUserFlowEvent(c80l2, C0RG.A0j, num4));
                            C154997Lu c154997Lu = new C154997Lu();
                            c154997Lu.A00();
                            c154997Lu.A01(C18P.A06(str4));
                            AbstractC167517se.A02(c137236bs, new C1517073x(c154997Lu));
                            cop = COP.A0B;
                        } else {
                            C24750yX.A0G(num4, 1);
                            AbstractC167517se.A02(c137236bs, new ComposeMessageUserFlowEvent(c80l2, C0RG.A0u, num4));
                            cop = COP.A0A;
                        }
                        Iterable iterable = anonymousClass755.A00;
                        if (!(iterable instanceof List) || iterable == null) {
                            iterable = C17700kr.A00;
                        }
                        ImmutableMap immutableMapM425of = ImmutableMap.m425of((Object) "ranking_id", (Object) anonymousClass755.A03, (Object) "result_list", (Object) AbstractC12100Xa.A0b(", ", "[", "]", iterable, C29947E2o.A00, -1));
                        C24750yX.A0F(immutableMapM425of);
                        composerEventA00 = C7VK.A00(cop, COS.A0H, immutableMapM425of, "", null, -1);
                    } else {
                        if (composerEvent instanceof BackPressEvent) {
                            A00();
                            InterfaceC30135E9v interfaceC30135E9v = this.A05;
                            C70E c70e = (C70E) interfaceC1518978u.AW9(C70E.class);
                            C147136ti c147136ti6 = this.A0C;
                            boolean z3 = this.A0F;
                            String str5 = this.A0D;
                            C146906tL c146906tL2 = this.A0A;
                            C146906tL c146906tL3 = this.A09;
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(c70e, 3);
                            C24750yX.A0G(c147136ti6, 4);
                            C24750yX.A0G(c146906tL2, 7);
                            C24750yX.A0G(c146906tL3, 8);
                            if ((c70e.A00 && c70e.A01 && interfaceC30135E9v != null && interfaceC30135E9v.AGj()) || AbstractC147456uG.A00(interfaceC1518978u, c137236bs, c70e, c146906tL2, c146906tL3, c147136ti6, str5, z3)) {
                                AbstractC167517se.A00(c137236bs);
                                return;
                            }
                            return;
                        }
                        if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
                            A00();
                            DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                            boolean z4 = this.A0F;
                            C70E c70e2 = (C70E) interfaceC1518978u.AW9(C70E.class);
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(drawerExpandStatusChangedEvent, 2);
                            C24750yX.A0G(c70e2, 4);
                            boolean z5 = c70e2.A00;
                            if (!z5 || (z = c70e2.A01) == drawerExpandStatusChangedEvent.isExpanded) {
                                return;
                            }
                            C70B c70b2 = (C70B) interfaceC1518978u.AWb(C70B.class);
                            if (!drawerExpandStatusChangedEvent.isExpanded) {
                                AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                                AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
                            } else if (c70b2 != null) {
                                C70B.A00(interfaceC1518978u, c70b2);
                            }
                            if (!z4) {
                                AbstractC93744aC.A1K(c137236bs, drawerExpandStatusChangedEvent.isExpanded ? 48 : 16);
                            }
                            c7yr = new C7YR();
                            c7yr.A00 = z5;
                            c7yr.A01 = z;
                            c7yr.A01 = drawerExpandStatusChangedEvent.isExpanded;
                        } else {
                            if (composerEvent instanceof AfterSoftInputClosedEvent) {
                                A00();
                                C24750yX.A0G(interfaceC1518978u, 0);
                                C70B c70b3 = (C70B) interfaceC1518978u.AWb(C70B.class);
                                if (c70b3 != null) {
                                    c70b = new C70B(c70b3.A00, c70b3.A01, false, c70b3.A03);
                                    interfaceC1518978u.Cvj(c70b);
                                }
                                return;
                            }
                            if (!(composerEvent instanceof ContentSearchStartedEvent)) {
                                if (composerEvent instanceof PauseActivityEvent) {
                                    A00();
                                    EAP eap = this.A06;
                                    if (eap != null) {
                                        eap.AOl();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            A00();
                            ContentSearchStartedEvent contentSearchStartedEvent = (ContentSearchStartedEvent) composerEvent;
                            C147136ti c147136ti7 = this.A0C;
                            C24750yX.A0G(c137236bs, 0);
                            C24750yX.A0G(contentSearchStartedEvent, 1);
                            C24750yX.A0G(c147136ti7, 2);
                            if (contentSearchStartedEvent.A00 != C0RG.A01) {
                                return;
                            } else {
                                composerEventA00 = C7VK.A00(COP.A05, COS.A0H, RegularImmutableMap.A03, "", null, -1);
                            }
                        }
                    }
                    AbstractC167517se.A02(c137236bs, composerEventA00);
                    return;
                }
                A00();
                GifLongPressEvent gifLongPressEvent = (GifLongPressEvent) composerEvent;
                C147136ti c147136ti8 = this.A0C;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(gifLongPressEvent, 1);
                C24750yX.A0G(c147136ti8, 2);
                cop2 = COP.A04;
                str = null;
                cos = gifLongPressEvent.A00;
                str2 = gifLongPressEvent.A01;
                immutableMap = RegularImmutableMap.A03;
            }
            i = -1;
            composerEventA00 = C7VK.A00(cop2, cos, immutableMap, str2, str, i);
            AbstractC167517se.A02(c137236bs, composerEventA00);
            return;
        }
        A00();
        C70E c70e3 = (C70E) interfaceC1518978u.AW9(C70E.class);
        ActivateGif activateGif = (ActivateGif) composerEvent;
        C147136ti c147136ti9 = this.A0C;
        FbUserSession fbUserSession = this.A03;
        String str6 = this.A0D;
        C146906tL c146906tL4 = this.A0A;
        C146906tL c146906tL5 = this.A09;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c70e3, 2);
        C24750yX.A0G(activateGif, 3);
        C24750yX.A0G(c147136ti9, 4);
        C24750yX.A0G(fbUserSession, 5);
        C24750yX.A0G(c146906tL4, 7);
        C24750yX.A0G(c146906tL5, 8);
        if (c70e3.A00) {
            return;
        }
        AbstractC93754aD.A1I(c137236bs, C80L.A06);
        COP cop3 = COP.A08;
        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "composer_surface", (Object) "row_selector");
        C24750yX.A0C(immutableMapM424of);
        AbstractC167517se.A02(c137236bs, C7VK.A00(cop3, COS.A0H, immutableMapM424of, "", null, -1));
        C155007Lv c155007Lv = new C155007Lv();
        c155007Lv.A00();
        c155007Lv.A01(C18P.A06(str6));
        Integer num5 = C0RG.A0C;
        C24750yX.A0G(num5, 0);
        c155007Lv.A00 = num5;
        AbstractC167517se.A02(c137236bs, new C1516973w(c155007Lv));
        C146906tL.A01(c146906tL4, activateGif.A00);
        C146906tL.A01(c146906tL5, false);
        c7yr = new C7YR();
        c7yr.A00 = true;
        c70b = new C70E(c7yr);
        interfaceC1518978u.Cvj(c70b);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}

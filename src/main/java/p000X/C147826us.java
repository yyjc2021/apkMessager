package p000X;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.emoji.event.ActivateEmoji;
import com.facebook.xapp.messaging.composer.emoji.event.EmojiClickEvent;
import com.facebook.xapp.messaging.composer.emoji.event.EmojiTabDataRenderedEvent;
import com.facebook.xapp.messaging.composer.emoji.event.EndEmojiBackPressEvent;
import com.facebook.xapp.messaging.composer.emoji.event.FetchRecentEmojisEvent;
import com.facebook.xapp.messaging.composer.emoji.event.SelectedEmojiPageChanged;
import com.facebook.xapp.messaging.composer.emoji.event.StartEmojiBackPressEvent;
import com.facebook.xapp.messaging.composer.emoji.event.UpdateRecentEmojis;
import com.facebook.xapp.messaging.composer.event.AfterThreadViewInitialRenderEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendComposerEvent;
import com.facebook.xapp.messaging.composer.softinput.event.RequestHideSoftInput;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInputMode;
import com.facebook.xapp.messaging.composer.suggested.event.AfterSoftInputClosedEvent;
import com.facebook.xapp.messaging.composer.text.event.ComposerSendKeyEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.6us */
/* loaded from: classes4.dex */
public final class C147826us implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C147796up A03;
    public final InterfaceC30135E9v A04;
    public final C146906tL A05;
    public final C146906tL A06;
    public final C146906tL A07 = new C146906tL();
    public final C146906tL A08;
    public final C146906tL A09;
    public final EC8 A0A;
    public final String A0B;
    public final boolean A0C;

    public C147826us(C147786uo c147786uo) {
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = immutableListM410of;
        this.A05 = c146906tL;
        this.A08 = new C146906tL();
        this.A09 = new C146906tL();
        this.A06 = new C146906tL();
        EC8 ec8 = c147786uo.A03;
        Preconditions.checkNotNull(ec8);
        this.A0A = ec8;
        this.A04 = c147786uo.A02;
        Boolean boolValueOf = Boolean.valueOf(c147786uo.A05);
        Preconditions.checkNotNull(boolValueOf);
        this.A0C = boolValueOf.booleanValue();
        FbUserSession fbUserSession = c147786uo.A00;
        Preconditions.checkNotNull(fbUserSession);
        this.A02 = fbUserSession;
        C147796up c147796up = c147786uo.A01;
        Preconditions.checkNotNull(c147796up);
        this.A03 = c147796up;
        this.A0B = c147786uo.A04;
        this.A00 = null;
    }

    public static final void A00(Handler handler, C137236bs c137236bs, RunnableC170937yT runnableC170937yT) {
        C24750yX.A0G(c137236bs, 0);
        C18P.A1I(handler, runnableC170937yT);
        handler.removeCallbacks(runnableC170937yT);
        handler.postDelayed(runnableC170937yT, 400L);
        KeyEvent keyEvent = new KeyEvent(0, 67);
        ComposerSendKeyEvent composerSendKeyEvent = new ComposerSendKeyEvent();
        composerSendKeyEvent.A00 = keyEvent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, composerSendKeyEvent);
    }

    public static final void A01(FbUserSession fbUserSession, C147796up c147796up, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C70D c70d, C170947yU c170947yU, C146906tL c146906tL, C167927tO c167927tO, boolean z) {
        ImmutableList immutableListA0d;
        int i;
        List list;
        if (c70d.A06) {
            immutableListA0d = c70d.A01;
            C24750yX.A0F(immutableListA0d);
            i = c70d.A00;
        } else {
            immutableListA0d = C18N.A0d(((InterfaceC77103i2) C273418w.A0D(c147796up.A00)).AKD(((C201289gp) C1C7.A05(fbUserSession, 69490)).A00()));
            c146906tL.A00 = immutableListA0d;
            i = c170947yU.A00;
        }
        boolean z2 = false;
        if (i >= 0 && i < immutableListA0d.size() && ((EmojiSet) AbstractC93744aC.A0g(immutableListA0d, i)).A00() && ((list = c167927tO.A01) == null || list.isEmpty())) {
            z2 = true;
        }
        Set set = AbstractC204819nj.A00;
        C18P.A1I(immutableListA0d, set);
        if (capabilities.A00(293)) {
            immutableListA0d = AbstractC210149zP.A00(immutableListA0d, set);
        }
        boolean z3 = c70d.A04;
        boolean z4 = c70d.A05;
        ImmutableList immutableList = c70d.A02;
        C2N6.A07(immutableListA0d, "emojiSets");
        if (z2) {
            i = 1;
        }
        interfaceC1518978u.Cvj(new C70D(immutableListA0d, immutableList, i, z, z3, z4, true));
    }

    public static final void A02(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C70D c70d, C167927tO c167927tO, ImmutableList immutableList) {
        boolean z;
        List list;
        List list2;
        ImmutableList immutableListA00 = immutableList;
        C18Q.A0J(0, c137236bs, capabilities, c70d, immutableListA00);
        C24750yX.A0G(c167927tO, 5);
        boolean z2 = c70d.A06;
        if (z2 && (z = c70d.A03)) {
            ImmutableList immutableList2 = c70d.A01;
            C24750yX.A0C(immutableList2);
            Set set = AbstractC204819nj.A00;
            C24750yX.A0G(set, 2);
            if (capabilities.A00(293)) {
                immutableListA00 = AbstractC210149zP.A00(immutableListA00, set);
            }
            if (C24750yX.areEqual(immutableListA00, immutableList2)) {
                return;
            }
            int i = c70d.A00;
            boolean z3 = false;
            if (i >= 0 && i < immutableListA00.size() && ((EmojiSet) AbstractC93744aC.A0g(immutableListA00, i)).A00() && ((list2 = c167927tO.A01) == null || list2.isEmpty())) {
                z3 = true;
            }
            boolean z4 = c70d.A04;
            boolean z5 = c70d.A05;
            ImmutableList immutableList3 = c70d.A02;
            C2N6.A07(immutableListA00, "emojiSets");
            Object obj = null;
            if (z3) {
                i = 1;
            }
            interfaceC1518978u.Cvj(new C70D(immutableListA00, immutableList3, i, z, z4, z5, z2));
            Iterator<E> it = immutableListA00.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((EmojiSet) next).A00()) {
                    obj = next;
                    break;
                }
            }
            EmojiSet emojiSet = (EmojiSet) obj;
            if (emojiSet == null || (list = emojiSet.A03.A01) == null) {
                list = C17700kr.A00;
            }
            UpdateRecentEmojis updateRecentEmojis = new UpdateRecentEmojis();
            updateRecentEmojis.A00 = list;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC167517se.A02(c137236bs, updateRecentEmojis);
        }
    }

    private void A03(final C137236bs c137236bs) {
        if (this.A01) {
            return;
        }
        EC8 ec8 = this.A0A;
        FbUserSession fbUserSession = this.A02;
        C146906tL c146906tL = this.A07;
        C146906tL c146906tL2 = this.A08;
        C146906tL c146906tL3 = this.A09;
        C146906tL c146906tL4 = this.A06;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(ec8, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c146906tL, 3);
        C24750yX.A0G(c146906tL2, 4);
        C24750yX.A0G(c146906tL3, 5);
        C24750yX.A0G(c146906tL4, 6);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16421);
        final Handler handler = (Handler) AbstractC272018e.A05(16396);
        c146906tL.A00 = new C167927tO(ec8, executorService, C170927yS.A00);
        c146906tL3.A00 = handler;
        c146906tL4.A00 = new Runnable(handler, c137236bs) { // from class: X.7yT
            public static final String __redex_internal_original_name = "BackPressRunnable";
            public final Handler A00;
            public final WeakReference A01;

            {
                C24750yX.A0G(handler, 2);
                this.A00 = handler;
                this.A01 = new WeakReference(c137236bs);
            }

            @Override // java.lang.Runnable
            public void run() {
                C137236bs c137236bs2 = (C137236bs) this.A01.get();
                if (c137236bs2 != null) {
                    KeyEvent keyEvent = new KeyEvent(0, 67);
                    ComposerSendKeyEvent composerSendKeyEvent = new ComposerSendKeyEvent();
                    composerSendKeyEvent.A00 = keyEvent;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC167517se.A02(c137236bs2, composerSendKeyEvent);
                    this.A00.postDelayed(this, 100L);
                }
            }
        };
        c146906tL2.A00 = C1C7.A02(null, fbUserSession, 68521);
        this.A01 = true;
    }

    @NeverInline
    public static final void A04(C137236bs c137236bs, C167927tO c167927tO) {
        Bundle bundle = Bundle.EMPTY;
        C24750yX.A0D(bundle);
        C1E6.A0D(new EG8(c137236bs, 9), c167927tO.AWD(bundle));
    }

    public static final boolean A05(InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, C70D c70d, String str, boolean z) {
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c70d, 2);
        if (!c70d.A03) {
            return false;
        }
        if (c70d.A05) {
            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
            AbstractC167517se.A02(c137236bs, AfterSoftInputClosedEvent.A03);
            if (!z) {
                AbstractC93744aC.A1K(c137236bs, 16);
            }
        }
        interfaceC1518978u.Cvj(new C70D(c70d.A01, c70d.A02, c70d.A00, false, c70d.A04, false, c70d.A06));
        C154997Lu c154997Lu = new C154997Lu();
        c154997Lu.A00();
        c154997Lu.A01(str != null ? str.hashCode() : 0);
        AbstractC93744aC.A12(11, c154997Lu, true);
        AbstractC167517se.A02(c137236bs, new C1517073x(c154997Lu));
        return true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(SelectedEmojiPageChanged.class, DataSourceComposerEvent.class, FetchRecentEmojisEvent.class, AfterThreadViewInitialRenderEvent.class, AfterSoftInputClosedEvent.class, BackPressEvent.class, HotLikeSendComposerEvent.class, DrawerExpandStatusChangedEvent.class, EmojiClickEvent.class, EndEmojiBackPressEvent.class, EmojiTabDataRenderedEvent.class, ActivateEvent.class, StartEmojiBackPressEvent.class, ActivateEmoji.class, UpdateRecentEmojis.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "EmojiPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:336:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        boolean z;
        ComposerEvent composerEventA00;
        ComposerEvent updateSoftInputMode;
        InterfaceC21900AcK c70b;
        String str;
        Object next;
        if (composerEvent instanceof AfterThreadViewInitialRenderEvent) {
            A03(c137236bs);
            C167927tO c167927tO = (C167927tO) this.A07.A00;
            C24750yX.A0G(c167927tO, 0);
            Bundle bundle = Bundle.EMPTY;
            C24750yX.A0D(bundle);
            c167927tO.AWD(bundle);
            return;
        }
        if (!(composerEvent instanceof UpdateRecentEmojis)) {
            if (composerEvent instanceof SelectedEmojiPageChanged) {
                A03(c137236bs);
                SelectedEmojiPageChanged selectedEmojiPageChanged = (SelectedEmojiPageChanged) composerEvent;
                C70D c70d = (C70D) interfaceC1518978u.AW9(C70D.class);
                C167927tO c167927tO2 = (C167927tO) this.A07.A00;
                C170947yU c170947yU = (C170947yU) this.A08.A00;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(selectedEmojiPageChanged, 1);
                C24750yX.A0G(c70d, 3);
                C24750yX.A0G(c167927tO2, 4);
                C24750yX.A0G(c170947yU, 5);
                int i = c70d.A00;
                int i2 = selectedEmojiPageChanged.A00;
                if (i != i2) {
                    ImmutableList immutableList = c70d.A01;
                    if (((EmojiSet) immutableList.get(i2)).A00()) {
                        A04(c137236bs, c167927tO2);
                    }
                    interfaceC1518978u.Cvj(new C70D(immutableList, c70d.A02, i2, c70d.A03, c70d.A04, c70d.A05, c70d.A06));
                    c170947yU.A00 = i2;
                    return;
                }
                return;
            }
            if (composerEvent instanceof EmojiClickEvent) {
                A03(c137236bs);
                EmojiClickEvent emojiClickEvent = (EmojiClickEvent) composerEvent;
                C167927tO c167927tO3 = (C167927tO) this.A07.A00;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(emojiClickEvent, 1);
                C24750yX.A0G(c167927tO3, 2);
                Emoji emoji = emojiClickEvent.A00;
                c167927tO3.add(emoji);
                AbstractC167517se.A02(c137236bs, C7VP.A00(C0RG.A0N));
                updateSoftInputMode = C7VS.A00(emoji.A00());
            } else if (composerEvent instanceof ActivateEmoji) {
                A03(c137236bs);
                ActivateEmoji activateEmoji = (ActivateEmoji) composerEvent;
                C147796up c147796up = this.A03;
                FbUserSession fbUserSession = this.A02;
                String str2 = this.A0B;
                C70D c70d2 = (C70D) interfaceC1518978u.AW9(C70D.class);
                C167927tO c167927tO4 = (C167927tO) this.A07.A00;
                C170947yU c170947yU2 = (C170947yU) this.A08.A00;
                C146906tL c146906tL = this.A05;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(activateEmoji, 1);
                C24750yX.A0G(c147796up, 3);
                C24750yX.A0G(fbUserSession, 4);
                C24750yX.A0G(c70d2, 6);
                C24750yX.A0G(c167927tO4, 7);
                C24750yX.A0G(c170947yU2, 8);
                C24750yX.A0G(capabilities, 9);
                C24750yX.A0G(c146906tL, 10);
                if (c70d2.A03) {
                    return;
                }
                C155007Lv c155007Lv = new C155007Lv();
                c155007Lv.A00();
                c155007Lv.A01(C18P.A06(str2));
                Integer num = C0RG.A0Y;
                C24750yX.A0G(num, 0);
                c155007Lv.A00 = num;
                AbstractC167517se.A02(c137236bs, new C1516973w(c155007Lv));
                A01(fbUserSession, c147796up, capabilities, interfaceC1518978u, c70d2, c170947yU2, c146906tL, c167927tO4, true);
                A04(c137236bs, c167927tO4);
                COO coo = COO.A07;
                DYb dYb = new DYb("");
                int iOrdinal = activateEmoji.ordinal();
                if (iOrdinal == 1) {
                    str = "more_drawer";
                } else {
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    str = "row_selector";
                }
                ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "composer_surface", (Object) str);
                C24750yX.A0C(immutableMapM424of);
                AbstractC167517se.A02(c137236bs, AbstractC26589CgE.A00(coo, dYb, immutableMapM424of));
                updateSoftInputMode = C7VI.A00(coo, RegularImmutableMap.A03);
            } else {
                if ((composerEvent instanceof DataSourceComposerEvent) && (((DataSourceComposerEvent) composerEvent).A00 instanceof Capabilities)) {
                    A03(c137236bs);
                    A02(capabilities, interfaceC1518978u, c137236bs, (C70D) interfaceC1518978u.AW9(C70D.class), (C167927tO) this.A07.A00, (ImmutableList) this.A05.A00);
                    return;
                }
                if (composerEvent instanceof EmojiTabDataRenderedEvent) {
                    A03(c137236bs);
                    C70D c70d3 = (C70D) interfaceC1518978u.AW9(C70D.class);
                    String str3 = this.A0B;
                    C24750yX.A0G(c137236bs, 0);
                    C24750yX.A0G(c70d3, 3);
                    if (!c70d3.A03) {
                        return;
                    }
                    C154997Lu c154997Lu = new C154997Lu();
                    c154997Lu.A00();
                    c154997Lu.A01(C18P.A06(str3));
                    updateSoftInputMode = new C1517073x(c154997Lu);
                } else {
                    if (composerEvent instanceof ActivateEvent) {
                        A03(c137236bs);
                        A05(interfaceC1518978u, c137236bs, (C70D) interfaceC1518978u.AW9(C70D.class), this.A0B, this.A0C);
                        return;
                    }
                    if (composerEvent instanceof AfterSoftInputClosedEvent) {
                        A03(c137236bs);
                        C70D c70d4 = (C70D) interfaceC1518978u.AW9(C70D.class);
                        C70B c70b2 = (C70B) interfaceC1518978u.AWb(C70B.class);
                        C24750yX.A0G(c70d4, 0);
                        if (!c70d4.A03 || c70b2 == null) {
                            return;
                        } else {
                            c70b = new C70B(c70b2.A00, c70b2.A01, false, c70b2.A03);
                        }
                    } else {
                        if (!(composerEvent instanceof DrawerExpandStatusChangedEvent)) {
                            if (composerEvent instanceof BackPressEvent) {
                                A03(c137236bs);
                                boolean z2 = this.A0C;
                                C70D c70d5 = (C70D) interfaceC1518978u.AW9(C70D.class);
                                InterfaceC30135E9v interfaceC30135E9v = this.A04;
                                String str4 = this.A0B;
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0G(c70d5, 3);
                                if ((c70d5.A03 && c70d5.A05 && interfaceC30135E9v != null && interfaceC30135E9v.AGj()) || A05(interfaceC1518978u, c137236bs, c70d5, str4, z2)) {
                                    AbstractC167517se.A00(c137236bs);
                                    return;
                                }
                                return;
                            }
                            if (composerEvent instanceof HotLikeSendComposerEvent) {
                                A03(c137236bs);
                                HotLikeSendComposerEvent hotLikeSendComposerEvent = (HotLikeSendComposerEvent) composerEvent;
                                C167927tO c167927tO5 = (C167927tO) this.A07.A00;
                                C24750yX.A0G(hotLikeSendComposerEvent, 0);
                                C24750yX.A0G(c167927tO5, 1);
                                Emoji emoji2 = hotLikeSendComposerEvent.A00;
                                if (emoji2 != null) {
                                    c167927tO5.add(emoji2);
                                    return;
                                }
                                return;
                            }
                            if (composerEvent instanceof StartEmojiBackPressEvent) {
                                A03(c137236bs);
                                A00((Handler) this.A09.A00, c137236bs, (RunnableC170937yT) this.A06.A00);
                                return;
                            }
                            if (composerEvent instanceof EndEmojiBackPressEvent) {
                                A03(c137236bs);
                                Handler handler = (Handler) this.A09.A00;
                                RunnableC170937yT runnableC170937yT = (RunnableC170937yT) this.A06.A00;
                                C24750yX.A0G(handler, 0);
                                C24750yX.A0G(runnableC170937yT, 1);
                                handler.removeCallbacks(runnableC170937yT);
                                return;
                            }
                            if (composerEvent instanceof FetchRecentEmojisEvent) {
                                A03(c137236bs);
                                C147796up c147796up2 = this.A03;
                                FbUserSession fbUserSession2 = this.A02;
                                C70D c70d6 = (C70D) interfaceC1518978u.AW9(C70D.class);
                                C167927tO c167927tO6 = (C167927tO) this.A07.A00;
                                C170947yU c170947yU3 = (C170947yU) this.A08.A00;
                                C146906tL c146906tL2 = this.A05;
                                C24750yX.A0G(c137236bs, 0);
                                C24750yX.A0G(c147796up2, 2);
                                C24750yX.A0G(fbUserSession2, 3);
                                C24750yX.A0G(c70d6, 5);
                                C24750yX.A0G(c167927tO6, 6);
                                C24750yX.A0G(c170947yU3, 7);
                                C24750yX.A0G(capabilities, 8);
                                C24750yX.A0G(c146906tL2, 9);
                                if (!c70d6.A06) {
                                    A01(fbUserSession2, c147796up2, capabilities, interfaceC1518978u, c70d6, c170947yU3, c146906tL2, c167927tO6, false);
                                }
                                A04(c137236bs, c167927tO6);
                                return;
                            }
                            return;
                        }
                        A03(c137236bs);
                        DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                        boolean z3 = this.A0C;
                        C70D c70d7 = (C70D) interfaceC1518978u.AW9(C70D.class);
                        C70B c70b3 = (C70B) interfaceC1518978u.AWb(C70B.class);
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(drawerExpandStatusChangedEvent, 2);
                        C24750yX.A0G(c70d7, 4);
                        boolean z4 = c70d7.A03;
                        if (!z4 || !(z = c70d7.A04)) {
                            return;
                        }
                        interfaceC1518978u.Cvj(new C70D(c70d7.A01, c70d7.A02, c70d7.A00, z4, z, drawerExpandStatusChangedEvent.isExpanded, c70d7.A06));
                        if (drawerExpandStatusChangedEvent.isExpanded) {
                            if (c70b3 != null) {
                                C70B.A00(interfaceC1518978u, c70b3);
                                composerEventA00 = C7VI.A00(COO.A04, RegularImmutableMap.A03);
                            }
                            if (!z3) {
                                return;
                            } else {
                                updateSoftInputMode = new UpdateSoftInputMode(drawerExpandStatusChangedEvent.isExpanded ? 48 : 16);
                            }
                        } else {
                            AbstractC167517se.A02(c137236bs, RequestHideSoftInput.A03);
                            composerEventA00 = AfterSoftInputClosedEvent.A03;
                        }
                        AbstractC167517se.A02(c137236bs, composerEventA00);
                        if (!z3) {
                        }
                    }
                }
            }
            AbstractC167517se.A02(c137236bs, updateSoftInputMode);
            return;
        }
        A03(c137236bs);
        UpdateRecentEmojis updateRecentEmojis = (UpdateRecentEmojis) composerEvent;
        C70D c70d8 = (C70D) interfaceC1518978u.AW9(C70D.class);
        C24750yX.A0G(updateRecentEmojis, 0);
        C24750yX.A0G(c70d8, 2);
        C24750yX.A0G(capabilities, 3);
        ImmutableList immutableList2 = c70d8.A01;
        C24750yX.A0F(immutableList2);
        if (immutableList2.isEmpty()) {
            return;
        }
        Iterator<E> it = immutableList2.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((EmojiSet) next).A00()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EmojiSet emojiSet = (EmojiSet) next;
        List list = emojiSet != null ? emojiSet.A03.A01 : null;
        List list2 = updateRecentEmojis.A00;
        EmojiSet emojiSet2 = (EmojiSet) (C24750yX.areEqual(list, list2) ? null : next);
        if (emojiSet2 == null) {
            return;
        }
        Set set = AbstractC204819nj.A00;
        C18P.A1I(list2, set);
        if (capabilities.A00(293) && !set.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list2) {
                if (!AbstractC210149zP.A01((Emoji) obj, set)) {
                    arrayListA0t.add(obj);
                }
            }
            list2 = arrayListA0t;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new EmojiSet(new EmojiSet.Metadata(EnumC681738u.A0A, list2), emojiSet2.A01, emojiSet2.A00, emojiSet2.A02));
        Iterator<E> it2 = immutableList2.iterator();
        while (it2.hasNext()) {
            EmojiSet emojiSet3 = (EmojiSet) it2.next();
            if (!emojiSet3.A00()) {
                builder.add((Object) emojiSet3);
            }
        }
        c70b = new C70D(C1C4.A01(builder), c70d8.A02, c70d8.A00, c70d8.A03, c70d8.A04, c70d8.A05, c70d8.A06);
        interfaceC1518978u.Cvj(c70b);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A03(c137236bs);
    }
}

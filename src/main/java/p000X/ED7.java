package p000X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.blocking.api.BlockedPerson;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.recentemoji.RecentEmojiSuggestedRow;
import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.messaging.wearable.plugins.hera.impl.HeraMessengerPluginImplementation;
import com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.leave.confirmation.GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment;
import com.facebook.messaging.wellbeing.enforcementfairness.model.takedown.thread.groupthread.leave.confirmation.ListItem;
import com.facebook.messaging.wellbeing.harmfulcontent.advancedsafebrowsing.sync.AdvancedSafeBrowsingUrlSyncHandler;
import com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager;
import com.facebook.messaging.wellbeing.selfremediation.block.group.groupwarning.WarningBottomSheetFragment;
import com.facebook.messaging.wellbeing.supportinclusion.plugins.proactivewarning.bannercta.ProactiveWarningOpenThreadBannerCtaHandlerImplementation;
import com.facebook.messaginginblue.common.p074ui.activity.MsysBootstrapFailureActivity;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.config.HeraCallEngineConfig;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class ED7 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1616$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public ED7(int i, Object obj, Object obj2) {
        super(1);
        this.f1616$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:1092:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:1103:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:1113:0x0632  */
    /* JADX WARN: Removed duplicated region for block: B:1190:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:1236:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:1300:0x0abb  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:984:0x01f5  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object objA01;
        boolean z;
        C194889Hd c194889Hd;
        Object obj2;
        ValueAnimator valueAnimator;
        Object obj3;
        C9HR c9hr;
        Activity activity;
        Intent intent;
        PendingIntent pendingIntent;
        IntentSender intentSender;
        int i;
        Long l;
        GAJ gaj;
        FOV fov;
        InterfaceC90164Io interfaceC90164IoA09;
        long j;
        String strBGU;
        CNS cns;
        C30457EOf c30457EOf;
        C2YW c2yw;
        C22371AkX c22371AkX;
        C89744Gn c89744Gn;
        PendingIntent pendingIntent2;
        switch (this.f1616$t) {
            case 0:
                C31938Ew4 c31938Ew4 = (C31938Ew4) this.A01;
                if (AbstractC22359AkK.A1Y(c31938Ew4.A05)) {
                    ((C78643l3) AbstractC165617oR.A0o(this.A00)).A05(FOW.A01, FO5.SHARE_SHEET, FNk.START_GROUP_CREATION, c31938Ew4.A01);
                    C44101wk c44101wk = c31938Ew4.A03.A00;
                    if (c44101wk.A0V() != null && (c89744Gn = ((C32121EzL) c44101wk.A0V()).A04) != null) {
                        c89744Gn.A00(new C33377FoW());
                    }
                }
                return C0Es.A00;
            case 1:
                Emoji emoji = (Emoji) obj;
                C24750yX.A0G(emoji, 0);
                RecentEmojiSuggestedRow recentEmojiSuggestedRow = (RecentEmojiSuggestedRow) this.A01;
                boolean zA1O = AnonymousClass001.A1O(((CharSequence) recentEmojiSuggestedRow.A05.invoke()).length());
                TFW tfw = (TFW) this.A00;
                if (zA1O) {
                    C273418w.A0G(recentEmojiSuggestedRow.A02);
                    boolean z2 = C18N.A1X(C1CO.A0B(recentEmojiSuggestedRow.A01, 0), 36321168328181093L);
                    TEZ tez = tfw.A00.A0D;
                    if (tez != null) {
                        SIN sin = tez.A00;
                        if (z2) {
                            A6P a6p = (A6P) AbstractC165627oS.A12(sin.A00, 69572);
                            FbUserSession fbUserSession = sin.A03;
                            C180208df c180208df = ((C136696ax) sin.A08).A00.A0I;
                            ((C136726b0) sin.A09).A00.A1n(C5QV.A0S, a6p.A0J(fbUserSession, c180208df != null ? c180208df.A01 : null, emoji.A00()));
                        } else {
                            sin.A09.CqJ(emoji.A00());
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                c2yw = (C2YW) obj;
                C24750yX.A0G(c2yw, 0);
                c22371AkX = new C22371AkX(16, this.A00, this.A01);
                c2yw.A01(c22371AkX);
                return C0Es.A00;
            case 3:
                C2Z1 c2z1 = (C2Z1) obj;
                C24750yX.A0G(c2z1, 0);
                Object obj4 = this.A00;
                c2z1.A00(C2Z2.class, new C22386Akm(obj4, 20));
                c2z1.A00(C2Z3.class, new C22386Akm(obj4, 21));
                Object obj5 = this.A01;
                c2z1.A00(C2Z4.class, new C22371AkX(17, obj4, obj5));
                c2z1.A00(InterfaceC89574Fu.class, new C22371AkX(18, obj4, obj5));
                c2z1.A00(C2Z5.class, new C22386Akm(obj4, 22));
                c2z1.A00(InterfaceC63682uU.A01.getClass(), C2Z8.A00);
                C2Z9 c2z9 = C2Z9.A00;
                C24750yX.A0G(c2z9, 0);
                C0K4 c0k4 = c2z1.A00;
                if (c0k4 != null) {
                    throw AnonymousClass001.A0P(AnonymousClass001.A0Z(c0k4, C18M.A00(1279), AnonymousClass001.A0k()));
                }
                c2z1.A00 = AnonymousClass016.A00(C0RG.A01, new C61762r5(c2z9, 21));
                return C0Es.A00;
            case 4:
                c2yw = (C2YW) obj;
                C24750yX.A0G(c2yw, 0);
                c2yw.A00(InterfaceC63682uU.A01.getClass(), C2ZA.A00);
                c2yw.A00(C2Z5.class, C2ZB.A00);
                c22371AkX = new C22371AkX(19, this.A00, this.A01);
                c2yw.A01(c22371AkX);
                return C0Es.A00;
            case 5:
                C53272Zd c53272Zd = (C53272Zd) this.A01;
                ThreadSummary threadSummary = (ThreadSummary) this.A00;
                C205539p1 c205539p1 = (C205539p1) AbstractC272018e.A05(69137);
                long jA08 = ECF.A08(threadSummary);
                String str = threadSummary.A1q;
                long j2 = threadSummary.A0N;
                String str2 = threadSummary.A1f;
                String str3 = str2;
                C0M4 c0m4 = c205539p1.A00.A00;
                C1NF c1nf = (C1NF) ((InterfaceC12540aG) c0m4.get());
                C1OD c1od = C1OD.A02;
                C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "messenger_ads_message_seen_inbox");
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A7f("message_id", str);
                    c62112rgA00.A6X("timestamp", Long.valueOf(j2));
                    AbstractC93744aC.A1A(c62112rgA00, jA08);
                    if (str != null) {
                        boolean z3 = str.length() == 0;
                        c62112rgA00.A5N(AbstractC76793hO.A00(3), AbstractC22353AkE.A0q(z3));
                        if (str2 == null) {
                            str3 = "";
                        }
                        c62112rgA00.A7f("ad_client_token", str3);
                        c62112rgA00.Beo();
                    }
                    return C0Es.A00;
                }
                C24750yX.A0G(c53272Zd.A00, 0);
                if (str2 != null && str2.length() != 0 && C18N.A1X(C1CO.A08(), 36310473859465593L)) {
                    C62112rg c62112rgA0K = AbstractC93734aB.A0K(c1od, (InterfaceC12540aG) c0m4.get(), "ls_sponsored_message_impression_realtime");
                    if (c62112rgA0K.isSampled()) {
                        ERK erk = new ERK();
                        erk.A07("client_token", str2);
                        c62112rgA0K.A7h(erk, "ad");
                        ERL erl = new ERL();
                        AbstractC165607oQ.A1I(erl, "surface", 0);
                        c62112rgA0K.A7h(erl, "impression");
                        c62112rgA0K.Beo();
                    }
                }
                return C0Es.A00;
            case 6:
                C25093BqM c25093BqM = (C25093BqM) this.A01;
                c25093BqM.A04.Bv1(c25093BqM.A03, c25093BqM.A08);
                return C0Es.A00;
            case 7:
                c30457EOf = (C30457EOf) this.A01;
                C30457EOf.A00((FbUserSession) this.A00, c30457EOf);
                return C0Es.A00;
            case 8:
                c30457EOf = (C30457EOf) this.A01;
                if (!c30457EOf.A08) {
                    C30457EOf.A00((FbUserSession) this.A00, c30457EOf);
                }
                return C0Es.A00;
            case 9:
                C26146CUb c26146CUb = (C26146CUb) obj;
                if (C24750yX.areEqual(c26146CUb.A04, "SUCCESS")) {
                    C30457EOf c30457EOf2 = (C30457EOf) this.A01;
                    c30457EOf2.A08 = true;
                    LG8 lg8 = c30457EOf2.A06;
                    ThreadSummary threadSummary2 = c26146CUb.A00;
                    User user = c26146CUb.A01;
                    lg8.A03 = threadSummary2;
                    lg8.A05 = user;
                    if (lg8.hasActiveObservers()) {
                        lg8.A04.A00(threadSummary2, user);
                    }
                }
                c30457EOf = (C30457EOf) this.A01;
                c30457EOf.A08 = false;
                C30457EOf.A00((FbUserSession) this.A00, c30457EOf);
                return C0Es.A00;
            case 10:
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) obj;
                C24750yX.A0G(mailboxObservableImpl, 0);
                C27848D9r c27848D9r = (C27848D9r) this.A01;
                mailboxObservableImpl.addResultCallback(C273418w.A0E(c27848D9r.A01), new C22463Am3((E8F) this.A00, c27848D9r, 74));
                return C0Es.A00;
            case 11:
                ((C9K0) this.A01).A00.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
            case 12:
                C135686Xt c135686Xt = ((C154737Kk) this.A01).A01.A00;
                C135176Vn c135176Vn = c135686Xt.A00;
                if (c135176Vn != null) {
                    Context context = c135686Xt.A01;
                    FbUserSession fbUserSession2 = c135686Xt.A03;
                    AbstractC272018e.A05(49370);
                    if (c135176Vn.A01 != null) {
                        ThreadSummary threadSummary3 = c135176Vn.A00;
                        if (threadSummary3 == null || !C137956dC.A00(fbUserSession2, threadSummary3)) {
                            ((C34666GdK) AbstractC272018e.A07(c135176Vn.A03, 100599)).A00(context, fbUserSession2, c135176Vn.A00, c135176Vn.A04, c135176Vn.A01);
                        } else if (((EDI) c135176Vn).A00 != null) {
                            C135686Xt c135686Xt2 = (C135686Xt) c135176Vn.A04();
                            ThreadSummary threadSummary4 = c135176Vn.A00;
                            User user2 = c135176Vn.A01;
                            C24750yX.A0G(user2, 1);
                            ((C34424GQq) C273418w.A0D(c135686Xt2.A04)).A07(c135686Xt2.A02, c135686Xt2.A03, threadSummary4, FNA.A0g, user2);
                        }
                    }
                }
                return C0Es.A00;
            case 13:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                C177448Vd c177448Vd = (C177448Vd) this.A01;
                HPX hpx = c177448Vd.A00;
                C182448iI c182448iI = c177448Vd.A01;
                c4b5A0F.A00();
                if (c182448iI.A01 == EnumC181448gJ.A0F) {
                    hpx.CCa();
                } else {
                    hpx.CCZ();
                }
                return C0Es.A00;
            case 14:
                C9NC c9nc = (C9NC) this.A01;
                c9nc.A02.Bs9(c9nc.A00, c9nc.A03);
                return C0Es.A00;
            case 15:
                C27505CwK c27505CwK = (C27505CwK) AbstractC272018e.A05(82819);
                C196049Lz c196049Lz = (C196049Lz) this.A01;
                c27505CwK.A00(AbstractC480329m.A00((C479229a) this.A00), c196049Lz.A00, c196049Lz.A01, c196049Lz.A02, c196049Lz.A03);
                return C0Es.A00;
            case 16:
                ((C195789Kz) this.A01).A03.Ce2((C208919wN) ((C2JG) this.A00).A00());
                return C0Es.A00;
            case 17:
                ((C195789Kz) this.A01).A03.Ce1((C208919wN) ((C2JG) this.A00).A00());
                return C0Es.A00;
            case 18:
                if (((C9L0) this.A01).A02.A17()) {
                    AbstractC22359AkK.A0m().markerEnd(1072834769, (short) 2);
                }
                return C0Es.A00;
            case 19:
                C31925Evr c31925Evr = (C31925Evr) this.A01;
                InterfaceC21998Adv interfaceC21998Adv = c31925Evr.A02;
                C1927196v c1927196v = c31925Evr.A03;
                if (interfaceC21998Adv != null) {
                    interfaceC21998Adv.DFM(c1927196v.A00, !c1927196v.A01);
                }
                return C0Es.A00;
            case 20:
                c194889Hd = (C194889Hd) obj;
                C24750yX.A0G(c194889Hd, 0);
                obj2 = this.A01;
                valueAnimator = (ValueAnimator) this.A00;
                obj3 = c194889Hd.A03;
                c9hr = (C9HR) ((Map) obj3).get(obj2);
                if (c9hr != null) {
                    c9hr.A01 = AbstractC22361AkM.A00(valueAnimator);
                }
                return c194889Hd;
            case 21:
                c194889Hd = (C194889Hd) obj;
                C24750yX.A0G(c194889Hd, 0);
                obj2 = this.A01;
                valueAnimator = (ValueAnimator) this.A00;
                obj3 = c194889Hd.A02;
                c9hr = (C9HR) ((Map) obj3).get(obj2);
                if (c9hr != null) {
                }
                return c194889Hd;
            case 22:
                c194889Hd = (C194889Hd) obj;
                C24750yX.A0G(c194889Hd, 0);
                Map map = (Map) c194889Hd.A03;
                Object obj6 = this.A00;
                C9HR c9hr2 = (C9HR) map.get(obj6);
                if (c9hr2 != null && !C18O.A1T((c9hr2.A01 > 0.2f ? 1 : (c9hr2.A01 == 0.2f ? 0 : -1)))) {
                    Map map2 = (Map) c194889Hd.A02;
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    Iterator itA12 = AnonymousClass001.A12(map2);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        if (!C24750yX.areEqual(entryA13.getKey(), obj6)) {
                            AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
                        }
                    }
                    int i2 = c194889Hd.A00;
                    ImmutableList immutableList = (ImmutableList) c194889Hd.A04;
                    int i3 = c194889Hd.A01;
                    C24750yX.A0G(immutableList, 1);
                    return new C194889Hd(immutableList, map, linkedHashMapA10, i2, i3);
                }
                return c194889Hd;
            case 23:
                c194889Hd = (C194889Hd) obj;
                C24750yX.A0G(c194889Hd, 0);
                Object obj7 = this.A01;
                ValueAnimator valueAnimator2 = (ValueAnimator) this.A00;
                C9HR c9hr3 = (C9HR) ((Map) c194889Hd.A03).get(obj7);
                if (c9hr3 != null) {
                    c9hr3.A00 = AbstractC22361AkM.A00(valueAnimator2);
                    return c194889Hd;
                }
                return c194889Hd;
            case 24:
                C9OT c9ot = (C9OT) this.A01;
                AbstractC90674Kz abstractC90674Kz = c9ot.A03;
                AbstractC480329m.A00((InterfaceC881248q) this.A00);
                C24750yX.A0G(abstractC90674Kz, 1);
                C6TO c6to = (C6TO) abstractC90674Kz.A00(67529);
                Message message = c9ot.A04;
                c6to.A01(new C6CV(message.A1f, message.A1q));
                return C0Es.A00;
            case 25:
                C9KV c9kv = (C9KV) this.A01;
                C181488gO c181488gO = c9kv.A02;
                InterfaceC21994Adr interfaceC21994Adr = c9kv.A01;
                Message message2 = c181488gO.A03;
                C24750yX.A0B(message2);
                interfaceC21994Adr.CQn(message2);
                return C0Es.A00;
            case 26:
                AbstractC165617oR.A0F(obj).A00();
                return C0Es.A00;
            case 27:
                throw AnonymousClass001.A0R("listener");
            case 28:
                throw AnonymousClass001.A0R("listener");
            case 29:
                ((C22791Ari) this.A01).A00.A00.CeO();
                return C0Es.A00;
            case 30:
                ((C22791Ari) this.A01).A00.A00.CA3();
                return C0Es.A00;
            case 31:
                C24750yX.A0G(obj, 0);
                C2JG c2jg = (C2JG) this.A00;
                Set setA0w = AbstractC12100Xa.A0w((Iterable) c2jg.A00());
                if (setA0w.contains(obj)) {
                    setA0w.remove(obj);
                } else {
                    if (((C24700Bk1) this.A01).A06) {
                        setA0w.clear();
                    }
                    setA0w.add(obj);
                }
                c2jg.A03(setA0w);
                ((C24700Bk1) this.A01).A04.invoke(setA0w);
                return C0Es.A00;
            case 32:
                INY iny = (INY) this.A01;
                FbUserSession fbUserSession3 = iny.A00;
                QSj.A01(EnumC52201Pfj.A04, iny.A06, iny.A05, iny.A04, false);
                AbstractC22359AkK.A0W().A0D(((C2H4) this.A00).A00.A0C, C0C4.A04("https://www.meta.com/ai-glasses/shop-all/?utm_source=messenger&utm_medium=growth&utm_campaign=message_lightbox"), fbUserSession3, EnumC93794aH.A0k);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                HeraCallEngineConfig heraCallEngineConfig = (HeraCallEngineConfig) obj;
                C24750yX.A0G(heraCallEngineConfig, 0);
                HeraMessengerPluginImplementation heraMessengerPluginImplementation = (HeraMessengerPluginImplementation) this.A01;
                return new WarpMessengerCallEngine(heraMessengerPluginImplementation.A0G, (FbUserSession) this.A00, (C0NH) heraMessengerPluginImplementation.A0L.A00.get(), heraCallEngineConfig);
            case 34:
                if (AnonymousClass001.A1U(obj)) {
                    H6M h6m = (H6M) this.A01;
                    ((NudityModelDownloadManager) C273418w.A0D(h6m.A03)).A02();
                    AbstractC22359AkK.A1Q(C18P.A0W().edit(), ((C29071Hm) C1C7.A05(h6m.A00, 131496)).A00(AbstractC165597oP.A00(663)));
                    cns = CNS.SUCCESS;
                } else {
                    cns = CNS.FAIL;
                }
                C27024Cna.A00(CNb.MWB_ODN_CONTROL_OPT_IN, cns, EnumC26009CNj.DEFAULT_ON_BY_META);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractCollection abstractCollection = (AbstractCollection) this.A00;
                H6M h6m2 = (H6M) this.A01;
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    TreeJNI treeJNI = (TreeJNI) it.next();
                    if (treeJNI.hasFieldValue(-766126116)) {
                        boolean booleanValue = treeJNI.getBooleanValue(-766126116);
                        if (treeJNI.getIntValue(-121883664) == 1) {
                            H6M.A01(h6m2, booleanValue);
                        }
                        H6M.A00(h6m2, AbstractC33413FpE.A00(treeJNI.getIntValue(-121883664)), booleanValue);
                    } else if (!h6m2.A04.A02 && treeJNI.getIntValue(-121883664) == 1) {
                        AbstractC272018e.A05(68356);
                        FbUserSession fbUserSession4 = h6m2.A00;
                        if (C18N.A1X(C1CO.A03(), 72342809931752619L) && C18N.A1X(C1CO.A03(), 72342809931228328L)) {
                            C24750yX.A0C(FbInjector.A00());
                            h6m2.A02(new ED7(34, AbstractC29061Hl.A06(fbUserSession4, 82357), h6m2), EnumC165757of.A02.f393id, true);
                        }
                    }
                }
                h6m2.A04.A02 = true;
                return C0Es.A00;
            case 36:
                EnumC32443FKk enumC32443FKk = (EnumC32443FKk) obj;
                C24750yX.A0G(enumC32443FKk, 0);
                GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment groupThreadLimitWarningLeaveConfirmationBottomSheetFragment = (GroupThreadLimitWarningLeaveConfirmationBottomSheetFragment) this.A01;
                groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A0z();
                int iOrdinal = enumC32443FKk.ordinal();
                if (iOrdinal == 0) {
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    EnumC134146Rn enumC134146Rn = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A00;
                    if (enumC134146Rn != null) {
                        gaj = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A01;
                        if (gaj != null) {
                            C24750yX.A0G(groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.fbUserSession, 0);
                            if (enumC134146Rn.A00()) {
                                fov = FOV.A0T;
                            } else if (enumC134146Rn == EnumC134146Rn.A03) {
                                fov = FOV.A0O;
                            }
                            GAJ.A00(fov, gaj);
                        }
                        C24750yX.A0O("logger");
                        throw C0RU.createAndThrow();
                    }
                    G2d g2d = (G2d) AbstractC165617oR.A0o(this.A00);
                    FbUserSession fbUserSession5 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.fbUserSession;
                    EnumC134146Rn enumC134146Rn2 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A00;
                    C24750yX.A0G(fbUserSession5, 0);
                    if (iOrdinal != 0) {
                    }
                } else if (iOrdinal == 1) {
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    EnumC134146Rn enumC134146Rn3 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A00;
                    if (enumC134146Rn3 != null) {
                        gaj = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A01;
                        if (gaj != null) {
                            C24750yX.A0G(groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.fbUserSession, 0);
                            if (enumC134146Rn3.A00()) {
                                fov = FOV.A0S;
                            } else if (enumC134146Rn3 == EnumC134146Rn.A03) {
                                fov = FOV.A0N;
                            }
                            GAJ.A00(fov, gaj);
                        }
                        C24750yX.A0O("logger");
                        throw C0RU.createAndThrow();
                    }
                    G2d g2d2 = (G2d) AbstractC165617oR.A0o(this.A00);
                    FbUserSession fbUserSession52 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.fbUserSession;
                    EnumC134146Rn enumC134146Rn22 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A00;
                    C24750yX.A0G(fbUserSession52, 0);
                    if (iOrdinal != 0) {
                    }
                } else {
                    if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                    CHG chg3 = MigBottomSheetDialogFragment.A00;
                    EnumC134146Rn enumC134146Rn4 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A00;
                    if (enumC134146Rn4 != null) {
                        gaj = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A01;
                        if (gaj != null) {
                            if (enumC134146Rn4.A00()) {
                                fov = FOV.A0W;
                            } else if (enumC134146Rn4.A01()) {
                                fov = FOV.A0b;
                            }
                            GAJ.A00(fov, gaj);
                        }
                        C24750yX.A0O("logger");
                        throw C0RU.createAndThrow();
                    }
                    G2d g2d22 = (G2d) AbstractC165617oR.A0o(this.A00);
                    FbUserSession fbUserSession522 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.fbUserSession;
                    EnumC134146Rn enumC134146Rn222 = groupThreadLimitWarningLeaveConfirmationBottomSheetFragment.A00;
                    C24750yX.A0G(fbUserSession522, 0);
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            if (enumC134146Rn222 != null) {
                                if (enumC134146Rn222.A00() || enumC134146Rn222 == EnumC134146Rn.A03) {
                                    interfaceC90164IoA09 = C273418w.A09(g2d22.A01);
                                    j = 36878010839008108L;
                                } else if (enumC134146Rn222.A01()) {
                                    interfaceC90164IoA09 = C273418w.A09(g2d22.A01);
                                    j = 36878010839204719L;
                                }
                                strBGU = ((MobileConfigUnsafeContext) interfaceC90164IoA09).BGU(C1DO.A0A, j);
                                if (strBGU != null && strBGU.length() != 0) {
                                    AbstractC42681u7.A02(null, null, new C29053DmF(g2d22, fbUserSession522, strBGU, null, 37), AbstractC93754aD.A10(), 3);
                                }
                            }
                        } else if (enumC134146Rn222 != null && (enumC134146Rn222.A00() || enumC134146Rn222 == EnumC134146Rn.A03)) {
                            interfaceC90164IoA09 = C273418w.A09(g2d22.A01);
                            j = 36878010837959529L;
                            strBGU = ((MobileConfigUnsafeContext) interfaceC90164IoA09).BGU(C1DO.A0A, j);
                            if (strBGU != null) {
                                AbstractC42681u7.A02(null, null, new C29053DmF(g2d22, fbUserSession522, strBGU, null, 37), AbstractC93754aD.A10(), 3);
                            }
                        }
                    } else if (enumC134146Rn222 != null) {
                        if (enumC134146Rn222.A00() || enumC134146Rn222 == EnumC134146Rn.A03) {
                            interfaceC90164IoA09 = C273418w.A09(g2d22.A01);
                            j = 36878010838942571L;
                        } else if (enumC134146Rn222.A01()) {
                            interfaceC90164IoA09 = C273418w.A09(g2d22.A01);
                            j = 36878010839139182L;
                        }
                        strBGU = ((MobileConfigUnsafeContext) interfaceC90164IoA09).BGU(C1DO.A0A, j);
                        if (strBGU != null) {
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Function1 function1 = ((C31926Evs) this.A01).A04;
                EnumC32443FKk enumC32443FKk2 = ((ListItem) this.A00).A01;
                C24750yX.A0C(enumC32443FKk2);
                function1.invoke(enumC32443FKk2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                boolean zA1U = AnonymousClass001.A1U(obj);
                AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler = (AdvancedSafeBrowsingUrlSyncHandler) this.A01;
                if (zA1U) {
                    AdvancedSafeBrowsingUrlSyncHandler.A03((C31669EqW) this.A00, advancedSafeBrowsingUrlSyncHandler);
                } else {
                    AdvancedSafeBrowsingUrlSyncHandler.A09(advancedSafeBrowsingUrlSyncHandler, AnonymousClass001.A0P("Failed to delete decisions"), 970334098);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                AdvancedSafeBrowsingUrlSyncHandler advancedSafeBrowsingUrlSyncHandler2 = (AdvancedSafeBrowsingUrlSyncHandler) this.A01;
                if (zA1U2) {
                    AdvancedSafeBrowsingUrlSyncHandler.A04((C31669EqW) this.A00, advancedSafeBrowsingUrlSyncHandler2);
                } else {
                    C93804aI c93804aI = advancedSafeBrowsingUrlSyncHandler2.A07;
                    c93804aI.A02("allow_deny_list_processing_succeeded", 0);
                    c93804aI.A01("end_processing_allow_deny_list");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC165627oS.A0N().A06(new HEN((C36624HaZ) this.A01, (InterfaceC44543KyP) this.A00, AnonymousClass001.A1U(obj)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                WarningBottomSheetFragment warningBottomSheetFragment = ((C31939Ew5) this.A01).A01.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                F0f f0f = warningBottomSheetFragment.A00;
                if (f0f != null) {
                    FbUserSession fbUserSession6 = warningBottomSheetFragment.fbUserSession;
                    C24750yX.A0G(fbUserSession6, 0);
                    C34678GdW c34678GdW = (C34678GdW) C273418w.A0D(f0f.A02);
                    C0X0 c0x0 = f0f.A01;
                    ThreadSummary threadSummary5 = f0f.A07;
                    C18P.A1I(c0x0, threadSummary5);
                    c34678GdW.A02(c0x0, fbUserSession6, null, threadSummary5, null);
                    f0f.A08.A05();
                    AbstractC22352AkD.A1Q(f0f.A04());
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                WarningBottomSheetFragment warningBottomSheetFragment2 = ((C31939Ew5) this.A01).A01.A00;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                F0f f0f2 = warningBottomSheetFragment2.A00;
                if (f0f2 != null) {
                    f0f2.A06.A00.invoke();
                    AbstractC22352AkD.A1Q(f0f2.A04());
                    f0f2.A08.A04();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                List<Object> list = (List) obj;
                if (list == null) {
                    return null;
                }
                C32809FcT c32809FcT = (C32809FcT) this.A01;
                FbUserSession fbUserSession7 = (FbUserSession) this.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj8 : list) {
                    if (obj8 == null) {
                        return null;
                    }
                    if (obj8 instanceof OperationResult) {
                        ArrayList arrayListA0D = ((OperationResult) obj8).A0D();
                        HashMap map3 = new HashMap(arrayListA0D.size());
                        Iterator it2 = arrayListA0D.iterator();
                        while (it2.hasNext()) {
                            BlockedPerson blockedPerson = (BlockedPerson) it2.next();
                            if (!map3.containsKey(blockedPerson.mFbid)) {
                                map3.put(blockedPerson.mFbid, blockedPerson);
                            } else if (blockedPerson.mBlockedType == FKE.facebook) {
                                String str4 = blockedPerson.mFbid;
                                C24750yX.A0C(str4);
                                Object objPut = map3.put(str4, blockedPerson);
                                if (objPut == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                BlockedPerson blockedPerson2 = (BlockedPerson) objPut;
                                C0OO.A02(C18O.A1W(blockedPerson2.mBlockedType, FKE.messenger), AnonymousClass001.A0Z(blockedPerson2, "If new block type is facebook then previous must be messenger: ", AnonymousClass001.A0k()));
                            } else {
                                continue;
                            }
                        }
                        ArrayList arrayListA0v = AnonymousClass001.A0v(map3.values());
                        C0VB.A01(arrayListA0v);
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        C48332Ba c48332Ba = (C48332Ba) AbstractC29061Hl.A06(fbUserSession7, 65744);
                        Iterator it3 = arrayListA0v.iterator();
                        while (it3.hasNext()) {
                            String str5 = ((BlockedPerson) it3.next()).mFbid;
                            if (ECI.A0f(c48332Ba, str5) == null) {
                                C24750yX.A0F(str5);
                                arrayListA0t2.add(str5);
                            }
                        }
                        try {
                            c48332Ba.A03(((C22491AmV) C273418w.A0D(c32809FcT.A03)).A00(fbUserSession7, arrayListA0t2));
                        } catch (InterruptedException | ExecutionException e) {
                            C18960nH.A0P("BlockedPeopleFetcher", "Cannot fetch users: %s from server", arrayListA0t2.toString(), e);
                        }
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        Iterator it4 = arrayListA0v.iterator();
                        while (it4.hasNext()) {
                            BlockedPerson blockedPerson3 = (BlockedPerson) it4.next();
                            try {
                                Date date = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).parse(blockedPerson3.mBlockedDate);
                                String str6 = date == null ? "" : DateFormat.getDateInstance().format(date);
                                User userA0f = ECI.A0f((C48332Ba) AbstractC29061Hl.A06(fbUserSession7, 65744), blockedPerson3.mFbid);
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                String str7 = blockedPerson3.mFbid;
                                String str8 = blockedPerson3.mName;
                                ECF.A1X(str8);
                                boolean z4 = false;
                                if (userA0f != null) {
                                    z = userA0f.A0C();
                                }
                                C2N6.A07(str6, "blockedDate");
                                FKE fke = blockedPerson3.mBlockedType;
                                C24750yX.A0C(fke);
                                int iOrdinal2 = fke.ordinal();
                                Integer num = iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? C0RG.A00 : C0RG.A0N : C0RG.A0C : C0RG.A01;
                                HashSet hashSetA0m = ECJ.A0m(num, "blockedType", hashSetA0x, hashSetA0x);
                                String str9 = blockedPerson3.mUserName;
                                boolean zA0D = userA0f != null ? userA0f.A0D() : false;
                                if (userA0f != null) {
                                    z4 = userA0f.A2E;
                                }
                                builderA0x.add((Object) new GLB(num, str6, str7, str8, str9, hashSetA0m, z, z4, zA0D));
                            } catch (ParseException e2) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                sbA0k.append("Unexpected date format ");
                                sbA0k.append(blockedPerson3.mBlockedDate);
                                throw new AssertionError(AnonymousClass001.A0Z(e2, ", ", sbA0k));
                            }
                        }
                        objA01 = C1C4.A01(builderA0x);
                    } else {
                        objA01 = (Collection) obj8;
                    }
                    arrayListA0t.addAll(objA01);
                }
                return ImmutableList.copyOf((Collection) arrayListA0t);
            case 44:
                DIC dic = (DIC) obj;
                C24750yX.A0G(dic, 0);
                ProactiveWarningOpenThreadBannerCtaHandlerImplementation proactiveWarningOpenThreadBannerCtaHandlerImplementation = (ProactiveWarningOpenThreadBannerCtaHandlerImplementation) this.A01;
                ThreadSummary threadSummary6 = (ThreadSummary) this.A00;
                ProactiveWarningInfo proactiveWarningInfo = dic.A00;
                if (C24750yX.areEqual(dic.A01, threadSummary6.A0i) && proactiveWarningInfo.A00 == 0) {
                    AtomicReference atomicReference = proactiveWarningOpenThreadBannerCtaHandlerImplementation.A0A;
                    Function2 function2 = (Function2) atomicReference.get();
                    if (function2 != null) {
                        function2.invoke(proactiveWarningInfo, threadSummary6);
                    }
                    atomicReference.set(null);
                    ((C190288xi) C273418w.A0D(proactiveWarningOpenThreadBannerCtaHandlerImplementation.A03)).A00();
                }
                return C0Es.A00;
            case 45:
                C84793wt c84793wt = (C84793wt) obj;
                if (c84793wt == null) {
                    throw AnonymousClass001.A0O();
                }
                C124105sr c124105sr = (C124105sr) this.A01;
                C1OB c1obA02 = C1O9.A02(c124105sr.A01);
                AbstractC93734aB.A1N(c84793wt, 131090082449123L);
                return C2AA.A01(ECW.A01(new ECa(c124105sr, 30), 66), c1obA02.A03(c84793wt));
            case 46:
                C9K4 c9k4 = (C9K4) this.A01;
                C271918d c271918dA0Q = AbstractC22358AkJ.A0Q(((C479229a) this.A00).A06, 100945);
                String strA0o = c9k4.A01.A0o();
                if (strA0o == null) {
                    throw AnonymousClass001.A0O();
                }
                try {
                    Uri uriA04 = C0C4.A04(strA0o);
                    if (uriA04 != null) {
                        ((HMW) c271918dA0Q.get()).BPm(uriA04);
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                return C0Es.A00;
            case 47:
                if (this.A00 == FKX.A03) {
                    TLE tle = (TLE) C272118f.A01(99057);
                    FbUserSession fbUserSession8 = ((MsysBootstrapFailureActivity) this.A01).A00;
                    if (fbUserSession8 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    synchronized (tle) {
                        if (TLE.A00(fbUserSession8, tle)) {
                            C57223Sj9 c57223Sj9 = tle.A00;
                            if (c57223Sj9 != null) {
                                synchronized (c57223Sj9) {
                                    try {
                                        l = c57223Sj9.A0K;
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                long jLongValue = l != null ? l.longValue() : 0L;
                                C57223Sj9 c57223Sj92 = tle.A00;
                                if (c57223Sj92 != null) {
                                    Long lValueOf = Long.valueOf(jLongValue + 1);
                                    synchronized (c57223Sj92) {
                                        try {
                                            c57223Sj92.A0K = lValueOf;
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                                try {
                                    if (!tle.A01) {
                                        AbstractC93754aD.A0z(tle.A03).schedule(tle.A06, 5L, TimeUnit.SECONDS);
                                        tle.A01 = true;
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                            }
                            return C0Es.A00;
                        }
                    }
                }
                ((FbFragmentActivity) this.A01).finish();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                MVU mvu = (MVU) obj;
                if (mvu.A00 == 3) {
                    C06F c06fAQD = C95794e9.A00().AQD();
                    c06fAQD.A0C("update_attempted", true);
                    c06fAQD.A05();
                    activity = (Activity) this.A00;
                    intent = null;
                    if (activity != null && (pendingIntent = mvu.A01) != null && !mvu.A06) {
                        mvu.A06 = true;
                        intentSender = pendingIntent.getIntentSender();
                        i = 0;
                        activity.startIntentSenderForResult(intentSender, i, intent, i, i, i, intent);
                    }
                }
                return C0Es.A00;
            default:
                MVU mvu2 = (MVU) obj;
                if (mvu2.A00 == 2) {
                    i = 0;
                    if (mvu2.A01 != null) {
                        C06F c06fAQD2 = C95794e9.A00().AQD();
                        c06fAQD2.A0C("update_attempted", true);
                        c06fAQD2.A05();
                        activity = (Activity) this.A00;
                        intent = null;
                        if (activity != null && (pendingIntent2 = mvu2.A01) != null && !mvu2.A06) {
                            mvu2.A06 = true;
                            intentSender = pendingIntent2.getIntentSender();
                            activity.startIntentSenderForResult(intentSender, i, intent, i, i, i, intent);
                        }
                    }
                }
                return C0Es.A00;
        }
    }
}

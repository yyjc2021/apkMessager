package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.analytics.perf.events.events.MessagesRenderComplete;
import com.facebook.messaging.analytics.search.perf.events.SearchPreLoggingEvent;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorEnd;
import com.facebook.messaging.analytics.search.perf.events.messagesearch.TvLoadingIndicatorStart;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.communitymessaging.plugins.threadview.communitychattitlebarsubtitle.CommunityChatTitleBarSubtitleImplementation;
import com.facebook.messaging.communitymessaging.unread.calculator.count.CommunityItemsDataFetcherUnreadCounts;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mci.AccountSession;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.sticker.maker.event.StickerMakerMaybeConvertAndSendEvent;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.ephemeralitytype.EphemeralityTypeMetadata;
import com.facebook.xapp.messaging.threadpre.events.events.common.threadview.ThreadViewOnPagination;
import com.facebook.xapp.messaging.xma.event.XmaImpressionEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import com.messenger.magicalmessenger.MagicalMessengerEntityEnrichmentWrapperMCFBridgejniDispatcher;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.8qJ */
/* loaded from: classes5.dex */
public final class C186608qJ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f443$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186608qJ(Object obj, int i) {
        super(1);
        this.f443$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(MotionEvent motionEvent, C143536nK c143536nK) {
        Fragment fragment;
        View view;
        View viewFindViewWithTag;
        C200609fB c200609fB;
        boolean z;
        WeakReference weakReference = c143536nK.A01;
        if (weakReference == null || (c200609fB = (C200609fB) weakReference.get()) == null) {
            WeakReference weakReference2 = c143536nK.A00;
            if (weakReference2 != null && (fragment = (Fragment) weakReference2.get()) != null && (view = fragment.mView) != null && (viewFindViewWithTag = view.findViewWithTag("REACTIONS_BAR_VIEW_TAG")) != null) {
                viewFindViewWithTag.dispatchTouchEvent(motionEvent);
            }
        } else {
            if (c200609fB.A00 < 0.0d) {
                c200609fB.A00 = motionEvent.getRawX();
                c200609fB.A01 = motionEvent.getRawY();
            }
            if (c200609fB.A04) {
                int iA00 = C0CS.A00(c200609fB.A02, 20.0f);
                if (motionEvent.getAction() == 2) {
                    float fA01 = AbstractC165607oQ.A01(motionEvent.getRawX(), c200609fB.A00);
                    float fA012 = AbstractC165607oQ.A01(motionEvent.getRawY(), c200609fB.A01);
                    float f = iA00;
                    if (fA01 > f || fA012 > f) {
                        c200609fB.A03 = true;
                        c200609fB.A05 = true;
                    }
                }
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                z = c200609fB.A05;
                c200609fB.A04 = false;
                c200609fB.A03 = false;
                c200609fB.A05 = true;
            } else {
                z = c200609fB.A03;
            }
            if (z) {
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(FbUserSession fbUserSession, C77e c77e, Number number, String str, String str2, long j) {
        MailboxFeature mailboxFeature;
        long j2;
        int i;
        int i2;
        ThreadKey threadKey = c77e.A07;
        C273418w.A0G(c77e.A02);
        String[] strArrA00 = C113305Tg.A00(fbUserSession, threadKey);
        ArrayList arrayListA0u = AnonymousClass001.A0u(strArrA00.length);
        for (String str3 : strArrA00) {
            arrayListA0u.add(C18O.A0c(AbstractC93744aC.A0r(str3)));
        }
        HashSet hashSetA0h = AbstractC12100Xa.A0h(arrayListA0u);
        long jA07 = AbstractC93734aB.A07(j);
        if (hashSetA0h.contains(Long.valueOf(jA07))) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c77e.A05);
            if (C113375Tn.A02(fbUserSession)) {
                int iA00 = AbstractC113385To.A00(C0RG.A0C);
                if (number == null || number.intValue() != iA00) {
                    C77e.A01(c77e, str2, str);
                    if (!C18N.A1W(C273418w.A0B(c77e.A03), C28061Ce.A01.A03(AbstractC113395Tp.A02, str2).A06(AbstractC10760Rg.A0O(str, '/', '/')))) {
                        c0m4A0I.get();
                        if (C113375Tn.A00()) {
                            mailboxFeature = (MailboxFeature) C273418w.A0D(c77e.A04);
                            j2 = threadKey.A01;
                            i = (int) jA07;
                            iA00 = AbstractC113385To.A00(C0RG.A01);
                            i2 = 1;
                            C21270AEz c21270AEz = new C21270AEz(str, c77e, i2);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                            int iA02 = AbstractC62092re.A02(c1070751e, "runTamClientDisappearingMessageUpgradeInsertAdminMessage");
                            c1070751e.D4A(c21270AEz);
                            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new NsL(c1070751e, mailboxFeature, iA00, iA02, i, 2, j2), false), iA02);
                        }
                    }
                } else {
                    c0m4A0I.get();
                    i2 = 0;
                    if (C113375Tn.A02(fbUserSession) && !C273418w.A0B(c77e.A03).Ac7(C28061Ce.A01.A03(AbstractC113395Tp.A03, str2).A06(AbstractC10760Rg.A0O(str, '/', '/')), false)) {
                        mailboxFeature = (MailboxFeature) C273418w.A0D(c77e.A04);
                        j2 = threadKey.A01;
                        i = (int) jA07;
                        C21270AEz c21270AEz2 = new C21270AEz(str, c77e, i2);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                        C1070751e c1070751e2 = new C1070751e(interfaceExecutorC879147rARm2);
                        int iA022 = AbstractC62092re.A02(c1070751e2, "runTamClientDisappearingMessageUpgradeInsertAdminMessage");
                        c1070751e2.D4A(c21270AEz2);
                        C18N.A1U(C18P.A1V(c1070751e2, interfaceExecutorC879147rARm2, new NsL(c1070751e2, mailboxFeature, iA00, iA022, i, 2, j2), false), iA022);
                    }
                }
            }
        } else {
            C77e.A00(c77e, str2, str);
            C77e.A01(c77e, str2, str);
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, C186608qJ c186608qJ) {
        HT4 ht4;
        HT4 ht42 = (HT4) obj;
        C273418w.A0G(((C8VC) c186608qJ.A00).A01);
        if (ht42 == null || (ht4 = (HT4) ht42.A0U(C9EZ.class, -761317458)) == null) {
            return null;
        }
        EnumC183358jy enumC183358jy = (EnumC183358jy) ht4.A0h(EnumC183358jy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1205184890);
        if (enumC183358jy == null) {
            enumC183358jy = EnumC183358jy.CONTROL_GROUP;
        }
        String strA0t = ht4.A0t(338683180);
        boolean booleanValue = ht4.getBooleanValue(232864739);
        boolean booleanValue2 = ht4.getBooleanValue(1440627951);
        ImmutableList immutableListA0e = ht4.A0e(EnumC32496FMo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1830375435);
        C24750yX.A0C(immutableListA0e);
        return new C183368jz(enumC183358jy, immutableListA0e, strA0t, booleanValue, booleanValue2);
    }

    public static Object A03(Object obj, C186608qJ c186608qJ) {
        ImmutableList immutableList = (ImmutableList) obj;
        if (immutableList != null) {
            C8I1 c8i1 = (C8I1) c186608qJ.A00;
            if (!immutableList.isEmpty()) {
                FbUserSession fbUserSession = C19p.A07;
                ((C175608Hp) AbstractC29061Hl.A06(C1BN.A06((InterfaceC90234Iy) C273318u.A05(((AbstractC191418ze) c8i1).A02, 65552)), 67694)).A02 = (EffectItem) AbstractC12100Xa.A0U(immutableList);
                Set<C175688Hx> set = c8i1.A02;
                C24750yX.A0C(set);
                for (C175688Hx c175688Hx : set) {
                    C24750yX.A0C(AbstractC12100Xa.A0U(immutableList));
                    C175678Hw.A00(c175688Hx.A00);
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C186608qJ c186608qJ, int i) {
        Handler handlerA09;
        Runnable runnableC28700DfN;
        C170877yM c170877yM;
        int i2;
        C137236bs c137236bs;
        switch (i) {
            case 0:
                return A03(obj, c186608qJ);
            case 6:
                int iA01 = AnonymousClass001.A01(obj);
                C120825ml c120825ml = (C120825ml) c186608qJ.A00;
                if (c120825ml.A06) {
                    c120825ml.A05.invoke(Integer.valueOf(iA01));
                }
                return C0Es.A00;
            case 7:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                View.OnClickListener onClickListener = ((C168627uX) c186608qJ.A00).A01;
                if (onClickListener != null) {
                    onClickListener.onClick(c4b5A0F.A00());
                }
                return C0Es.A00;
            case 9:
                c170877yM = (C170877yM) obj;
                i2 = 0;
                C24750yX.A0G(c170877yM, 0);
                c137236bs = (C137236bs) c186608qJ.A00;
                ComposerEvent composerEventA01 = c170877yM.A01();
                C24750yX.A0G(c137236bs, i2);
                AbstractC167517se.A02(c137236bs, composerEventA01);
                return C0Es.A00;
            case 11:
                List list = (List) obj;
                C24750yX.A0G(list, 0);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC167517se.A02(((C1512972b) c186608qJ.A00).A05, (ComposerEvent) it.next());
                }
                return C0Es.A00;
            case 15:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                InterfaceC22040Aec interfaceC22040Aec = ((C72O) c186608qJ.A00).A02;
                if (interfaceC22040Aec != null) {
                    c27632Cyy.A00();
                    interfaceC22040Aec.C9K(c27632Cyy.A02());
                }
                return C0Es.A00;
            case 22:
            case 23:
                ComposerEvent composerEvent = (ComposerEvent) obj;
                C24750yX.A0G(composerEvent, 0);
                AbstractC167517se.A02(((C1512972b) c186608qJ.A00).A05, composerEvent);
                return C0Es.A00;
            case 31:
                DisclaimerTriggerSource disclaimerTriggerSource = (DisclaimerTriggerSource) obj;
                C24750yX.A0G(disclaimerTriggerSource, 0);
                handlerA09 = AnonymousClass001.A09();
                runnableC28700DfN = new RunnableC28699DfM((C145076pt) c186608qJ.A00, disclaimerTriggerSource);
                handlerA09.post(runnableC28700DfN);
                return C0Es.A00;
            case 32:
                DisclaimerTriggerSource disclaimerTriggerSource2 = (DisclaimerTriggerSource) obj;
                C24750yX.A0G(disclaimerTriggerSource2, 0);
                handlerA09 = AnonymousClass001.A09();
                runnableC28700DfN = new RunnableC28700DfN((C181118fe) c186608qJ.A00, disclaimerTriggerSource2);
                handlerA09.post(runnableC28700DfN);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return A02(obj, c186608qJ);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                EnumC177648We enumC177648We = (EnumC177648We) obj;
                C24750yX.A0G(enumC177648We, 0);
                ((C9wG) ((CommunityChatTitleBarSubtitleImplementation) c186608qJ.A00).A02.A00(67741)).A00(enumC177648We);
                return C0Es.A00;
            case 45:
                C206629r2 c206629r2 = (C206629r2) obj;
                C24750yX.A0G(c206629r2, 0);
                C146156s1 c146156s1 = (C146156s1) c186608qJ.A00;
                InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                c146156s1.A0Q.Cc6(c206629r2.A00);
                return C0Es.A00;
            case 47:
                C206659r5 c206659r5 = (C206659r5) obj;
                C24750yX.A0G(c206659r5, 0);
                Boolean bool = c206659r5.A00;
                if (bool != null) {
                    SearchPreLoggingEvent tvLoadingIndicatorStart = bool.booleanValue() ? new TvLoadingIndicatorStart(0) : new TvLoadingIndicatorEnd(0);
                    InterfaceC89594Fw interfaceC89594Fw2 = C146156s1.A0m;
                    C144996pk.A00(tvLoadingIndicatorStart);
                }
                return C0Es.A00;
            default:
                c170877yM = (C170877yM) obj;
                i2 = 0;
                C24750yX.A0G(c170877yM, 0);
                c137236bs = ((C1512972b) c186608qJ.A00).A05;
                ComposerEvent composerEventA012 = c170877yM.A01();
                C24750yX.A0G(c137236bs, i2);
                AbstractC167517se.A02(c137236bs, composerEventA012);
                return C0Es.A00;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0028  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C1OX c1ox;
        InterfaceC89224Eb c144056oC;
        int i;
        C142616lk c142616lk;
        C49412Fr c49412Fr;
        Object[] objArr;
        Function2 c22602AoL;
        boolean z;
        int i2 = this.f443$t;
        switch (i2) {
            case 1:
                C141366jS c141366jS = (C141366jS) obj;
                C141326jN c141326jN = ((C141316jM) this.A00).A00;
                if (c141366jS == null) {
                    if (c141326jN != null) {
                        AvatarConfigRepository avatarConfigRepository = c141326jN.A00;
                        avatarConfigRepository.A00 = null;
                        AbstractC42681u7.A02(null, null, new C8q5(avatarConfigRepository, null, 4), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                        List list = avatarConfigRepository.A02;
                        synchronized (list) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC22096Afe) it.next()).Bzg();
                            }
                        }
                        if (!avatarConfigRepository.A0B) {
                            avatarConfigRepository.A0B = true;
                            AvatarConfigRepository.A00(avatarConfigRepository, false);
                        }
                    }
                } else if (c141326jN != null) {
                    AvatarConfigRepository avatarConfigRepository2 = c141326jN.A00;
                    boolean zAreEqual = C24750yX.areEqual(avatarConfigRepository2.A00, c141366jS);
                    avatarConfigRepository2.A00 = c141366jS;
                    AbstractC42681u7.A02(null, null, new C186478q6(avatarConfigRepository2, c141366jS, null, 5), AbstractC43061un.A01(AbstractC43031uk.A02(C0RG.A00)), 3);
                    if (!zAreEqual) {
                        List list2 = avatarConfigRepository2.A02;
                        synchronized (list2) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC22096Afe) it2.next()).CcG();
                            }
                        }
                    }
                    if (!avatarConfigRepository2.A0B) {
                        avatarConfigRepository2.A0B = true;
                        AvatarConfigRepository.A00(avatarConfigRepository2, true);
                    }
                }
                return C0Es.A00;
            case 2:
                C1726184i c1726184i = (C1726184i) this.A00;
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) c1726184i.A01).A00;
                if (interfaceC164647mX instanceof C113955Wf) {
                    c1726184i.A00.Cjl(new XmaImpressionEvent((C113955Wf) interfaceC164647mX, null));
                }
                return C0Es.A00;
            case 3:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C1072051u c1072051u = (C1072051u) this.A00;
                objArr = new Object[]{c1072051u.A01, Integer.valueOf(c1072051u.A00)};
                c22602AoL = new HTW(c1072051u, 33);
                c49412Fr.A02(c22602AoL, objArr);
                return C0Es.A00;
            case 4:
                C45131yY c45131yY = new C45131yY();
                C120995n2 c120995n2 = (C120995n2) this.A00;
                if (obj == null) {
                    C24750yX.A0F(obj);
                }
                List listA0m = AbstractC12100Xa.A0m(c120995n2.A00.A01);
                C2Q0 c2q0 = new C2Q0();
                c2q0.A03 = false;
                c2q0.A05 = listA0m;
                c2q0.A02 = new C49332Fj(C121135nG.A00);
                c2q0.A01 = new C49332Fj(new C22433AlX(c120995n2, 1));
                c2q0.A00 = new C49332Fj(new C22433AlX(c120995n2, 2));
                c45131yY.A01(c2q0);
                return c45131yY;
            case 5:
                c49412Fr = (C49412Fr) obj;
                C24750yX.A0G(c49412Fr, 0);
                C5LK c5lk = (C5LK) this.A00;
                objArr = new Object[]{c5lk.A05, c5lk.A03, Integer.valueOf(c5lk.A01), c5lk.A02, Boolean.valueOf(c5lk.A08), c5lk.A04};
                c22602AoL = new C22602AoL(c5lk, 3);
                c49412Fr.A02(c22602AoL, objArr);
                return C0Es.A00;
            case 28:
                c1ox = (C1OX) obj;
                C24750yX.A0G(c1ox, 0);
                C142626ll c142626ll = (C142626ll) this.A00;
                final FbUserSession fbUserSession = c142626ll.A0n;
                final ThreadKey threadKey = c142626ll.A0q;
                InterfaceC165497o5 interfaceC165497o5 = new InterfaceC165497o5(fbUserSession, threadKey) { // from class: X.6nt
                    public final FbUserSession A00;
                    public final /* synthetic */ C143906nx A01;

                    {
                        this.A01 = new C143906nx(fbUserSession, new InterfaceC90574Ko(threadKey) { // from class: X.6nw
                            public final ThreadKey A00;

                            {
                                this.A00 = threadKey;
                            }

                            @Override // p000X.InterfaceC90574Ko
                            public boolean isEnabled() {
                                return !this.A00.A1D();
                            }
                        }, new C143886nv(C143876nu.A00, new C22490AmU(17, threadKey, fbUserSession)));
                        this.A00 = fbUserSession;
                    }

                    @Override // p000X.InterfaceC22187AhG
                    public C199689cE AlE() {
                        return this.A01.AlE();
                    }

                    @Override // p000X.InterfaceC22187AhG
                    public InterfaceC22065Af1 AlG() {
                        return this.A01.AlG();
                    }

                    @Override // p000X.InterfaceC22187AhG
                    public C143916ny B4o() {
                        return this.A01.A01;
                    }

                    @Override // p000X.InterfaceC165507o6
                    public C143916ny BLg() {
                        return this.A01.A02;
                    }

                    @Override // p000X.InterfaceC90574Ko
                    public boolean isEnabled() {
                        return this.A01.A00.isEnabled();
                    }
                };
                Context context = c142626ll.A0k;
                c1ox.A00(new C143926nz(c142626ll.A0l, c142626ll.A0m, c142626ll.A0o, c142626ll.A0r, c142626ll.A0v), new C22403Al3(6, c142626ll, interfaceC165497o5));
                c1ox.A00(new C144056oC(fbUserSession, context), new C22399Akz(c142626ll, 34));
                c1ox.A00(new InterfaceC89224Eb(fbUserSession, context) { // from class: X.6oE
                    public final FbUserSession A00;
                    public final InterfaceC90464Kc A01;

                    public C144076oE(final FbUserSession fbUserSession2, Context context2) {
                        this.A00 = fbUserSession2;
                        this.A01 = new C39701oG(context2, EnumC39691oF.A02);
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A01;
                    }
                }, new C22403Al3(7, c142626ll, interfaceC165497o5));
                c1ox.A00(new C144166oN(fbUserSession2, context2), new C22399Akz(c142626ll, 35));
                c144056oC = new C144206oR();
                i = 36;
                c142616lk = c142626ll;
                c1ox.A00(c144056oC, new C22399Akz(c142616lk, i));
                return C0Es.A00;
            case 29:
                c1ox = (C1OX) obj;
                C24750yX.A0G(c1ox, 0);
                C142616lk c142616lk2 = (C142616lk) this.A00;
                final FbUserSession fbUserSession2 = c142616lk2.A0r;
                final ThreadKey threadKey2 = c142616lk2.A0u;
                InterfaceC165497o5 interfaceC165497o52 = new InterfaceC165497o5(fbUserSession2, threadKey2) { // from class: X.6nt
                    public final FbUserSession A00;
                    public final /* synthetic */ C143906nx A01;

                    {
                        this.A01 = new C143906nx(fbUserSession2, new InterfaceC90574Ko(threadKey2) { // from class: X.6nw
                            public final ThreadKey A00;

                            {
                                this.A00 = threadKey2;
                            }

                            @Override // p000X.InterfaceC90574Ko
                            public boolean isEnabled() {
                                return !this.A00.A1D();
                            }
                        }, new C143886nv(C143876nu.A00, new C22490AmU(17, threadKey2, fbUserSession2)));
                        this.A00 = fbUserSession2;
                    }

                    @Override // p000X.InterfaceC22187AhG
                    public C199689cE AlE() {
                        return this.A01.AlE();
                    }

                    @Override // p000X.InterfaceC22187AhG
                    public InterfaceC22065Af1 AlG() {
                        return this.A01.AlG();
                    }

                    @Override // p000X.InterfaceC22187AhG
                    public C143916ny B4o() {
                        return this.A01.A01;
                    }

                    @Override // p000X.InterfaceC165507o6
                    public C143916ny BLg() {
                        return this.A01.A02;
                    }

                    @Override // p000X.InterfaceC90574Ko
                    public boolean isEnabled() {
                        return this.A01.A00.isEnabled();
                    }
                };
                Context context2 = c142616lk2.A0o;
                c1ox.A00(new C143926nz(c142616lk2.A0p, c142616lk2.A0q, c142616lk2.A0s, c142616lk2.A0v, c142616lk2.A0w), new C22403Al3(8, c142616lk2, interfaceC165497o52));
                c1ox.A00(new InterfaceC89224Eb(fbUserSession2, context2) { // from class: X.6oE
                    public final FbUserSession A00;
                    public final InterfaceC90464Kc A01;

                    public C144076oE(final FbUserSession fbUserSession22, Context context22) {
                        this.A00 = fbUserSession22;
                        this.A01 = new C39701oG(context22, EnumC39691oF.A02);
                    }

                    @Override // p000X.InterfaceC89224Eb
                    public InterfaceC90464Kc AnB() {
                        return this.A01;
                    }
                }, new C22403Al3(9, c142616lk2, interfaceC165497o52));
                c1ox.A00(new C144166oN(fbUserSession22, context22), new C22399Akz(c142616lk2, 42));
                c1ox.A00(new C144206oR(), new C22399Akz(c142616lk2, 43));
                c144056oC = new C144056oC(fbUserSession22, context22);
                i = 44;
                c142616lk = c142616lk2;
                c1ox.A00(c144056oC, new C22399Akz(c142616lk, i));
                return C0Es.A00;
            case 30:
                ThreadSummary threadSummary = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary != null) {
                    long j = threadSummary.A0F;
                    C77e c77e = (C77e) this.A00;
                    FbUserSession fbUserSession3 = c77e.A01;
                    String str = ((FbUserSessionImpl) fbUserSession3).A00;
                    UserKey userKeyA00 = C5T5.A00(threadSummary, new UserKey(EnumC27841Bf.FACEBOOK, str));
                    String str2 = userKeyA00 != null ? userKeyA00.f3830id : null;
                    EphemeralityTypeMetadata ephemeralityTypeMetadata = (EphemeralityTypeMetadata) threadSummary.B06().A00(EphemeralityTypeMetadata.A01);
                    Integer num = ephemeralityTypeMetadata != null ? ephemeralityTypeMetadata.A00 : null;
                    if (j != 0) {
                        return A01(fbUserSession3, c77e, num, str2, str, j);
                    }
                    C77e.A00(c77e, str, str2);
                    C77e.A01(c77e, str, str2);
                }
                return C0Es.A00;
            case 34:
                ((C183328jv) this.A00).A01.invoke();
                return C0Es.A00;
            case 36:
                Map.Entry entry = (Map.Entry) obj;
                C24750yX.A0G(entry, 0);
                CommunityItemsDataFetcherUnreadCounts communityItemsDataFetcherUnreadCounts = (CommunityItemsDataFetcherUnreadCounts) entry.getValue();
                if (communityItemsDataFetcherUnreadCounts == null) {
                    C24750yX.A0F(communityItemsDataFetcherUnreadCounts);
                }
                if (communityItemsDataFetcherUnreadCounts.A01 > 0 || communityItemsDataFetcherUnreadCounts.A00 > 0) {
                    z = true;
                } else {
                    z = false;
                    if (communityItemsDataFetcherUnreadCounts.A02) {
                    }
                }
                boolean z2 = communityItemsDataFetcherUnreadCounts.A00 > 0;
                if (z || z2) {
                    return new C194979Hm(z, z2, 3);
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C80A c80a = (C80A) obj;
                C24750yX.A0G(c80a, 0);
                C168937v6 c168937v6 = (C168937v6) this.A00;
                final FbUserSession fbUserSession4 = c168937v6.A0E;
                EditorInfo editorInfo = c80a.A00;
                if (editorInfo == null) {
                    C24750yX.A0O("editorInfo");
                    throw C0RU.createAndThrow();
                }
                editorInfo.contentMimeTypes = c168937v6.A0Y;
                InputConnection inputConnection = c80a.A01;
                if (inputConnection == null) {
                    throw C18N.A0j();
                }
                final C137236bs c137236bs = c168937v6.A0N;
                return InputConnectionCompat.createWrapper(inputConnection, editorInfo, new InputConnectionCompat.OnCommitContentListener(fbUserSession4, c137236bs) { // from class: X.80B
                    public final FbUserSession A00;
                    public final C137236bs A01;

                    {
                        C24750yX.A0G(fbUserSession4, 1);
                        C24750yX.A0G(c137236bs, 2);
                        this.A00 = fbUserSession4;
                        this.A01 = c137236bs;
                    }

                    @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
                    public boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i3, Bundle bundle) {
                        C24750yX.A0G(inputContentInfoCompat, 0);
                        StickerMakerMaybeConvertAndSendEvent stickerMakerMaybeConvertAndSendEvent = new StickerMakerMaybeConvertAndSendEvent();
                        stickerMakerMaybeConvertAndSendEvent.A01 = inputContentInfoCompat;
                        stickerMakerMaybeConvertAndSendEvent.A00 = i3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC167517se.A02(this.A01, stickerMakerMaybeConvertAndSendEvent);
                        return true;
                    }
                });
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                InterfaceC30163EAx interfaceC30163EAx = ((C168937v6) this.A00).A0M;
                if (interfaceC30163EAx != null) {
                    interfaceC30163EAx.BhV();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AccountSession accountSession = (AccountSession) obj;
                C24750yX.A0G(accountSession, 0);
                MagicalMessengerEntityEnrichmentWrapperMCFBridgejniDispatcher.SetActiveThreadKeyNative(accountSession, ((ThreadKey) this.A00).A0x());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((AbstractC62992t9) this.A00).set(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C24750yX.A0G(c112665Pu, 0);
                C146156s1 c146156s1 = (C146156s1) this.A00;
                View viewA01 = c112665Pu.A01;
                if (viewA01 == null) {
                    viewA01 = c112665Pu.A01();
                }
                MotionEvent motionEventA00 = c112665Pu.A00;
                if (motionEventA00 == null) {
                    motionEventA00 = c112665Pu.A00();
                }
                InterfaceC89594Fw interfaceC89594Fw = C146156s1.A0m;
                C143536nK c143536nK = c146156s1.A0J;
                C186728qW c186728qW = new C186728qW(3, c146156s1, viewA01, motionEventA00);
                if (c143536nK.A03) {
                    return A00(motionEventA00, c143536nK);
                }
                c186728qW.invoke(motionEventA00);
                return false;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C146156s1 c146156s12 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw2 = C146156s1.A0m;
                C25W.A01(null, new ThreadViewOnPagination(c146156s12.A05.A0z().hashCode()));
                return C0Es.A00;
            case 44:
                C146156s1 c146156s13 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw3 = C146156s1.A0m;
                ThreadKey threadKey3 = c146156s13.A05;
                if (threadKey3.A15()) {
                    C25W.A01(null, new MessagesRenderComplete(threadKey3.A0z().hashCode()));
                }
                return C0Es.A00;
            case 46:
                C146156s1 c146156s14 = (C146156s1) this.A00;
                InterfaceC89594Fw interfaceC89594Fw4 = C146156s1.A0m;
                c146156s14.A0Q.CBR();
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C147026tX c147026tX = (C147026tX) obj;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                c147026tX.A01 = abstractC22421AlL.A0a;
                return new C147036tY(c147026tX);
            case 49:
                C85W c85w = (C85W) obj;
                C140636i0 c140636i0 = (C140636i0) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                MessagingConnectionBlackoutLogger messagingConnectionBlackoutLogger = (MessagingConnectionBlackoutLogger) c140636i0.A0L.A00.get();
                if (messagingConnectionBlackoutLogger != null) {
                    c85w.A00 = messagingConnectionBlackoutLogger;
                    return new C85X(c85w);
                }
                Preconditions.checkNotNull(messagingConnectionBlackoutLogger);
                throw C0RU.createAndThrow();
            default:
                return A04(obj, this, i2);
        }
    }
}

package p000X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharedalbum.repository.C0177x130eed95;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.messenger.neue.MainActivity;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.Conversation;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import com.facebook.rsys.metaaivoicestate.api.gen.RelevantMessage;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.facebook.rsys.metaaivoicestate.gen.TurnMetaData;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes7.dex */
public final class HK9 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2088$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HK9(Object obj, Object obj2, Object obj3, String str, int i) {
        super(1);
        this.f2088$t = i;
        this.A00 = obj;
        this.A03 = str;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0737  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws ClassNotFoundException {
        C41681s6 c41681s6;
        C57162hE c57162hE;
        String strA02;
        String strA00;
        EnumC28021Bz enumC28021Bz;
        Integer num;
        Executor executorA0E;
        Runnable hci;
        String str;
        C2J8 c2j8A01;
        C2ON c2onA00;
        ThreadKey threadKey;
        int i;
        String str2;
        String str3;
        C8GS c8gs;
        Context context;
        String str4;
        C207029ru c207029ru;
        boolean z;
        boolean z2;
        String str5;
        ConcurrentHashMap concurrentHashMap;
        String str6;
        String str7;
        AbstractC89774Gq abstractC89774Gq;
        C27477Cvm c27477Cvm;
        String str8;
        SpannableStringBuilder spannableStringBuilder;
        Object obj2;
        Object obj3;
        String str9;
        int i2;
        C43376KeO c43376KeO;
        Object obj4;
        C37158Hjc c37158Hjc;
        EnumC40033Iyx enumC40033Iyx;
        Object obj5;
        Object obj6;
        Object obj7;
        String str10;
        int i3;
        Object obj8 = obj;
        switch (this.f2088$t) {
            case 0:
                C27484Cvt c27484Cvt = (C27484Cvt) obj8;
                C24750yX.A0G(c27484Cvt, 0);
                String strA002 = c27484Cvt.A00();
                int length = strA002.length();
                if (length == 2 && this.A03.length() == 1) {
                    c41681s6 = ((C479229a) this.A01).A06;
                    c57162hE = (C57162hE) this.A00;
                    strA02 = AbstractC10760Rg.A0M(strA002, '/');
                } else {
                    if (length != 2 || this.A03.length() != 3) {
                        ((C38487INg) this.A02).A01.setValue(strA002);
                        return C0Es.A00;
                    }
                    c41681s6 = ((C479229a) this.A01).A06;
                    c57162hE = (C57162hE) this.A00;
                    strA02 = C0CQ.A02(strA002, 1);
                }
                C169037vG.A0D(c41681s6, c57162hE, strA02);
                return C0Es.A00;
            case 1:
                final String str11 = (String) obj8;
                GKK gkk = (GKK) this.A02;
                if (gkk.A06) {
                    C24750yX.A0F(str11);
                    String str12 = this.A03;
                    InterfaceC36332HOh interfaceC36332HOh = (InterfaceC36332HOh) this.A00;
                    List list = (List) this.A01;
                    C19050nQ c19050nQ = gkk.A04;
                    AbstractC93754aD.A1K(str11, list);
                    ArrayList arrayListA0e = AbstractC12100Xa.A0e(C24750yX.A07(EnumC266816d.A0O), list);
                    GraphQlCallInput ezi = new EZI(74);
                    ezi.A0A("app_scoped_device_id", c19050nQ.A01);
                    ezi.A0A("integrity_verdict", str11);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0e);
                    Iterator it = arrayListA0e.iterator();
                    while (it.hasNext()) {
                        AnonymousClass001.A1J(arrayListA1R, ((EnumC266816d) it.next()).errorCode);
                    }
                    ezi.A0B("error_codes", arrayListA1R);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A01(ezi, "input");
                    C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C23660ve.class, "AppAttestationAndroidGooglePlayIntegrityAttestationChallengeValidate", null, "input", "fbandroid", -1681174196, 384, 1317669072L, 1317669072L, false, true));
                    C24750yX.A0F(c99824lLA02);
                    final AnonymousClass415 anonymousClass415 = new AnonymousClass415();
                    c19050nQ.A00.ASb(new C271417x(anonymousClass415, 1), new InterfaceC162207iM() { // from class: X.0oR
                        @Override // p000X.InterfaceC162207iM
                        public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
                            anonymousClass415.A02(str11);
                        }
                    }, c99824lLA02);
                    AnonymousClass416 anonymousClass416A00 = anonymousClass415.A00();
                    C24750yX.A0C(anonymousClass416A00);
                    ScheduledExecutorService scheduledExecutorService = gkk.A05;
                    anonymousClass416A00.A03(new C49906O3o(new HKD(list, gkk, interfaceC36332HOh, str12, str11, 0), 1), scheduledExecutorService).A0B(new H72(interfaceC36332HOh, gkk, list), scheduledExecutorService);
                } else {
                    InterfaceC36332HOh interfaceC36332HOh2 = (InterfaceC36332HOh) this.A00;
                    C24750yX.A0F(str11);
                    AbstractC12100Xa.A0e(C24750yX.A07(EnumC266816d.A0O), (Collection) this.A01);
                    interfaceC36332HOh2.CYK(str11);
                }
                return C0Es.A00;
            case 2:
                ThreadKey threadKey2 = (ThreadKey) obj8;
                C24750yX.A0G(threadKey2, 0);
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) this.A02;
                Context context2 = (Context) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                String str13 = this.A03;
                C24750yX.A0G(highlightsFeedContent, 0);
                C18P.A1I(context2, fbUserSession);
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) C272118f.A01(66918);
                ((C21O) C1C7.A02(context2, fbUserSession, 66002)).A00(threadKey2);
                messagingPerformanceLogger.A0U(fbUserSession, threadKey2, "HIGHLIGHTS_TAB_FEED", null, 0);
                C1289265n c1289265n = (C1289265n) C28231Dh.A01(context2, 68269);
                MessageDeepLinkInfo messageDeepLinkInfoA0P = str13 != null ? ECJ.A0P(str13) : null;
                try {
                    Integer numValueOf = Integer.valueOf(highlightsFeedContent.A01);
                    CLU cluA01 = AbstractC27691D0a.A01(numValueOf);
                    if (cluA01 != null) {
                        switch (cluA01.ordinal()) {
                            case 0:
                                num = C0RG.A04;
                                strA00 = C52N.A00(num);
                                break;
                            case 1:
                            case 10:
                                num = C0RG.A05;
                                strA00 = C52N.A00(num);
                                break;
                            case 2:
                                num = C0RG.A06;
                                strA00 = C52N.A00(num);
                                break;
                            case 4:
                                num = C0RG.A07;
                                strA00 = C52N.A00(num);
                                break;
                            case 20:
                                num = C0RG.A0O;
                                strA00 = C52N.A00(num);
                                break;
                            default:
                                strA00 = "highlights_tab_thread_view";
                                break;
                        }
                        CLU cluA012 = AbstractC27691D0a.A01(numValueOf);
                        if (cluA012 != null) {
                            switch (cluA012.ordinal()) {
                                case 0:
                                    enumC28021Bz = EnumC28021Bz.A1C;
                                    break;
                                case 1:
                                case 10:
                                    enumC28021Bz = EnumC28021Bz.A1B;
                                    break;
                                case 2:
                                    enumC28021Bz = EnumC28021Bz.A19;
                                    break;
                                case 4:
                                    enumC28021Bz = EnumC28021Bz.A1D;
                                    break;
                                case 20:
                                    enumC28021Bz = EnumC28021Bz.A1A;
                                    break;
                                default:
                                    enumC28021Bz = null;
                                    break;
                            }
                            c1289265n.A05(threadKey2, messageDeepLinkInfoA0P, enumC28021Bz, strA00);
                        } else {
                            enumC28021Bz = null;
                            c1289265n.A05(threadKey2, messageDeepLinkInfoA0P, enumC28021Bz, strA00);
                        }
                    }
                } catch (NullPointerException e) {
                    C18960nH.A0J("HighlightsCommonUtils", "NullPointerException when opening thread view", e);
                }
                return C0Es.A00;
            case 3:
                return ((C137366cA) this.A02).A04(((MediaResource) obj8).A0G, (FbUserSession) this.A01, (CallerContext) this.A00, this.A03);
            case 4:
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) obj8;
                C24750yX.A0G(abstractC187648sH, 0);
                Object objInvoke = ((Function1) this.A01).invoke(abstractC187648sH);
                if (objInvoke == null) {
                    String strA0x = AbstractC10760Rg.A0x("Failed to cast delta to ", this.A03, " for delta type: ", abstractC187648sH.A0B("__typename"));
                    return new C56635SMs(new Exception(strA0x), "MessengerParserConfigurator", strA0x);
                }
                Object objInvoke2 = ((Function1) this.A02).invoke(objInvoke);
                if (objInvoke2 != null) {
                    return ((Function2) this.A00).invoke(C18O.A0c(abstractC187648sH.A0B(AbstractC50862Ofx.A00(49))), objInvoke2);
                }
                String strA0k = AbstractC10760Rg.A0k("Failed to extract fragment from ", this.A03, " delta");
                return new C56635SMs(new Exception(strA0k), "MessengerParserConfigurator", strA0k);
            case 5:
                ThreadKey threadKey3 = (ThreadKey) obj8;
                C24750yX.A0G(threadKey3, 0);
                F1S f1s = (F1S) this.A02;
                String str14 = this.A03;
                Map map = (Map) this.A01;
                EnumC143056mU enumC143056mU = f1s.A0B;
                String str15 = enumC143056mU == EnumC143056mU.A0F ? "messenger_inbox_story_thread_active" : enumC143056mU == EnumC143056mU.A0G ? "messenger_inbox_story_thread_inactive" : enumC143056mU == EnumC143056mU.A0D ? "messenger_thread_list_profile_story_thread_active" : "messenger_thread_list_profile_story_thread_inactive";
                C141006ie c141006ieA0c = ECG.A0c(threadKey3);
                c141006ieA0c.A09 = new NavigationTrigger(C51R.A9L, null, str15, null, str14, null, null, map, null, false);
                c141006ieA0c.A02(EnumC28021Bz.A1k);
                c141006ieA0c.A0k = true;
                ThreadViewParams threadViewParams = new ThreadViewParams(c141006ieA0c);
                ThreadKey threadKey4 = threadViewParams.A08;
                if (threadKey4 != null) {
                    C273418w.A0G(f1s.A07);
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    if (C140996id.A02(fbUserSession2)) {
                        ((C140996id) C273418w.A0D(f1s.A07)).A03(f1s.A01, fbUserSession2, threadKey4, new C29691Dwk(41, f1s, threadViewParams), HJS.A00);
                        return C0Es.A00;
                    }
                }
                executorA0E = C273418w.A0E(f1s.A09);
                hci = new HCI(f1s, threadViewParams);
                executorA0E.execute(hci);
                return C0Es.A00;
            case 6:
                str = (String) obj8;
                c2j8A01 = AnonymousClass804.A01((AnonymousClass804) this.A02);
                c2onA00 = AnonymousClass804.A00((C70z) this.A00);
                threadKey = (ThreadKey) this.A01;
                i = 69;
                str2 = this.A03;
                str3 = "dismiss";
                c2j8A01.A0d(c2onA00, threadKey, str3, str2, str, i);
                return C0Es.A00;
            case 7:
                str = (String) obj8;
                c2j8A01 = AnonymousClass804.A01((AnonymousClass804) this.A02);
                c2onA00 = AnonymousClass804.A00((C70z) this.A00);
                threadKey = (ThreadKey) this.A01;
                str2 = this.A03;
                str3 = null;
                i = 48;
                c2j8A01.A0d(c2onA00, threadKey, str3, str2, str, i);
                return C0Es.A00;
            case 8:
                str = (String) obj8;
                c2j8A01 = AnonymousClass804.A01((AnonymousClass804) this.A02);
                c2onA00 = AnonymousClass804.A00((C70z) this.A00);
                threadKey = (ThreadKey) this.A01;
                i = 69;
                str2 = this.A03;
                str3 = "bottom_sheet";
                c2j8A01.A0d(c2onA00, threadKey, str3, str2, str, i);
                return C0Es.A00;
            case 9:
                C141366jS c141366jS = (C141366jS) obj8;
                if (c141366jS == null) {
                    c8gs = (C8GS) this.A02;
                    context = (Context) this.A00;
                    str4 = this.A03;
                    c207029ru = (C207029ru) this.A01;
                    z = false;
                    C8GS.A01(context, c207029ru, c8gs, str4, z);
                } else if (c141366jS.A06 && c141366jS.A00 == CL5.A02.value) {
                    c8gs = (C8GS) this.A02;
                    context = (Context) this.A00;
                    str4 = this.A03;
                    c207029ru = (C207029ru) this.A01;
                    z = true;
                    C8GS.A01(context, c207029ru, c8gs, str4, z);
                } else {
                    if (c141366jS.A00 == CL5.A03.value) {
                        C8GS c8gs2 = (C8GS) this.A02;
                        Object obj9 = this.A00;
                        String str16 = this.A03;
                        Object obj10 = this.A01;
                        L9D l9d = new L9D(obj9, c8gs2, obj10, str16, 5);
                        L9D l9d2 = new L9D(obj9, c8gs2, obj10, str16, 6);
                        ThreadKey threadKey5 = ((C40531pn) c8gs2.A0E).A05;
                        if (threadKey5 == null) {
                            l9d2.invoke();
                        } else {
                            C182558iW c182558iW = (C182558iW) C273418w.A0D(c8gs2.A0B);
                            C8iY c8iY = new C8iY(null, c182558iW.A00, c182558iW.A01, threadKey5, 244);
                            EDM.A02(C8iY.A00(c8iY), new C34026G0t(l9d, l9d2), new ExecutorC63692uV(c8iY, 0), 18);
                        }
                    }
                    c8gs = (C8GS) this.A02;
                    context = (Context) this.A00;
                    str4 = this.A03;
                    c207029ru = (C207029ru) this.A01;
                    z = false;
                    C8GS.A01(context, c207029ru, c8gs, str4, z);
                }
                return C0Es.A00;
            case 10:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj8;
                C24750yX.A0G(immutableCollection, 0);
                C32949Ffp c32949Ffp = (C32949Ffp) this.A02;
                String str17 = this.A03;
                G65 g65 = (G65) this.A01;
                C31768EsK c31768EsK = (C31768EsK) this.A00;
                G8Y g8y = g65.A01;
                if (g8y == null || !g8y.A00(str17)) {
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (!immutableCollection.isEmpty()) {
                        EnumC32535FOl enumC32535FOl = EnumC32535FOl.A09;
                        String strA003 = AbstractC33301FnH.A00(enumC32535FOl._loggingName);
                        if (strA003 == null) {
                            strA003 = "";
                        }
                        ELV elv = new ELV(strA003);
                        Context context3 = c32949Ffp.A00;
                        if (context3 != null) {
                            String strA0t = C18N.A0t(context3, 2132026067);
                            Integer numA00 = AbstractC33314FnU.A00(elv.A00);
                            Context context4 = c32949Ffp.A00;
                            if (context4 != null) {
                                builder.add((Object) new EEv(elv, enumC32535FOl, G3Q.A00(elv, numA00, strA0t, context4.getString(2132026012)), null, null));
                                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                                while (c4ggA0e.hasNext()) {
                                    Object next = c4ggA0e.next();
                                    if (next instanceof MessageSearchThreadModel) {
                                        C30246EEu c30246EEuA02 = C30246EEu.A02(null, ClientDataSourceIdentifier.A0K, C51b.A0K, (MessageSearchThreadModel) next);
                                        if (c31768EsK != null) {
                                            c30246EEuA02.A01 = c31768EsK;
                                        }
                                        builder.add((Object) EEv.A00(elv, enumC32535FOl, c30246EEuA02));
                                    } else if (next instanceof MessageSearchMessageModel) {
                                        C30246EEu c30246EEuA01 = C30246EEu.A01(null, ClientDataSourceIdentifier.A0K, C51b.A0M, (MessageSearchMessageModel) next);
                                        if (c31768EsK != null) {
                                            c30246EEuA01.A01 = c31768EsK;
                                        }
                                        builder.add((Object) EEv.A00(elv, enumC32535FOl, c30246EEuA01));
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("context");
                        throw C0RU.createAndThrow();
                    }
                    c32949Ffp.A07 = C1C4.A01(builder);
                    c32949Ffp.A0A = true;
                    C35326Gq8 c35326Gq8 = c32949Ffp.A04;
                    if (c35326Gq8 != null) {
                        C24750yX.A0G(str17, 0);
                        C35326Gq8.A02(c31768EsK, g65, c35326Gq8, str17);
                    }
                }
                return C0Es.A00;
            case 11:
                Throwable th = (Throwable) obj8;
                C24750yX.A0G(th, 0);
                G5z.A00((C31768EsK) this.A00, (G65) this.A01, (G5z) this.A02, this.A03, th);
                return C0Es.A00;
            case 12:
                long jA07 = AnonymousClass001.A07(obj8);
                C27359CtN c27359CtN = (C27359CtN) this.A02;
                String str18 = this.A03;
                Map map2 = (Map) this.A00;
                C22540AnK c22540AnK = new C22540AnK(this.A01, 44);
                executorA0E = C273418w.A0E(c27359CtN.A01);
                hci = new RunnableC28889DiQ(c27359CtN, str18, map2, c22540AnK, jA07);
                executorA0E.execute(hci);
                return C0Es.A00;
            case 13:
                AbstractC42681u7.A02(null, null, new C0177x130eed95((Parcelable) this.A00, (C27359CtN) this.A02, this.A03, null, (Function0) this.A01, AnonymousClass001.A07(obj8)), AbstractC93754aD.A10(), 3);
                return C0Es.A00;
            case 14:
                if (obj != null) {
                    z2 = true;
                    C7p7 c7p7 = ((H6M) this.A02).A04;
                    str5 = this.A03;
                    C24750yX.A0G(str5, 0);
                    concurrentHashMap = c7p7.A01;
                } else {
                    z2 = false;
                    C7p7 c7p72 = ((H6M) this.A02).A04;
                    str5 = this.A03;
                    obj8 = this.A01;
                    C18O.A1K(str5, 0, obj8);
                    concurrentHashMap = c7p72.A00;
                }
                concurrentHashMap.put(str5, obj8);
                AbstractC165617oR.A1Z((Function1) this.A00, z2);
                return C0Es.A00;
            case 15:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A01;
                ((ClipboardManager) this.A00).setPrimaryClip(ClipData.newPlainText("note_content", this.A03));
                AbstractC165627oS.A0N().A06(new HBU(interfaceC881248q));
                return AnonymousClass001.A0K();
            case 16:
                ((GSD) AbstractC165617oR.A0o(this.A01)).A04((Context) this.A00, null, this.A03, "FACEBOOK_QUICKSILVER_MODULE", false);
                Runnable runnable = (Runnable) this.A02;
                if (runnable != null) {
                    runnable.run();
                }
                return C0Es.A00;
            case 17:
                C46863MTn c46863MTn = (C46863MTn) obj8;
                ArrayList arrayListA0v = AbstractC22355AkG.A0v(c46863MTn, 0);
                Map map3 = c46863MTn.A03;
                Set setEntrySet = map3 != null ? map3.entrySet() : null;
                if (setEntrySet == null || ((setEntrySet instanceof C0SI) && !(setEntrySet instanceof C0SM))) {
                    setEntrySet = null;
                }
                String str19 = "";
                if (setEntrySet != null) {
                    Iterator it2 = setEntrySet.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(it2);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        AbstractMap abstractMap = (AbstractMap) AbstractC12100Xa.A0V((List) entryA13.getValue());
                        String str20 = (String) (abstractMap != null ? abstractMap.get(AbstractC93724aA.A00(159)) : null);
                        if (str20 == null) {
                            str20 = "";
                        }
                        AbstractMap abstractMap2 = (AbstractMap) AbstractC12100Xa.A0V((List) entryA13.getValue());
                        String str21 = (String) (abstractMap2 != null ? abstractMap2.get("kFTSResultThreadProfilePicUrls") : null);
                        if (str21 == null) {
                            str21 = "";
                        }
                        Iterator itA10 = AbstractC22353AkE.A10(entryA13.getValue());
                        while (itA10.hasNext()) {
                            AbstractMap abstractMap3 = (AbstractMap) itA10.next();
                            String strA17 = AbstractC93734aB.A17(AbstractC93724aA.A00(88), abstractMap3);
                            if (strA17 == null) {
                                strA17 = "";
                            }
                            String strA172 = AbstractC93734aB.A17(AbstractC44809L6o.A00(56), abstractMap3);
                            if (strA172 == null) {
                                strA172 = "";
                            }
                            String strA173 = AbstractC93734aB.A17("kFTSResultSenderIdKey", abstractMap3);
                            if (strA173 == null) {
                                strA173 = "";
                            }
                            long jA0A = AbstractC93754aD.A0A((Number) abstractMap3.get(AbstractC93724aA.A00(160)));
                            String strA174 = AbstractC93734aB.A17("kFTSResultSenderProfilePicUrl", abstractMap3);
                            if (strA174 == null) {
                                strA174 = "";
                            }
                            String strA175 = AbstractC93734aB.A17(AbstractC22351AkC.A00(580), abstractMap3);
                            if (strA175 == null) {
                                strA175 = "";
                            }
                            TimeZone timeZone = TimeZone.getDefault();
                            Date date = new Date();
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            arrayListA0t.add(new RelevantMessage(FQ4.TEXT.value, strA17, strA172, ECG.A1b(strA173, ((D9q) this.A02).A01), timeUnit.toSeconds(jA0A), (int) timeUnit.toHours(timeZone.getOffset(date.getTime())), strA174, 0.0d, strA175, strA173));
                        }
                        arrayListA0v.add(new Conversation(str20, (String) entryA13.getKey(), str21, arrayListA0t, AbstractC22355AkG.A1Z(((D9q) this.A02).A01, entryA13.getKey()), true));
                    }
                }
                D9q d9q = (D9q) this.A02;
                MetaAiVoiceState metaAiVoiceState = (MetaAiVoiceState) this.A00;
                TurnMetaData turnMetaData = metaAiVoiceState.turnMetaData;
                if (turnMetaData != null && (str8 = turnMetaData.turnUuid) != null) {
                    str19 = str8;
                }
                PsiToolRequest psiToolRequest = metaAiVoiceState.psiToolRequest;
                if (psiToolRequest == null || (str6 = psiToolRequest.requestId) == null) {
                    str6 = "";
                }
                String str22 = this.A03;
                ChatHistory chatHistory = new ChatHistory(AnonymousClass001.A0t());
                String str23 = ((PsiToolQueryPlan) this.A01).queryType;
                if (str23 == null) {
                    str23 = "";
                }
                d9q.A07 = new PsiToolData(str19, str6, str22, arrayListA0v, chatHistory, str23);
                boolean zA03 = d9q.A04.A03(EnumC170477xf.A07);
                WeakReference weakReference = d9q.A0A;
                if (weakReference != null && (c27477Cvm = (C27477Cvm) weakReference.get()) != null) {
                    c27477Cvm.A00(str22, arrayListA0v, zA03);
                }
                d9q.A0D = false;
                d9q.A08 = null;
                if (!C18N.A1X(C1CO.A08(), 36325665161239239L)) {
                    Context contextA00 = FbInjector.A00();
                    Intent intentA0E = C18N.A0E(FbInjector.A00(), MainActivity.class);
                    intentA0E.putExtra(AbstractC76793hO.A00(118), true);
                    AbstractC10200Or.A09(contextA00, intentA0E);
                } else if (d9q.A0E) {
                    D9q.A03(d9q, false);
                    C27258CrW c27258CrW = (C27258CrW) d9q.A0B.getValue();
                    BQM bqm = (BQM) ((C26198CYe) C273418w.A0D(d9q.A02)).A08.getValue();
                    if (bqm == null || (str7 = bqm.A02) == null) {
                        str7 = "";
                    }
                    switch (str7.hashCode()) {
                        case -912013378:
                            if (str7.equals("Meta_AI_PF1")) {
                                abstractC89774Gq = AbstractC33640Fsz.A02;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912013377:
                            if (str7.equals("Meta_AI_PF2")) {
                                abstractC89774Gq = AbstractC33640Fsz.A06;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912013376:
                            if (str7.equals("Meta_AI_PF3")) {
                                abstractC89774Gq = AbstractC33640Fsz.A07;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912013375:
                            if (str7.equals("Meta_AI_PF4")) {
                                abstractC89774Gq = AbstractC33640Fsz.A08;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912013374:
                            if (str7.equals("Meta_AI_PF5")) {
                                abstractC89774Gq = AbstractC33640Fsz.A05;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912011175:
                            if (str7.equals("Meta_AI_S03")) {
                                abstractC89774Gq = AbstractC33640Fsz.A04;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912011170:
                            if (str7.equals("Meta_AI_S08")) {
                                abstractC89774Gq = AbstractC33640Fsz.A01;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912011169:
                            if (str7.equals("Meta_AI_S09")) {
                                abstractC89774Gq = AbstractC33640Fsz.A03;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912011147:
                            if (str7.equals("Meta_AI_S10")) {
                                abstractC89774Gq = AbstractC33640Fsz.A09;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        case -912011146:
                            if (str7.equals("Meta_AI_S11")) {
                                abstractC89774Gq = AbstractC33640Fsz.A00;
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27258CrW, abstractC89774Gq, str7, null, 43), AbstractC93754aD.A10(), 3);
                                break;
                            }
                            c27258CrW.A02.A00();
                            break;
                        default:
                            c27258CrW.A02.A00();
                            break;
                    }
                }
                D9q.A00(d9q).markerPoint(544418043, d9q.A00, AbstractC165597oP.A00(693));
                return C0Es.A00;
            case 18:
                spannableStringBuilder = (SpannableStringBuilder) obj8;
                C24750yX.A0G(spannableStringBuilder, 0);
                obj2 = this.A00;
                obj3 = this.A02;
                str9 = this.A03;
                i2 = 22;
                c43376KeO = new C43376KeO(obj2, obj3, str9, i2);
                obj4 = this.A01;
                C38987Idl c38987Idl = new C38987Idl(c43376KeO);
                int length2 = spannableStringBuilder.length();
                ((Function1) obj4).invoke(spannableStringBuilder);
                spannableStringBuilder.setSpan(c38987Idl, length2, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            case 19:
                spannableStringBuilder = (SpannableStringBuilder) obj8;
                C24750yX.A0G(spannableStringBuilder, 0);
                obj2 = this.A00;
                obj3 = this.A02;
                str9 = this.A03;
                i2 = 23;
                c43376KeO = new C43376KeO(obj2, obj3, str9, i2);
                obj4 = this.A01;
                C38987Idl c38987Idl2 = new C38987Idl(c43376KeO);
                int length22 = spannableStringBuilder.length();
                ((Function1) obj4).invoke(spannableStringBuilder);
                spannableStringBuilder.setSpan(c38987Idl2, length22, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            case 20:
                spannableStringBuilder = (SpannableStringBuilder) obj8;
                C24750yX.A0G(spannableStringBuilder, 0);
                c43376KeO = new C43376KeO(this.A01, this.A02, this.A03, 24);
                obj4 = this.A00;
                C38987Idl c38987Idl22 = new C38987Idl(c43376KeO);
                int length222 = spannableStringBuilder.length();
                ((Function1) obj4).invoke(spannableStringBuilder);
                spannableStringBuilder.setSpan(c38987Idl22, length222, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            case 21:
                c37158Hjc = (C37158Hjc) obj8;
                C24750yX.A0G(c37158Hjc, 0);
                enumC40033Iyx = EnumC40033Iyx.A1k;
                obj5 = this.A00;
                obj6 = this.A01;
                obj7 = this.A02;
                str10 = this.A03;
                i3 = 20;
                AbstractC40518JHl.A00(c37158Hjc, enumC40033Iyx, new HK9(obj5, obj7, obj6, str10, i3));
                return C0Es.A00;
            case 22:
                spannableStringBuilder = (SpannableStringBuilder) obj8;
                C24750yX.A0G(spannableStringBuilder, 0);
                obj2 = this.A00;
                obj3 = this.A02;
                str9 = this.A03;
                i2 = 27;
                c43376KeO = new C43376KeO(obj2, obj3, str9, i2);
                obj4 = this.A01;
                C38987Idl c38987Idl222 = new C38987Idl(c43376KeO);
                int length2222 = spannableStringBuilder.length();
                ((Function1) obj4).invoke(spannableStringBuilder);
                spannableStringBuilder.setSpan(c38987Idl222, length2222, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            case 23:
                c37158Hjc = (C37158Hjc) obj8;
                C24750yX.A0G(c37158Hjc, 0);
                enumC40033Iyx = EnumC40033Iyx.A1k;
                obj6 = this.A01;
                obj5 = this.A00;
                obj7 = this.A02;
                str10 = this.A03;
                i3 = 22;
                AbstractC40518JHl.A00(c37158Hjc, enumC40033Iyx, new HK9(obj5, obj7, obj6, str10, i3));
                return C0Es.A00;
            case 24:
                spannableStringBuilder = (SpannableStringBuilder) obj8;
                C24750yX.A0G(spannableStringBuilder, 0);
                obj2 = this.A00;
                obj3 = this.A02;
                str9 = this.A03;
                i2 = 28;
                c43376KeO = new C43376KeO(obj2, obj3, str9, i2);
                obj4 = this.A01;
                C38987Idl c38987Idl2222 = new C38987Idl(c43376KeO);
                int length22222 = spannableStringBuilder.length();
                ((Function1) obj4).invoke(spannableStringBuilder);
                spannableStringBuilder.setSpan(c38987Idl2222, length22222, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            default:
                C37158Hjc c37158Hjc2 = (C37158Hjc) obj8;
                C24750yX.A0G(c37158Hjc2, 0);
                AbstractC40518JHl.A00(c37158Hjc2, EnumC40033Iyx.A1k, new HK9(this.A00, this.A02, this.A01, this.A03, 24));
                return C0Es.A00;
        }
    }
}

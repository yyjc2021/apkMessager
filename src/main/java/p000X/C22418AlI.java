package p000X;

import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.privacycheckup.privacycheckupsetting.viewmodel.PrivacyCheckupSummaryViewModel;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveGridFragment;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapBucketMapper;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader;
import com.facebook.messaging.reels.dal.MsysUnreadReelsLoader$startLoad$1$onCompletion$1;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatarpowerup.AvatarPowerUpSuggestedRow;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiCaption;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import com.meta.foa.performancelogging.aibot.FOAMessagingAiVoiceLogger;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22418AlI implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f897$t;
    public final Object A00;

    @NeverInline
    public C22418AlI(Object obj, int i) {
        this.f897$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(BRE bre, C140666i4 c140666i4) {
        C0WC c0wc;
        Object c22571Anq;
        c140666i4.A00 = null;
        if (bre != null) {
            C0WC c0wc2 = c140666i4.A05;
            Object value = c0wc2.getValue();
            D5N d5n = D5N.A00;
            if (C24750yX.areEqual(value, d5n)) {
                String str = bre.A02;
                String str2 = str;
                C23931BRi c23931BRi = (C23931BRi) ((C22571Anq) c140666i4.A06.getValue()).A00;
                if (C24750yX.areEqual(str, c23931BRi != null ? c23931BRi.A04 : null)) {
                    c0wc2.D60(d5n);
                    C27017CnT c27017CnT = (C27017CnT) C273418w.A0D(c140666i4.A02);
                    ThreadKey threadKey = c140666i4.A03;
                    String str3 = c140666i4.A04;
                    str2 = bre.A02;
                    int i = bre.A00;
                    C24750yX.A0G(str2, 2);
                    long jA00 = C7UE.A00(threadKey);
                    HI0 hi0 = new HI0(Arrays.asList(str2, C18N.A0l(i)));
                    PrivacyContext privacyContext = c27017CnT.A00;
                    Boolean boolValueOf = Boolean.valueOf(threadKey.A19());
                    Long lValueOf = Long.valueOf(jA00);
                    Object[] objArr = new Object[44];
                    Long lA0Z = C18O.A0Z();
                    Integer numA11 = AbstractC165607oQ.A11();
                    System.arraycopy(new Object[]{22, lA0Z, (byte) 0, 1L, numA11, lA0Z, (byte) 0, null, 9, lA0Z, (byte) 0, hi0, numA11, lA0Z, (byte) 0, null, 22, lA0Z, (byte) 0, null, 24, lA0Z, (byte) 0, boolValueOf, numA11, lA0Z, (byte) 0}, 0, objArr, 0, 27);
                    System.arraycopy(new Object[]{null, numA11, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 0, str3, 22, lA0Z, (byte) 0, lValueOf, 22, lA0Z, (byte) 0, 108L}, 0, objArr, 27, 17);
                    TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 11, objArr, AbstractC26663ChX.A00);
                } else {
                    c0wc2.D60(D5O.A00);
                    c140666i4.A00 = AbstractC42681u7.A02(null, null, new C22411AlB(c140666i4, null, 44), ViewModelKt.getViewModelScope(c140666i4), 3);
                }
                c0wc = c140666i4.A06;
                int i2 = bre.A00;
                String str4 = bre.A03;
                c22571Anq = new C22571Anq(new C23931BRi(bre.A01, str2, str4, str4, bre.A04, i2), 19);
            }
        } else {
            c0wc = c140666i4.A05;
            c22571Anq = C144926pc.A00;
        }
        c0wc.D60(c22571Anq);
        return C0Es.A00;
    }

    public static Object A01(Object obj, Object obj2) {
        Object obj3;
        String strA03;
        C22418AlI c22418AlI = (C22418AlI) obj2;
        Set set = (Set) obj;
        C24750yX.A0G(set, 0);
        if (set.isEmpty()) {
            strA03 = "";
        } else {
            C9IU c9iu = (C9IU) ((InterfaceC164647mX) AbstractC12100Xa.A0N(set)).B09(C97Z.A00);
            if (c9iu == null || (obj3 = c9iu.A00) == null) {
                obj3 = C17700kr.A00;
            }
            List<InterfaceC164647mX> listA0s = AbstractC12100Xa.A0s(set, AbstractC171267z2.A00);
            ArrayList arrayListA1R = AnonymousClass177.A1R(listA0s);
            for (InterfaceC164647mX interfaceC164647mX : listA0s) {
                C03R c03rA17 = C18N.A17("message_body", AbstractC93754aD.A0s(AbstractC170677xz.A00(interfaceC164647mX)));
                String str = ((AbstractC187088rA) interfaceC164647mX).A05.A07;
                C24750yX.A0C(str);
                arrayListA1R.add(AbstractC93754aD.A0y("sender_name", str, c03rA17));
            }
            strA03 = C24750yX.A03(new JSONObject(AbstractC93754aD.A0y("messages", arrayListA1R, C18N.A17("participants", obj3))));
        }
        MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) c22418AlI.A00;
        String strA0i = AbstractC10760Rg.A0i("[Debug] Sent context string of ", " msgs to RP", set.size());
        C43021uj c43021uj = (C43021uj) C273418w.A0D(messengerMetaAiRealTimeSessionController.A07);
        C24750yX.A0G(strA0i, 0);
        InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c43021uj.A0H, strA0i);
        int i = strA03.length() == 0 ? 0 : 3;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = messengerMetaAiRealTimeSessionController.Ahw();
        if (metaAiRsysSdkRealTimeSessionAhw != null) {
            AbstractC42681u7.A02(null, null, new C29015DlB(metaAiRsysSdkRealTimeSessionAhw, strA03, interfaceC09350KgA0z, i, 1), metaAiRsysSdkRealTimeSessionAhw.A0K, 3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0046, code lost:
    
        if (p000X.D1J.A01(r3.A08) != false) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(Object obj, Object obj2) throws JSONException, Resources.NotFoundException, IOException {
        CQB cqb;
        C1v0 c1v0;
        View view;
        Integer num;
        CQG cqg;
        C22606AoP c22606AoP = (C22606AoP) obj;
        C25859CHf c25859CHf = (C25859CHf) ((C22418AlI) obj2).A00;
        C22606AoP c22606AoP2 = c25859CHf.A00;
        c25859CHf.A09();
        FbUserSession fbUserSessionA02 = C1BN.A02();
        C272118f.A01(67782);
        if (C18N.A1X(C1CO.A0B(fbUserSessionA02, 0), 36323964351829012L) || C18N.A1X(C1CO.A03(), 72341950938423281L)) {
            CQB cqb2 = c22606AoP.A08;
            if (D1J.A01(cqb2)) {
                if (c22606AoP2 != null) {
                }
                c1v0 = (C1v0) c25859CHf.A09.getValue();
                view = c25859CHf.mView;
                num = C0RG.A01;
                c1v0.A02(view, num);
            } else {
                if (c22606AoP2 == null) {
                    cqb = null;
                }
                if (!C24750yX.areEqual(cqb, C25869CHp.A00) && !C24750yX.areEqual(cqb2, c22606AoP2.A08)) {
                    c1v0 = (C1v0) c25859CHf.A09.getValue();
                    view = c25859CHf.mView;
                    num = C0RG.A01;
                } else if (!D1J.A01(cqb2) && c22606AoP2 != null && D1J.A01(c22606AoP2.A08)) {
                    c1v0 = (C1v0) c25859CHf.A09.getValue();
                    view = c25859CHf.mView;
                    num = C0RG.A0C;
                }
                c1v0.A02(view, num);
            }
            cqb = c22606AoP2.A08;
            if (!C24750yX.areEqual(cqb, C25869CHp.A00)) {
            }
            if (!D1J.A01(cqb2)) {
                c1v0 = (C1v0) c25859CHf.A09.getValue();
                view = c25859CHf.mView;
                num = C0RG.A0C;
                c1v0.A02(view, num);
            }
        }
        c25859CHf.A09();
        FbUserSession fbUserSessionA022 = C1BN.A02();
        C272118f.A01(67782);
        if (C18N.A1X(C1CO.A0B(fbUserSessionA022, 0), 36323964352353306L) || (C18N.A1X(C1CO.A03(), 72341950938554355L) && !C18N.A1X(C1CO.A03(), 72342599479862212L))) {
            CQB cqb3 = c22606AoP.A08;
            if (D1J.A01(cqb3) && (c22606AoP2 == null || !D1J.A01(c22606AoP2.A08))) {
                cqg = CIH.A00;
            } else if (!D1J.A01(cqb3) && c22606AoP2 != null && D1J.A01(c22606AoP2.A08)) {
                cqg = CII.A00;
            }
            C25875CHv.A00(cqg, C28545DcZ.A01(c25859CHf));
        }
        c25859CHf.A00 = c22606AoP;
        return C0Es.A00;
    }

    public static Object A03(Object obj, Object obj2) {
        String str;
        BSS bss = (BSS) obj;
        GeneratedStickersSearchFragment generatedStickersSearchFragment = (GeneratedStickersSearchFragment) ((C22418AlI) obj2).A00;
        LithoView lithoView = generatedStickersSearchFragment.A01;
        if (lithoView != null) {
            FbUserSession fbUserSession = generatedStickersSearchFragment.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                ThreadKey threadKey = generatedStickersSearchFragment.A03;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(generatedStickersSearchFragment.A0D);
                InterfaceC22548AnS interfaceC22548AnS = generatedStickersSearchFragment.A04;
                if (interfaceC22548AnS == null) {
                    str = "boltTheme";
                } else {
                    Function2 function2 = generatedStickersSearchFragment.A0L;
                    C2O6 c2o6 = generatedStickersSearchFragment.A02;
                    C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(generatedStickersSearchFragment, 121);
                    C27070CoN c27070CoN = generatedStickersSearchFragment.A0K;
                    C71L c71l = generatedStickersSearchFragment.A06;
                    C24750yX.A0K(c71l, "null cannot be cast to non-null type com.facebook.xapp.messaging.contentsearch.loader.ContentSearchLoader<com.facebook.xapp.messaging.sticker.search.msys.StickerContentQueryParams, com.facebook.stickers.model.Sticker>");
                    boolean zA02 = ((C146606sq) C273418w.A0D(generatedStickersSearchFragment.A0H)).A02();
                    C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
                    if (c27615Cyf == null) {
                        str = "viewData";
                    } else {
                        String str2 = generatedStickersSearchFragment.A07;
                        C187238rR c187238rR = new C187238rR(generatedStickersSearchFragment, 41);
                        C22461Am1 c22461Am1 = new C22461Am1(generatedStickersSearchFragment, 42);
                        C18O.A1O(migColorSchemeA0o, 3, function2);
                        AbstractC93744aC.A1L(c71l, 9, c27070CoN);
                        C24750yX.A0G(bss, 14);
                        C25137Br4 c25137Br4 = new C25137Br4();
                        c25137Br4.A00 = fbUserSession;
                        c25137Br4.A02 = threadKey;
                        c25137Br4.A03 = migColorSchemeA0o;
                        c25137Br4.A04 = interfaceC22548AnS;
                        c25137Br4.A0B = c187238rR;
                        c25137Br4.A0D = function2;
                        c25137Br4.A01 = c2o6;
                        c25137Br4.A0E = zA02;
                        c25137Br4.A05 = c71l;
                        c25137Br4.A08 = c27070CoN;
                        c25137Br4.A0A = c22615AoZA0w;
                        c25137Br4.A0C = c22461Am1;
                        c25137Br4.A07 = c27615Cyf;
                        c25137Br4.A06 = bss;
                        c25137Br4.A09 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c25137Br4);
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, Object obj2) {
        Object objA01;
        C46115Lqi c46115Lqi;
        MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImpl = (MDCoreThreadMetadataSubscriptionImpl) ((C22418AlI) obj2).A00;
        Map map = (Map) ((Map) obj).get(mDCoreThreadMetadataSubscriptionImpl.A08);
        String str = mDCoreThreadMetadataSubscriptionImpl.A09;
        if (str != null) {
            if (map != null && (c46115Lqi = (C46115Lqi) map.get(str)) != null) {
                mDCoreThreadMetadataSubscriptionImpl.A02.A00(c46115Lqi.A01);
            }
            return C0Es.A00;
        }
        if (map != null) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                AnonymousClass001.A13(itA12).getValue();
                AbstractC22352AkD.A1X(arrayListA0u);
            }
        }
        String str2 = mDCoreThreadMetadataSubscriptionImpl.A09;
        if (str2 != null && (objA01 = mDCoreThreadMetadataSubscriptionImpl.A05.A01(str2)) != null) {
            mDCoreThreadMetadataSubscriptionImpl.A02.A00(objA01);
        }
        return C0Es.A00;
    }

    public static Object A05(Object obj, Object obj2) {
        BTN btn = (BTN) obj2;
        C23321B3q c23321B3q = (C23321B3q) ((C22418AlI) obj).A00;
        LithoView lithoView = c23321B3q.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23321B3q.A04);
            MigColorScheme migColorScheme = c23321B3q.A01;
            if (migColorScheme == null) {
                C24750yX.A0O("darkColorScheme");
                throw C0RU.createAndThrow();
            }
            List list = (List) btn.A00;
            CSj cSj = (CSj) C273418w.A0D(c23321B3q.A02);
            C26995Cmx c26995Cmx = c23321B3q.A03;
            AbstractC93764aE.A0k(1, fbUserSessionA0C, list, cSj);
            C24750yX.A0G(c26995Cmx, 5);
            C24538BhP c24538BhP = new C24538BhP();
            c24538BhP.A00 = fbUserSessionA0C;
            c24538BhP.A03 = migColorScheme;
            c24538BhP.A04 = list;
            c24538BhP.A02 = cSj;
            c24538BhP.A01 = c26995Cmx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24538BhP);
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, Object obj2) {
        Long lValueOf;
        Long lValueOf2;
        C03R c03r = (C03R) obj2;
        final boolean zA1U = AnonymousClass001.A1U(c03r.first);
        final boolean zA1U2 = AnonymousClass001.A1U(c03r.second);
        final MsysUnreadReelsLoader msysUnreadReelsLoader = (MsysUnreadReelsLoader) ((C22418AlI) obj).A00;
        C02M.A05("MsysUnreadReelsLoader.startLoad", 1142487529);
        try {
            C6FC.A00(C0RG.A00, null);
            long jA00 = C273418w.A00(msysUnreadReelsLoader.A02);
            C0M4 c0m4 = msysUnreadReelsLoader.A04.A00;
            int iA08 = C18N.A08(C1CO.A04(c0m4), 72623267000681806L);
            if (C18N.A1X(C1CO.A04(c0m4), 72341792024239819L)) {
                lValueOf = Long.valueOf(jA00 - (iA08 * 86400000));
                lValueOf2 = null;
            } else {
                Calendar calendar = Calendar.getInstance();
                calendar.set(11, 0);
                AbstractC22362AkN.A1W(calendar);
                long timeInMillis = calendar.getTimeInMillis() + (C18N.A08(C1CO.A04(c0m4), 72623267000878417L) * 3600000);
                if (jA00 < timeInMillis) {
                    lValueOf = Long.valueOf(timeInMillis - ((iA08 + 1) * 86400000));
                    timeInMillis -= 86400000;
                } else {
                    lValueOf = Long.valueOf(timeInMillis - (iA08 * 86400000));
                }
                lValueOf2 = Long.valueOf(timeInMillis);
            }
            long jLongValue = lValueOf.longValue();
            C6FD c6fd = (C6FD) AbstractC29061Hl.A06(msysUnreadReelsLoader.A01, 82252);
            boolean zA1X = C18N.A1X(C1CO.A04(c0m4), 72341792024501966L);
            boolean zA1X2 = C18N.A1X(C1CO.A04(c0m4), 72341792024436429L);
            int iA082 = C18N.A08(C1CO.A04(c0m4), 72623267000747343L);
            MailboxCallback mailboxCallback = new MailboxCallback() { // from class: X.6FE
                @Override // com.facebook.msys.mca.MailboxCallback
                public /* bridge */ /* synthetic */ void onCompletion(Object obj3) {
                    MailboxNullable mailboxNullable = (MailboxNullable) obj3;
                    C24750yX.A0G(mailboxNullable, 0);
                    C6FH c6fh = (C6FH) mailboxNullable.value;
                    C6FC.A00(C0RG.A01, c6fh != null ? Integer.valueOf(C18N.A04(c6fh)) : null);
                    if (c6fh != null && C18N.A04(c6fh) != 0) {
                        AbstractC42681u7.A02(null, null, new MsysUnreadReelsLoader$startLoad$1$onCompletion$1(c6fh, msysUnreadReelsLoader, null, zA1U, zA1U2), AbstractC93754aD.A10(), 3);
                        return;
                    }
                    C78923lg c78923lg = msysUnreadReelsLoader.A00;
                    if (c78923lg != null) {
                        c78923lg.A00(new UnreadReelsViewerModel(C17700kr.A00, false));
                    }
                }
            };
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c6fd.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, mailboxCallback);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new C6FF(c6fd, mailboxFutureImplA06, lValueOf2, iA082, jLongValue, zA1X, zA1X2), false);
            C02M.A00(643241247);
            return C0Es.A00;
        } catch (Throwable th) {
            C02M.A00(-1519777860);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(Object obj, Object obj2) {
        boolean z;
        C51641Owo c51641Owo;
        C22418AlI c22418AlI = (C22418AlI) obj;
        InterfaceC30049E6m interfaceC30049E6m = (InterfaceC30049E6m) obj2;
        if (interfaceC30049E6m instanceof C23977BVx) {
            MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) c22418AlI.A00;
            MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = ((C23977BVx) interfaceC30049E6m).A00;
            C0X0 parentFragmentManager = msgrQuicksnapComposerFragment.getParentFragmentManager();
            if (msgrQuicksnapAudienceList == null) {
                Iterable<MsgrQuicksnapAudienceList> iterable = (Iterable) ((C0WF) ((C23087Awt) msgrQuicksnapComposerFragment.A0O.getValue()).A06.getValue()).getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    for (MsgrQuicksnapAudienceList msgrQuicksnapAudienceList2 : iterable) {
                        C24750yX.A0G(msgrQuicksnapAudienceList2, 0);
                        Integer[] numArrA00 = C0RG.A00(2);
                        ArrayList arrayListA0u = AnonymousClass001.A0u(numArrA00.length);
                        for (Integer num : numArrA00) {
                            arrayListA0u.add(AbstractC26484CeJ.A00(num));
                        }
                        if (!arrayListA0u.contains(msgrQuicksnapAudienceList2.A02)) {
                            z = false;
                            break;
                        }
                    }
                }
                z = true;
                MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment = new MsgrQuicksnapAudiencePickerFragment();
                AbstractC22362AkN.A1A(msgrQuicksnapAudiencePickerFragment, "is_first_creation_flow_key", Boolean.valueOf(z), C18N.A17("selected_audience_key", msgrQuicksnapAudienceList));
                msgrQuicksnapAudiencePickerFragment.A0x(parentFragmentManager, "MsgrQuicksnapAudiencePickerFragment");
                c51641Owo = msgrQuicksnapComposerFragment.A05;
                if (c51641Owo != null) {
                    c51641Owo.A1Y();
                }
            } else {
                z = false;
                MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment2 = new MsgrQuicksnapAudiencePickerFragment();
                AbstractC22362AkN.A1A(msgrQuicksnapAudiencePickerFragment2, "is_first_creation_flow_key", Boolean.valueOf(z), C18N.A17("selected_audience_key", msgrQuicksnapAudienceList));
                msgrQuicksnapAudiencePickerFragment2.A0x(parentFragmentManager, "MsgrQuicksnapAudiencePickerFragment");
                c51641Owo = msgrQuicksnapComposerFragment.A05;
                if (c51641Owo != null) {
                }
            }
        } else if (C24750yX.areEqual(interfaceC30049E6m, C28190DPo.A00)) {
            MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment2 = (MsgrQuicksnapComposerFragment) c22418AlI.A00;
            AbstractC22359AkK.A1B(new MsgrQuicksnapArchiveGridFragment(), ((C26981Cmj) msgrQuicksnapComposerFragment2.A0N.getValue()).A00, "MsgrQuicksnapArchiveFragment");
            C51641Owo c51641Owo2 = msgrQuicksnapComposerFragment2.A05;
            if (c51641Owo2 != null) {
                c51641Owo2.A1Y();
            }
            D8H.A00(EnumC26020CNu.ARCHIVE, CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.CREATION_FOOTER, EnumC26015CNp.BUTTON, (D8H) C273418w.A0D(msgrQuicksnapComposerFragment2.A0H));
        } else if ((interfaceC30049E6m instanceof C28188DPm) || C24750yX.areEqual(interfaceC30049E6m, C28187DPl.A00)) {
            C51641Owo c51641Owo3 = ((MsgrQuicksnapComposerFragment) c22418AlI.A00).A05;
            if (c51641Owo3 != null) {
                c51641Owo3.A1Z();
            }
        } else if (!(interfaceC30049E6m instanceof C28189DPn) && !(interfaceC30049E6m instanceof C28191DPp)) {
            throw C18N.A16();
        }
        return C0Es.A00;
    }

    public static Object A08(Object obj, Object obj2) {
        String str;
        BTC btc = (BTC) obj2;
        boolean z = btc.A01;
        Object obj3 = ((C22418AlI) obj).A00;
        if (z) {
            AbstractC22359AkK.A1C((Fragment) obj3);
        } else {
            C23323B3s c23323B3s = (C23323B3s) obj3;
            c23323B3s.A00 = btc;
            LithoView lithoView = c23323B3s.A01;
            if (lithoView != null) {
                MigColorScheme migColorScheme = c23323B3s.A04;
                if (migColorScheme == null) {
                    str = "migColorScheme";
                } else {
                    ImmutableList immutableList = (ImmutableList) btc.A02;
                    boolean z2 = btc.A00;
                    C49332Fj c49332FjA00 = C22540AnK.A00(c23323B3s, 8);
                    C22605AoO c22605AoOA01 = C22605AoO.A01(c23323B3s, 10);
                    C22540AnK c22540AnKA01 = C22540AnK.A01(c23323B3s, 9);
                    C22540AnK c22540AnKA012 = C22540AnK.A01(c23323B3s, 10);
                    CJ5 cj5 = c23323B3s.A02;
                    if (cj5 == null) {
                        str = "entryPoint";
                    } else {
                        FbUserSession fbUserSession = c23323B3s.A06;
                        String str2 = c23323B3s.A05;
                        if (str2 == null) {
                            str = "inviteLink";
                        } else {
                            CJZ cjz = c23323B3s.A03;
                            if (cjz == null) {
                                str = "inviteLinkEntryPoint";
                            } else {
                                AbstractC165627oS.A1R(immutableList, fbUserSession, 9);
                                C24823Bm0 c24823Bm0 = new C24823Bm0();
                                c24823Bm0.A05 = migColorScheme;
                                c24823Bm0.A06 = immutableList;
                                c24823Bm0.A0B = z2;
                                c24823Bm0.A02 = c49332FjA00;
                                c24823Bm0.A08 = c22605AoOA01;
                                c24823Bm0.A0A = c22540AnKA01;
                                c24823Bm0.A09 = c22540AnKA012;
                                c24823Bm0.A03 = cj5;
                                c24823Bm0.A00 = fbUserSession;
                                c24823Bm0.A07 = str2;
                                c24823Bm0.A04 = cjz;
                                c24823Bm0.A01 = C273318u.A00(83149);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c24823Bm0);
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
        return C0Es.A00;
    }

    public static Object A09(Object obj, Object obj2) {
        String str;
        List list = (List) obj2;
        MsgrQuicksnapArchiveGridFragment msgrQuicksnapArchiveGridFragment = (MsgrQuicksnapArchiveGridFragment) ((C22418AlI) obj).A00;
        C03R c03rA06 = MsgrQuicksnapArchiveGridFragment.A06(msgrQuicksnapArchiveGridFragment);
        int iA04 = AbstractC22357AkI.A04(c03rA06);
        long j = ((C2H6) c03rA06.second).A00;
        LithoView lithoView = msgrQuicksnapArchiveGridFragment.A00;
        if (lithoView != null) {
            long j2 = C25133Br0.A0D;
            FbUserSession fbUserSession = msgrQuicksnapArchiveGridFragment.A04;
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(msgrQuicksnapArchiveGridFragment.A05);
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(msgrQuicksnapArchiveGridFragment);
            C273418w.A0G(msgrQuicksnapArchiveGridFragment.A08);
            C0X0 parentFragmentManager = msgrQuicksnapArchiveGridFragment.getParentFragmentManager();
            CRS crs = new CRS();
            crs.A00 = parentFragmentManager;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C29672DwR c29672DwRA00 = C29672DwR.A00(msgrQuicksnapArchiveGridFragment, 18);
            Function1 function1 = msgrQuicksnapArchiveGridFragment.A03;
            if (function1 == null) {
                str = "quicksnapArchiveUrisToSave";
            } else {
                Function1 function12 = msgrQuicksnapArchiveGridFragment.A02;
                if (function12 == null) {
                    str = "quicksnapArchiveIdsToDelete";
                } else {
                    C29672DwR c29672DwRA002 = C29672DwR.A00(msgrQuicksnapArchiveGridFragment, 19);
                    C26986Cmo c26986Cmo = (C26986Cmo) C273418w.A0D(msgrQuicksnapArchiveGridFragment.A09);
                    C23082Awn c23082Awn = (C23082Awn) msgrQuicksnapArchiveGridFragment.A0A.getValue();
                    C18Q.A0W(fbUserSession, list, migColorSchemeA0o);
                    AbstractC22357AkI.A1Q(c26986Cmo, 12, c23082Awn);
                    C25133Br0 c25133Br0 = new C25133Br0();
                    c25133Br0.A03 = fbUserSession;
                    c25133Br0.A08 = list;
                    c25133Br0.A07 = migColorSchemeA0o;
                    c25133Br0.A01 = j;
                    c25133Br0.A00 = iA04;
                    c25133Br0.A02 = c0x0A0C;
                    c25133Br0.A04 = crs;
                    c25133Br0.A0A = c29672DwRA00;
                    c25133Br0.A0C = function1;
                    c25133Br0.A0B = function12;
                    c25133Br0.A09 = c29672DwRA002;
                    c25133Br0.A06 = c26986Cmo;
                    c25133Br0.A05 = c23082Awn;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c25133Br0);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static Object A0A(Object obj, Object obj2) {
        C0MK c0mk = (C0MK) obj2;
        String str = (String) c0mk.first;
        boolean zA1U = AnonymousClass001.A1U(c0mk.second);
        boolean zA1U2 = AnonymousClass001.A1U(c0mk.third);
        String str2 = ((C25711C6i) ((C22418AlI) obj).A00).A00;
        if (str2 == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        C24750yX.A0G(str, 1);
        String strA00 = AbstractC26476CeB.A00((!zA1U2 || zA1U) ? C0RG.A0N : C0RG.A0C);
        C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "messenger_privacy_checkup_action");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, strA00);
            AbstractC93734aB.A1L(c62112rgA0A, str2);
            c62112rgA0A.A7f("service_type", str);
            c62112rgA0A.A5g("completion_rate", null);
            c62112rgA0A.A7u("recommended_services", null);
            c62112rgA0A.A7u("completed_services", null);
            c62112rgA0A.Beo();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0B(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        C22418AlI c22418AlI = (C22418AlI) obj;
        if (C28995Dkl.A00(0, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(c22418AlI, interfaceC09350Kg, 0);
            }
        }
        Object obj3 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0H = A0H(c22418AlI, obj3);
            ArrayList arrayListA0r = AbstractC22352AkD.A0r(obj2);
            arrayListA0r.add(C23934BRl.A07);
            List listA0m = AbstractC12100Xa.A0m(arrayListA0r);
            c28995Dkl.A00 = 1;
            if (interfaceC17470kTA0H.emit(listA0m, c28995Dkl) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0C(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22418AlI c22418AlI = (C22418AlI) obj;
        if (C29004Dku.A02(48, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22418AlI, interfaceC09350Kg, 48);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0H = A0H(c22418AlI, obj3);
            Boolean boolValueOf = Boolean.valueOf(obj2 instanceof C4U);
            c29004DkuA00.A00 = 1;
            if (interfaceC17470kTA0H.emit(boolValueOf, c29004DkuA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0D(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        C22418AlI c22418AlI = (C22418AlI) obj;
        if (C29004Dku.A02(47, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22418AlI, interfaceC09350Kg, 47);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0H = A0H(c22418AlI, obj3);
            AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) obj2;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (abstractC26039CPi instanceof C4U) {
                HT4 ht4A0F = AbstractC165607oQ.A0F((HT4) ((C4U) abstractC26039CPi).A00, BJV.class, 479597625);
                if (ht4A0F != null && (ht4A0J = C18N.A0J(ht4A0F, BJU.class, 1091464861, -961192400)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, BJT.class, 1862143381, -12961267)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, BJS.class, -2136254988, 1895175476)) != null) {
                    ImmutableList immutableListA0p = AbstractC22353AkE.A0p(ht4A0J3, BJR.class, -1206098376);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0p);
                    Iterator<E> it = immutableListA0p.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        String strA0m = ht4A0V.A0m();
                        String strA0l = ht4A0V.A0l();
                        HT4 ht4 = (HT4) ht4A0V.A0P(BJQ.class, -614451358);
                        String strA0n = ht4 != null ? ht4.A0n() : null;
                        if (strA0m != null && strA0l != null && strA0n != null) {
                            arrayListA0t.add(new BRZ(strA0m, strA0l, strA0n, 4));
                        }
                        AbstractC22352AkD.A1X(arrayListA1R);
                    }
                }
            } else if (!(abstractC26039CPi instanceof C4V) && !(abstractC26039CPi instanceof C4W)) {
                throw C18N.A16();
            }
            List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
            c29004DkuA00.A00 = 1;
            if (interfaceC17470kTA0H.emit(listA0m, c29004DkuA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    public static Object A0E(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        C22418AlI c22418AlI = (C22418AlI) obj;
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) obj2;
        if (abstractC26039CPi instanceof C4U) {
            HT4 ht4 = (HT4) ResourceCoroutineExtKt.A01(abstractC26039CPi);
            if (ht4 != null) {
                C27340Csz c27340Csz = (C27340Csz) c22418AlI.A00;
                C26987Cmp c26987Cmp = (C26987Cmp) C273418w.A0D(c27340Csz.A01);
                HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C23695BIe.class, 802744245);
                if (ht4A0F != null && (ht4A0J = C18N.A0J(ht4A0F, C23694BId.class, 1091464861, -568509470)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C23693BIc.class, 1862143381, -1368247304)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C23692BIb.class, 1727879097, -1956390227)) != null) {
                    ImmutableList immutableListA0a = ht4A0J3.A0a(-1973868459, C23691BIa.class);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0a);
                    C4GG c4ggA0e = C18N.A0e(immutableListA0a);
                    while (c4ggA0e.hasNext()) {
                        C23858BOl c23858BOl = (C23858BOl) AbstractC165607oQ.A0H(AbstractC93734aB.A0V(c4ggA0e), C23858BOl.class, 847017135, 228244767);
                        C273418w.A0G(c26987Cmp.A00);
                        MsgrQuicksnapArchive msgrQuicksnapArchiveA00 = C27709D0u.A00(c23858BOl);
                        if (msgrQuicksnapArchiveA00 != null) {
                            arrayListA0y.add(msgrQuicksnapArchiveA00);
                        }
                    }
                    C27287Cs1 c27287Cs1 = (C27287Cs1) C273418w.A0D(c27340Csz.A03);
                    List listA00 = C22559Ane.A00(arrayListA0y, 11);
                    LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(listA00));
                    for (Object obj3 : listA00) {
                        linkedHashMapA0s.put(((MsgrQuicksnapArchive) obj3).A05, obj3);
                    }
                    c27287Cs1.A01 = linkedHashMapA0s;
                    Object objA00 = C27340Csz.A00(c27340Csz, interfaceC09350Kg);
                    if (objA00 == C0AY.A02) {
                        return objA00;
                    }
                }
            }
        } else if (!(abstractC26039CPi instanceof C4V) && !(abstractC26039CPi instanceof C4W)) {
            throw C18N.A16();
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0F(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        C22418AlI c22418AlI = (C22418AlI) obj;
        if (C28995Dkl.A00(9, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(c22418AlI, interfaceC09350Kg, 9);
            }
        }
        Object obj3 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0H = A0H(c22418AlI, obj3);
            C23961BSy c23961BSy = new C23961BSy(C18O.A1W(((InterfaceC89114Dn) obj2).BeV(), C21n.A04), 8);
            c28995Dkl.A00 = 1;
            if (interfaceC17470kTA0H.emit(c23961BSy, c28995Dkl) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0356, code lost:
    
        if (r0 != null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x03a3, code lost:
    
        if (r0 != null) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x03a5, code lost:
    
        r1 = new p000X.C25860CHg(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x03b3, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ee A[PHI: r1 r2 r3 r5
      0x01ee: PHI (r1v34 X.0kT) = (r1v70 X.0kT), (r1v71 X.0kT), (r1v72 X.0kT), (r1v73 X.0kT), (r1v74 X.0kT) binds: [B:114:0x01da, B:116:0x01de, B:118:0x01e2, B:98:0x019d, B:100:0x01a1] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r2v29 int) = (r2v26 int), (r2v26 int), (r2v26 int), (r2v31 int), (r2v31 int) binds: [B:114:0x01da, B:116:0x01de, B:118:0x01e2, B:98:0x019d, B:100:0x01a1] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r3v26 X.Dkl) = (r3v52 X.Dkl), (r3v53 X.Dkl), (r3v54 X.Dkl), (r3v55 X.Dkl), (r3v56 X.Dkl) binds: [B:114:0x01da, B:116:0x01de, B:118:0x01e2, B:98:0x019d, B:100:0x01a1] A[DONT_GENERATE, DONT_INLINE]
      0x01ee: PHI (r5v12 X.0AY) = (r5v11 X.0AY), (r5v11 X.0AY), (r5v11 X.0AY), (r5v14 X.0AY), (r5v14 X.0AY) binds: [B:114:0x01da, B:116:0x01de, B:118:0x01e2, B:98:0x019d, B:100:0x01a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0G(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C0WC c0wc;
        CKS cks;
        MetaAiVoiceState metaAiVoiceState;
        MetaAiBotContent metaAiBotContent;
        C43307Kcp c43307Kcp;
        Object obj3;
        C0AY c0ay;
        int i2;
        InterfaceC17470kT interfaceC17470kTA0H;
        JGU jgu;
        Object objA01;
        Object objEmit;
        C28997Dkn c28997Dkn;
        int i3;
        InterfaceC17470kT interfaceC17470kTA0H2;
        Result result;
        Function1 c22611AoV;
        Function1 function1;
        C28995Dkl c28995Dkl;
        int i4;
        String str;
        C28995Dkl c28995Dkl2;
        InterfaceC17470kT interfaceC17470kT;
        C28995Dkl c28995Dkl3;
        InterfaceC17470kT interfaceC17470kT2;
        C28995Dkl c28995Dkl4;
        int iIntValue;
        Boolean boolA0g;
        C22418AlI c22418AlI;
        C28995Dkl c28995Dkl5;
        int i5;
        C28995Dkl c28995Dkl6;
        InterfaceC17470kT interfaceC17470kT3;
        C23000AvB c23000AvB;
        switch (i) {
            case 25:
                C22418AlI c22418AlI2 = (C22418AlI) obj;
                if (C23000AvB.A01(1, interfaceC09350Kg)) {
                    C23000AvB c23000AvB2 = (C23000AvB) interfaceC09350Kg;
                    int i6 = c23000AvB2.A00;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        c23000AvB2.A00 = i6 - Integer.MIN_VALUE;
                        c23000AvB = c23000AvB2;
                    } else {
                        c23000AvB = new C23000AvB(c22418AlI2, interfaceC09350Kg, 1);
                    }
                    obj3 = c23000AvB.A01;
                    c0ay = C0AY.A02;
                    int i7 = c23000AvB.A00;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0H3 = A0H(c22418AlI2, obj3);
                        c23000AvB.A00 = 1;
                        str = null;
                        interfaceC17470kT3 = interfaceC17470kTA0H3;
                        c28995Dkl6 = c23000AvB;
                        objEmit = interfaceC17470kT3.emit(str, c28995Dkl6);
                        if (objEmit == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 26:
            default:
                return null;
            case 27:
                ((C09Z) ((C22418AlI) obj).A00).A0u(((C23961BSy) obj2).A00);
                return C0Es.A00;
            case 28:
                c22418AlI = (C22418AlI) obj;
                if (C28995Dkl.A00(14, interfaceC09350Kg)) {
                    c28995Dkl5 = (C28995Dkl) interfaceC09350Kg;
                    int i8 = c28995Dkl5.A00;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl5.A00 = i8 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl5 = new C28995Dkl(c22418AlI, interfaceC09350Kg, 14);
                    }
                    obj3 = c28995Dkl5.A02;
                    c0ay = C0AY.A02;
                    int i9 = c28995Dkl5.A00;
                    i5 = 1;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    }
                    InterfaceC17470kT interfaceC17470kTA0H4 = A0H(c22418AlI, obj3);
                    Object obj4 = ((C0BU) obj2).A01;
                    c28995Dkl5.A00 = i5;
                    objEmit = interfaceC17470kTA0H4.emit(obj4, c28995Dkl5);
                    if (objEmit == c0ay) {
                    }
                }
                return C0Es.A00;
            case 29:
                c22418AlI = (C22418AlI) obj;
                if (C28995Dkl.A00(16, interfaceC09350Kg)) {
                    c28995Dkl5 = (C28995Dkl) interfaceC09350Kg;
                    int i10 = c28995Dkl5.A00;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl5.A00 = i10 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl5 = new C28995Dkl(c22418AlI, interfaceC09350Kg, 16);
                    }
                    obj3 = c28995Dkl5.A02;
                    c0ay = C0AY.A02;
                    int i11 = c28995Dkl5.A00;
                    i5 = 1;
                    if (i11 != 0) {
                        if (i11 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    }
                    InterfaceC17470kT interfaceC17470kTA0H42 = A0H(c22418AlI, obj3);
                    Object obj42 = ((C0BU) obj2).A01;
                    c28995Dkl5.A00 = i5;
                    objEmit = interfaceC17470kTA0H42.emit(obj42, c28995Dkl5);
                    if (objEmit == c0ay) {
                    }
                }
                return C0Es.A00;
            case 30:
                C22418AlI c22418AlI3 = (C22418AlI) obj;
                if (C28995Dkl.A00(24, interfaceC09350Kg)) {
                    C28995Dkl c28995Dkl7 = (C28995Dkl) interfaceC09350Kg;
                    int i12 = c28995Dkl7.A00;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl7.A00 = i12 - Integer.MIN_VALUE;
                    } else {
                        c28995Dkl7 = new C28995Dkl(c22418AlI3, interfaceC09350Kg, 24);
                    }
                    obj3 = c28995Dkl7.A02;
                    c0ay = C0AY.A02;
                    int i13 = c28995Dkl7.A00;
                    if (i13 != 0) {
                        if (i13 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0H5 = A0H(c22418AlI3, obj3);
                        InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) obj2;
                        if (interfaceC30055E6s instanceof EC6) {
                            ErrorType errorTypeAmm = ((EC6) interfaceC30055E6s).Amm();
                            C24750yX.A0C(errorTypeAmm);
                            int iOrdinal = errorTypeAmm.ordinal();
                            boolA0g = C18N.A0g();
                            switch (iOrdinal) {
                                case 0:
                                case 2:
                                    c28995Dkl7.A00 = 1;
                                    objEmit = interfaceC17470kTA0H5.emit(boolA0g, c28995Dkl7);
                                    if (objEmit == c0ay) {
                                    }
                                    break;
                                case 1:
                                    boolA0g = true;
                                    c28995Dkl7.A00 = 1;
                                    objEmit = interfaceC17470kTA0H5.emit(boolA0g, c28995Dkl7);
                                    if (objEmit == c0ay) {
                                    }
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    boolA0g = null;
                                    c28995Dkl7.A00 = 1;
                                    objEmit = interfaceC17470kTA0H5.emit(boolA0g, c28995Dkl7);
                                    if (objEmit == c0ay) {
                                    }
                                    break;
                                default:
                                    throw C18N.A16();
                            }
                        } else {
                            boolA0g = null;
                            if (!(interfaceC30055E6s instanceof C25807CDt)) {
                                if (!(interfaceC30055E6s instanceof EC4) && !(interfaceC30055E6s instanceof EC5)) {
                                    if (!(interfaceC30055E6s instanceof C25806CDs)) {
                                        boolA0g = C18N.A0g();
                                    }
                                }
                            }
                            c28995Dkl7.A00 = 1;
                            objEmit = interfaceC17470kTA0H5.emit(boolA0g, c28995Dkl7);
                            if (objEmit == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 31:
                DUV duv = (DUV) ((C22418AlI) obj).A00;
                duv.A03.set(true);
                duv.A02.DJi();
                return C0Es.A00;
            case 32:
                return A01(obj2, obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                MetaAiVoiceState metaAiVoiceState2 = (MetaAiVoiceState) obj2;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) ((C22418AlI) obj).A00;
                Integer numA0k = metaAiVoiceState2 != null ? AbstractC22352AkD.A0k(metaAiVoiceState2.state) : null;
                boolean z = true;
                if (!metaAiRsysSdkRealTimeSession.A0L && (numA0k == null || ((iIntValue = numA0k.intValue()) != 1 && iIntValue != 2 && iIntValue != 3))) {
                    z = false;
                }
                metaAiRsysSdkRealTimeSession.A0L = z;
                return C0Es.A00;
            case 34:
                C22418AlI c22418AlI4 = (C22418AlI) obj;
                if (C28995Dkl.A00(46, interfaceC09350Kg)) {
                    C28995Dkl c28995Dkl8 = (C28995Dkl) interfaceC09350Kg;
                    int i14 = c28995Dkl8.A00;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl8.A00 = i14 - Integer.MIN_VALUE;
                        c28995Dkl4 = c28995Dkl8;
                    } else {
                        c28995Dkl4 = new C28995Dkl(c22418AlI4, interfaceC09350Kg, 46);
                    }
                    obj3 = c28995Dkl4.A02;
                    c0ay = C0AY.A02;
                    int i15 = c28995Dkl4.A00;
                    i4 = 1;
                    if (i15 != 0) {
                        if (i15 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0H6 = A0H(c22418AlI4, obj3);
                        MetaAiVoiceState metaAiVoiceState3 = (MetaAiVoiceState) obj2;
                        interfaceC17470kT = interfaceC17470kTA0H6;
                        c28995Dkl2 = c28995Dkl4;
                        if (metaAiVoiceState3 != null) {
                            MetaAiBotContent metaAiBotContent2 = metaAiVoiceState3.botContent;
                            interfaceC17470kT = interfaceC17470kTA0H6;
                            c28995Dkl2 = c28995Dkl4;
                            if (metaAiBotContent2 != null) {
                                str = metaAiBotContent2.botResponseId;
                                interfaceC17470kT2 = interfaceC17470kTA0H6;
                                c28995Dkl3 = c28995Dkl4;
                            } else {
                                str = null;
                                interfaceC17470kT2 = interfaceC17470kT;
                                c28995Dkl3 = c28995Dkl2;
                            }
                            c28995Dkl3.A00 = i4;
                            interfaceC17470kT3 = interfaceC17470kT2;
                            c28995Dkl6 = c28995Dkl3;
                            objEmit = interfaceC17470kT3.emit(str, c28995Dkl6);
                            if (objEmit == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C22418AlI c22418AlI5 = (C22418AlI) obj;
                if (C28995Dkl.A00(48, interfaceC09350Kg)) {
                    C28995Dkl c28995Dkl9 = (C28995Dkl) interfaceC09350Kg;
                    int i16 = c28995Dkl9.A00;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        c28995Dkl9.A00 = i16 - Integer.MIN_VALUE;
                        c28995Dkl = c28995Dkl9;
                    } else {
                        c28995Dkl = new C28995Dkl(c22418AlI5, interfaceC09350Kg, 48);
                    }
                    obj3 = c28995Dkl.A02;
                    c0ay = C0AY.A02;
                    int i17 = c28995Dkl.A00;
                    i4 = 1;
                    if (i17 != 0) {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        InterfaceC17470kT interfaceC17470kTA0H7 = A0H(c22418AlI5, obj3);
                        MetaAiVoiceState metaAiVoiceState4 = (MetaAiVoiceState) obj2;
                        interfaceC17470kT = interfaceC17470kTA0H7;
                        c28995Dkl2 = c28995Dkl;
                        if (metaAiVoiceState4 != null) {
                            MetaAiUserContent metaAiUserContent = metaAiVoiceState4.userContent;
                            interfaceC17470kT = interfaceC17470kTA0H7;
                            c28995Dkl2 = c28995Dkl;
                            if (metaAiUserContent != null) {
                                MetaAiCaption metaAiCaption = metaAiUserContent.caption;
                                interfaceC17470kT = interfaceC17470kTA0H7;
                                c28995Dkl2 = c28995Dkl;
                                if (metaAiCaption != null) {
                                    str = metaAiCaption.text;
                                    interfaceC17470kT2 = interfaceC17470kTA0H7;
                                    c28995Dkl3 = c28995Dkl;
                                }
                                c28995Dkl3.A00 = i4;
                                interfaceC17470kT3 = interfaceC17470kT2;
                                c28995Dkl6 = c28995Dkl3;
                                objEmit = interfaceC17470kT3.emit(str, c28995Dkl6);
                                if (objEmit == c0ay) {
                                }
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 36:
                C22418AlI c22418AlI6 = (C22418AlI) obj;
                if (C28997Dkn.A00(15, interfaceC09350Kg)) {
                    c28997Dkn = (C28997Dkn) interfaceC09350Kg;
                    int i18 = c28997Dkn.A00;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        c28997Dkn.A00 = i18 - Integer.MIN_VALUE;
                    } else {
                        c28997Dkn = new C28997Dkn(c22418AlI6, interfaceC09350Kg, 15);
                    }
                    obj3 = c28997Dkn.A03;
                    c0ay = C0AY.A02;
                    int i19 = c28997Dkn.A00;
                    i3 = 1;
                    if (i19 != 0) {
                        if (i19 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        interfaceC17470kTA0H2 = A0H(c22418AlI6, obj3);
                        result = (Result) obj2;
                        C24750yX.A0G(result, 0);
                        c22611AoV = E2T.A00;
                        function1 = E2U.A00;
                        if (AnonymousClass001.A1U(result.A04(c22611AoV, function1))) {
                            c28997Dkn.A00 = i3;
                            objEmit = interfaceC17470kTA0H2.emit(obj2, c28997Dkn);
                            if (objEmit == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C22418AlI c22418AlI7 = (C22418AlI) obj;
                if (C28997Dkn.A00(16, interfaceC09350Kg)) {
                    c28997Dkn = (C28997Dkn) interfaceC09350Kg;
                    int i20 = c28997Dkn.A00;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        c28997Dkn.A00 = i20 - Integer.MIN_VALUE;
                    } else {
                        c28997Dkn = new C28997Dkn(c22418AlI7, interfaceC09350Kg, 16);
                    }
                    obj3 = c28997Dkn.A03;
                    c0ay = C0AY.A02;
                    int i21 = c28997Dkn.A00;
                    i3 = 1;
                    if (i21 != 0) {
                        if (i21 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        interfaceC17470kTA0H2 = A0H(c22418AlI7, obj3);
                        result = (Result) obj2;
                        C24750yX.A0G(result, 0);
                        c22611AoV = new C22611AoV(result, 7);
                        function1 = E2S.A00;
                        if (AnonymousClass001.A1U(result.A04(c22611AoV, function1))) {
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C22418AlI c22418AlI8 = (C22418AlI) obj;
                if (C28997Dkn.A00(17, interfaceC09350Kg)) {
                    c28997Dkn = (C28997Dkn) interfaceC09350Kg;
                    int i22 = c28997Dkn.A00;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        c28997Dkn.A00 = i22 - Integer.MIN_VALUE;
                    } else {
                        c28997Dkn = new C28997Dkn(c22418AlI8, interfaceC09350Kg, 17);
                    }
                    obj3 = c28997Dkn.A03;
                    c0ay = C0AY.A02;
                    int i23 = c28997Dkn.A00;
                    i3 = 1;
                    if (i23 != 0) {
                        if (i23 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        interfaceC17470kTA0H2 = A0H(c22418AlI8, obj3);
                        result = (Result) obj2;
                        C24750yX.A0G(result, 0);
                        c22611AoV = new C22611AoV(result, 6);
                        function1 = E2O.A00;
                        if (AnonymousClass001.A1U(result.A04(c22611AoV, function1))) {
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C144526oy c144526oy = (C144526oy) ((C22418AlI) obj).A00;
                c144526oy.A01 = (IFG) obj2;
                ((C145216qE) C273418w.A0D(c144526oy.A08)).A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C22418AlI c22418AlI9 = (C22418AlI) obj;
                if (obj2 != null) {
                    AbstractC22352AkD.A1U(c22418AlI9.A00, obj2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                BTN btn = (BTN) obj2;
                ((C27857DAn) ((C22418AlI) obj).A00).A0D.CWi(btn.A01 ? TriState.YES : TriState.NO, (List) btn.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A03(obj2, obj);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((C2JG) ((C22418AlI) obj).A00).A03(((C86A) obj2).A02);
                return C0Es.A00;
            case 44:
                AbstractC22352AkD.A1V(((C22418AlI) obj).A00, obj2);
                return C0Es.A00;
            case 45:
                return A04(obj2, obj);
            case 46:
                C22418AlI c22418AlI10 = (C22418AlI) obj;
                if (C43307Kcp.A01(27, interfaceC09350Kg)) {
                    c43307Kcp = (C43307Kcp) interfaceC09350Kg;
                    int i24 = c43307Kcp.A00;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp.A00 = i24 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp = new C43307Kcp(c22418AlI10, interfaceC09350Kg, 27);
                    }
                    obj3 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i25 = c43307Kcp.A00;
                    i2 = 1;
                    if (i25 != 0) {
                        if (i25 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        interfaceC17470kTA0H = A0H(c22418AlI10, obj3);
                        jgu = (JGU) obj2;
                        if (jgu instanceof C25860CHg) {
                            objA01 = JGU.A01(jgu);
                            break;
                        } else {
                            if (!(jgu instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            Object obj5 = ((C39433Iox) jgu).A00;
                            Object c25860CHg = new C39433Iox(obj5);
                            c43307Kcp.A00 = i2;
                            objEmit = interfaceC17470kTA0H.emit(c25860CHg, c43307Kcp);
                            if (objEmit == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 47:
                C22418AlI c22418AlI11 = (C22418AlI) obj;
                if (C43307Kcp.A01(29, interfaceC09350Kg)) {
                    c43307Kcp = (C43307Kcp) interfaceC09350Kg;
                    int i26 = c43307Kcp.A00;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        c43307Kcp.A00 = i26 - Integer.MIN_VALUE;
                    } else {
                        c43307Kcp = new C43307Kcp(c22418AlI11, interfaceC09350Kg, 29);
                    }
                    obj3 = c43307Kcp.A02;
                    c0ay = C0AY.A02;
                    int i27 = c43307Kcp.A00;
                    i2 = 1;
                    if (i27 != 0) {
                        if (i27 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    } else {
                        interfaceC17470kTA0H = A0H(c22418AlI11, obj3);
                        jgu = (JGU) obj2;
                        if (jgu instanceof C25860CHg) {
                            objA01 = JGU.A01(jgu);
                            break;
                        } else {
                            if (!(jgu instanceof C39433Iox)) {
                                throw C18N.A16();
                            }
                            Object obj52 = ((C39433Iox) jgu).A00;
                            Object c25860CHg2 = new C39433Iox(obj52);
                            c43307Kcp.A00 = i2;
                            objEmit = interfaceC17470kTA0H.emit(c25860CHg2, c43307Kcp);
                            if (objEmit == c0ay) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C03R c03r = (C03R) obj2;
                C23154Ay6 c23154Ay6 = (C23154Ay6) ((C22418AlI) obj).A00;
                long j = C23154Ay6.A0k;
                if (c23154Ay6.A0Y) {
                    String str2 = null;
                    FOAMessagingAiVoiceLogger fOAMessagingAiVoiceLoggerA00 = TUi.A00(c23154Ay6.A06);
                    MetaAILoggingParams metaAILoggingParams = c23154Ay6.A0C;
                    if (metaAILoggingParams != null) {
                        if (fOAMessagingAiVoiceLoggerA00 != null) {
                            fOAMessagingAiVoiceLoggerA00.updateLoggingParams(metaAILoggingParams);
                            CQB cqbA00 = D1J.A00((C4CT) c03r.first, (MetaAiVoiceState) c03r.second);
                            metaAiVoiceState = (MetaAiVoiceState) c03r.second;
                            if (metaAiVoiceState != null && (metaAiBotContent = metaAiVoiceState.botContent) != null) {
                                str2 = metaAiBotContent.botResponseId;
                            }
                            fOAMessagingAiVoiceLoggerA00.trackVoiceResponse(cqbA00, str2);
                        }
                    } else if (fOAMessagingAiVoiceLoggerA00 != null) {
                        CQB cqbA002 = D1J.A00((C4CT) c03r.first, (MetaAiVoiceState) c03r.second);
                        metaAiVoiceState = (MetaAiVoiceState) c03r.second;
                        if (metaAiVoiceState != null) {
                            str2 = metaAiBotContent.botResponseId;
                        }
                        fOAMessagingAiVoiceLoggerA00.trackVoiceResponse(cqbA002, str2);
                    }
                }
                return C0Es.A00;
            case 49:
                return A02(obj2, obj);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                CQB cqb = (CQB) obj2;
                Function1 function1A01 = C28545DcZ.A01((AbstractC37438Hqe) ((C22418AlI) obj).A00);
                C24750yX.A0G(cqb, 1);
                CID cid = new CID();
                cid.A00 = cqb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C25875CHv.A00(cid, function1A01);
                return C0Es.A00;
            case 51:
                C09Z c09z = (C09Z) ((C22418AlI) obj).A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                if (obj2 == CKS.A02) {
                    c09z.A10();
                }
                return C0Es.A00;
            case 52:
                C23152Ay4 c23152Ay4 = (C23152Ay4) ((C22418AlI) obj).A00;
                if (obj2 != EnumC25908CJg.A04) {
                    if (obj2 == EnumC25908CJg.A02) {
                        c0wc = c23152Ay4.A07;
                        cks = CKS.A08;
                    } else {
                        if (obj2 == EnumC25908CJg.A03) {
                            c0wc = c23152Ay4.A07;
                            cks = CKS.A09;
                        }
                        C23152Ay4.A00(c23152Ay4);
                    }
                    AbstractC22356AkH.A1U(c0wc, cks);
                    C23152Ay4.A00(c23152Ay4);
                }
                return C0Es.A00;
        }
    }

    @NeverInline
    public static InterfaceC17470kT A0H(C22418AlI c22418AlI, Object obj) {
        C0AX.A01(obj);
        return (InterfaceC17470kT) c22418AlI.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x016a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0186 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0I(AbstractC26039CPi abstractC26039CPi, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        C27788D4f c27788D4f;
        C23921BQy c23921BQy;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0N;
        String strA0m;
        HT4 ht4A0N2;
        HT4 ht4A0N3;
        HT4 ht4A0G;
        HT4 ht4A0J4;
        HT4 ht4A0O;
        HT4 ht4;
        List list;
        if (C29007Dkx.A03(36, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 36);
            }
        }
        Object objA00 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (abstractC26039CPi instanceof C4U) {
                BJI bji = (BJI) ResourceCoroutineExtKt.A01(abstractC26039CPi);
                if (bji != null) {
                    c27788D4f = (C27788D4f) this.A00;
                    C273418w.A0G(c27788D4f.A02);
                    HT4 ht4A0F = AbstractC165607oQ.A0F(bji, BJH.class, 1051785421);
                    if (ht4A0F == null || (ht4A0J = C18N.A0J(ht4A0F, BJG.class, 1091464861, 1760890051)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BJF.class, 1862143381, -762011822)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, BJ5.class, 1290340242, -230478034)) == null) {
                        c23921BQy = null;
                    } else {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C4GG c4ggA0e = C18N.A0e(AbstractC22354AkF.A0q(ht4A0J3, BJ4.class, 602560034));
                        while (c4ggA0e.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                            if (ht4A0V != null && (ht4A0N = AbstractC22353AkE.A0N(ht4A0V, BJ3.class, 1752037386)) != null && (strA0m = ht4A0N.A0m()) != null && (ht4A0N2 = AbstractC22353AkE.A0N(ht4A0V, BJ3.class, 1752037386)) != null && !AbstractC165607oQ.A0x(ht4A0N2, BJ2.class, -738997328, -1916029186).isEmpty() && (ht4A0N3 = AbstractC22353AkE.A0N(ht4A0V, BJ3.class, 1752037386)) != null && (ht4A0G = AbstractC165607oQ.A0G(AbstractC165607oQ.A0x(ht4A0N3, BJ2.class, -738997328, -1916029186), 0)) != null && (ht4A0J4 = C18N.A0J(ht4A0G, BJ1.class, 103772132, 163521749)) != null && (ht4A0O = AbstractC22353AkE.A0O(ht4A0J4, BJ0.class, 14617337, 77090322, 1510939890)) != null && (ht4 = (HT4) ht4A0O.A0R(C23716BIz.class, 1819720882)) != null) {
                                String strA0n = ht4.A0n();
                                if (strA0n == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                arrayListA0t.add(new C23926BRd(AbstractC165607oQ.A05(ht4), AbstractC165607oQ.A04(ht4), strA0m, 1, strA0n));
                            }
                        }
                        int size = arrayListA0t.size();
                        c23921BQy = new C23921BQy();
                        c23921BQy.A01 = arrayListA0t;
                        c23921BQy.A00 = size;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    MsgrQuicksnapBucketMapper msgrQuicksnapBucketMapper = (MsgrQuicksnapBucketMapper) C273418w.A0D(c27788D4f.A01);
                    FbUserSession fbUserSession = c27788D4f.A00;
                    C29007Dkx.A00(c27788D4f, c23921BQy, c29007Dkx, 1);
                    objA00 = msgrQuicksnapBucketMapper.A00(fbUserSession, bji, c29007Dkx);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    list = (List) objA00;
                    if (c23921BQy != null) {
                        CxB cxBA00 = C27788D4f.A00(c27788D4f);
                        cxBA00.A00 = c23921BQy;
                        cxBA00.A01 = list;
                        C29007Dkx.A00(c27788D4f, null, c29007Dkx, 2);
                        if (C27788D4f.A01(c27788D4f, c29007Dkx) == c0ay) {
                        }
                        c29007Dkx.A01 = null;
                        c29007Dkx.A00 = 3;
                        if (c27788D4f.A06.emit(C27788D4f.A00(c27788D4f).A00(), c29007Dkx) == c0ay) {
                        }
                    }
                }
            } else if (!(abstractC26039CPi instanceof C4V) && !(abstractC26039CPi instanceof C4W)) {
                throw C18N.A16();
            }
        } else if (i2 == 1) {
            c23921BQy = (C23921BQy) c29007Dkx.A02;
            c27788D4f = (C27788D4f) c29007Dkx.A01;
            C0AX.A01(objA00);
            list = (List) objA00;
            if (c23921BQy != null && list != null) {
                CxB cxBA002 = C27788D4f.A00(c27788D4f);
                cxBA002.A00 = c23921BQy;
                cxBA002.A01 = list;
                C29007Dkx.A00(c27788D4f, null, c29007Dkx, 2);
                if (C27788D4f.A01(c27788D4f, c29007Dkx) == c0ay) {
                    return c0ay;
                }
                c29007Dkx.A01 = null;
                c29007Dkx.A00 = 3;
                if (c27788D4f.A06.emit(C27788D4f.A00(c27788D4f).A00(), c29007Dkx) == c0ay) {
                }
            }
        } else if (i2 == 2) {
            c27788D4f = (C27788D4f) c29007Dkx.A01;
            C0AX.A01(objA00);
            c29007Dkx.A01 = null;
            c29007Dkx.A00 = 3;
            if (c27788D4f.A06.emit(C27788D4f.A00(c27788D4f).A00(), c29007Dkx) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x015c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0J(BRH brh, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        List listA01;
        C22418AlI c22418AlI;
        PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel;
        if (C29007Dkx.A03(35, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 35);
            }
        }
        Object obj = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel2 = (PrivacyCheckupSummaryViewModel) this.A00;
            ImmutableList.Builder builder = ImmutableList.builder();
            if (brh != null) {
                FbUserSession fbUserSession = privacyCheckupSummaryViewModel2.A00;
                boolean z = brh.A04;
                int i3 = brh.A00;
                int i4 = brh.A01;
                long j = brh.A03;
                DPZ dpz = new DPZ();
                dpz.A03 = fbUserSession;
                dpz.A06 = z;
                dpz.A00 = i3;
                dpz.A01 = i4;
                dpz.A02 = j;
                dpz.A04 = C273318u.A00(68005);
                dpz.A05 = C273318u.A00(82448);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) dpz);
                boolean z2 = brh.A05;
                int i5 = brh.A02;
                DPY dpy = new DPY();
                dpy.A02 = z2;
                dpy.A00 = i5;
                dpy.A01 = C273518x.A00(32777);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) dpy);
                boolean z3 = brh.A06;
                DPX dpx = new DPX();
                dpx.A00 = z3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) dpx);
            }
            listA01 = C1C4.A01(builder);
            C0WC c0wc = privacyCheckupSummaryViewModel2.A03;
            C29007Dkx.A00(this, listA01, c29007Dkx, 1);
            if (c0wc.emit(listA01, c29007Dkx) == c0ay) {
                return c0ay;
            }
            c22418AlI = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                listA01 = (List) c29007Dkx.A02;
                c22418AlI = (C22418AlI) c29007Dkx.A01;
                C0AX.A01(obj);
                privacyCheckupSummaryViewModel = (PrivacyCheckupSummaryViewModel) c22418AlI.A00;
                C29007Dkx.A02(c29007Dkx, 3);
                if (PrivacyCheckupSummaryViewModel.A00(privacyCheckupSummaryViewModel, listA01, c29007Dkx) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            listA01 = (List) c29007Dkx.A02;
            c22418AlI = (C22418AlI) c29007Dkx.A01;
            C0AX.A01(obj);
        }
        PrivacyCheckupSummaryViewModel privacyCheckupSummaryViewModel3 = (PrivacyCheckupSummaryViewModel) c22418AlI.A00;
        C29007Dkx.A00(c22418AlI, listA01, c29007Dkx, 2);
        if (!listA01.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : listA01) {
                if (((InterfaceC30147EAh) obj2).AuR()) {
                    arrayListA0t.add(obj2);
                }
            }
            ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                arrayListA1S.add(((InterfaceC30147EAh) it.next()).BDI());
            }
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (Object obj3 : listA01) {
                if (!((InterfaceC30147EAh) obj3).AuR()) {
                    arrayListA0t2.add(obj3);
                }
            }
            ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA0t2);
            Iterator it2 = arrayListA0t2.iterator();
            while (it2.hasNext()) {
                arrayListA1S2.add(((InterfaceC30147EAh) it2.next()).BDI());
            }
            if (privacyCheckupSummaryViewModel3.A02.emit(C18N.A17(arrayListA1S, arrayListA1S2), c29007Dkx) == c0ay) {
                return c0ay;
            }
        }
        privacyCheckupSummaryViewModel = (PrivacyCheckupSummaryViewModel) c22418AlI.A00;
        C29007Dkx.A02(c29007Dkx, 3);
        if (PrivacyCheckupSummaryViewModel.A00(privacyCheckupSummaryViewModel, listA01, c29007Dkx) == c0ay) {
        }
        return C0Es.A00;
    }

    @Override // p000X.InterfaceC17470kT
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0WC c0wc;
        int i = this.f897$t;
        switch (i) {
            case 0:
                return A0A(this, obj);
            case 1:
                return A0J((BRH) obj, interfaceC09350Kg);
            case 2:
                c0wc = ((C23079Awk) this.A00).A05;
                c0wc.D60(obj);
                return C0Es.A00;
            case 3:
                return A09(this, obj);
            case 4:
                c0wc = ((C23082Awn) this.A00).A05;
                c0wc.D60(obj);
                return C0Es.A00;
            case 5:
                List list = (List) obj;
                if (list.size() > 1) {
                    AbstractC22356AkH.A1U(((C23083Awo) this.A00).A0B, list);
                }
                return C0Es.A00;
            case 6:
                Integer num = ((BSW) obj).A01;
                if (num == C0RG.A0j) {
                    AbstractC22352AkD.A1Q(this.A00);
                } else if (num == C0RG.A0N || num == C0RG.A0Y) {
                    Fragment fragment = (Fragment) this.A00;
                    AbstractC22355AkG.A1V((C133746Pz) AbstractC22356AkH.A0l(fragment, 49494), fragment.getString(num == C0RG.A0Y ? 2132027492 : 2132027493));
                }
                return C0Es.A00;
            case 7:
                c0wc = ((C23110AxH) this.A00).A0D;
                c0wc.D60(obj);
                return C0Es.A00;
            case 8:
                c0wc = ((C23110AxH) this.A00).A0C;
                c0wc.D60(obj);
                return C0Es.A00;
            case 9:
                return A07(this, obj);
            case 10:
                if (AnonymousClass001.A1U(obj)) {
                    ((C24536BhN) this.A00).A04.invoke();
                }
                return C0Es.A00;
            case 11:
                return A0E(this, obj, interfaceC09350Kg);
            case 12:
                return A0I((AbstractC26039CPi) obj, interfaceC09350Kg);
            case 13:
                return A0D(this, obj, interfaceC09350Kg);
            case 14:
                return A0C(this, obj, interfaceC09350Kg);
            case 15:
                return A0B(this, obj, interfaceC09350Kg);
            case 16:
                return A06(this, obj);
            case 17:
                ((AbstractC25831CFz) this.A00).A1d();
                return C0Es.A00;
            case 18:
                return A05(this, obj);
            case 19:
                c0wc = ((C23122AxY) this.A00).A03;
                c0wc.D60(obj);
                return C0Es.A00;
            case 20:
                c0wc = ((C23122AxY) this.A00).A01;
                c0wc.D60(obj);
                return C0Es.A00;
            case 21:
                return A08(this, obj);
            case 22:
                ((C35363Gqk) this.A00).A00((BTQ) obj);
                return C0Es.A00;
            case 23:
                return A0F(this, obj, interfaceC09350Kg);
            case 24:
                List list2 = (List) obj;
                AvatarPowerUpSuggestedRow avatarPowerUpSuggestedRow = (AvatarPowerUpSuggestedRow) this.A00;
                D3Z d3z = avatarPowerUpSuggestedRow.A0C;
                C24750yX.A0G(list2, 0);
                d3z.A04 = list2;
                D3Z.A00(d3z);
                AvatarPowerUpSuggestedRow.A00(avatarPowerUpSuggestedRow);
                if (!list2.isEmpty()) {
                    ((A24) C273418w.A0D(avatarPowerUpSuggestedRow.A04)).A01(C9WX.A00);
                }
                return C0Es.A00;
            case 25:
            default:
                return A0G(this, obj, interfaceC09350Kg, i);
            case 26:
                BRE bre = (BRE) obj;
                C140666i4 c140666i4 = (C140666i4) this.A00;
                InterfaceC880948m interfaceC880948m = c140666i4.A00;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                return A00(bre, c140666i4);
        }
    }
}

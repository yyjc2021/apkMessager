package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.runtime.MutableState;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSubscriptionsBottomSheetDialogFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.aibot.digest.p023ui.MetaAiDigestFragment;
import com.facebook.messaging.aibot.digest.p023ui.composer.MetaAiDigestComposerLayout;
import com.facebook.messaging.aibot.memu.fragment.MemuSettingFragment;
import com.facebook.messaging.avatar.stickersuggestions.datasource.TheOneStickerFetcher;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.bottomsheet.fragment.EbIrbProgressBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.bottomsheet.VerifyKeysActionDrawerBottomSheetFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsBaseFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.Lce;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModRestyleFragment;
import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.montage.viewer.util.ScrollPositionAwareViewPager;
import com.facebook.messaging.msys.thread.debug.MessageDebugMenuFragment;
import com.facebook.messaging.msys.thread.writewithai.fragment.WriteWithAiDialogFragment;
import com.facebook.messaging.muteng.scheduler.DefaultMutationEngineScheduler;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.privacycheckup.plugins.privacysection.impl.PrivacyCheckupSettingRow;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.xapp.messaging.commmunitymessaging.category.model.CommunityCategory;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceUpdateMicIconEvent;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveUpdateBotDataEvent;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlC */
/* loaded from: classes6.dex */
public final class C22412AlC implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f891$t;
    public final Object A00;

    @NeverInline
    public C22412AlC(Object obj, int i) {
        this.f891$t = i;
        this.A00 = obj;
    }

    public static C22412AlC A00(Object obj, int i) {
        return new C22412AlC(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:310:0x027e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(int i, Object obj, Object obj2) {
        Object bt9;
        C0WC c0wc;
        BT9 bt92;
        C23848BOb c23848BObA0w;
        HT4 ht4A0O;
        String strA0m;
        C23847BOa c23847BOaA0w;
        Map map;
        List list;
        Object objA0V;
        BRG brg;
        long j;
        C22G c22gA0G;
        C23J c23j;
        Object obj3;
        EnumC26000CMu enumC26000CMu;
        C0X0 c0x0;
        Bundle bundleA00;
        String str;
        BVG bvg;
        AbstractC25831CFz abstractC25831CFz;
        switch (i) {
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                MigBottomSheetDialogFragment migBottomSheetDialogFragment = (MigBottomSheetDialogFragment) ((C22412AlC) obj2).A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                AbstractC22362AkN.A1S(migBottomSheetDialogFragment);
                return C0Es.A00;
            case 57:
                B4E b4e = (B4E) ((C22412AlC) obj2).A00;
                b4e.A04 = (ImmutableList) obj;
                B4E.A01(b4e);
                return C0Es.A00;
            case 58:
                C22412AlC c22412AlC = (C22412AlC) obj2;
                CommunityCategory communityCategory = (CommunityCategory) AbstractC12100Xa.A0V((ImmutableList) obj);
                if (communityCategory != null) {
                    C23336B4g c23336B4g = (C23336B4g) c22412AlC.A00;
                    c23336B4g.A06 = communityCategory;
                    C23336B4g.A01(c23336B4g).A05(AbstractC22352AkD.A0l(communityCategory.A00));
                }
                return C0Es.A00;
            case 59:
                C22412AlC c22412AlC2 = (C22412AlC) obj2;
                CommunityCategory communityCategory2 = (CommunityCategory) AbstractC12100Xa.A0V((ImmutableList) obj);
                if (communityCategory2 != null) {
                    C23337B4h c23337B4h = (C23337B4h) c22412AlC2.A00;
                    c23337B4h.A08 = communityCategory2;
                    c23337B4h.A07 = communityCategory2;
                    C23337B4h.A08(c23337B4h);
                }
                return C0Es.A00;
            case 60:
                C22412AlC c22412AlC3 = (C22412AlC) obj2;
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    ((C4C0) c22412AlC3.A00).A05(new C42271tO(AbstractC22357AkI.A02(ecsA0e, 0), "BLUE_DOT_SMALL"));
                }
                return C0Es.A00;
            case 61:
            case 62:
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 72:
            case 73:
            case 83:
            case 87:
            case 88:
            case 98:
            case 100:
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 106:
            case 110:
            case 111:
            case 112:
            case 114:
            case 118:
            case 119:
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
            case 121:
            case 122:
            case 124:
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
            case 126:
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
            case 128:
            case 131:
            default:
                return null;
            case 64:
                E6P e6p = (E6P) obj;
                C6H c6h = (C6H) ((C22412AlC) obj2).A00;
                C24750yX.A0G(e6p, 0);
                c6h.A01 = e6p;
                abstractC25831CFz = c6h;
                abstractC25831CFz.A1d();
                return C0Es.A00;
            case 71:
                List list2 = (List) obj;
                C23142Axt c23142Axt = (C23142Axt) ((C22412AlC) obj2).A00;
                C24750yX.A0G(list2, 0);
                Object value = c23142Axt.A09.getValue();
                if ((value instanceof BVG) && (bvg = (BVG) value) != null) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        User userA0Z = C18N.A0Z(it);
                        List list3 = c23142Axt.A05;
                        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                if (C24750yX.areEqual(C18N.A0Z(it2).A17, userA0Z.A17)) {
                                    break;
                                }
                            }
                        }
                        c23142Axt.A05.add(userA0Z);
                    }
                    c23142Axt.A07.DG3(new BVG(bvg.A00, C18N.A0d(c23142Axt.A05)));
                }
                return C0Es.A00;
            case 74:
            case 75:
            case 76:
            case 82:
            case 89:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 99:
                ((C0WC) ((C22412AlC) obj2).A00).D60(obj);
                return C0Es.A00;
            case 77:
            case 79:
                ((BaseFragment) ((C22412AlC) obj2).A00).A1g();
                return C0Es.A00;
            case 78:
                c0x0 = ((Fragment) ((C22412AlC) obj2).A00).mFragmentManager;
                bundleA00 = AbstractC071909t.A00(AbstractC93754aD.A1b("fragmentResult", obj));
                str = "EbUpsellPinSetupFragment";
                c0x0.A1P(str, bundleA00);
                return C0Es.A00;
            case 80:
                EbIrbProgressBottomSheetFragment ebIrbProgressBottomSheetFragment = (EbIrbProgressBottomSheetFragment) ((C22412AlC) obj2).A00;
                ebIrbProgressBottomSheetFragment.A1d().A10(EbIrbProgressBottomSheetFragment.A06(ebIrbProgressBottomSheetFragment));
                return C0Es.A00;
            case 81:
            case 102:
                abstractC25831CFz = (AbstractC25831CFz) ((C22412AlC) obj2).A00;
                abstractC25831CFz.A1d();
                return C0Es.A00;
            case 84:
                c0x0 = ((Fragment) ((C22412AlC) obj2).A00).mFragmentManager;
                bundleA00 = AbstractC071909t.A00(AbstractC93754aD.A1b("fragmentResult", obj));
                str = "EbResetBackupAndCreatePinFragment";
                c0x0.A1P(str, bundleA00);
                return C0Es.A00;
            case 85:
                c0x0 = ((Fragment) ((C22412AlC) obj2).A00).mFragmentManager;
                bundleA00 = AbstractC071909t.A00(AbstractC93754aD.A1b("fragmentResult", obj));
                str = "AutoEbNuxPinSetupFragment";
                c0x0.A1P(str, bundleA00);
                return C0Es.A00;
            case 86:
                CKW ckw = (CKW) obj;
                EncryptedBackupsBaseFragment encryptedBackupsBaseFragment = (EncryptedBackupsBaseFragment) ((C22412AlC) obj2).A00;
                Bundle bundleA002 = AbstractC071909t.A00(AbstractC22356AkH.A1b("nux_type", ckw.name(), C18N.A17("is_nux_flow", AnonymousClass001.A0K())));
                switch (ckw.ordinal()) {
                    case 0:
                        enumC26000CMu = EnumC26000CMu.A0z;
                        break;
                    case 1:
                        enumC26000CMu = EnumC26000CMu.A15;
                        break;
                    case 2:
                        enumC26000CMu = EnumC26000CMu.A0x;
                        break;
                    case 3:
                        enumC26000CMu = EnumC26000CMu.A0y;
                        break;
                    case 4:
                        enumC26000CMu = EnumC26000CMu.A17;
                        break;
                    case 5:
                    case 6:
                        enumC26000CMu = EnumC26000CMu.A0X;
                        break;
                    case 7:
                        enumC26000CMu = EnumC26000CMu.A0C;
                        break;
                    case 8:
                        enumC26000CMu = EnumC26000CMu.A0P;
                        break;
                    case 9:
                        enumC26000CMu = EnumC26000CMu.A0A;
                        break;
                    case 10:
                        enumC26000CMu = EnumC26000CMu.A0B;
                        break;
                    case 11:
                        enumC26000CMu = EnumC26000CMu.A0b;
                        break;
                    case 12:
                        enumC26000CMu = EnumC26000CMu.A0c;
                        break;
                    case 13:
                        enumC26000CMu = EnumC26000CMu.A0d;
                        break;
                    case 14:
                        enumC26000CMu = EnumC26000CMu.A0h;
                        break;
                    case 15:
                        enumC26000CMu = EnumC26000CMu.A0t;
                        break;
                    case 16:
                        enumC26000CMu = EnumC26000CMu.A0S;
                        break;
                    default:
                        throw C18N.A16();
                }
                encryptedBackupsBaseFragment.A1u(enumC26000CMu.key, bundleA002);
                return C0Es.A00;
            case 101:
                C22412AlC c22412AlC4 = (C22412AlC) obj2;
                if ((obj instanceof C463522c) || C24750yX.areEqual(obj, AnonymousClass222.A00)) {
                    ((CXh) c22412AlC4.A00).A00();
                } else {
                    if (obj instanceof C28107DMd) {
                        CXh cXh = (CXh) c22412AlC4.A00;
                        c22gA0G = AbstractC22357AkI.A0G(cXh.A07);
                        c23j = cXh.A02;
                        obj3 = C3y.A00;
                    } else {
                        if (!(obj instanceof C28106DMc)) {
                            throw C18N.A16();
                        }
                        CXh cXh2 = (CXh) c22412AlC4.A00;
                        c22gA0G = AbstractC22357AkI.A0G(cXh2.A07);
                        c23j = cXh2.A02;
                        obj3 = C3x.A00;
                    }
                    c22gA0G.A01(c23j, obj3);
                }
                return C0Es.A00;
            case 105:
                C5qI c5qI = (C5qI) obj;
                C81143pl c81143pl = (C81143pl) ((C22412AlC) obj2).A00;
                c81143pl.A07.set(c5qI);
                C81133pk c81133pk = c81143pl.A06;
                long j2 = 0;
                if (c5qI != null) {
                    j = c5qI.A06;
                    j2 = c5qI.A01;
                } else {
                    j = 0;
                }
                JewelDataProvider jewelDataProvider = c81133pk.A00;
                Long l = jewelDataProvider.A01;
                if (l != null) {
                    long jLongValue = l.longValue();
                    int i2 = 0;
                    if (j != 0 && j2 == 0 && j >= jLongValue) {
                        i2 = 1;
                    }
                    jewelDataProvider.A00 = i2;
                    JewelDataProvider.A06(jewelDataProvider);
                }
                return C0Es.A00;
            case 107:
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                C23376B5x c23376B5x = (C23376B5x) ((C22412AlC) obj2).A00;
                C23376B5x.A01(c23376B5x.requireContext(), c23376B5x);
                return C0Es.A00;
            case 109:
                ((InterfaceC89424Fb) ((C22412AlC) obj2).A00).DGA(obj);
                return C0Es.A00;
            case 113:
                AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) obj;
                Function1 function1 = (Function1) ((C22412AlC) obj2).A00;
                if (abstractC26039CPi instanceof C4U) {
                    boolean z = AnonymousClass001.A1U(((C4U) abstractC26039CPi).A00);
                    AbstractC165617oR.A1Z(function1, z);
                }
                return C0Es.A00;
            case 115:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C0WC c0wc2 = ((C23097Ax3) ((C22412AlC) obj2).A00).A09;
                BSk bSk = (BSk) c0wc2.getValue();
                AbstractC22356AkH.A1U(c0wc2, new BSk(5, bSk.A00, zA1U, bSk.A01));
                return C0Es.A00;
            case 116:
                C22412AlC c22412AlC5 = (C22412AlC) obj2;
                BTS bts = (BTS) ResourceCoroutineExtKt.A01((AbstractC26039CPi) obj);
                bt9 = null;
                if (bts != null && (brg = (BRG) bts.A00) != null) {
                    List listA0p = AbstractC12100Xa.A0p(brg.A06, 3);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
                    Iterator it3 = listA0p.iterator();
                    while (it3.hasNext()) {
                        arrayListA1R.add(C18N.A0a(((BTM) it3.next()).A02));
                    }
                    c0wc = ((C25686C4b) c22412AlC5.A00).A01;
                    IFB ifb = (IFB) c0wc.getValue();
                    if (ifb != null) {
                        bt9 = new IFB(ifb.A01, ifb.A02, ifb.A05, ifb.A04, ifb.A03, AbstractC12100Xa.A0g(arrayListA1R), brg.A00, ifb.A09, ifb.A07, AbstractC22358AkJ.A1a(brg.A02));
                    }
                    c0wc.D60(bt9);
                }
                return C0Es.A00;
            case 117:
                C22412AlC c22412AlC6 = (C22412AlC) obj2;
                AbstractC26039CPi abstractC26039CPi2 = (AbstractC26039CPi) obj;
                if ((abstractC26039CPi2 instanceof C4U) && (list = (List) ((C4U) abstractC26039CPi2).A00) != null && (objA0V = AbstractC12100Xa.A0V(list)) != null) {
                    ((C23095Ax1) c22412AlC6.A00).A02.DG3(objA0V);
                }
                return C0Es.A00;
            case 123:
                ((C2JG) ((C22412AlC) obj2).A00).A03(((C86A) obj).A02);
                return C0Es.A00;
            case 129:
                C22412AlC c22412AlC7 = (C22412AlC) obj2;
                AbstractC26045CPo abstractC26045CPo = (AbstractC26045CPo) obj;
                if (!(abstractC26045CPo instanceof C5F)) {
                    if (!(abstractC26045CPo instanceof C5G)) {
                        throw C18N.A16();
                    }
                    c0wc = ((C27559CxY) c22412AlC7.A00).A06;
                    BT9 bt93 = (BT9) c0wc.getValue();
                    if (bt93 != null) {
                        bt9 = new BT9((Summary) bt93.A04, (Boolean) false, (Boolean) true, (Integer) bt93.A01, (Map) bt93.A00, true, bt93.A06);
                    }
                    c0wc.D60(bt9);
                    return C0Es.A00;
                }
                C27559CxY c27559CxY = (C27559CxY) c22412AlC7.A00;
                C5F c5f = (C5F) abstractC26045CPo;
                c27559CxY.A04 = c5f.A03;
                c27559CxY.A09 = c5f.A04;
                c27559CxY.A0A = c5f.A05;
                C0WC c0wc3 = c27559CxY.A06;
                BT9 bt94 = (BT9) c0wc3.getValue();
                LinkedHashMap linkedHashMapA10 = (bt94 == null || (map = (Map) bt94.A00) == null) ? C18N.A10() : new LinkedHashMap(map);
                ImmutableList immutableList = c5f.A01;
                if (immutableList != null) {
                    Iterator<E> it4 = immutableList.iterator();
                    while (it4.hasNext()) {
                        C23849BOc c23849BOc = (C23849BOc) it4.next();
                        C23848BOb c23848BObA0w2 = c23849BOc.A0w();
                        if ((c23848BObA0w2 != null && (c23847BOaA0w = c23848BObA0w2.A0w()) != null && (strA0m = c23847BOaA0w.A0m()) != null) || ((c23848BObA0w = c23849BOc.A0w()) != null && (ht4A0O = AbstractC22353AkE.A0O(c23848BObA0w, BI5.class, 1901451744, 120188281, -901847266)) != null && (strA0m = ht4A0O.A0m()) != null)) {
                            linkedHashMapA10.put(strA0m, c23849BOc);
                        }
                    }
                }
                Number number = c5f.A02;
                int iIntValue = (number == null && ((bt92 = (BT9) c0wc3.getValue()) == null || (number = (Number) bt92.A01) == null)) ? 0 : number.intValue();
                BT9 bt95 = (BT9) c0wc3.getValue();
                c0wc3.D60(bt95 != null ? new BT9(c5f.A00, (Boolean) false, (Boolean) true, AbstractC22352AkD.A0k(iIntValue), C05A.A0A(linkedHashMapA10), bt95.A05, c27559CxY.A09) : null);
                c27559CxY.A0B = false;
                if (c27559CxY.A03 == C0RG.A01) {
                    c27559CxY.A03 = C0RG.A0C;
                }
                return C0Es.A00;
            case 130:
                ((PrivacyCheckupSettingRow) ((C22412AlC) obj2).A00).A06.DJE();
                return C0Es.A00;
            case 132:
                C03R c03r = (C03R) obj;
                List list4 = (List) c03r.first;
                List list5 = (List) c03r.second;
                C25711C6i c25711C6i = (C25711C6i) ((C22412AlC) obj2).A00;
                String str2 = c25711C6i.A00;
                if (str2 == null) {
                    C24750yX.A0O("sessionId");
                    throw C0RU.createAndThrow();
                }
                String str3 = c25711C6i.A01;
                C18P.A1I(list4, list5);
                int size = list4.size() + list5.size();
                double size2 = size == 0 ? 0.0d : list4.size() / size;
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "messenger_privacy_checkup_action");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, AbstractC26476CeB.A00(C0RG.A00));
                    AbstractC93734aB.A1L(c62112rgA0A, str2);
                    c62112rgA0A.A7f("service_type", null);
                    c62112rgA0A.A5g("completion_rate", Double.valueOf(size2));
                    c62112rgA0A.A7u("recommended_services", list5);
                    c62112rgA0A.A7u("completed_services", list4);
                    c62112rgA0A.A7f(UserFlowLoggerImpl.SOURCE_ANNOTATION, str3);
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(C22412AlC c22412AlC, Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0 = (C22460Am0) interfaceC09350Kg;
        int i = c22460Am0.A00;
        if ((i & Integer.MIN_VALUE) != 0) {
            c22460Am0.A00 = i - Integer.MIN_VALUE;
        } else {
            c22460Am0 = new C22460Am0(c22412AlC, interfaceC09350Kg, 19);
        }
        Object obj2 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
            InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) c22412AlC.A00;
            C141366jS c141366jS = ((C141296jK) obj).A00;
            if (c141366jS != null) {
                boolean z = c141366jS.A04 != null;
                Boolean boolValueOf = Boolean.valueOf(z);
                c22460Am0.A00 = 1;
                if (interfaceC17470kT.emit(boolValueOf, c22460Am0) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj2);
        }
        return C0Es.A00;
    }

    public static Object A03(Object obj) {
        VerifyKeysActionDrawerBottomSheetFragment verifyKeysActionDrawerBottomSheetFragment = (VerifyKeysActionDrawerBottomSheetFragment) ((C22412AlC) obj).A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        LithoView lithoView = verifyKeysActionDrawerBottomSheetFragment.A01;
        if (lithoView != null) {
            FbUserSession fbUserSession = verifyKeysActionDrawerBottomSheetFragment.fbUserSession;
            E6Y e6y = (E6Y) ((C23107AxE) verifyKeysActionDrawerBottomSheetFragment.A03.getValue()).A08.getValue();
            MigColorScheme migColorScheme = verifyKeysActionDrawerBottomSheetFragment.A02;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            C26840CkQ c26840CkQ = new C26840CkQ(verifyKeysActionDrawerBottomSheetFragment);
            C23200Ays c23200Ays = new C23200Ays();
            c23200Ays.A00 = verifyKeysActionDrawerBottomSheetFragment;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22360AkL.A1N(fbUserSession, e6y);
            C24496Bgj c24496Bgj = new C24496Bgj();
            c24496Bgj.A00 = fbUserSession;
            c24496Bgj.A04 = migColorScheme;
            c24496Bgj.A02 = c26840CkQ;
            c24496Bgj.A01 = e6y;
            c24496Bgj.A03 = c23200Ays;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24496Bgj);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v10, types: [X.C4i, java.lang.Object] */
    public static Object A04(Object obj, Object obj2) {
        C0WC c0wc;
        Object bSk;
        C0WC c0wc2;
        Object objA1R;
        boolean z;
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) obj;
        C23097Ax3 c23097Ax3 = (C23097Ax3) ((C22412AlC) obj2).A00;
        BTQ btq = (BTQ) ResourceCoroutineExtKt.A01(abstractC26039CPi);
        BRG brg = btq != null ? (BRG) btq.A00 : null;
        c23097Ax3.A01 = brg;
        if (brg != null) {
            List<BTM> list = brg.A06;
            if (list.isEmpty()) {
                c0wc2 = c23097Ax3.A0D;
                String str = brg.A04;
                objA1R = new C25688C4i();
                objA1R.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                c23097Ax3.A0D.D60(C25690C4l.A00);
                AbstractC22355AkG.A1W(c23097Ax3.A08, AbstractC22358AkJ.A1a(brg.A02));
                c0wc2 = c23097Ax3.A0A;
                objA1R = AnonymousClass177.A1R(list);
                for (BTM btm : list) {
                    List list2 = (List) btm.A00;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        z = true;
                    } else {
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            if (!((BT0) it.next()).A01) {
                                z = false;
                                break;
                            }
                        }
                        z = true;
                    }
                    objA1R.add(new C23927BRe(btm.A02, 0, btm.A03, btm.A01, z));
                }
            }
            AbstractC22352AkD.A1W(c0wc2, null, objA1R);
            Boolean bool = brg.A03;
            Boolean bool2 = brg.A01;
            if (bool2 != null && bool != null) {
                AddYoursPromptEditSettingsRepositoryImpl addYoursPromptEditSettingsRepositoryImpl = (AddYoursPromptEditSettingsRepositoryImpl) C273418w.A0D(c23097Ax3.A06);
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                AbstractC22355AkG.A1W(addYoursPromptEditSettingsRepositoryImpl.A04, zBooleanValue);
                AbstractC22355AkG.A1W(addYoursPromptEditSettingsRepositoryImpl.A03, zBooleanValue2);
                C22589Ao8.A09(c23097Ax3, ViewModelKt.getViewModelScope(c23097Ax3), 2);
                C22380Akg.A09(brg, c23097Ax3, ViewModelKt.getViewModelScope(c23097Ax3), 22);
            }
            AbstractC22352AkD.A1W(c23097Ax3.A0B, null, new C23962BSz(C18O.A1Y(brg.A01, true) ? null : brg.A05, 6));
            c0wc = c23097Ax3.A09;
            BSk bSk2 = (BSk) c0wc.getValue();
            String str2 = brg.A04;
            FbUserSession fbUserSession = c23097Ax3.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            bSk = new BSk(5, AbstractC22355AkG.A1Z(fbUserSession, str2), bSk2.A02, bSk2.A01);
        } else {
            boolean z2 = abstractC26039CPi instanceof C4V;
            c0wc = c23097Ax3.A0D;
            bSk = z2 ? C4j.A00 : C25689C4k.A00;
        }
        c0wc.D60(bSk);
        return C0Es.A00;
    }

    public static Object A05(Object obj, Object obj2) {
        List list = (List) obj;
        C25711C6i c25711C6i = (C25711C6i) ((C22412AlC) obj2).A00;
        LithoView lithoView = ((AbstractC25831CFz) c25711C6i).A01;
        if (lithoView != null && c25711C6i.getContext() != null) {
            c25711C6i.A1c();
            FbUserSession fbUserSession = c25711C6i.A02;
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c25711C6i);
            C22590Ao9 c22590Ao9 = new C22590Ao9(c25711C6i, 22);
            AbstractC22360AkL.A1B(c25711C6i.A05, fbUserSession);
            boolean zA1X = C18N.A1X(C1CO.A08(), 36324428208494131L);
            Function2 function2 = c25711C6i.A07;
            C18O.A1O(list, 3, function2);
            C25168BrZ c25168BrZ = new C25168BrZ();
            c25168BrZ.A00 = fbUserSession;
            c25168BrZ.A01 = migColorSchemeA0k;
            c25168BrZ.A02 = list;
            c25168BrZ.A03 = c22590Ao9;
            c25168BrZ.A05 = zA1X;
            c25168BrZ.A04 = function2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c25168BrZ);
        }
        return C0Es.A00;
    }

    public static Object A06(Object obj, Object obj2) {
        C23061AwO c23061AwOA01;
        int i;
        int i2;
        String string;
        String string2;
        E6O e6o = (E6O) obj;
        C6H c6h = (C6H) ((C22412AlC) obj2).A00;
        C24750yX.A0G(e6o, 0);
        if (e6o instanceof C28083DLd) {
            AbstractC22353AkE.A1A(c6h);
        } else {
            if (e6o instanceof C28087DLh) {
                C273418w.A0G(c6h.A05);
                c23061AwOA01 = C23061AwO.A01(c6h);
                c23061AwOA01.A0M(2132034049);
                c23061AwOA01.A05(2132034048);
                c23061AwOA01.A08(DialogInterfaceOnClickListenerC27887DCb.A00);
                i = 2132034050;
                i2 = 49;
            } else if (e6o instanceof BV8) {
                Map map = ((BV8) e6o).A00;
                if (map.size() == 1) {
                    Object objA0N = AbstractC12100Xa.A0N(map.values());
                    string = C18O.A0f(c6h.requireContext(), objA0N, 2132034055);
                    string2 = C18O.A0f(c6h.requireContext(), objA0N, 2132034054);
                } else {
                    string = c6h.requireContext().getString(2132034053);
                    string2 = c6h.requireContext().getString(2132034052);
                }
                C24750yX.A0C(string);
                C24750yX.A0C(string2);
                C273418w.A0G(c6h.A05);
                c23061AwOA01 = C23061AwO.A01(c6h);
                c23061AwOA01.A0P(string);
                c23061AwOA01.A0J(string2);
                c23061AwOA01.A08(DialogInterfaceOnClickListenerC27888DCc.A00);
                i = 2132034024;
                i2 = 50;
            } else if (e6o instanceof C28086DLg) {
                C273418w.A0G(c6h.A05);
                c23061AwOA01 = C23061AwO.A01(c6h);
                c23061AwOA01.A0M(2132034047);
                c23061AwOA01.A05(2132034046);
                c23061AwOA01.A08(DialogInterfaceOnClickListenerC27889DCd.A00);
                i = 2132034034;
                i2 = 51;
            } else {
                if (e6o instanceof C28085DLf) {
                    InterfaceC875145m interfaceC875145m = c6h.A00;
                    if (interfaceC875145m != null) {
                        if (interfaceC875145m.Baj()) {
                            InterfaceC875145m interfaceC875145m2 = c6h.A00;
                            if (interfaceC875145m2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            interfaceC875145m2.Coh(C6H.__redex_internal_original_name);
                        }
                    }
                    return C0Es.A00;
                }
                if (e6o instanceof C28088DLi) {
                    BRJ brjA00 = AbstractC26358CcA.A00(c6h.requireContext(), c6h.A04, CKX.A0I);
                    C27029Cnf c27029Cnf = c6h.A02;
                    if (c27029Cnf != null) {
                        c27029Cnf.A00.A01(brjA00);
                    }
                }
            }
            DDF.A04(c23061AwOA01, c6h, i2, i);
            c23061AwOA01.A03();
        }
        ((C23151Ay3) c6h.A06.getValue()).A03.D60(C28084DLe.A00);
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A07(Object obj, Object obj2) {
        LithoView lithoView;
        C24388Bez c24388Bez;
        LithoView lithoView2;
        LithoView lithoView3;
        C22379Akf c22379Akf = (C22379Akf) obj;
        MontageMagicModBackdropFragment montageMagicModBackdropFragment = (MontageMagicModBackdropFragment) ((C22412AlC) obj2).A00;
        montageMagicModBackdropFragment.A03 = c22379Akf;
        if (c22379Akf != null) {
            if (c22379Akf.A0A) {
                montageMagicModBackdropFragment.A09.getValue();
                AbstractC26601CgQ.A00(montageMagicModBackdropFragment.requireContext(), AbstractC165627oS.A0o(montageMagicModBackdropFragment.A08), c22379Akf.A08, C29691Dwk.A01(montageMagicModBackdropFragment, c22379Akf, 38));
            } else {
                int iIntValue = c22379Akf.A06.intValue();
                if (iIntValue == 0) {
                    LithoView lithoView4 = montageMagicModBackdropFragment.A01;
                    if (lithoView4 != null) {
                        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(montageMagicModBackdropFragment.A09);
                        BTR btr = c22379Akf.A02;
                        float f = montageMagicModBackdropFragment.A00;
                        BSY bsy = c22379Akf.A05;
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(montageMagicModBackdropFragment.A08);
                        boolean zA1W = C18O.A1W(montageMagicModBackdropFragment.A05, C0RG.A01);
                        C25687C4h c25687C4h = montageMagicModBackdropFragment.A04;
                        if (c25687C4h != null) {
                            AbstractC22361AkM.A0y(1, fbUserSessionA0C, bsy, migColorSchemeA0o);
                            C24684Bjl c24684Bjl = new C24684Bjl();
                            c24684Bjl.A01 = fbUserSessionA0C;
                            c24684Bjl.A02 = btr;
                            c24684Bjl.A00 = f;
                            c24684Bjl.A03 = bsy;
                            c24684Bjl.A05 = migColorSchemeA0o;
                            c24684Bjl.A06 = zA1W;
                            c24684Bjl.A04 = c25687C4h;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView4.A11(c24684Bjl);
                        }
                        C24750yX.A0O("viewDataBridge");
                        throw C0RU.createAndThrow();
                    }
                } else if (iIntValue == 1) {
                    LithoView lithoView5 = montageMagicModBackdropFragment.A01;
                    if (lithoView5 != null) {
                        FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(montageMagicModBackdropFragment.A09);
                        MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(montageMagicModBackdropFragment.A08);
                        C23958BSv c23958BSv = c22379Akf.A04;
                        C25687C4h c25687C4h2 = montageMagicModBackdropFragment.A04;
                        if (c25687C4h2 != null) {
                            C18Q.A0W(fbUserSessionA0C2, migColorSchemeA0o2, c23958BSv);
                            C24388Bez c24388Bez2 = new C24388Bez();
                            c24388Bez2.A00 = fbUserSessionA0C2;
                            c24388Bez2.A03 = migColorSchemeA0o2;
                            c24388Bez2.A01 = c23958BSv;
                            c24388Bez2.A02 = c25687C4h2;
                            c24388Bez = c24388Bez2;
                            lithoView = lithoView5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24388Bez);
                        }
                        C24750yX.A0O("viewDataBridge");
                        throw C0RU.createAndThrow();
                    }
                } else if (iIntValue == 2) {
                    BTL btl = c22379Akf.A03;
                    if (btl != null && (lithoView2 = montageMagicModBackdropFragment.A01) != null) {
                        FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(montageMagicModBackdropFragment.A09);
                        MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(montageMagicModBackdropFragment.A08);
                        String str = btl.A00;
                        Integer num = (Integer) btl.A02;
                        boolean z = btl.A01;
                        C25687C4h c25687C4h3 = montageMagicModBackdropFragment.A04;
                        if (c25687C4h3 != null) {
                            AbstractC22363AkO.A1U(fbUserSessionA0C3, migColorSchemeA0o3, str, num);
                            C24614Bid c24614Bid = new C24614Bid();
                            c24614Bid.A00 = fbUserSessionA0C3;
                            c24614Bid.A02 = migColorSchemeA0o3;
                            c24614Bid.A04 = str;
                            c24614Bid.A03 = num;
                            c24614Bid.A05 = z;
                            c24614Bid.A01 = c25687C4h3;
                            c24388Bez = c24614Bid;
                            lithoView = lithoView2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24388Bez);
                        }
                        C24750yX.A0O("viewDataBridge");
                        throw C0RU.createAndThrow();
                    }
                } else {
                    if (iIntValue != 3) {
                        throw C18N.A16();
                    }
                    C22685Apl c22685Apl = c22379Akf.A01;
                    if (c22685Apl != null && (lithoView3 = montageMagicModBackdropFragment.A01) != null) {
                        FbUserSession fbUserSessionA0C4 = AbstractC165607oQ.A0C(montageMagicModBackdropFragment.A09);
                        MigColorScheme migColorSchemeA0o4 = AbstractC165627oS.A0o(montageMagicModBackdropFragment.A08);
                        C25687C4h c25687C4h4 = montageMagicModBackdropFragment.A04;
                        if (c25687C4h4 != null) {
                            C18P.A1I(fbUserSessionA0C4, migColorSchemeA0o4);
                            C24389Bf0 c24389Bf0 = new C24389Bf0();
                            c24389Bf0.A00 = fbUserSessionA0C4;
                            c24389Bf0.A03 = migColorSchemeA0o4;
                            c24389Bf0.A01 = c22685Apl;
                            c24389Bf0.A02 = c25687C4h4;
                            c24388Bez = c24389Bf0;
                            lithoView = lithoView3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24388Bez);
                        }
                        C24750yX.A0O("viewDataBridge");
                        throw C0RU.createAndThrow();
                    }
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object A08(Object obj, Object obj2) {
        LithoView lithoView;
        C24388Bez c24388Bez;
        LithoView lithoView2;
        C22685Apl c22685Apl;
        LithoView lithoView3;
        C22381Akh c22381Akh = (C22381Akh) obj;
        MontageMagicModRestyleFragment montageMagicModRestyleFragment = (MontageMagicModRestyleFragment) ((C22412AlC) obj2).A00;
        montageMagicModRestyleFragment.A00 = c22381Akh;
        if (c22381Akh != null) {
            if (c22381Akh.A08) {
                montageMagicModRestyleFragment.A05.getValue();
                AbstractC26601CgQ.A00(montageMagicModRestyleFragment.requireContext(), AbstractC165627oS.A0o(montageMagicModRestyleFragment.A04), c22381Akh.A07, new C29674DwT(montageMagicModRestyleFragment, 38));
            } else {
                int iA01 = AnonymousClass001.A01(c22381Akh.A05);
                if (iA01 == 0) {
                    LithoView lithoView4 = montageMagicModRestyleFragment.A01;
                    if (lithoView4 != null) {
                        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(montageMagicModRestyleFragment.A05);
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(montageMagicModRestyleFragment.A04);
                        C23958BSv c23958BSv = (C23958BSv) c22381Akh.A00;
                        C4g c4g = montageMagicModRestyleFragment.A03;
                        if (c4g != null) {
                            C18Q.A0W(fbUserSessionA0C, migColorSchemeA0o, c23958BSv);
                            C24388Bez c24388Bez2 = new C24388Bez();
                            c24388Bez2.A00 = fbUserSessionA0C;
                            c24388Bez2.A03 = migColorSchemeA0o;
                            c24388Bez2.A01 = c23958BSv;
                            c24388Bez2.A02 = c4g;
                            c24388Bez = c24388Bez2;
                            lithoView = lithoView4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24388Bez);
                        }
                        C24750yX.A0O("viewDataBridge");
                        throw C0RU.createAndThrow();
                    }
                } else if (iA01 == 1) {
                    BTL btl = (BTL) c22381Akh.A01;
                    if (btl != null && (lithoView2 = montageMagicModRestyleFragment.A01) != null) {
                        FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(montageMagicModRestyleFragment.A05);
                        MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(montageMagicModRestyleFragment.A04);
                        String str = btl.A00;
                        Integer num = (Integer) btl.A02;
                        boolean z = btl.A01;
                        C4g c4g2 = montageMagicModRestyleFragment.A03;
                        if (c4g2 != null) {
                            AbstractC22363AkO.A1U(fbUserSessionA0C2, migColorSchemeA0o2, str, num);
                            C24614Bid c24614Bid = new C24614Bid();
                            c24614Bid.A00 = fbUserSessionA0C2;
                            c24614Bid.A02 = migColorSchemeA0o2;
                            c24614Bid.A04 = str;
                            c24614Bid.A03 = num;
                            c24614Bid.A05 = z;
                            c24614Bid.A01 = c4g2;
                            c24388Bez = c24614Bid;
                            lithoView = lithoView2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24388Bez);
                        }
                        C24750yX.A0O("viewDataBridge");
                        throw C0RU.createAndThrow();
                    }
                } else if (iA01 == 2 && (c22685Apl = (C22685Apl) c22381Akh.A04) != null && (lithoView3 = montageMagicModRestyleFragment.A01) != null) {
                    FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(montageMagicModRestyleFragment.A05);
                    MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(montageMagicModRestyleFragment.A04);
                    C4g c4g3 = montageMagicModRestyleFragment.A03;
                    if (c4g3 != null) {
                        C18P.A1I(fbUserSessionA0C3, migColorSchemeA0o3);
                        C24389Bf0 c24389Bf0 = new C24389Bf0();
                        c24389Bf0.A00 = fbUserSessionA0C3;
                        c24389Bf0.A03 = migColorSchemeA0o3;
                        c24389Bf0.A01 = c22685Apl;
                        c24389Bf0.A02 = c4g3;
                        c24388Bez = c24389Bf0;
                        lithoView = lithoView3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoView.A11(c24388Bez);
                    }
                    C24750yX.A0O("viewDataBridge");
                    throw C0RU.createAndThrow();
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A09(Object obj, Object obj2) {
        Message messageAzZ;
        ArrayList arrayList = (ArrayList) obj;
        MediaGridViewFragment mediaGridViewFragment = (MediaGridViewFragment) ((C22412AlC) obj2).A00;
        LithoView lithoView = mediaGridViewFragment.A03;
        if (lithoView != null) {
            FbUserSession fbUserSession = mediaGridViewFragment.A01;
            if (fbUserSession != null) {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(mediaGridViewFragment.A0F);
                C22383Akj c22383AkjA0B = C22383Akj.A0B(arrayList, mediaGridViewFragment, 38);
                FbUserSession fbUserSession2 = mediaGridViewFragment.A01;
                if (fbUserSession2 == null) {
                    C24750yX.A0O("fbUserSession");
                } else {
                    ThreadKey threadKey = mediaGridViewFragment.A08;
                    if (threadKey != null) {
                        boolean zA01 = AbstractC148016vC.A01(fbUserSession2, threadKey);
                        C147916v2 c147916v2 = (C147916v2) mediaGridViewFragment.A0K.getValue();
                        ThreadKey threadKey2 = mediaGridViewFragment.A08;
                        if (threadKey2 != null) {
                            InterfaceC147926v3 interfaceC147926v3A00 = c147916v2.A00(threadKey2);
                            FbUserSession fbUserSession3 = mediaGridViewFragment.A01;
                            if (fbUserSession3 != null) {
                                AbstractC188088tg abstractC188088tg = (AbstractC188088tg) C1C7.A05(fbUserSession3, 66092);
                                FbUserSession fbUserSession4 = mediaGridViewFragment.A01;
                                if (fbUserSession4 != null) {
                                    C1727985d c1727985d = (C1727985d) C1C7.A05(fbUserSession4, 67618);
                                    InterfaceC22192AhL interfaceC22192AhL = mediaGridViewFragment.A09;
                                    MediaMessageItem mediaMessageItem = (MediaMessageItem) AbstractC12100Xa.A0V(arrayList);
                                    Long lValueOf = Long.valueOf((mediaMessageItem == null || (messageAzZ = mediaMessageItem.AzZ()) == null) ? 0L : messageAzZ.A05);
                                    C24750yX.A0J(migColorSchemeA0o, arrayList);
                                    C24789BlS c24789BlS = new C24789BlS();
                                    c24789BlS.A00 = fbUserSession;
                                    c24789BlS.A01 = migColorSchemeA0o;
                                    c24789BlS.A07 = arrayList;
                                    c24789BlS.A08 = c22383AkjA0B;
                                    c24789BlS.A09 = zA01;
                                    c24789BlS.A02 = interfaceC147926v3A00;
                                    c24789BlS.A04 = abstractC188088tg;
                                    c24789BlS.A03 = c1727985d;
                                    c24789BlS.A05 = interfaceC22192AhL;
                                    c24789BlS.A06 = lValueOf;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView.A11(c24789BlS);
                                }
                            }
                            C24750yX.A0O("fbUserSession");
                        }
                    }
                    C24750yX.A0O("threadKey");
                }
            }
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static Object A0A(Object obj, Object obj2) {
        E6Q e6q = (E6Q) obj;
        C23344B4p c23344B4p = (C23344B4p) ((C22412AlC) obj2).A00;
        C24750yX.A0G(e6q, 0);
        if (e6q instanceof BVE) {
            ((C1289265n) AbstractC22356AkH.A0l(c23344B4p, 68269)).A06(((BVE) e6q).A00, C23344B4p.__redex_internal_original_name);
        } else if (e6q instanceof C28090DLk) {
            InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(c23344B4p);
            if (interfaceC875145mA0J.Baj()) {
                interfaceC875145mA0J.Coh(C23344B4p.__redex_internal_original_name);
            }
        } else if (e6q instanceof C28091DLl) {
            LithoView lithoView = c23344B4p.A02;
            if (lithoView != null) {
                ((InputMethodManager) AbstractC22356AkH.A0l(c23344B4p, 131209)).hideSoftInputFromWindow(lithoView.getWindowToken(), 0);
            }
        } else if (e6q instanceof C28093DLn) {
            C273418w.A0G(c23344B4p.A06);
            Context contextRequireContext = c23344B4p.requireContext();
            MigColorScheme migColorScheme = c23344B4p.A04;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
            c23061AwO.A0M(2132034041);
            c23061AwO.A05(2132034039);
            c23061AwO.A08(DialogInterfaceOnClickListenerC27890DCe.A00);
            DDF.A04(c23061AwO, c23344B4p, 52, 2132034040);
            c23061AwO.A03();
        }
        AbstractC22356AkH.A0S(c23344B4p).A06.D60(C28092DLm.A00);
        return C0Es.A00;
    }

    public static Object A0B(Object obj, Object obj2) {
        String str;
        E6R e6r = (E6R) obj;
        C23344B4p c23344B4p = (C23344B4p) ((C22412AlC) obj2).A00;
        LithoView lithoView = c23344B4p.A02;
        if (lithoView != null) {
            FbUserSession fbUserSession = c23344B4p.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = c23344B4p.A04;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C29963E3e c29963E3eA00 = C29963E3e.A00(c23344B4p, 33);
                    C22475AmF c22475AmF = new C22475AmF(c23344B4p, 25);
                    C29963E3e c29963E3eA002 = C29963E3e.A00(c23344B4p, 34);
                    C22475AmF c22475AmF2 = new C22475AmF(c23344B4p, 26);
                    C29963E3e c29963E3eA003 = C29963E3e.A00(c23344B4p, 35);
                    C22475AmF c22475AmF3 = new C22475AmF(c23344B4p, 27);
                    C22475AmF c22475AmF4 = new C22475AmF(c23344B4p, 28);
                    boolean z = c23344B4p.A05;
                    ThreadSummary threadSummary = c23344B4p.A03;
                    C52082Sn c52082Sn = c23344B4p.A08;
                    GoU goU = c23344B4p.A09;
                    C24750yX.A0G(e6r, 3);
                    AbstractC22360AkL.A1R(c52082Sn, goU);
                    C24842BmJ c24842BmJ = new C24842BmJ();
                    c24842BmJ.A00 = fbUserSession;
                    c24842BmJ.A05 = migColorScheme;
                    c24842BmJ.A02 = e6r;
                    c24842BmJ.A0B = c29963E3eA00;
                    c24842BmJ.A09 = c22475AmF;
                    c24842BmJ.A0C = c29963E3eA002;
                    c24842BmJ.A07 = c22475AmF2;
                    c24842BmJ.A0A = c29963E3eA003;
                    c24842BmJ.A08 = c22475AmF3;
                    c24842BmJ.A06 = c22475AmF4;
                    c24842BmJ.A0D = z;
                    c24842BmJ.A03 = threadSummary;
                    c24842BmJ.A01 = c52082Sn;
                    c24842BmJ.A04 = goU;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A10(c24842BmJ);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static Object A0C(Object obj, Object obj2) {
        WriteWithAiDialogFragment writeWithAiDialogFragment = (WriteWithAiDialogFragment) ((C22412AlC) obj2).A00;
        writeWithAiDialogFragment.A03 = (C23937BRo) obj;
        LithoView lithoView = writeWithAiDialogFragment.A02;
        if (lithoView != null) {
            FbUserSession fbUserSession = writeWithAiDialogFragment.fbUserSession;
            C273418w.A0G(writeWithAiDialogFragment.A08);
            Context contextRequireContext = writeWithAiDialogFragment.requireContext();
            C33331bj c33331bj = C5NW.A01;
            C5NW c5nwA00 = C5NX.A00(contextRequireContext);
            C23937BRo c23937BRo = writeWithAiDialogFragment.A03;
            MigColorScheme migColorSchemeA1U = writeWithAiDialogFragment.A1U();
            C50 c50 = writeWithAiDialogFragment.A05;
            if (c50 == null) {
                C24750yX.A0O("viewDataBridge");
                throw C0RU.createAndThrow();
            }
            int i = writeWithAiDialogFragment.A00;
            Drawable drawable = writeWithAiDialogFragment.A01;
            User user = (User) writeWithAiDialogFragment.requireArguments().getParcelable(AbstractC165597oP.A00(398));
            String str = user != null ? user.A0a.displayName : null;
            Serializable serializable = writeWithAiDialogFragment.requireArguments().getSerializable(AbstractC165597oP.A00(73));
            C24750yX.A0K(serializable, AbstractC165597oP.A00(656));
            boolean zA1X = AbstractC93744aC.A1X(serializable, C70z.A07);
            AbstractC93764aE.A0k(1, fbUserSession, c23937BRo, migColorSchemeA1U);
            C24768Bl7 c24768Bl7 = new C24768Bl7();
            c24768Bl7.A02 = fbUserSession;
            c24768Bl7.A06 = c5nwA00;
            c24768Bl7.A03 = c23937BRo;
            c24768Bl7.A05 = migColorSchemeA1U;
            c24768Bl7.A04 = c50;
            c24768Bl7.A00 = i;
            c24768Bl7.A01 = drawable;
            c24768Bl7.A07 = str;
            c24768Bl7.A08 = zA1X;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24768Bl7);
        }
        return C0Es.A00;
    }

    public static Object A0D(Object obj, Object obj2) {
        BTF btf = (BTF) obj;
        C72 c72 = (C72) ((C22412AlC) obj2).A00;
        LithoView lithoView = ((AbstractC25831CFz) c72).A01;
        if (lithoView != null && c72.getContext() != null) {
            c72.A1c();
            long j = c72.A00;
            if (j < 0) {
                throw C18N.A0j();
            }
            ThreadKey threadKeyA01 = c72.A03 ? ThreadKey.A01(j) : ThreadKey.A02(j);
            FbUserSession fbUserSession = c72.A01;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c72.A05);
            InterfaceC30080E7r interfaceC30080E7r = c72.A06;
            int i = btf.A00;
            int i2 = i >= 0 ? i : 0;
            Integer num = (Integer) btf.A01;
            C24750yX.A0J(migColorSchemeA0o, interfaceC30080E7r);
            C24619Bii c24619Bii = new C24619Bii();
            c24619Bii.A01 = fbUserSession;
            c24619Bii.A04 = migColorSchemeA0o;
            c24619Bii.A03 = interfaceC30080E7r;
            c24619Bii.A00 = i2;
            c24619Bii.A05 = num;
            c24619Bii.A02 = threadKeyA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24619Bii);
        }
        return C0Es.A00;
    }

    public static Object A0E(Object obj, Object obj2) {
        String str;
        int i;
        CK4 ck4 = (CK4) obj2;
        B51 b51 = (B51) ((C22412AlC) obj).A00;
        int iOrdinal = ck4.ordinal();
        if (iOrdinal == 0) {
            AbstractC93754aD.A17(b51.A03);
            LithoView lithoView = b51.A04;
            if (lithoView == null) {
                str = "contentView";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b51.A0F);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b51.A0B);
            String strA0x = AbstractC22354AkF.A0x(b51, 2132018954);
            C22396Akw c22396Akw = new C22396Akw(b51, 8);
            C22396Akw c22396Akw2 = new C22396Akw(b51, 9);
            C18P.A1I(fbUserSessionA0C, migColorSchemeA0o);
            C24470BgJ c24470BgJ = new C24470BgJ();
            c24470BgJ.A00 = fbUserSessionA0C;
            c24470BgJ.A01 = migColorSchemeA0o;
            c24470BgJ.A02 = strA0x;
            c24470BgJ.A04 = c22396Akw;
            c24470BgJ.A03 = c22396Akw2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24470BgJ);
            C27626Cys c27626Cys = (C27626Cys) C273418w.A0D(b51.A0D);
            b51.A0F.getValue();
            String strName = ck4.name();
            C24750yX.A0G(strName, 1);
            C273418w.A0C(c27626Cys.A01).markerAnnotate(744820069, "error", strName);
            C273418w.A0C(c27626Cys.A01).markerEnd(744820069, (short) 3);
            c27626Cys.A00 = false;
            return C0Es.A00;
        }
        if (iOrdinal == 1) {
            i = 2132018955;
        } else if (iOrdinal == 2) {
            i = 2132018956;
        } else {
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw C18N.A16();
                }
                Activity activityA1Q = b51.A1Q();
                if (activityA1Q != null) {
                    activityA1Q.finish();
                }
                C27626Cys c27626Cys2 = (C27626Cys) C273418w.A0D(b51.A0D);
                b51.A0F.getValue();
                String strName2 = ck4.name();
                C24750yX.A0G(strName2, 1);
                C273418w.A0C(c27626Cys2.A01).markerAnnotate(744820069, "error", strName2);
                C273418w.A0C(c27626Cys2.A01).markerEnd(744820069, (short) 3);
                c27626Cys2.A00 = false;
                return C0Es.A00;
            }
            i = 2132018953;
        }
        String string = b51.getString(i);
        C24750yX.A0F(string);
        C133746Pz c133746Pz = b51.A06;
        if (c133746Pz == null) {
            str = "toaster";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        AbstractC22355AkG.A1V(c133746Pz, string);
        C27626Cys c27626Cys22 = (C27626Cys) C273418w.A0D(b51.A0D);
        b51.A0F.getValue();
        String strName22 = ck4.name();
        C24750yX.A0G(strName22, 1);
        C273418w.A0C(c27626Cys22.A01).markerAnnotate(744820069, "error", strName22);
        C273418w.A0C(c27626Cys22.A01).markerEnd(744820069, (short) 3);
        c27626Cys22.A00 = false;
        return C0Es.A00;
    }

    public static Object A0F(Object obj, Object obj2) {
        C22606AoP c22606AoP = (C22606AoP) obj2;
        boolean zA1R = AbstractC93754aD.A1R(D1J.A01(c22606AoP.A08) ? 1 : 0);
        C28358DWb c28358DWb = (C28358DWb) ((C22412AlC) obj).A00;
        int i = C28358DWb.A0c;
        DAV davA0d = AbstractC22356AkH.A0d(c28358DWb);
        BRL brl = davA0d.A00;
        BRL brlA00 = DAV.A00(brl, brl.A05, brl.A07, zA1R, brl.A04);
        davA0d.A00 = brlA00;
        C61Y c61y = davA0d.A01;
        if (c61y != null) {
            c61y.A00(brlA00);
        }
        C273418w.A0D(c28358DWb.A09);
        if (C18N.A1X(C1CO.A0A(c28358DWb.A04), 36321052384969931L) || C18N.A1X(C1CO.A03(), 72341950942224401L)) {
            AbstractC22356AkH.A0d(c28358DWb).A08(c22606AoP.A0Y);
        }
        return C0Es.A00;
    }

    public static Object A0G(Object obj, Object obj2) {
        String str;
        C22412AlC c22412AlC = (C22412AlC) obj;
        E6I e6i = (E6I) obj2;
        if (C24750yX.areEqual(e6i, DKL.A00)) {
            MetaAiDigestFragment.A06((MetaAiDigestFragment) c22412AlC.A00);
        } else if (C24750yX.areEqual(e6i, DKM.A00)) {
            MetaAiDigestFragment metaAiDigestFragment = (MetaAiDigestFragment) c22412AlC.A00;
            ScrollPositionAwareViewPager scrollPositionAwareViewPager = metaAiDigestFragment.A02;
            if (scrollPositionAwareViewPager != null) {
                int iA0I = scrollPositionAwareViewPager.A0I();
                ((C23127Axe) metaAiDigestFragment.A08.getValue()).A00 = 0L;
                if (iA0I > 0) {
                    ScrollPositionAwareViewPager scrollPositionAwareViewPager2 = metaAiDigestFragment.A02;
                    if (scrollPositionAwareViewPager2 != null) {
                        scrollPositionAwareViewPager2.A0S(iA0I - 1, false);
                    }
                    int i = iA0I - 1;
                    CG5 cg5 = metaAiDigestFragment.A00;
                    if (cg5 == null) {
                        str = "adapter";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    MetaAiDigestFragment.A09(metaAiDigestFragment, i, cg5.A01.size());
                }
            }
        } else if (C24750yX.areEqual(e6i, DKN.A00)) {
            MontageProgressIndicatorView montageProgressIndicatorView = ((MetaAiDigestFragment) c22412AlC.A00).A01;
            if (montageProgressIndicatorView != null) {
                montageProgressIndicatorView.A01();
            }
        } else if (C24750yX.areEqual(e6i, DKO.A00)) {
            MetaAiDigestFragment.A08((MetaAiDigestFragment) c22412AlC.A00);
        } else {
            if (!C24750yX.areEqual(e6i, DKK.A00)) {
                if (!(e6i instanceof BV2)) {
                    throw C18N.A16();
                }
                MetaAiDigestFragment metaAiDigestFragment2 = (MetaAiDigestFragment) c22412AlC.A00;
                int i2 = ((BV2) e6i).A00;
                CG5 cg52 = metaAiDigestFragment2.A00;
                str = "adapter";
                if (cg52 != null) {
                    if (i2 < cg52.A01.size()) {
                        ScrollPositionAwareViewPager scrollPositionAwareViewPager3 = metaAiDigestFragment2.A02;
                        if (scrollPositionAwareViewPager3 != null) {
                            scrollPositionAwareViewPager3.A0S(i2, false);
                        }
                        CG5 cg53 = metaAiDigestFragment2.A00;
                        if (cg53 != null) {
                            MetaAiDigestFragment.A09(metaAiDigestFragment2, i2, cg53.A01.size());
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            AbstractC22352AkD.A1Q(c22412AlC.A00);
        }
        return C0Es.A00;
    }

    public static Object A0H(Object obj, Object obj2) throws NumberFormatException {
        String str;
        E6E e6e = (E6E) obj2;
        B4l b4l = (B4l) ((C22412AlC) obj).A00;
        if (e6e instanceof BUv) {
            BUv bUv = (BUv) e6e;
            ThreadKey threadKey = bUv.A00;
            boolean z = bUv.A01;
            C0K4 c0k4 = b4l.A07;
            C23924BRb c23924BRbA06 = ((AiBotImmersivePreviewTabViewModel) c0k4.getValue()).A06();
            Long lValueOf = null;
            if (c23924BRbA06 != null && (str = c23924BRbA06.A0D) != null) {
                long j = Long.parseLong(str);
                if (j > 0) {
                    lValueOf = Long.valueOf(j);
                }
            }
            boolean zA14 = threadKey.A14();
            C81093pf c81093pfA0O = AbstractC22357AkI.A0O(b4l.A04);
            C0K4 c0k42 = b4l.A05;
            String strName = ((C2ON) c0k42.getValue()).name();
            boolean zA05 = AiBotImmersivePreviewTabViewModel.A05((AiBotImmersivePreviewTabViewModel) c0k4.getValue());
            if (zA14) {
                c81093pfA0O.A0H(strName, String.valueOf(lValueOf), zA05);
            } else {
                c81093pfA0O.A0I(strName, AbstractC93734aB.A15(threadKey), zA05, z);
            }
            C22367AkT c22367AkTA0G = C18O.A0G();
            if (c22367AkTA0G != null) {
                c22367AkTA0G.A0K(b4l.requireContext(), (C2ON) c0k42.getValue(), threadKey, lValueOf, EnumC28021Bz.A2d.toString(), z);
            }
        } else {
            if (!C24750yX.areEqual(e6e, DKJ.A00)) {
                throw C18N.A16();
            }
            AbstractC27813D5o.A02(b4l.requireContext(), AbstractC22352AkD.A0w(b4l.A07.getValue(), 26));
        }
        return C0Es.A00;
    }

    public static Object A0I(Object obj, Object obj2) {
        Long l;
        EnumC25884CIe enumC25884CIe = EnumC25884CIe.A03;
        C28420DaC c28420DaC = (C28420DaC) ((C22412AlC) obj).A00;
        if (obj2 == enumC25884CIe) {
            C273418w.A0G(c28420DaC.A08);
            Context context = c28420DaC.A00;
            C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, c28420DaC.A06);
            AbstractC22354AkF.A12(context, c23061AwOA0U, 2132018191);
            AbstractC22354AkF.A11(context, c23061AwOA0U, 2132018188);
            DDF.A01(c23061AwOA0U, context.getString(2132018190), c28420DaC, 4);
            DDF.A00(c23061AwOA0U, context.getString(2132018189), c28420DaC, 5);
            c23061AwOA0U.A0K(false);
            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0U.A0L();
            c28420DaC.A01 = dialogInterfaceC37358HogA0L;
            dialogInterfaceC37358HogA0L.show();
            C5TO c5to = ((C23103AxA) c28420DaC.A0A.getValue()).A05;
            if (c5to != null && (l = c5to.A04) != null) {
                long jLongValue = l.longValue();
                C56332fO c56332fOA01 = DA3.A01(AbstractC22358AkJ.A0X(c28420DaC.A07));
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22362AkN.A1E(c56332fOA01, "creation_parody_popup_shown", jLongValue);
                }
            }
        } else {
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c28420DaC.A01;
            if (dialogInterfaceC37358Hog != null) {
                dialogInterfaceC37358Hog.dismiss();
            }
        }
        return C0Es.A00;
    }

    public static Object A0J(Object obj, Object obj2) {
        BTG btg = (BTG) obj2;
        C25717C6o c25717C6o = (C25717C6o) ((C22412AlC) obj).A00;
        LithoView lithoView = ((AbstractC25831CFz) c25717C6o).A01;
        if (lithoView != null) {
            c25717C6o.A1c();
            C27605CyS c27605CyS = new C27605CyS();
            c27605CyS.A01 = 2132034419;
            c27605CyS.A01(C28261DSh.A00(c25717C6o, 30));
            if (!AbstractC22353AkE.A1a(btg.A00)) {
                c27605CyS.A00 = btg.A04 ? 2132025633 : 2132025641;
                c27605CyS.A02 = DSI.A01(c25717C6o, 27);
            }
            ComponentTree componentTree = lithoView.A00;
            if (componentTree != null) {
                C41681s6 c41681s6 = lithoView.A0A;
                C27357CtL c27357CtLA00 = c27605CyS.A00();
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c25717C6o.A02);
                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(c25717C6o);
                int iA0A = C18P.A0A(c25717C6o.A03);
                C23098Ax4 c23098Ax4 = (C23098Ax4) c25717C6o.A04.getValue();
                C22782ArZ c22782ArZA01 = C22782ArZ.A01(c25717C6o, 48);
                AbstractC22360AkL.A1N(fbUserSessionA0C, c23098Ax4);
                C24466BgF c24466BgF = new C24466BgF();
                c24466BgF.A01 = fbUserSessionA0C;
                c24466BgF.A03 = migColorSchemeA0k;
                c24466BgF.A00 = iA0A;
                c24466BgF.A02 = c23098Ax4;
                c24466BgF.A04 = c22782ArZA01;
                AbstractC22358AkJ.A1A(c24466BgF, c41681s6, componentTree, c25717C6o, c27357CtLA00);
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0K(Object obj, Object obj2) {
        LithoView lithoView;
        BTJ btj = (BTJ) obj2;
        AiSubscriptionsBottomSheetDialogFragment aiSubscriptionsBottomSheetDialogFragment = (AiSubscriptionsBottomSheetDialogFragment) ((C22412AlC) obj).A00;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        LithoView lithoView2 = aiSubscriptionsBottomSheetDialogFragment.A01;
        if (lithoView2 == null) {
            lithoView = aiSubscriptionsBottomSheetDialogFragment.A00;
            if (lithoView != null) {
            }
            return C0Es.A00;
        }
        FbUserSession fbUserSession = aiSubscriptionsBottomSheetDialogFragment.fbUserSession;
        CWT cwt = aiSubscriptionsBottomSheetDialogFragment.A02;
        if (cwt != null) {
            MigColorScheme migColorSchemeA1U = aiSubscriptionsBottomSheetDialogFragment.A1U();
            String string = aiSubscriptionsBottomSheetDialogFragment.requireArguments().getString("product_type");
            if (string == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC165637oT.A1P(fbUserSession, btj, migColorSchemeA1U);
            C24456Bg5 c24456Bg5 = new C24456Bg5();
            c24456Bg5.A00 = fbUserSession;
            c24456Bg5.A01 = btj;
            c24456Bg5.A02 = cwt;
            c24456Bg5.A03 = migColorSchemeA1U;
            c24456Bg5.A04 = string;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView2.A11(c24456Bg5);
            lithoView = aiSubscriptionsBottomSheetDialogFragment.A00;
            if (lithoView != null) {
                CWT cwt2 = aiSubscriptionsBottomSheetDialogFragment.A02;
                if (cwt2 != null) {
                    MigColorScheme migColorSchemeA1U2 = aiSubscriptionsBottomSheetDialogFragment.A1U();
                    C18P.A1J(btj, migColorSchemeA1U2);
                    C24168BbR c24168BbR = new C24168BbR();
                    c24168BbR.A00 = btj;
                    c24168BbR.A01 = cwt2;
                    c24168BbR.A02 = migColorSchemeA1U2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24168BbR);
                }
            }
            return C0Es.A00;
        }
        C24750yX.A0O("viewDataBridge");
        throw C0RU.createAndThrow();
    }

    public static Object A0L(Object obj, Object obj2) {
        String str;
        E6K e6k = (E6K) obj2;
        C6Z c6z = (C6Z) ((C22412AlC) obj).A00;
        if (e6k instanceof BV5) {
            String str2 = ((BV5) e6k).A00;
            View view = c6z.mView;
            if (view != null) {
                Context contextRequireContext = c6z.requireContext();
                FbUserSession fbUserSession = c6z.A01;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C147216tr c147216tr = new C147216tr(fbUserSession, contextRequireContext);
                    C93834aM c93834aMA0X = AbstractC22361AkM.A0X(c6z);
                    MigColorScheme migColorScheme = c6z.A03;
                    if (migColorScheme == null) {
                        str = "colorScheme";
                    } else {
                        c93834aMA0X.A01(new ViewOnClickListenerC27914DEn(str2, c147216tr, 1), view, migColorScheme, null, C18N.A0t(c6z.requireContext(), 2132025068), c6z.requireContext().getString(2132025067), 0);
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
        }
        ((C23137Axo) c6z.A05.getValue()).A03.D60(DKR.A00);
        return C0Es.A00;
    }

    public static Object A0M(Object obj, Object obj2) {
        C23924BRb c23924BRb = (C23924BRb) obj2;
        C23156Ay8 c23156Ay8 = (C23156Ay8) ((C22412AlC) obj).A00;
        C03R c03r = c23924BRb.A0W;
        Integer num = c03r != null ? (Integer) c03r.first : null;
        String str = c23924BRb.A0H;
        boolean zA08 = C23156Ay8.A08(c23156Ay8, c23924BRb);
        UgcImmersiveUpdateBotDataEvent ugcImmersiveUpdateBotDataEvent = new UgcImmersiveUpdateBotDataEvent();
        ugcImmersiveUpdateBotDataEvent.A01 = num;
        ugcImmersiveUpdateBotDataEvent.A00 = num;
        ugcImmersiveUpdateBotDataEvent.A02 = str;
        ugcImmersiveUpdateBotDataEvent.A03 = zA08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C23156Ay8.A07(c23156Ay8, ugcImmersiveUpdateBotDataEvent);
        if (C23156Ay8.A08(c23156Ay8, c23924BRb)) {
            ThreadKey threadKey = c23924BRb.A0B;
            C23924BRb c23924BRbA02 = C23156Ay8.A02(c23156Ay8);
            if (!C24750yX.areEqual(threadKey, c23924BRbA02 != null ? c23924BRbA02.A0B : null)) {
                C29038Dm0.A00(c23924BRb, c23156Ay8, ViewModelKt.getViewModelScope(c23156Ay8), 35);
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0N(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22412AlC c22412AlC = (C22412AlC) obj2;
        if (C29004Dku.A02(8, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22412AlC, interfaceC09350Kg, 8);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            List list = (List) obj;
            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
            for (Object c4w : list) {
                if (c4w == null) {
                    c4w = new C4W(null);
                }
                arrayListA1R.add(c4w);
            }
            c29004DkuA00.A00 = 1;
            if (interfaceC17470kTA0a.emit(arrayListA1R, c29004DkuA00) == c0ay) {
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

    /* JADX WARN: Removed duplicated region for block: B:37:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0O(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        ThreadSummaryDataModel threadSummaryDataModel;
        C22412AlC c22412AlC = (C22412AlC) obj2;
        if (C29006Dkw.A02(18, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(c22412AlC, interfaceC09350Kg, 18);
            }
        }
        Object obj3 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            E6V e6v = (E6V) obj;
            if (e6v instanceof BVL) {
                ThreadSummary threadSummary = (ThreadSummary) ((BVL) e6v).A00;
                ThreadSummaryDataModel threadSummaryDataModel2 = AbstractC112995Rj.A00;
                C24750yX.A0G(threadSummary, 0);
                threadSummaryDataModel = new ThreadSummaryDataModel(threadSummary, "", "SUCCESS");
                c29006DkwA00.A00 = 1;
            } else {
                threadSummaryDataModel = AbstractC112995Rj.A00;
                c29006DkwA00.A00 = 2;
            }
            if (interfaceC17470kTA0a.emit(threadSummaryDataModel, c29006DkwA00) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0P(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        Lce.Content content;
        C22412AlC c22412AlC = (C22412AlC) obj2;
        if (C22451Alr.A01(41, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22412AlC, interfaceC09350Kg, 41);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            Lce lce = (Lce) obj;
            Object obj4 = null;
            if ((lce instanceof Lce.Content) && (content = (Lce.Content) lce) != null) {
                obj4 = content.A00;
            }
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0a.emit(obj4, c22451AlrA00) == c0ay) {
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

    /* JADX WARN: Removed duplicated region for block: B:35:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0Q(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        C22412AlC c22412AlC = (C22412AlC) obj2;
        if (C29004Dku.A02(23, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(c22412AlC, interfaceC09350Kg, 23);
            }
        }
        Object obj3 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            Integer numA0k = AbstractC22352AkD.A0k(AbstractC22352AkD.A02(((BTS) obj).A00));
            c29004DkuA00.A00 = 1;
            if (interfaceC17470kTA0a.emit(numA0k, c29004DkuA00) == c0ay) {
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

    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0R(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        C22412AlC c22412AlC = (C22412AlC) obj2;
        if (C22451Alr.A01(43, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(c22412AlC, interfaceC09350Kg, 43);
            }
        }
        Object obj3 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            C23961BSy c23961BSy = new C23961BSy(AnonymousClass001.A1U(obj), 2);
            c22451AlrA00.A00 = 1;
            if (interfaceC17470kTA0a.emit(c23961BSy, c22451AlrA00) == c0ay) {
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

    /* JADX WARN: Removed duplicated region for block: B:39:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0S(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        C22412AlC c22412AlC = (C22412AlC) obj2;
        if (C22613AoX.A03(45, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(c22412AlC, interfaceC09350Kg, 45);
            }
        }
        Object obj3 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            if (((CSS) obj).A00 == 2) {
                c22613AoXA00.A00 = 1;
                if (interfaceC17470kTA0a.emit(obj, c22613AoXA00) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0T(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        C22412AlC c22412AlC = (C22412AlC) obj2;
        if (C29007Dkx.A03(11, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(c22412AlC, interfaceC09350Kg, 11);
            }
        }
        Object obj3 = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            if (AnonymousClass001.A1U(obj)) {
                c29007Dkx.A00 = 1;
                if (interfaceC17470kTA0a.emit(obj, c29007Dkx) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0U(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        C22412AlC c22412AlC = (C22412AlC) obj;
        if (C22613AoX.A03(24, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(c22412AlC, interfaceC09350Kg, 24);
            }
        }
        Object obj3 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            if (!C24750yX.areEqual(((BTP) obj2).A01, DKE.A00)) {
                c22613AoXA00.A00 = 1;
                if (interfaceC17470kTA0a.emit(obj2, c22613AoXA00) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0V(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoXA00;
        C22412AlC c22412AlC = (C22412AlC) obj;
        if (C22613AoX.A03(25, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(c22412AlC, interfaceC09350Kg, 25);
            }
        }
        Object obj3 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            if (!C24750yX.areEqual(((BTP) obj2).A01, DKE.A00)) {
                c22613AoXA00.A00 = 1;
                if (interfaceC17470kTA0a.emit(obj2, c22613AoXA00) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0W(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22412AlC c22412AlC = (C22412AlC) obj;
        if (C22460Am0.A02(38, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(c22412AlC, interfaceC09350Kg, 38);
            }
        }
        Object obj3 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            Object objA0V = AbstractC12100Xa.A0V((List) ((BTP) obj2).A00);
            if (objA0V != null) {
                c22460Am0.A00 = 1;
                if (interfaceC17470kTA0a.emit(objA0V, c22460Am0) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj3);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0X(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22412AlC c22412AlC = (C22412AlC) obj;
        if (C22460Am0.A02(37, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(c22412AlC, interfaceC09350Kg, 37);
            }
        }
        Object obj3 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            C23925BRc c23925BRc = new C23925BRc((InterfaceC44165Ks9) obj2);
            c22460Am0.A00 = 1;
            if (interfaceC17470kTA0a.emit(c23925BRc, c22460Am0) == c0ay) {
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

    /* JADX WARN: Removed duplicated region for block: B:44:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0Y(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C22412AlC c22412AlC = (C22412AlC) obj;
        if (C22460Am0.A02(17, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(c22412AlC, interfaceC09350Kg, 17);
            }
        }
        Object obj3 = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            InterfaceC17470kT interfaceC17470kTA0a = A0a(c22412AlC, obj3);
            List<BT1> list = (List) obj2;
            LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
            for (BT1 bt1 : list) {
                linkedHashMapA0s.put(bt1.A00, bt1.A01);
            }
            c22460Am0.A00 = 1;
            if (interfaceC17470kTA0a.emit(linkedHashMapA0s, c22460Am0) == c0ay) {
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

    /* JADX WARN: Removed duplicated region for block: B:143:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00d9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0168 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A0Z(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        Object objA00;
        C22412AlC c22412AlC;
        C29007Dkx c29007Dkx;
        Object obj3;
        C0AY c0ay;
        int i2;
        InterfaceC17470kT interfaceC17470kTA0a;
        BVA bva;
        switch (i) {
            case 55:
                return ((C22412AlC) obj).A0d(interfaceC09350Kg);
            case 65:
                return A06(obj2, obj);
            case 66:
                return ((C22412AlC) obj).A0e(interfaceC09350Kg, AnonymousClass001.A1U(obj2));
            case 67:
                List list = (List) obj2;
                C23151Ay3 c23151Ay3 = (C23151Ay3) ((C22412AlC) obj).A00;
                Object value = c23151Ay3.A06.getValue();
                if ((value instanceof BVA) && (bva = (BVA) value) != null) {
                    C0WC c0wc = c23151Ay3.A04;
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = c23151Ay3.A01;
                    Set set = thirdPartyAppsSettingsRepository.A0B;
                    if (set == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Set setA0x = AbstractC12100Xa.A0x(set);
                    boolean z = thirdPartyAppsSettingsRepository.A0G;
                    boolean z2 = bva.A02;
                    C24750yX.A0I(list, setA0x);
                    objA00 = c0wc.emit(new BVA(setA0x, list, z, z2), interfaceC09350Kg);
                    if (objA00 == C0AY.A02) {
                        return objA00;
                    }
                }
                return C0Es.A00;
            case 68:
                return A0B(obj2, obj);
            case 69:
                return A0A(obj2, obj);
            case 70:
                return ((C22412AlC) obj).A0c((List) obj2, interfaceC09350Kg);
            case 72:
                return A0O(obj2, obj, interfaceC09350Kg);
            case 73:
                return A0S(obj2, obj, interfaceC09350Kg);
            case 83:
                return A03(obj);
            case 87:
                return A0T(obj2, obj, interfaceC09350Kg);
            case 88:
                c22412AlC = (C22412AlC) obj;
                if (C29007Dkx.A03(12, interfaceC09350Kg)) {
                    c29007Dkx = (C29007Dkx) interfaceC09350Kg;
                    int i3 = c29007Dkx.A00;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c29007Dkx.A00 = i3 - Integer.MIN_VALUE;
                    } else {
                        c29007Dkx = new C29007Dkx(c22412AlC, interfaceC09350Kg, 12);
                    }
                    obj3 = c29007Dkx.A03;
                    c0ay = C0AY.A02;
                    int i4 = c29007Dkx.A00;
                    i2 = 1;
                    if (i4 != 0) {
                        if (i4 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    }
                    interfaceC17470kTA0a = A0a(c22412AlC, obj3);
                    if (!C24750yX.areEqual(obj2, C28107DMd.A00) && !C24750yX.areEqual(obj2, AnonymousClass222.A00)) {
                        c29007Dkx.A00 = i2;
                        if (interfaceC17470kTA0a.emit(obj2, c29007Dkx) == c0ay) {
                            return c0ay;
                        }
                    }
                }
                return C0Es.A00;
            case 98:
                return A0P(obj2, obj, interfaceC09350Kg);
            case 100:
                return A0R(obj2, obj, interfaceC09350Kg);
            case 103:
                c22412AlC = (C22412AlC) obj;
                if (C29007Dkx.A03(17, interfaceC09350Kg)) {
                    c29007Dkx = (C29007Dkx) interfaceC09350Kg;
                    int i5 = c29007Dkx.A00;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c29007Dkx.A00 = i5 - Integer.MIN_VALUE;
                    } else {
                        c29007Dkx = new C29007Dkx(c22412AlC, interfaceC09350Kg, 17);
                    }
                    obj3 = c29007Dkx.A03;
                    c0ay = C0AY.A02;
                    int i6 = c29007Dkx.A00;
                    i2 = 1;
                    if (i6 != 0) {
                        if (i6 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj3);
                    }
                    interfaceC17470kTA0a = A0a(c22412AlC, obj3);
                    if (!C24750yX.areEqual(obj2, C28107DMd.A00)) {
                        c29007Dkx.A00 = i2;
                        if (interfaceC17470kTA0a.emit(obj2, c29007Dkx) == c0ay) {
                        }
                        break;
                    }
                }
                return C0Es.A00;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                InterfaceC89114Dn interfaceC89114Dn = (InterfaceC89114Dn) obj2;
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = (EncryptedBackupsSettingFragmentViewData) ((C22412AlC) obj).A00;
                C0WC c0wc2 = encryptedBackupsSettingFragmentViewData.A0S;
                if (C24750yX.areEqual(c0wc2.getValue(), C44.A00) || C24750yX.areEqual(c0wc2.getValue(), C43.A00)) {
                    objA00 = EncryptedBackupsSettingFragmentViewData.A01(interfaceC89114Dn, encryptedBackupsSettingFragmentViewData, encryptedBackupsSettingFragmentViewData, interfaceC09350Kg);
                    if (objA00 == C0AY.A02) {
                    }
                }
                return C0Es.A00;
            case 106:
                return A09(obj2, obj);
            case 110:
                return A0N(obj2, obj, interfaceC09350Kg);
            case 111:
                return A07(obj2, obj);
            case 112:
                return A08(obj2, obj);
            case 114:
                return A04(obj2, obj);
            case 121:
                return A0D(obj2, obj);
            case 122:
                BQX bqx = (BQX) obj2;
                MessageDebugMenuFragment messageDebugMenuFragment = (MessageDebugMenuFragment) ((C22412AlC) obj).A00;
                MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(messageDebugMenuFragment, 66203);
                LithoView lithoView = messageDebugMenuFragment.A02;
                if (lithoView != null) {
                    FbUserSession fbUserSession = messageDebugMenuFragment.A01;
                    if (fbUserSession == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0J(migColorScheme, bqx);
                    C25209BsM c25209BsM = new C25209BsM();
                    c25209BsM.A00 = fbUserSession;
                    c25209BsM.A02 = migColorScheme;
                    c25209BsM.A01 = bqx;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c25209BsM);
                }
                return C0Es.A00;
            case 124:
                return A0Q(obj2, obj, interfaceC09350Kg);
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return A0C(obj2, obj);
            case 126:
                C22412AlC c22412AlC2 = (C22412AlC) obj;
                BT0 bt0 = (BT0) obj2;
                if (bt0.A01) {
                    WriteWithAiDialogFragment writeWithAiDialogFragment = (WriteWithAiDialogFragment) c22412AlC2.A00;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    C50 c50 = writeWithAiDialogFragment.A05;
                    if (c50 == null) {
                        C24750yX.A0O("viewDataBridge");
                        throw C0RU.createAndThrow();
                    }
                    FbUserSession fbUserSession2 = writeWithAiDialogFragment.fbUserSession;
                    String str = bt0.A00;
                    C24750yX.A0G(fbUserSession2, 0);
                    C26175CWb c26175CWb = (C26175CWb) C273418w.A0D(c50.A01);
                    AbstractC26601CgQ.A00(c26175CWb.A00, AbstractC165627oS.A0o(c26175CWb.A01), str, AbstractC22352AkD.A0w(c50, 97));
                }
                return C0Es.A00;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return ((C22412AlC) obj).A0b((C1519078v) obj2, interfaceC09350Kg);
            case 128:
                objA00 = DefaultMutationEngineScheduler.A00((C1519078v) obj2, (DefaultMutationEngineScheduler) ((C22412AlC) obj).A00, interfaceC09350Kg);
                if (objA00 == C0AY.A02) {
                }
                return C0Es.A00;
            case 131:
                return A05(obj2, obj);
            default:
                return A01(i, obj2, obj);
        }
    }

    @NeverInline
    public static InterfaceC17470kT A0a(C22412AlC c22412AlC, Object obj) {
        C0AX.A01(obj);
        return (InterfaceC17470kT) c22412AlC.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0b(C1519078v c1519078v, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(43, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 43);
            }
        }
        Object obj = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                DefaultMutationEngineScheduler defaultMutationEngineScheduler = (DefaultMutationEngineScheduler) this.A00;
                c29006DkwA00.A00 = 1;
                if (DefaultMutationEngineScheduler.A00(c1519078v, defaultMutationEngineScheduler, c29006DkwA00) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
        } catch (Exception e) {
            C18960nH.A0H(AbstractC93724aA.A00(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT), AbstractC93724aA.A00(654), e);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0c(List list, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        C22412AlC c22412AlC;
        if (C22451Alr.A01(18, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 18);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C23142Axt c23142Axt = (C23142Axt) this.A00;
            if (c23142Axt.A09.getValue() instanceof BVF) {
                C0WC c0wc = c23142Axt.A07;
                C24750yX.A0G(list, 1);
                BVF bvf = new BVF();
                bvf.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22451AlrA00.A01 = this;
                c22451AlrA00.A00 = 1;
                if (c0wc.emit(bvf, c22451AlrA00) == c0ay) {
                    return c0ay;
                }
                c22412AlC = this;
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        c22412AlC = (C22412AlC) c22451AlrA00.A01;
        C0AX.A01(obj);
        ((C23142Axt) c22412AlC.A00).A06.DG3(C28091DLl.A00);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0d(InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        C22412AlC c22412AlC;
        if (C22451Alr.A01(6, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 6);
            }
        }
        Object obj = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c22451AlrA00.A01 = this;
            c22451AlrA00.A00 = 1;
            if (AbstractC43451vZ.A01(c22451AlrA00, 20000L) == c0ay) {
                return c0ay;
            }
            c22412AlC = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            c22412AlC = (C22412AlC) c22451AlrA00.A01;
            C0AX.A01(obj);
        }
        TheOneStickerFetcher theOneStickerFetcher = (TheOneStickerFetcher) c22412AlC.A00;
        if (theOneStickerFetcher.A0A && !theOneStickerFetcher.A08.get()) {
            c22451AlrA00.A01 = null;
            c22451AlrA00.A00 = 2;
            if (theOneStickerFetcher.Cly(c22451AlrA00, false) == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A0e(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C22613AoX c22613AoXA00;
        C23151Ay3 c23151Ay3;
        C22412AlC c22412AlC;
        String str;
        C0WC c0wc;
        int i;
        boolean z2;
        BVD bvd;
        if (C22613AoX.A03(44, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i2 = c22613AoXA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 44);
            }
        }
        Object objA01 = c22613AoXA00.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c22613AoXA00.A00;
        if (i3 == 0) {
            C0AX.A01(objA01);
            c23151Ay3 = (C23151Ay3) this.A00;
            if (c23151Ay3.A06.getValue() instanceof BVD) {
                if (z) {
                    C23151Ay3.A00(c23151Ay3);
                } else if (c23151Ay3.A07) {
                    c22412AlC = this;
                } else {
                    ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = c23151Ay3.A01;
                    C22613AoX.A01(this, c23151Ay3, c22613AoXA00, 1);
                    objA01 = C29054DmG.A01((CuckooApiManager) C273418w.A0D(thirdPartyAppsSettingsRepository.A03), c22613AoXA00, AbstractC22353AkE.A14(), 7);
                    if (objA01 == c0ay) {
                        return c0ay;
                    }
                    c22412AlC = this;
                    c23151Ay3.A00 = AnonymousClass001.A01(objA01);
                    ((C23151Ay3) c22412AlC.A00).A07 = true;
                }
            }
            return C0Es.A00;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            }
            c22412AlC = (C22412AlC) c22613AoXA00.A01;
            C0AX.A01(objA01);
            str = (String) objA01;
            C23151Ay3 c23151Ay32 = (C23151Ay3) c22412AlC.A00;
            c0wc = c23151Ay32.A04;
            i = c23151Ay32.A00;
            if (i != 0 || i == 4 || str == null) {
                z2 = true;
                bvd = new BVD(CJN.A03, str, 0, false, false, z2);
                c22613AoXA00.A01 = null;
                c22613AoXA00.A00 = 3;
                if (c0wc.emit(bvd, c22613AoXA00) == c0ay) {
                    return c0ay;
                }
            } else {
                z2 = false;
                if (str.length() == 0) {
                }
                bvd = new BVD(CJN.A03, str, 0, false, false, z2);
                c22613AoXA00.A01 = null;
                c22613AoXA00.A00 = 3;
                if (c0wc.emit(bvd, c22613AoXA00) == c0ay) {
                }
            }
            return C0Es.A00;
        }
        c23151Ay3 = (C23151Ay3) c22613AoXA00.A02;
        c22412AlC = (C22412AlC) c22613AoXA00.A01;
        C0AX.A01(objA01);
        c23151Ay3.A00 = AnonymousClass001.A01(objA01);
        ((C23151Ay3) c22412AlC.A00).A07 = true;
        C23151Ay3 c23151Ay33 = (C23151Ay3) c22412AlC.A00;
        if (c23151Ay33.A00 >= 0) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = c23151Ay33.A01;
            C22613AoX.A01(c22412AlC, null, c22613AoXA00, 2);
            objA01 = thirdPartyAppsSettingsRepository2.A07(c22613AoXA00);
            if (objA01 == c0ay) {
                return c0ay;
            }
            str = (String) objA01;
            C23151Ay3 c23151Ay322 = (C23151Ay3) c22412AlC.A00;
            c0wc = c23151Ay322.A04;
            i = c23151Ay322.A00;
            if (i != 0) {
                z2 = true;
                bvd = new BVD(CJN.A03, str, 0, false, false, z2);
                c22613AoXA00.A01 = null;
                c22613AoXA00.A00 = 3;
                if (c0wc.emit(bvd, c22613AoXA00) == c0ay) {
                }
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x0063, code lost:
    
        if (p000X.AbstractC18130li.A0Q((java.lang.String) r13) == false) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x011b, code lost:
    
        if ((r13 instanceof p000X.C26208CYp) != false) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x011d, code lost:
    
        r4.A00 = r5;
        r0 = r1.emit(r13, r4);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:284:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x01f2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0224 A[PHI: r2
      0x0224: PHI (r2v43 java.lang.Object) = 
      (r2v18 java.lang.Object)
      (r2v27 java.lang.Object)
      (r2v31 java.lang.Object)
      (r2v35 java.lang.Object)
      (r2v44 java.lang.Object)
     binds: [B:384:0x021d, B:333:0x0144, B:319:0x0109, B:361:0x01d1, B:281:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x024c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0481  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        Object value;
        E6D e6d;
        InterfaceC60216UDy interfaceC60216UDy;
        int i;
        String str;
        int i2;
        boolean z;
        Object value2;
        E6D e6d2;
        String str2;
        C43961wV c43961wV;
        MetaAiDigestComposerLayout metaAiDigestComposerLayout;
        C33881cw c33881cw;
        boolean zA1U;
        EBH ebh;
        String str3;
        C0K4 c0k4;
        C0K4 c0k42;
        long j;
        C0K4 c0k43;
        DAV dav;
        Long lA0l;
        C22460Am0 c22460Am0;
        Object obj2;
        C0AY c0ay;
        int i3;
        InterfaceC17470kT interfaceC17470kTA0a;
        Object objValueOf;
        C22460Am0 c22460Am02;
        C0AY c0ay2;
        Object objA0p;
        C22613AoX c22613AoXA00;
        int i4;
        InterfaceC17470kT interfaceC17470kTA0a2;
        C22460Am0 c22460Am03;
        InterfaceC17470kT interfaceC17470kT;
        Object objEmit;
        C22451Alr c22451Alr;
        int i5 = this.f891$t;
        switch (i5) {
            case 0:
                Object objCuo = ((InterfaceC89424Fb) this.A00).Cuo(obj, interfaceC09350Kg);
                if (objCuo == C0AY.A02) {
                    return objCuo;
                }
                return C0Es.A00;
            case 1:
            case 2:
                ((MutableState) this.A00).D60(obj);
                return C0Es.A00;
            case 3:
                return A0Y(this, obj, interfaceC09350Kg);
            case 4:
                if (C22460Am0.A02(19, interfaceC09350Kg)) {
                    return A02(this, obj, interfaceC09350Kg);
                }
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 19);
                obj2 = c22460Am0.A02;
                c0ay = C0AY.A02;
                int i6 = c22460Am0.A00;
                i3 = 1;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj2);
                    return C0Es.A00;
                }
                if (obj2 instanceof C0AK) {
                    C0AX.A01(obj2);
                }
                interfaceC17470kTA0a = (InterfaceC17470kT) this.A00;
                C141366jS c141366jS = ((C141296jK) obj).A00;
                if (c141366jS != null) {
                    boolean z2 = c141366jS.A04 != null;
                    objValueOf = Boolean.valueOf(z2);
                    c22460Am0.A00 = i3;
                    if (interfaceC17470kTA0a.emit(objValueOf, c22460Am0) == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            case 5:
                if (C22460Am0.A02(20, interfaceC09350Kg)) {
                    C22460Am0 c22460Am04 = (C22460Am0) interfaceC09350Kg;
                    int i7 = c22460Am04.A00;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c22460Am04.A00 = i7 - Integer.MIN_VALUE;
                        c22460Am02 = c22460Am04;
                    } else {
                        c22460Am02 = new C22460Am0(this, interfaceC09350Kg, 20);
                    }
                    obj2 = c22460Am02.A02;
                    c0ay2 = C0AY.A02;
                    int i8 = c22460Am02.A00;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT2 = (InterfaceC17470kT) this.A00;
                        C7N3 c7n3 = (C7N3) obj;
                        if (c7n3 instanceof C141296jK) {
                            objA0p = ((C141296jK) c7n3).A00;
                        } else {
                            if (!C24750yX.areEqual(c7n3, C141286jJ.A00)) {
                                throw C18N.A16();
                            }
                            objA0p = null;
                        }
                        c22460Am02.A00 = 1;
                        interfaceC17470kT = interfaceC17470kT2;
                        c22460Am03 = c22460Am02;
                        objEmit = interfaceC17470kT.emit(objA0p, c22460Am03);
                        if (objEmit == c0ay2) {
                            return c0ay2;
                        }
                    }
                }
                return C0Es.A00;
            case 6:
                ((C22627Aop) this.A00).A08.set(null);
                return C0Es.A00;
            case 7:
                return A0K(this, obj);
            case 8:
                ((AbstractC25831CFz) this.A00).A1d();
                return C0Es.A00;
            case 9:
                return A0I(this, obj);
            case 10:
                E6C e6c = (E6C) obj;
                B6C b6c = (B6C) this.A00;
                View view = b6c.mView;
                if (view != null) {
                    view.post(new RunnableC28697DfK(b6c, e6c));
                }
                return C0Es.A00;
            case 11:
                while (!AbstractC22355AkG.A1a(obj, ((C23143Axu) this.A00).A0D)) {
                }
                return C0Es.A00;
            case 12:
                return A0X(this, obj, interfaceC09350Kg);
            case 13:
            case 14:
                ((C23156Ay8) this.A00).A0F.D60(obj);
                return C0Es.A00;
            case 15:
                return A0W(this, obj, interfaceC09350Kg);
            case 16:
                return A0M(this, obj);
            case 17:
                if (C22460Am0.A02(39, interfaceC09350Kg)) {
                    c22460Am0 = (C22460Am0) interfaceC09350Kg;
                    int i9 = c22460Am0.A00;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c22460Am0.A00 = i9 - Integer.MIN_VALUE;
                    } else {
                        c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 39);
                    }
                    obj2 = c22460Am0.A02;
                    c0ay = C0AY.A02;
                    int i10 = c22460Am0.A00;
                    i3 = 1;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    } else {
                        interfaceC17470kTA0a = A0a(this, obj2);
                        objValueOf = ((BQS) obj).A00;
                        c22460Am0.A00 = i3;
                        if (interfaceC17470kTA0a.emit(objValueOf, c22460Am0) == c0ay) {
                        }
                    }
                }
                return C0Es.A00;
            case 18:
                return A0H(this, obj);
            case 19:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModel = (AiBotImmersivePreviewTabViewModel) this.A00;
                C0WC c0wc = aiBotImmersivePreviewTabViewModel.A0C;
                do {
                    value = c0wc.getValue();
                    BST bst = (BST) value;
                    e6d = bst.A02;
                    interfaceC60216UDy = bst.A04;
                    i = bst.A00;
                    str = bst.A03;
                    i2 = bst.A01;
                    z = bst.A06;
                    C24750yX.A0I(e6d, interfaceC60216UDy);
                } while (!c0wc.AH4(value, new BST(e6d, str, interfaceC60216UDy, i, i2, zA1U2, z)));
                ((C27512CwT) C273418w.A0D(aiBotImmersivePreviewTabViewModel.A04)).A00(zA1U2);
                return C0Es.A00;
            case 20:
                BTP btp = (BTP) obj;
                AiBotImmersiveRepository aiBotImmersiveRepository = (AiBotImmersiveRepository) this.A00;
                List listA01 = AiBotImmersiveRepository.A01(aiBotImmersiveRepository, (List) btp.A00);
                aiBotImmersiveRepository.A04.A02(listA01);
                C0WC c0wc2 = aiBotImmersiveRepository.A0B;
                do {
                    value2 = c0wc2.getValue();
                    e6d2 = (E6D) btp.A01;
                    str2 = btp.A02;
                    C24750yX.A0I(e6d2, listA01);
                } while (!c0wc2.AH4(value2, new BTP(e6d2, str2, listA01)));
                return C0Es.A00;
            case 21:
                return A0U(this, obj, interfaceC09350Kg);
            case 22:
                return A0V(this, obj, interfaceC09350Kg);
            case 23:
                return A0G(this, obj);
            case 24:
                AbstractC22352AkD.A1P(obj);
                B3Z b3z = (B3Z) this.A00;
                C43961wV c43961wV2 = b3z.A00;
                if (c43961wV2 != null && c43961wV2.A06() && (c43961wV = b3z.A00) != null && (metaAiDigestComposerLayout = (MetaAiDigestComposerLayout) c43961wV.A01()) != null) {
                    metaAiDigestComposerLayout.A03();
                }
                return C0Es.A00;
            case 25:
                return A0L(this, obj);
            case 26:
                BTG btg = (BTG) obj;
                MemuSettingFragment memuSettingFragment = (MemuSettingFragment) this.A00;
                boolean z3 = memuSettingFragment.A03;
                boolean z4 = btg.A02;
                if (z3 != z4 || memuSettingFragment.A04 != btg.A01 || memuSettingFragment.A05 != btg.A03) {
                    memuSettingFragment.A03 = z4;
                    memuSettingFragment.A04 = btg.A01;
                    memuSettingFragment.A05 = btg.A03;
                    AnonymousClass001.A09().post(new RunnableC28576Dd4(memuSettingFragment));
                }
                return C0Es.A00;
            case 27:
                if (!(obj instanceof D58)) {
                    if (!(obj instanceof C23891BPs)) {
                        throw C18N.A16();
                    }
                    MemuSettingFragment memuSettingFragment2 = (MemuSettingFragment) this.A00;
                    if (memuSettingFragment2.getContext() != null) {
                        C24750yX.A0G(memuSettingFragment2.A07.getValue(), 1);
                        AbstractC272018e.A05(115286);
                        throw new UnsupportedOperationException(AbstractC36434HSp.A00(34));
                    }
                }
                ((C23098Ax4) ((MemuSettingFragment) this.A00).A09.getValue()).A05.D60(D58.A00);
                return C0Es.A00;
            case 28:
                return A0J(this, obj);
            case 29:
                C43021uj.A01((C43021uj) this.A00);
                return C0Es.A00;
            case 30:
            case 31:
                C23332B4b.A03((C23332B4b) this.A00);
                return C0Es.A00;
            case 32:
                c33881cw = ((DQS) this.A00).A00;
                if (c33881cw != null) {
                    c33881cw.A00();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                zA1U = AnonymousClass001.A1U(obj);
                C28358DWb c28358DWb = (C28358DWb) this.A00;
                int i11 = C28358DWb.A0c;
                ebh = c28358DWb.A0J;
                AiVoiceUpdateMicIconEvent aiVoiceUpdateMicIconEvent = new AiVoiceUpdateMicIconEvent();
                aiVoiceUpdateMicIconEvent.A00 = zA1U;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ebh.ARc(aiVoiceUpdateMicIconEvent);
                return C0Es.A00;
            case 34:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                C28358DWb c28358DWb2 = (C28358DWb) this.A00;
                int i12 = C28358DWb.A0c;
                DAV davA0d = AbstractC22356AkH.A0d(c28358DWb2);
                BRL brl = davA0d.A00;
                BRL brlA00 = DAV.A00(brl, brl.A05, brl.A07, brl.A03, zA1U3);
                davA0d.A00 = brlA00;
                C61Y c61y = davA0d.A01;
                if (c61y != null) {
                    c61y.A00(brlA00);
                }
                c28358DWb2.A0U = zA1U3;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return A0F(this, obj);
            case 36:
                str3 = (String) obj;
                C28358DWb c28358DWb3 = (C28358DWb) this.A00;
                int i13 = C28358DWb.A0c;
                c0k4 = c28358DWb3.A0O;
                ((DAV) c0k4.getValue()).A06(str3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C4CT c4ct = (C4CT) obj;
                if (c4ct instanceof C43301vK) {
                    j = ((C43301vK) c4ct).A00;
                    if (j != -1) {
                        C28358DWb c28358DWb4 = (C28358DWb) this.A00;
                        int i14 = C28358DWb.A0c;
                        c0k43 = c28358DWb4.A0O;
                        dav = (DAV) c0k43.getValue();
                        lA0l = AbstractC22352AkD.A0l(j + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                        dav.A05(lA0l);
                        return C0Es.A00;
                    }
                }
                C28358DWb c28358DWb5 = (C28358DWb) this.A00;
                int i15 = C28358DWb.A0c;
                c0k42 = c28358DWb5.A0O;
                dav = (DAV) c0k42.getValue();
                lA0l = null;
                dav.A05(lA0l);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                str3 = (String) obj;
                DWZ dwz = (DWZ) this.A00;
                int i16 = DWZ.A0Z;
                c0k4 = dwz.A0O;
                ((DAV) c0k4.getValue()).A06(str3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C4CT c4ct2 = (C4CT) obj;
                if (c4ct2 instanceof C43301vK) {
                    j = ((C43301vK) c4ct2).A00;
                    if (j != -1) {
                        DWZ dwz2 = (DWZ) this.A00;
                        int i17 = DWZ.A0Z;
                        c0k43 = dwz2.A0O;
                        dav = (DAV) c0k43.getValue();
                        lA0l = AbstractC22352AkD.A0l(j + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                        dav.A05(lA0l);
                        return C0Es.A00;
                    }
                }
                DWZ dwz3 = (DWZ) this.A00;
                int i18 = DWZ.A0Z;
                c0k42 = dwz3.A0O;
                dav = (DAV) c0k42.getValue();
                lA0l = null;
                dav.A05(lA0l);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                zA1U = AnonymousClass001.A1U(obj);
                C28357DWa c28357DWa = (C28357DWa) this.A00;
                int i19 = C28357DWa.A0a;
                ebh = c28357DWa.A0I;
                AiVoiceUpdateMicIconEvent aiVoiceUpdateMicIconEvent2 = new AiVoiceUpdateMicIconEvent();
                aiVoiceUpdateMicIconEvent2.A00 = zA1U;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ebh.ARc(aiVoiceUpdateMicIconEvent2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                boolean zA1U4 = AnonymousClass001.A1U(obj);
                C28357DWa c28357DWa2 = (C28357DWa) this.A00;
                int i20 = C28357DWa.A0a;
                DAV dav2 = (DAV) c28357DWa2.A0M.getValue();
                BRL brl2 = dav2.A00;
                BRL brlA002 = DAV.A00(brl2, brl2.A05, brl2.A07, brl2.A03, zA1U4);
                dav2.A00 = brlA002;
                C61Y c61y2 = dav2.A01;
                if (c61y2 != null) {
                    c61y2.A00(brlA002);
                }
                c28357DWa2.A0S = zA1U4;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                boolean zA1R = AbstractC93754aD.A1R(D1J.A01(((C22606AoP) obj).A08) ? 1 : 0);
                C28357DWa c28357DWa3 = (C28357DWa) this.A00;
                int i21 = C28357DWa.A0a;
                DAV dav3 = (DAV) c28357DWa3.A0M.getValue();
                BRL brl3 = dav3.A00;
                BRL brlA003 = DAV.A00(brl3, brl3.A05, brl3.A07, zA1R, brl3.A04);
                dav3.A00 = brlA003;
                C61Y c61y3 = dav3.A01;
                if (c61y3 != null) {
                    c61y3.A00(brlA003);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                str3 = (String) obj;
                C28357DWa c28357DWa4 = (C28357DWa) this.A00;
                int i22 = C28357DWa.A0a;
                c0k4 = c28357DWa4.A0M;
                ((DAV) c0k4.getValue()).A06(str3);
                return C0Es.A00;
            case 44:
                C4CT c4ct3 = (C4CT) obj;
                if (c4ct3 instanceof C43301vK) {
                    j = ((C43301vK) c4ct3).A00;
                    if (j != -1) {
                        C28357DWa c28357DWa5 = (C28357DWa) this.A00;
                        int i23 = C28357DWa.A0a;
                        c0k43 = c28357DWa5.A0M;
                        dav = (DAV) c0k43.getValue();
                        lA0l = AbstractC22352AkD.A0l(j + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                        dav.A05(lA0l);
                        return C0Es.A00;
                    }
                }
                C28357DWa c28357DWa6 = (C28357DWa) this.A00;
                int i24 = C28357DWa.A0a;
                c0k42 = c28357DWa6.A0M;
                dav = (DAV) c0k42.getValue();
                lA0l = null;
                dav.A05(lA0l);
                return C0Es.A00;
            case 45:
                C0MK c0mk = (C0MK) obj;
                BQM bqm = (BQM) c0mk.first;
                List list = (List) c0mk.second;
                CQB cqb = (CQB) c0mk.third;
                C74 c74 = (C74) this.A00;
                LithoView lithoView = ((AbstractC25831CFz) c74).A01;
                if (lithoView != null) {
                    C74.A01(lithoView, bqm, c74, cqb, list);
                }
                return C0Es.A00;
            case 46:
                C73 c73 = (C73) this.A00;
                LithoView lithoView2 = ((AbstractC25831CFz) c73).A01;
                if (lithoView2 != null) {
                    C73.A01(lithoView2, c73);
                }
                return C0Es.A00;
            case 47:
                c33881cw = ((C82493sB) this.A00).A00;
                if (c33881cw != null) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                B51 b51 = (B51) this.A00;
                b51.A02 = (BT6) obj;
                B51.A02(b51);
                return C0Es.A00;
            case 49:
                return A0E(this, obj);
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                if (C22613AoX.A03(39, interfaceC09350Kg)) {
                    c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
                    int i25 = c22613AoXA00.A00;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        c22613AoXA00.A00 = i25 - Integer.MIN_VALUE;
                    } else {
                        c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 39);
                    }
                    obj2 = c22613AoXA00.A03;
                    c0ay2 = C0AY.A02;
                    int i26 = c22613AoXA00.A00;
                    i4 = 1;
                    if (i26 == 0) {
                        interfaceC17470kTA0a2 = A0a(this, obj2);
                        break;
                    } else {
                        if (i26 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                }
                return C0Es.A00;
            case 51:
                AbstractC22352AkD.A1U(this.A00, obj);
                return C0Es.A00;
            case 52:
                C27560CxZ c27560CxZ = (C27560CxZ) this.A00;
                c27560CxZ.A0A = AbstractC93754aD.A0s(obj);
                c27560CxZ.A08.DJE();
                return C0Es.A00;
            case 53:
                ((C27560CxZ) this.A00).A09 = (Boolean) obj;
                return C0Es.A00;
            case 54:
                if (obj instanceof C141376jT) {
                    CVE cve = (CVE) this.A00;
                    cve.A04 = true;
                    if (cve.A06) {
                        cve.A06 = false;
                        cve.A04 = false;
                        cve.A02.invoke();
                    }
                }
                return C0Es.A00;
            case 55:
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
            case 57:
            case 58:
            case 59:
            case 60:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
            case 69:
            case 70:
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
            case 102:
            case 103:
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
            case 105:
            case 106:
            case 107:
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
            case 109:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            default:
                return A0Z(this, obj, interfaceC09350Kg, i5);
            case 61:
                C124565tk c124565tk = (C124565tk) obj;
                C5t2 c5t2 = (C5t2) this.A00;
                c5t2.A01.set(c124565tk.A01);
                c5t2.A05(new C42271tO(c124565tk.A00, "RED_WITH_TEXT"));
                return C0Es.A00;
            case 62:
                if (C22451Alr.A01(9, interfaceC09350Kg)) {
                    C22451Alr c22451Alr2 = (C22451Alr) interfaceC09350Kg;
                    int i27 = c22451Alr2.A00;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        c22451Alr2.A00 = i27 - Integer.MIN_VALUE;
                        c22451Alr = c22451Alr2;
                    } else {
                        c22451Alr = new C22451Alr(this, interfaceC09350Kg, 9);
                    }
                    obj2 = c22451Alr.A02;
                    c0ay2 = C0AY.A02;
                    int i28 = c22451Alr.A00;
                    if (i28 != 0) {
                        if (i28 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        if (obj2 instanceof C0AK) {
                        }
                    } else {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) this.A00;
                        objA0p = AbstractC12100Xa.A0p((Iterable) obj, 20);
                        c22451Alr.A00 = 1;
                        interfaceC17470kT = interfaceC17470kT3;
                        c22460Am03 = c22451Alr;
                        objEmit = interfaceC17470kT.emit(objA0p, c22460Am03);
                        if (objEmit == c0ay2) {
                        }
                    }
                }
                return C0Es.A00;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                if (C22613AoX.A03(43, interfaceC09350Kg)) {
                    c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
                    int i29 = c22613AoXA00.A00;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        c22613AoXA00.A00 = i29 - Integer.MIN_VALUE;
                    } else {
                        c22613AoXA00 = new C22613AoX(this, interfaceC09350Kg, 43);
                    }
                    obj2 = c22613AoXA00.A03;
                    c0ay2 = C0AY.A02;
                    int i30 = c22613AoXA00.A00;
                    i4 = 1;
                    if (i30 == 0) {
                        if (obj2 instanceof C0AK) {
                            C0AX.A01(obj2);
                        }
                        interfaceC17470kTA0a2 = (InterfaceC17470kT) this.A00;
                        break;
                    } else {
                        if (i30 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj2);
                    }
                }
                return C0Es.A00;
            case 118:
                C30318EHz c30318EHz = (C30318EHz) this.A00;
                c30318EHz.A01 = C17700kr.A00;
                c30318EHz.A05 = false;
                Object objA00 = AbstractC42681u7.A00(interfaceC09350Kg, AbstractC43031uk.A00(), new C22589Ao8(c30318EHz, null, 10));
                if (objA00 == C0AY.A02) {
                    return objA00;
                }
                return C0Es.A00;
            case 119:
                return C0Es.A00;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                C30318EHz c30318EHz2 = (C30318EHz) this.A00;
                c30318EHz2.A01 = (List) obj;
                c30318EHz2.A05 = false;
                Object objA002 = AbstractC42681u7.A00(interfaceC09350Kg, AbstractC43031uk.A00(), new C22589Ao8(c30318EHz2, null, 10));
                if (objA002 == C0AY.A02) {
                    return objA002;
                }
                return C0Es.A00;
        }
    }
}

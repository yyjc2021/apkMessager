package p000X;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.components.enhancedcreation.UgcEnhancedCreationPersonalityBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Dmc */
/* loaded from: classes6.dex */
public final class C29067Dmc extends C0L1 implements Function2 {

    /* renamed from: $t */
    public final int f1482$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C29067Dmc(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f1482$t = i;
        switch (i) {
            case 0:
                cls = B5B.class;
                str = "updateCrossAppDiscoverability(Lcom/crossapp/graphql/facebook/enums/GraphQLXFBGenAIPersonaApps;Z)V";
                i2 = 0;
                i3 = 2;
                str2 = "updateCrossAppDiscoverability";
                break;
            case 1:
                cls = UgcEnhancedCreationPersonalityBottomSheetFragment.class;
                str = "onDoneButtonClicked(Ljava/lang/String;Lcom/facebook/messaging/aibot/botpicker/ugcbot/creation/uistate/PersonalityPillType;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onDoneButtonClicked";
                break;
            case 2:
                cls = C23143Axu.class;
                str = "onBannerClick(Ljava/lang/String;Landroid/content/Context;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onBannerClick";
                break;
            case 3:
                cls = B3Z.class;
                str = "handlePromptClick(Ljava/lang/String;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handlePromptClick";
                break;
            case 4:
                cls = D8X.class;
                str = "onFramePlayed(Lcom/facebook/messaging/composer/mediaclips/avataraudiomessages/components/avatarplayback/AnimationType;I)V";
                i2 = 0;
                i3 = 2;
                str2 = "onFramePlayed";
                break;
            case 5:
                cls = C08560Fw.class;
                str = "mapPage$lambda$0$suspendConversion0(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 2;
                str2 = "suspendConversion0";
                break;
            case 6:
                cls = C27554CxP.class;
                str = "handleMinosRequestSuccess(Lcom/facebook/graphql/query/interfaces/IGraphQLResult;Ljava/util/Map;)V";
                i2 = 0;
                i3 = 2;
                str2 = "handleMinosRequestSuccess";
                break;
            case 7:
                cls = C25175Brg.class;
                str = "onItemFeedbackMenuClickCallback(II)Z";
                i2 = 0;
                i3 = 2;
                str2 = "onItemFeedbackMenuClickCallback";
                break;
            case 8:
                cls = C23083Awo.class;
                str = "markQuickSnapSeenSoft(Ljava/lang/String;Ljava/lang/String;)V";
                i2 = 0;
                i3 = 2;
                str2 = "markQuickSnapSeenSoft";
                break;
            case 9:
                cls = CYZ.class;
                str = "onUpdateReactionSuccess(Ljava/lang/String;Lcom/facebook/xapp/messaging/publicchats/prompt/model/PromptResponseReaction;)V";
                i2 = 0;
                i3 = 2;
                str2 = "onUpdateReactionSuccess";
                break;
            case 10:
                cls = C08560Fw.class;
                str = "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;";
                i2 = 0;
                i3 = 2;
                str2 = "suspendConversion0";
                break;
            default:
                cls = C23154Ay6.class;
                str = "showSearchLinkSources(Ljava/lang/String;Ljava/util/List;)V";
                i2 = 0;
                i3 = 2;
                str2 = "showSearchLinkSources";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:278:0x02fa  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C22454Alu c22454Alu;
        Object value;
        String str;
        C62112rg c62112rgA02;
        CSM csm;
        C6F9 c6f9;
        List listA0m;
        CKA cka;
        HT4 ht4A0J;
        String strA0t;
        switch (this.f1482$t) {
            case 0:
                boolean zA1a = AbstractC22360AkL.A1a(obj2, obj);
                C0WC c0wc = AbstractC22353AkE.A0Z(((B5B) this.receiver).A08).A0G;
                C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc);
                if (c22456AlwA0Y != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
                    ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu.A02);
                    if (!arrayListA0r.isEmpty()) {
                        Iterator it = arrayListA0r.iterator();
                        int i = 0;
                        while (true) {
                            if (it.hasNext()) {
                                int i2 = i + 1;
                                C23949BSm c23949BSm = (C23949BSm) it.next();
                                CME cme = (CME) c23949BSm.A00;
                                if (cme != obj) {
                                    i = i2;
                                } else if (c23949BSm.A03 != zA1a) {
                                    arrayListA0r.set(i, new C23949BSm(cme, c23949BSm.A01, c23949BSm.A02, zA1a));
                                }
                            }
                        }
                        C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, arrayListA0r, null, null, null, null, 507);
                        do {
                            value = c0wc.getValue();
                        } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
                    }
                }
                break;
            case 1:
                String str2 = (String) obj;
                EnumC25886CIg enumC25886CIg = (EnumC25886CIg) obj2;
                C24750yX.A0I(str2, enumC25886CIg);
                UgcEnhancedCreationPersonalityBottomSheetFragment ugcEnhancedCreationPersonalityBottomSheetFragment = (UgcEnhancedCreationPersonalityBottomSheetFragment) this.receiver;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                AbstractC27651CzM abstractC27651CzM = ugcEnhancedCreationPersonalityBottomSheetFragment.A02;
                if (abstractC27651CzM != null) {
                    C0C c0c = (C0C) abstractC27651CzM;
                    String strA01 = C0C.A01(c0c);
                    EnumC25886CIg enumC25886CIg2 = EnumC25886CIg.A02;
                    DA3 da3A0X = AbstractC22358AkJ.A0X(c0c.A06);
                    C2ON c2on = c0c.A02;
                    AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                    if (enumC25886CIg == enumC25886CIg2) {
                        str = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
                        c62112rgA02 = DA3.A02(da3A0X);
                        if (c62112rgA02.isSampled()) {
                            AbstractC22361AkM.A15(c2on, c62112rgA02, "enhanced_creation_personality_screen_new_role_added", str);
                            AbstractC22362AkN.A1J(c62112rgA02, "flow_type", strA01, C18N.A17("role", str2));
                            c62112rgA02.A7f("canonical_nav_chain", AbstractC55752eO.A00);
                            c62112rgA02.Beo();
                        }
                        if (aiBotCreationViewModel != null) {
                            aiBotCreationViewModel.A0M(enumC25886CIg, str2);
                        }
                    } else {
                        str = aiBotCreationViewModel != null ? aiBotCreationViewModel.A0B : null;
                        c62112rgA02 = DA3.A02(da3A0X);
                        if (c62112rgA02.isSampled()) {
                            AbstractC22361AkM.A15(c2on, c62112rgA02, "enhanced_creation_personality_screen_new_trait_added", str);
                            AbstractC22362AkN.A1J(c62112rgA02, "flow_type", strA01, C18N.A17("trait", str2));
                            c62112rgA02.A7f("canonical_nav_chain", AbstractC55752eO.A00);
                            c62112rgA02.Beo();
                        }
                        if (aiBotCreationViewModel != null) {
                        }
                    }
                }
                ugcEnhancedCreationPersonalityBottomSheetFragment.A0z();
                break;
            case 2:
                String str3 = (String) obj;
                Context contextA0C = AbstractC165647oU.A0C(obj2);
                C23143Axu c23143Axu = (C23143Axu) this.receiver;
                if (str3 != null && str3.length() != 0) {
                    try {
                        Uri uriA04 = C0C4.A04(str3);
                        if (uriA04 != null) {
                            ((C140926iV) C272118f.A01(100027)).A0L(contextA0C, uriA04, c23143Axu.A03, EnumC93794aH.A05);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                return C0Es.A00;
            case 3:
                String str4 = (String) obj;
                String str5 = (String) obj2;
                C24750yX.A0I(str4, str5);
                Fragment fragment = (Fragment) this.receiver;
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G != null) {
                    AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
                    c22367AkTA0G.A0E(fragment.requireContext(), fragment.getParentFragmentManager(), new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, 4, str4, null, null, str5, null, PiB.A0B.toString(), null, null, null, null, null, null, null, null, null, null, null), EnumC28021Bz.A1W.toString(), false);
                    break;
                }
                break;
            case 4:
                int iA06 = AbstractC22360AkL.A06(obj2, obj);
                D8X d8x = (D8X) this.receiver;
                C27380Ctw c27380Ctw = d8x.A04;
                synchronized (c27380Ctw.A08) {
                    if (c27380Ctw.A0B) {
                        if (obj == CLE.A03) {
                            c27380Ctw.A00 = iA06;
                            if (iA06 == 0) {
                                d8x.A0A = !d8x.A0A;
                            }
                            if (c27380Ctw.A0G || iA06 % 12 < 3) {
                                d8x.A09 = c27380Ctw.A0E;
                            }
                        }
                        break;
                    } else {
                        if (iA06 == 0 && ((!c27380Ctw.A0C || obj != CLE.A02) && c27380Ctw.A0F && (csm = (CSM) c27380Ctw.A09.get(obj)) != null && (c6f9 = csm.A01) != null)) {
                            c6f9.stop();
                        }
                        d8x.A09 = c27380Ctw.A0E;
                    }
                    D8X.A01(d8x);
                }
                break;
            case 5:
                return ((Function1) this.receiver).invoke(obj);
            case 6:
                InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
                Map map = (Map) obj2;
                C24750yX.A0I(interfaceC50532OXf, map);
                C27554CxP c27554CxP = (C27554CxP) this.receiver;
                C27591CyC c27591CyC = c27554CxP.A07;
                C273418w.A0C(c27591CyC.A01).markerPoint(976894884, "receive_success_graphql_response");
                HT4 ht4A0I = AbstractC22352AkD.A0I(interfaceC50532OXf);
                if (ht4A0I != null && (ht4A0J = C18N.A0J(ht4A0I, C23661BGw.class, -1199155879, -404784723)) != null) {
                    ImmutableList immutableListA0c = ht4A0J.A0c(1963910336, C23660BGv.class, -452252625);
                    ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    C4GG c4ggA0e = C18N.A0e(immutableListA0c);
                    while (c4ggA0e.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                        if (ht4A0V.hasFieldValue(1225285606) && ht4A0V.getBooleanValue(1225285606)) {
                            C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "minos_verification_error", 4);
                            C273418w.A0C(c27591CyC.A01).markerEnd(976894884, (short) 48);
                            cka = CKA.A05;
                            c27554CxP.A01(cka, CJ0.A02);
                            break;
                        } else {
                            String strA0t2 = ht4A0V.A0t(1091001769);
                            if (strA0t2 != null && strA0t2.length() != 0 && (strA0t = ht4A0V.A0t(2125261496)) != null && strA0t.length() != 0) {
                                Object obj3 = map.get(ht4A0V.A0t(1091001769));
                                byte[] bArrDecode = Base64.decode(ht4A0V.A0t(2125261496), 0);
                                String strA0t3 = ht4A0V.A0t(1091001769);
                                if (obj3 != null && bArrDecode != null && strA0t3 != null) {
                                    C18N.A1R(arrayListA0y, Long.parseLong(strA0t3));
                                    arrayListA0t.add(bArrDecode);
                                    arrayListA0t2.add(obj3);
                                }
                            }
                        }
                    }
                    Set setKeySet = map.keySet();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    for (Object obj4 : setKeySet) {
                        if (!arrayListA0y.contains(C18O.A0c((String) obj4))) {
                            arrayListA0t3.add(obj4);
                        }
                    }
                    boolean zIsEmpty = arrayListA0t3.isEmpty();
                    listA0m = arrayListA0t3;
                    if (zIsEmpty) {
                        C273418w.A0D(c27554CxP.A03);
                        C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "audience_type", "PUBLIC");
                        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c27554CxP.A05);
                        Object objA07 = C18N.A1V(C1DO.A0A, C1CO.A08(), 36324123266143436L) ? C24750yX.A07("cloudflare") : C17700kr.A00;
                        boolean zA1W = C18O.A1W(((C02S) C273418w.A0D(c27554CxP.A03)).A01, C02Q.PUBLIC);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DTN(0, mailboxFeatureA0Z, mailboxFutureImplA04, arrayListA0y, arrayListA0t, arrayListA0t2, objA07, zA1W), false);
                        C22388Ako.A04(mailboxFutureImplA04, c27554CxP, 99);
                        break;
                    }
                } else {
                    listA0m = AbstractC12100Xa.A0m(map.keySet());
                }
                C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "minos_verification_error", 2);
                C273418w.A0C(c27591CyC.A01).markerAnnotate(976894884, "graphql_response_missing_accounts", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listA0m, null));
                C273418w.A0C(c27591CyC.A01).markerEnd(976894884, (short) 3);
                cka = CKA.A03;
                c27554CxP.A01(cka, CJ0.A02);
                break;
            case 7:
                return Boolean.valueOf(((C25175Brg) this.receiver).A04.A02(Integer.valueOf(AnonymousClass001.A01(obj2)), AnonymousClass001.A01(obj)));
            case 8:
                String str6 = (String) obj;
                String str7 = (String) obj2;
                C24750yX.A0I(str6, str7);
                ViewModel viewModel = (ViewModel) this.receiver;
                AbstractC42681u7.A02(null, null, new C29022Dlk(viewModel, str7, str6, (InterfaceC09350Kg) null, 8), ViewModelKt.getViewModelScope(viewModel), 3);
                break;
            case 9:
                C24750yX.A0I(obj, obj2);
                CYZ cyz = (CYZ) this.receiver;
                MutableLiveData mutableLiveData = cyz.A02;
                Map mapA0w = (Map) mutableLiveData.getValue();
                if (mapA0w == null) {
                    mapA0w = AnonymousClass001.A0w();
                }
                HashMap map2 = new HashMap(mapA0w);
                map2.put(obj, obj2);
                AbstractC22360AkL.A13(mutableLiveData, cyz.A03, map2);
                break;
            case 10:
                AbstractC22352AkD.A1V(this.receiver, obj);
                break;
            default:
                String strA0v = AbstractC22356AkH.A0v(obj);
                ViewModel viewModel2 = (ViewModel) this.receiver;
                long j = C23154Ay6.A0k;
                C4D0 viewModelScope = ViewModelKt.getViewModelScope(viewModel2);
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, AbstractC42631u1.A00, C29053DmF.A01(viewModel2, obj2, strA0v, null, 45), viewModelScope, 2);
                break;
        }
        return C0Es.A00;
    }
}

package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.channels.pause.model.PausedReasonEnum;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTopic;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.plugins.channellist.threaditemcta.CommunityChannelThreadItemCTA;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychats.suggestedcommunitychatsheaderviewbinder.SuggestedCommunityChatsHeaderViewBinderImplementation;
import com.facebook.messaging.communitymessaging.threadfull.bottomsheet.CommunityMessagingThreadFullBottomSheetFragment;
import com.facebook.messaging.communitymessaging.threadfull.model.CommunityMessagingThreadFullData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Al8 */
/* loaded from: classes6.dex */
public final class C22408Al8 extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f887$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22408Al8(int i, Object obj, Object obj2) {
        super(0);
        this.f887$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static Object A00(C22408Al8 c22408Al8) {
        boolean z;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxFutureImpl mailboxFutureImplA06;
        int i;
        Object c5Qk;
        CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = (CommunityMessagingInviteLinkJoinBottomSheetFragment) c22408Al8.A01;
        CHG chg = MigBottomSheetDialogFragment.A00;
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
        if (communityMessagingInviteLinkData == null) {
            C24750yX.A0O("inviteLinkData");
            throw C0RU.createAndThrow();
        }
        FLX flx = communityMessagingInviteLinkData.A03;
        FLX flx2 = FLX.A02;
        C26189CXi c26189CXi = (C26189CXi) c22408Al8.A00;
        if (flx == flx2) {
            C22592AoB c22592AoBA00 = C22592AoB.A00(communityMessagingInviteLinkJoinBottomSheetFragment, 16);
            Long l = communityMessagingInviteLinkData.A0A;
            if (l != null) {
                C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A04(c26189CXi.A00, c26189CXi.A03, 65699);
                long jLongValue = l.longValue();
                c5Qk = c52742Wq.A02(C22463Am3.A00(c22592AoBA00, c26189CXi, 36), AbstractC22357AkI.A0f(c26189CXi.A07).A00("681066249448173"), jLongValue);
                C24750yX.A0F(c5Qk);
            } else {
                AbstractC22358AkJ.A12(c26189CXi.A00, c26189CXi.A0B, 2132023323);
            }
        } else {
            C22592AoB c22592AoBA002 = C22592AoB.A00(communityMessagingInviteLinkJoinBottomSheetFragment, 17);
            Long l2 = communityMessagingInviteLinkData.A0C;
            CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData.A05;
            C24750yX.A0C(communityMessagingFbGroupType);
            C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(c26189CXi.A04);
            c27849D9s.A01 = C273418w.A01(c27849D9s.A03);
            if (l2 == null) {
                AbstractC22358AkJ.A12(c26189CXi.A00, c26189CXi.A0B, 2132023323);
                C27849D9s c27849D9s2 = (C27849D9s) C273418w.A0D(c26189CXi.A04);
                Integer num = C0RG.A01;
                c27849D9s2.A03(c26189CXi.A02, communityMessagingInviteLinkData, c26189CXi.A09, num, 2L);
            } else {
                CommunityMessagingFbGroupType communityMessagingFbGroupType2 = CommunityMessagingFbGroupType.A03;
                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A04(c26189CXi.A00, c26189CXi.A03, 82841);
                long jLongValue2 = l2.longValue();
                if (communityMessagingFbGroupType == communityMessagingFbGroupType2) {
                    C22570Anp c22570Anp = new C22570Anp(29, c22592AoBA002, c26189CXi, communityMessagingInviteLinkData);
                    z = false;
                    interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22570Anp);
                    i = 15;
                } else {
                    C22570Anp c22570Anp2 = new C22570Anp(30, c22592AoBA002, c26189CXi, communityMessagingInviteLinkData);
                    z = false;
                    interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c22570Anp2);
                    i = 14;
                }
                AbstractC22360AkL.A1J(mailboxFutureImplA04, mailboxFutureImplA06, interfaceExecutorC879147rARm, new C35646Gwv(i, jLongValue2, mailboxFutureImplA06, mailboxFeature, mailboxFutureImplA04), z);
                c5Qk = new C5Qk(mailboxFutureImplA04, mailboxFutureImplA06);
                C24750yX.A0F(c5Qk);
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(C22408Al8 c22408Al8) {
        CommunityMessagingThreadFullData communityMessagingThreadFullData;
        String str;
        CommunityMessagingThreadFullData communityMessagingThreadFullData2;
        String str2;
        CommunityMessagingThreadFullBottomSheetFragment communityMessagingThreadFullBottomSheetFragment = (CommunityMessagingThreadFullBottomSheetFragment) c22408Al8.A01;
        Context contextA03 = AbstractC22354AkF.A03(c22408Al8.A00);
        CHG chg = MigBottomSheetDialogFragment.A00;
        InterfaceC875145m interfaceC875145m = communityMessagingThreadFullBottomSheetFragment.A00;
        if (interfaceC875145m != null) {
            if (interfaceC875145m.Baj()) {
                InterfaceC875145m interfaceC875145m2 = communityMessagingThreadFullBottomSheetFragment.A00;
                if (interfaceC875145m2 != null) {
                    interfaceC875145m2.Coh("CommunityMessagingThreadFullBottomSheetFragment");
                    communityMessagingThreadFullData = communityMessagingThreadFullBottomSheetFragment.A01;
                    if (communityMessagingThreadFullData != null) {
                    }
                    C24750yX.A0O("threadFullData");
                }
                C24750yX.A0O("contentViewManager");
            } else {
                communityMessagingThreadFullData = communityMessagingThreadFullBottomSheetFragment.A01;
                if (communityMessagingThreadFullData != null) {
                    if (communityMessagingThreadFullData.A05) {
                        AbstractC272018e.A05(82555);
                        InterfaceC875145m interfaceC875145m3 = communityMessagingThreadFullBottomSheetFragment.A00;
                        if (interfaceC875145m3 != null) {
                            CommunityMessagingThreadFullData communityMessagingThreadFullData3 = communityMessagingThreadFullBottomSheetFragment.A01;
                            if (communityMessagingThreadFullData3 != null) {
                                str = "chat_full_bottom_sheet";
                                C27553CxM.A00(communityMessagingThreadFullBottomSheetFragment.fbUserSession, D03.A00(contextA03, interfaceC875145m3, null, null, "chat_full_bottom_sheet", null, "messenger_community_messaging:thread_full_bottom_sheet", String.valueOf(communityMessagingThreadFullData3.A01), "CREATION_CLASSIC", communityMessagingThreadFullData3.A00), false);
                                communityMessagingThreadFullData2 = communityMessagingThreadFullBottomSheetFragment.A01;
                                if (communityMessagingThreadFullData2 != null) {
                                    str2 = "render_chat_creation_sheet";
                                    AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(communityMessagingThreadFullData2.A00), String.valueOf(communityMessagingThreadFullData2.A01), null, null, str, "channel_list", str2, "messenger", null, null));
                                }
                            }
                        }
                        C24750yX.A0O("contentViewManager");
                    } else if (communityMessagingThreadFullData.A06) {
                        C27618Cyj c27618Cyj = (C27618Cyj) C272118f.A01(83061);
                        int i = C23337B4h.A0i;
                        InterfaceC875145m interfaceC875145m4 = communityMessagingThreadFullBottomSheetFragment.A00;
                        if (interfaceC875145m4 != null) {
                            EnumC25891CIl enumC25891CIl = EnumC25891CIl.A02;
                            CommunityMessagingThreadFullData communityMessagingThreadFullData4 = communityMessagingThreadFullBottomSheetFragment.A01;
                            if (communityMessagingThreadFullData4 != null) {
                                long j = communityMessagingThreadFullData4.A01;
                                String strValueOf = String.valueOf(j);
                                long j2 = communityMessagingThreadFullData4.A00;
                                str = "chat_full_bottom_sheet";
                                AbstractC22407Al7.A01(contextA03, interfaceC875145m4, enumC25891CIl, null, Long.valueOf(j2), "CHAT_SUGGESTION", strValueOf, "chat_full_bottom_sheet", null, null, null, true, c27618Cyj.A02(communityMessagingThreadFullBottomSheetFragment.fbUserSession, j));
                                communityMessagingThreadFullData2 = communityMessagingThreadFullBottomSheetFragment.A01;
                                if (communityMessagingThreadFullData2 != null) {
                                    str2 = "render_chat_suggestion_bottom_sheet";
                                    AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(communityMessagingThreadFullData2.A00), String.valueOf(communityMessagingThreadFullData2.A01), null, null, str, "channel_list", str2, "messenger", null, null));
                                }
                            }
                        }
                        C24750yX.A0O("contentViewManager");
                    }
                }
                C24750yX.A0O("threadFullData");
            }
            throw C0RU.createAndThrow();
        }
        return C0Es.A00;
    }

    public static Object A02(C22408Al8 c22408Al8) {
        C2KN c2kn;
        C26758Cj5 c26758Cj5 = (C26758Cj5) c22408Al8.A00;
        C25169Bra c25169Bra = (C25169Bra) c22408Al8.A01;
        int[] iArr = C25169Bra.A06;
        CJJ cjj = c25169Bra.A01;
        C24750yX.A0G(cjj, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c26758Cj5.A00), C18M.A00(1625));
        if (c62112rgA0A.isSampled()) {
            B05 b05 = new B05();
            int iOrdinal = cjj.ordinal();
            if (iOrdinal == 0) {
                c2kn = C2KN.A0S;
            } else if (iOrdinal == 1) {
                c2kn = C2KN.A0W;
            } else {
                if (iOrdinal != 2) {
                    throw C18N.A16();
                }
                c2kn = C2KN.A0X;
            }
            AbstractC22360AkL.A14(c2kn, b05);
            B06 b06 = new B06();
            b06.A01(EnumC81693qi.A0J, "type");
            B07 b07 = new B07();
            b07.A01(C2KS.A12, "type");
            AbstractC22363AkO.A1A(b07, b06, b05, c62112rgA0A, "button");
        }
        return C0Es.A00;
    }

    public static Object A03(C22408Al8 c22408Al8) {
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) c22408Al8.A00;
        Long l = communityMessagingInviteLinkData.A0C;
        if (l != null) {
            long jLongValue = l.longValue();
            Long l2 = communityMessagingInviteLinkData.A0A;
            if (l2 != null) {
                long jLongValue2 = l2.longValue();
                D4Z d4z = (D4Z) c22408Al8.A01;
                C27800D4x c27800D4x = (C27800D4x) C273418w.A0D(d4z.A05);
                String strValueOf = String.valueOf(jLongValue);
                String strValueOf2 = String.valueOf(jLongValue2);
                Context context = d4z.A00;
                Uri uriA0A = AbstractC22356AkH.A0A(AbstractC22363AkO.A09(strValueOf), "threadkey", AbstractC10760Rg.A0Z("GROUP:", strValueOf2));
                C24750yX.A0C(uriA0A);
                ((InterfaceC15950gF) C273418w.A0D(c27800D4x.A02)).Bd4(context, uriA0A);
            }
        }
        return C0Es.A00;
    }

    public static Object A04(C22408Al8 c22408Al8) {
        C56583SIx c56583SIx = (C56583SIx) AbstractC22353AkE.A0u(c22408Al8.A00, 66922);
        long jA0w = ((ThreadKey) c22408Al8.A01).A0w();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56583SIx.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28276DSw(27, jA0w, c56583SIx, mailboxFutureImplA04), false);
        Long lValueOf = Long.valueOf(jA0w);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c56583SIx, 0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        if (!interfaceExecutorC879147rA0P.CtE(new DT4(4, lValueOf, mailboxFutureImplA042, c56583SIx, new C25752CBq(interfaceExecutorC879147rA0P, c56583SIx)))) {
            mailboxFutureImplA042.cancel(false);
        }
        return mailboxFutureImplA042;
    }

    public static Object A05(C22408Al8 c22408Al8) {
        PausedReasonEnum pausedReasonEnum;
        C479229a c479229a = (C479229a) c22408Al8.A00;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        List list = C25035BpQ.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iA08 = C18P.A08(it);
            if (iA08 == 2132030116) {
                pausedReasonEnum = PausedReasonEnum.A05;
            } else if (iA08 == 2132030113) {
                pausedReasonEnum = PausedReasonEnum.A03;
            } else if (iA08 == 2132030118) {
                pausedReasonEnum = PausedReasonEnum.A06;
            } else if (iA08 == 2132030112) {
                pausedReasonEnum = PausedReasonEnum.A02;
            } else if (iA08 == 2132030114) {
                pausedReasonEnum = PausedReasonEnum.A04;
            }
            Object objPut = linkedHashMapA10.put(pausedReasonEnum.value, AbstractC480029j.A08(c479229a, iA08));
            if (objPut != null) {
                arrayListA0t.add(objPut);
            }
        }
        return linkedHashMapA10;
    }

    public static Object A06(C22408Al8 c22408Al8) {
        C26189CXi c26189CXi = (C26189CXi) c22408Al8.A00;
        CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = (CommunityMessagingInviteLinkJoinBottomSheetFragment) c22408Al8.A01;
        CHG chg = MigBottomSheetDialogFragment.A00;
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
        if (communityMessagingInviteLinkData == null) {
            C24750yX.A0O("inviteLinkData");
            throw C0RU.createAndThrow();
        }
        Long l = communityMessagingInviteLinkData.A0C;
        if (l != null && AbstractC16250gj.A1H(FLX.A03, FLX.A04).contains(communityMessagingInviteLinkData.A03)) {
            ((C52742Wq) AbstractC29061Hl.A04(c26189CXi.A00, c26189CXi.A03, 65699)).A09(null, l.longValue());
        }
        communityMessagingInviteLinkJoinBottomSheetFragment.A10();
        return C0Es.A00;
    }

    public static Object A07(C22408Al8 c22408Al8, int i) {
        int i2;
        Object obj;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object objInvoke;
        switch (i) {
            case 46:
                Object obj2 = c22408Al8.A00;
                if (obj2 != null) {
                    return obj2;
                }
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                return new CAl(AbstractC22356AkH.A0Z(((C208949wR) c22408Al8.A01).A00));
            case 47:
                Object obj3 = c22408Al8.A00;
                if (obj3 != null) {
                    return obj3;
                }
                MailboxFeature mailboxFeature2 = MailboxFeature.$redex_init_class;
                return new CAm(AbstractC22356AkH.A0Z(((C199849cZ) c22408Al8.A01).A00));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i2 = 69072;
                obj = c22408Al8.A01;
                break;
            case 49:
                i2 = 69072;
                obj = c22408Al8.A00;
                break;
            default:
                Function0 function0 = (Function0) c22408Al8.A00;
                if (function0 != null && (objInvoke = function0.invoke()) != null) {
                    return objInvoke;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(c22408Al8.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
        }
        return AbstractC22358AkJ.A0u((AbstractC90674Kz) obj, i2);
    }

    public static C22408Al8 A08(Object obj, Object obj2, int i) {
        return new C22408Al8(i, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x02c4 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Function0 function0;
        D8Q d8q;
        Function0 c22410AlA;
        UserFlowLogger userFlowLoggerA0O;
        long j;
        String str;
        Handler handler;
        Object obj;
        C27115Cp7 c27115Cp7;
        CommunityChannelThreadItemCTA communityChannelThreadItemCTA;
        String str2;
        ListIterator listIteratorA14;
        Object objPrevious;
        Fragment fragment;
        ArrayList arrayListA0f;
        C84103vV c84103vVA00;
        Long l;
        String str3;
        CommunityMessagingInviteLinkData communityMessagingInviteLinkData;
        C27800D4x c27800D4x;
        String strValueOf;
        Context context;
        int i = this.f887$t;
        switch (i) {
            case 0:
                DWX dwx = (DWX) this.A01;
                AbstractC22354AkF.A1R(AbstractC22357AkI.A0O(dwx.A08), "nux_accepted", 283784433);
                dwx.A0I.invoke();
                dwx.A0J = false;
                if (((C74E) this.A00).ordinal() == 2) {
                    dwx.A0D.ARc(FocusTextEvent.A03);
                }
                return C0Es.A00;
            case 1:
                IKY iky = (IKY) this.A01;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                AnonymousClass473 anonymousClass473 = iky.A00;
                String strA0k = C18O.A0k(C1CO.A0A(anonymousClass473), 36886914306279107L);
                C21473AOb c21473AOb = InterfaceC22272Ais.A00;
                Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
                Integer num = C0RG.A01;
                c21473AOb.A00(contextA00, anonymousClass473, num, num, strA0k);
                return C0Es.A00;
            case 2:
                ((C2JG) this.A00).A02();
                function0 = ((IKY) this.A01).A01;
                function0.invoke();
                return C0Es.A00;
            case 3:
                C45401z8 c45401z8 = (C45401z8) AbstractC165617oR.A0o(this.A00);
                AnonymousClass473 anonymousClass4732 = ((C24469BgI) this.A01).A02;
                C24750yX.A0G(anonymousClass4732, 0);
                return Boolean.valueOf(c45401z8.A0O((FbUserSession) anonymousClass4732));
            case 4:
                d8q = (D8Q) this.A01;
                AbstractC93744aC.A0O(d8q.A02).flowMarkPoint(d8q.A00, "choose_people_screen_cancelled");
                c22410AlA = new C22410AlA(CancelReason.USER_CANCELLED, d8q, 8);
                D8Q.A01(d8q, c22410AlA);
                return C0Es.A00;
            case 5:
                d8q = (D8Q) this.A01;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q.A02);
                j = d8q.A00;
                str = "create_group_chat";
                userFlowLoggerA0O.flowMarkPoint(j, str);
                c22410AlA = new C22392Aks(d8q, 42);
                D8Q.A01(d8q, c22410AlA);
                return C0Es.A00;
            case 6:
                d8q = (D8Q) this.A01;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q.A02);
                j = d8q.A00;
                str = "open_existing_thread";
                userFlowLoggerA0O.flowMarkPoint(j, str);
                c22410AlA = new C22392Aks(d8q, 42);
                D8Q.A01(d8q, c22410AlA);
                return C0Es.A00;
            case 7:
                d8q = (D8Q) this.A01;
                userFlowLoggerA0O = AbstractC93744aC.A0O(d8q.A02);
                j = d8q.A00;
                str = "suggested_selected";
                userFlowLoggerA0O.flowMarkPoint(j, str);
                c22410AlA = new C22392Aks(d8q, 42);
                D8Q.A01(d8q, c22410AlA);
                return C0Es.A00;
            case 8:
                AbstractC22375Akb abstractC22375Akb = (AbstractC22375Akb) this.A01;
                int i2 = abstractC22375Akb.A02 + 1;
                abstractC22375Akb.A02 = i2;
                if (i2 <= 5) {
                    QuickPerformanceLogger quickPerformanceLogger = abstractC22375Akb.A0D;
                    quickPerformanceLogger.markerPoint(729355407, AbstractC10760Rg.A0V("mws_processed_", i2));
                    Number number = (Number) this.A00;
                    if (number != null) {
                        quickPerformanceLogger.markerAnnotate(729355407, AbstractC10760Rg.A0V("mws_processed_status_", abstractC22375Akb.A02), number.intValue());
                    }
                }
                return C0Es.A00;
            case 9:
                AbstractC22375Akb abstractC22375Akb2 = (AbstractC22375Akb) this.A01;
                if (!abstractC22375Akb2.A0A) {
                    C1WD c1wd = (C1WD) abstractC22375Akb2;
                    C06V.A00().A00(c1wd.A03);
                    C1SM.A00().A00(c1wd.A02);
                    C1WJ c1wjA00 = C1WI.A00();
                    C1WE c1we = c1wd.A01;
                    C24750yX.A0G(c1we, 0);
                    List list = c1wjA00.A00;
                    synchronized (list) {
                        list.add(c1we);
                    }
                    abstractC22375Akb2.A0A = true;
                }
                QuickPerformanceLogger quickPerformanceLogger2 = abstractC22375Akb2.A0D;
                quickPerformanceLogger2.markerPoint(729355407, "msys_bootstrap_started");
                quickPerformanceLogger2.markerPoint(729355407, "slimsys_start");
                return C0Es.A00;
            case 10:
                handler = ((C25042BpX) this.A01).A00;
                obj = this.A00;
                handler.removeCallbacks((Runnable) obj);
                return C0Es.A00;
            case 11:
                C25042BpX c25042BpX = (C25042BpX) this.A01;
                Handler handler2 = c25042BpX.A00;
                Runnable runnable = (Runnable) this.A00;
                handler2.post(runnable);
                return AbstractC22352AkD.A0K(A08(runnable, c25042BpX, 10));
            case 12:
            case 18:
            default:
                return A07(this, i);
            case 13:
                AbstractC272018e.A05(147662);
                return new C27345Ct4(((C479229a) this.A01).A06.A0C, new C22445All(this.A00, 0));
            case 14:
                AbstractC272018e.A05(147664);
                C25169Bra c25169Bra = (C25169Bra) this.A01;
                int[] iArr = C25169Bra.A06;
                return new C27768D3d(c25169Bra.A00, new C26757Cj4((C2JG) this.A00));
            case 15:
                return A02(this);
            case 16:
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                C41961JsW c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                JU8 ju8 = new JU8();
                ju8.A04 = "create_button";
                ju8.A07 = "messenger_quick_reaction";
                c41961JsW.A03(contextA03, new JYF(ju8));
                return C0Es.A00;
            case 17:
                AbstractC272018e.A05(82821);
                return new C27220Cqp(((C27560CxZ) this.A01).A00, (Context) this.A00);
            case 19:
                C26766CjD c26766CjD = ((C206769rK) this.A01).A00;
                if (c26766CjD != null) {
                    EnumC28021Bz enumC28021Bz = (EnumC28021Bz) this.A00;
                    C9WU c9wu = c26766CjD.A00;
                    c9wu.A09 = enumC28021Bz;
                    C9WU.A01(c9wu, c9wu.A0E, false);
                }
                return C0Es.A00;
            case 20:
                C26767CjE c26767CjE = ((C27489Cvy) this.A01).A00;
                if (c26767CjE != null) {
                    ThreadKey threadKeyA0V = AbstractC22356AkH.A0V(this.A00);
                    C140376hY c140376hY = c26767CjE.A00;
                    AnonymousClass289 anonymousClass289 = C140376hY.A0C;
                    if (c140376hY.A0B && !c140376hY.A0A) {
                        C140376hY.A00(c140376hY, c140376hY.A05);
                        ((C140226hG) C273418w.A0D(c140376hY.A02)).A04(threadKeyA0V.A04);
                    }
                }
                return C0Es.A00;
            case 21:
                if (AbstractC165627oS.A1Y((C2JG) this.A01)) {
                    ((C2JG) this.A00).A05(C29794Dyb.A00);
                }
                return AbstractC165627oS.A0S(12);
            case 22:
                CHG chg = MigBottomSheetDialogFragment.A00;
                ((C4HN) AbstractC93754aD.A0l(66318)).AM0((ThreadKey) this.A00, FL9.A03, EnumC32452FKu.A03).A0x(((Fragment) this.A01).getParentFragmentManager(), "marketing_messages_manage_menu_dialog");
                return C0Es.A00;
            case 23:
                BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A01;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                ((HRJ) AbstractC93754aD.A0l(65696)).DA0(baseMigBottomSheetDialogFragment.getParentFragmentManager(), baseMigBottomSheetDialogFragment.fbUserSession, EnumC113335Tj.A0n, (ThreadSummary) this.A00, EnumC113315Th.A04);
                return C0Es.A00;
            case 24:
                ((C4C8) this.A01).CoO((Runnable) this.A00);
                return C0Es.A00;
            case 25:
                return Integer.valueOf(C18O.A1W(this.A00, EnumC39796Iv3.A05) ? 1 : 0);
            case 26:
                c27115Cp7 = (C27115Cp7) this.A00;
                if (c27115Cp7 != null) {
                    communityChannelThreadItemCTA = c27115Cp7.A01;
                    str2 = "accept_invitation_without_bottom_sheet";
                    long j2 = c27115Cp7.A00;
                    listIteratorA14 = AbstractC22362AkN.A14(communityChannelThreadItemCTA.A01);
                    while (true) {
                        if (listIteratorA14.hasPrevious()) {
                            objPrevious = null;
                        } else {
                            objPrevious = listIteratorA14.previous();
                            if (((Fragment) objPrevious).mView != null) {
                            }
                        }
                    }
                    fragment = (Fragment) objPrevious;
                    if (fragment != null) {
                        MutableLiveData mutableLiveDataA00 = communityChannelThreadItemCTA.A06.A00(communityChannelThreadItemCTA.A02, C0RG.A00.intValue() != 0 ? 3 : 1, communityChannelThreadItemCTA.A08.A01.A0i.A04);
                        mutableLiveDataA00.observe(fragment.getViewLifecycleOwner(), new DGJ(mutableLiveDataA00, 11));
                        CommunityChannelThreadItemCTA.A00(communityChannelThreadItemCTA, "join_button", str2, "thread_join", j2);
                    }
                }
                function0 = (Function0) this.A01;
                function0.invoke();
                return C0Es.A00;
            case 27:
                c27115Cp7 = (C27115Cp7) this.A00;
                if (c27115Cp7 != null) {
                    communityChannelThreadItemCTA = c27115Cp7.A01;
                    str2 = "accept_invitation_bottom_sheet";
                    long j22 = c27115Cp7.A00;
                    listIteratorA14 = AbstractC22362AkN.A14(communityChannelThreadItemCTA.A01);
                    while (true) {
                        if (listIteratorA14.hasPrevious()) {
                        }
                    }
                    fragment = (Fragment) objPrevious;
                    if (fragment != null) {
                    }
                }
                function0 = (Function0) this.A01;
                function0.invoke();
                return C0Es.A00;
            case 28:
                ((C2JG) this.A00).A05(C29961E3c.A00(this.A01, 48));
                return C0Es.A00;
            case 29:
                C23372B5s c23372B5s = ((C24586BiB) this.A01).A01;
                CommunityTopic communityTopic = (CommunityTopic) this.A00;
                C24750yX.A0G(communityTopic, 0);
                List list2 = c23372B5s.A06;
                String str4 = communityTopic.A01;
                boolean zContains = list2.contains(str4);
                List list3 = c23372B5s.A06;
                if (zContains) {
                    arrayListA0f = AnonymousClass001.A0t();
                    for (Object obj2 : list3) {
                        if (!C24750yX.areEqual(obj2, str4)) {
                            arrayListA0f.add(obj2);
                        }
                    }
                } else {
                    arrayListA0f = AbstractC12100Xa.A0f(str4, list3);
                }
                c23372B5s.A06 = arrayListA0f;
                LithoView lithoView = c23372B5s.A02;
                if (lithoView != null) {
                    lithoView.A10(C23372B5s.A01(c23372B5s));
                }
                return C0Es.A00;
            case 30:
                return A00(this);
            case 31:
                return A06(this);
            case 32:
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = (CommunityMessagingInviteLinkJoinBottomSheetFragment) this.A01;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData2 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                if (communityMessagingInviteLinkData2 != null) {
                    Long l2 = communityMessagingInviteLinkData2.A0E;
                    if (l2 != null && communityMessagingInviteLinkData2.A06 == C2MT.A04 && communityMessagingInviteLinkJoinBottomSheetFragment.A05 == null) {
                        LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(ThreadKey.A0A(l2.longValue()));
                        liveDataAU7.observe(communityMessagingInviteLinkJoinBottomSheetFragment.getViewLifecycleOwner(), new DGE(liveDataAU7, communityMessagingInviteLinkJoinBottomSheetFragment, 4));
                    }
                    C26189CXi c26189CXi = (C26189CXi) this.A00;
                    CommunityMessagingInviteLinkData communityMessagingInviteLinkData3 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                    if (communityMessagingInviteLinkData3 != null) {
                        c26189CXi.A00(communityMessagingInviteLinkData3, C22592AoB.A00(communityMessagingInviteLinkJoinBottomSheetFragment, 19));
                        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                        CommunityMessagingInviteLinkData communityMessagingInviteLinkData4 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                        if (communityMessagingInviteLinkData4 != null) {
                            String strA0s = AbstractC93754aD.A0s(communityMessagingInviteLinkData4.A0B);
                            String strValueOf2 = String.valueOf(communityMessagingInviteLinkData4.A0C);
                            CommunityMessagingInviteLinkData communityMessagingInviteLinkData5 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                            if (communityMessagingInviteLinkData5 != null) {
                                String str5 = communityMessagingInviteLinkData5.A0G;
                                Long l3 = communityMessagingInviteLinkData5.A0A;
                                c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf2, str5, l3 != null ? l3.toString() : null, null, "community_row", "community_and_chat_join_sheet", AbstractC93724aA.A00(1226), null, null, strA0s != null ? C18O.A0x("event_id", strA0s) : null));
                                CommunityMessagingInviteLinkData communityMessagingInviteLinkData6 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                                if (communityMessagingInviteLinkData6 != null) {
                                    if (communityMessagingInviteLinkData6.A0O && communityMessagingInviteLinkData6.A03 == FLX.A02) {
                                        String strValueOf3 = String.valueOf(communityMessagingInviteLinkData6.A0C);
                                        CommunityMessagingInviteLinkData communityMessagingInviteLinkData7 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                                        if (communityMessagingInviteLinkData7 != null) {
                                            String str6 = communityMessagingInviteLinkData7.A0G;
                                            Long l4 = communityMessagingInviteLinkData7.A0A;
                                            c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, strValueOf3, str6, l4 != null ? l4.toString() : null, null, "request_to_participate_button", "request_to_participate_bottom_sheet", "request_to_participate", null, null, C18O.A0x("member_join_request_enabled", ConstantsKt.CAMERA_ID_BACK)));
                                        }
                                    }
                                    return C0Es.A00;
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("inviteLinkData");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c84103vVA00 = DAS.A00((DAS) this.A01);
                l = null;
                str3 = "failed_to_fetch_event_details";
                c84103vVA00.A02(l, l, str3);
                return C0Es.A00;
            case 34:
                c84103vVA00 = DAS.A00((DAS) this.A01);
                l = null;
                str3 = "failed_to_fetch_pending_group_invite";
                c84103vVA00.A02(l, l, str3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A00;
                Long l5 = communityMessagingInviteLinkData.A0C;
                if (l5 != null) {
                    long jLongValue = l5.longValue();
                    DAS das = (DAS) this.A01;
                    c27800D4x = (C27800D4x) C273418w.A0D(das.A0A);
                    strValueOf = String.valueOf(jLongValue);
                    context = das.A00;
                    C27800D4x.A00(context, c27800D4x, communityMessagingInviteLinkData.A0B, strValueOf);
                }
                return C0Es.A00;
            case 36:
                communityMessagingInviteLinkData = (CommunityMessagingInviteLinkData) this.A00;
                Long l6 = communityMessagingInviteLinkData.A0C;
                if (l6 != null) {
                    long jLongValue2 = l6.longValue();
                    D4Z d4z = (D4Z) this.A01;
                    c27800D4x = (C27800D4x) C273418w.A0D(d4z.A05);
                    strValueOf = String.valueOf(jLongValue2);
                    context = d4z.A00;
                    C27800D4x.A00(context, c27800D4x, communityMessagingInviteLinkData.A0B, strValueOf);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return A03(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A05(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                SuggestedCommunityChatsHeaderViewBinderImplementation suggestedCommunityChatsHeaderViewBinderImplementation = (SuggestedCommunityChatsHeaderViewBinderImplementation) this.A01;
                InterfaceC875145m interfaceC875145m = suggestedCommunityChatsHeaderViewBinderImplementation.A03;
                EnumC35341fo enumC35341fo = (EnumC35341fo) ((C673433o) this.A00).A00.A00;
                InterfaceC88804Cb interfaceC88804Cb = suggestedCommunityChatsHeaderViewBinderImplementation.A04;
                AbstractC93764aE.A13(interfaceC875145m, enumC35341fo, interfaceC88804Cb);
                B3o b3o = new B3o();
                Bundle bundleA0G = C18N.A0G();
                if (enumC35341fo.ordinal() != 0) {
                    throw AnonymousClass001.A0L("Unknown thread list type");
                }
                bundleA0G.putSerializable("thread_list_surface_type_key", "inbox");
                b3o.setArguments(bundleA0G);
                b3o.A02 = interfaceC88804Cb;
                interfaceC875145m.DA5(b3o, "suggested_community_chat_fragment_tag");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                GKG gkg = (GKG) this.A00;
                C673633q c673633q = (C673633q) this.A01;
                gkg.A02(c673633q.A02, c673633q.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C57132hA c57132hA = (C57132hA) this.A01;
                FbUserSession fbUserSession = c57132hA.A01;
                C57222hK c57222hK = (C57222hK) AbstractC29061Hl.A06(fbUserSession, 67827);
                EnumC28201Db enumC28201Db = (EnumC28201Db) this.A00;
                C24750yX.A0G(enumC28201Db, 0);
                C57232hL c57232hL = (C57232hL) c57222hK.A00.get(enumC28201Db);
                if (c57232hL != null) {
                    C57132hA.A02(fbUserSession, c57132hA, enumC28201Db, c57232hL.A01, c57232hL.A02, c57232hL.A00, C57132hA.A00(c57132hA).A05);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A04(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A01(this);
            case 44:
                handler = (Handler) this.A00;
                obj = this.A01;
                handler.removeCallbacks((Runnable) obj);
                return C0Es.A00;
            case 45:
                C209609xw c209609xw = (C209609xw) AbstractC165617oR.A0o(this.A00);
                Object obj3 = this.A01;
                C24750yX.A0G(obj3, 0);
                c209609xw.A05.remove(obj3);
                return C0Es.A00;
        }
    }
}

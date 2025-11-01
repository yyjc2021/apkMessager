package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.TransportAgnosticLogging;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Ama */
/* loaded from: classes6.dex */
public final class C22496Ama extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f952$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22496Ama(int i, Object obj, Object obj2, Object obj3) {
        super(0);
        this.f952$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = obj3;
    }

    public static C22496Ama A00(Object obj, Object obj2, Object obj3, int i) {
        return new C22496Ama(i, obj, obj2, obj3);
    }

    /* JADX WARN: Removed duplicated region for block: B:351:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x05bb  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C1GB ir7;
        C26758Cj5 c26758Cj5;
        CJJ cjj;
        B08 b08;
        CNL cnl;
        C2KN c2kn;
        boolean z;
        int iIntValue;
        int iOrdinal;
        C23155Ay7 c23155Ay7;
        BQG bqg;
        EnumC25918CJq enumC25918CJq;
        Object obj;
        View view;
        C93834aM c93834aM;
        MigColorScheme migColorSchemeA0o;
        Context contextRequireContext;
        int i;
        View view2;
        C23377B5y c23377B5y;
        Context context;
        int i2;
        String string;
        InterfaceC875145m interfaceC875145mA00;
        Bundle bundleA0A;
        String str;
        String str2;
        boolean zA0V;
        C2JG c2jg;
        ParticipantInfo participantInfo;
        ParticipantInfo participantInfo2;
        switch (this.f952$t) {
            case 0:
                C29046Dm8.A00(this.A01, this.A02, LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this.A00), 2);
                return C0Es.A00;
            case 1:
                C23952BSp c23952BSp = (C23952BSp) AbstractC22352AkD.A0n(this.A02);
                if (c23952BSp == null) {
                    C27768D3d c27768D3d = (C27768D3d) this.A01;
                    c27768D3d.A02.A06(0.0d);
                    c27768D3d.A04.A03();
                    c27768D3d.A03.A06(0.0d);
                    c27768D3d.A01.A00.A03(C27768D3d.A00(c27768D3d));
                    return null;
                }
                C27345Ct4 c27345Ct4 = (C27345Ct4) this.A00;
                C27434Cv2 c27434Cv2 = c27345Ct4.A03;
                Context context2 = c27345Ct4.A00;
                Resources resourcesA0F = C18N.A0F(context2);
                Drawable drawable = c27345Ct4.A02;
                Uri uri = (Uri) c23952BSp.A04;
                if (uri == null) {
                    uri = ((C22645Ap7) c23952BSp.A03).A02;
                }
                c27434Cv2.A00(resourcesA0F, drawable, uri, C22557Anc.A01(c27345Ct4, 9));
                Resources resourcesA0F2 = C18N.A0F(context2);
                Drawable drawable2 = c27345Ct4.A01;
                Uri uri2 = (Uri) c23952BSp.A02;
                if (uri2 == null) {
                    uri2 = ((C22645Ap7) c23952BSp.A01).A02;
                }
                c27434Cv2.A00(resourcesA0F2, drawable2, uri2, C22557Anc.A01(c27345Ct4, 10));
                return null;
            case 2:
                C2JG c2jg2 = (C2JG) this.A00;
                if (!((BQC) c2jg2.A00()).A04) {
                    c26758Cj5 = (C26758Cj5) this.A01;
                    C25169Bra c25169Bra = (C25169Bra) this.A02;
                    int[] iArr = C25169Bra.A06;
                    cjj = c25169Bra.A01;
                    EnumC25888CIi enumC25888CIi = ((BQC) c2jg2.A00()).A03;
                    boolean zA0Q = C24750yX.A0Q(0, cjj, enumC25888CIi);
                    b08 = new B08();
                    b08.A03("is_auto_flip", false);
                    int iOrdinal2 = enumC25888CIi.ordinal();
                    if (iOrdinal2 == 0) {
                        cnl = CNL.PROFILE_PICTURE;
                    } else {
                        if (iOrdinal2 != zA0Q) {
                            throw C18N.A16();
                        }
                        cnl = CNL.AVATAR;
                    }
                } else {
                    if (((BQC) c2jg2.A00()).A03 != EnumC25888CIi.A02) {
                        return null;
                    }
                    c26758Cj5 = (C26758Cj5) this.A01;
                    C25169Bra c25169Bra2 = (C25169Bra) this.A02;
                    int[] iArr2 = C25169Bra.A06;
                    cjj = c25169Bra2.A01;
                    C24750yX.A0G(cjj, 0);
                    b08 = new B08();
                    b08.A03("is_auto_flip", AnonymousClass001.A0K());
                    cnl = null;
                }
                b08.A01(cnl, "coin_flip_side");
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c26758Cj5.A00), C18M.A00(1626));
                if (!c62112rgA0A.isSampled()) {
                    return null;
                }
                B0A b0a = new B0A();
                int iOrdinal3 = cjj.ordinal();
                if (iOrdinal3 == 0) {
                    c2kn = C2KN.A0S;
                } else if (iOrdinal3 == 1) {
                    c2kn = C2KN.A0W;
                } else {
                    if (iOrdinal3 != 2) {
                        throw C18N.A16();
                    }
                    c2kn = C2KN.A0X;
                }
                AbstractC22360AkL.A14(c2kn, b0a);
                B0B b0b = new B0B();
                AbstractC22352AkD.A1A(C2KS.A12, b0b);
                B09 b09 = new B09();
                b09.A02(b08, "avatars");
                c62112rgA0A.A0B();
                C62112rg.A01(b0a, b0b, c62112rgA0A);
                c62112rgA0A.A7h(b09, "action_context");
                c62112rgA0A.Beo();
                return null;
            case 3:
                C23990BWp c23990BWpA05 = C25404Bw4.A05(((C479229a) this.A02).A06);
                c23990BWpA05.A01.A01 = (C2Q0) this.A01;
                c23990BWpA05.A02.set(0);
                c23990BWpA05.A01.A00 = AbstractC165627oS.A08((C2JG) this.A00);
                AbstractC88894Cm.A01(c23990BWpA05.A02, c23990BWpA05.A03);
                c23990BWpA05.A0D();
                return c23990BWpA05.A01;
            case 4:
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = (CommunityMessagingInviteLinkJoinBottomSheetFragment) this.A02;
                CHG chg = MigBottomSheetDialogFragment.A00;
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                if (communityMessagingInviteLinkData != null) {
                    if (communityMessagingInviteLinkData.A0G != null) {
                        C27849D9s c27849D9s = (C27849D9s) C273418w.A0D(communityMessagingInviteLinkJoinBottomSheetFragment.A07);
                        CommunityMessagingInviteLinkData communityMessagingInviteLinkData2 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                        if (communityMessagingInviteLinkData2 != null) {
                            CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint = communityMessagingInviteLinkJoinBottomSheetFragment.A04;
                            Pj8 pj8 = communityMessagingInviteLinkJoinBottomSheetFragment.A00;
                            String strA0z = AbstractC22358AkJ.A0z(communityMessagingInviteLinkData2.A0C);
                            Long l = communityMessagingInviteLinkData2.A0A;
                            String string2 = l != null ? l.toString() : null;
                            boolean zA1W = C18O.A1W(communityMessagingInviteLinkData2.A07, C0RG.A01);
                            Integer num = communityMessagingInviteLinkData2.A09;
                            CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData2.A05;
                            C24750yX.A0C(communityMessagingFbGroupType);
                            FLX flx = communityMessagingInviteLinkData2.A03;
                            C24750yX.A0C(flx);
                            String str3 = c27849D9s.A02;
                            if (strA0z != null && str3 != null) {
                                PrivacyContext privacyContext = c27849D9s.A04;
                                long jA00 = C27849D9s.A00(communityMessagingFbGroupType);
                                long jA02 = C27849D9s.A02(communityMessagingJoinFlowEntrypoint);
                                long jA05 = AbstractC22363AkO.A05(flx.ordinal());
                                long jA01 = C27849D9s.A01(communityMessagingFbGroupType, num);
                                long jA002 = AbstractC26324Cbb.A00(pj8);
                                Object[] objArr = new Object[56];
                                Long lA0Z = C18O.A0Z();
                                Integer numA11 = AbstractC165607oQ.A11();
                                System.arraycopy(new Object[]{0, lA0Z, (byte) 0, 3L, numA11, lA0Z, (byte) 0, string2, numA11, lA0Z, (byte) 1, strA0z, 0, lA0Z, (byte) 1, Long.valueOf(jA00), 0, lA0Z, (byte) 1, Long.valueOf(jA02), numA11, lA0Z, (byte) 0, null, 0, lA0Z, (byte) 0}, 0, objArr, 0, 27);
                                System.arraycopy(new Object[]{-1L, 0, lA0Z, (byte) 1, Long.valueOf(jA05), 22, lA0Z, (byte) 0, null, numA11, lA0Z, (byte) 1, str3, 0, lA0Z, (byte) 0, Long.valueOf(jA01), 2, lA0Z, (byte) 1, Boolean.valueOf(zA1W), 0, lA0Z, (byte) 0, -1L, 0, lA0Z}, 0, objArr, 27, 27);
                                System.arraycopy(new Object[]{(byte) 0, Long.valueOf(jA002)}, 0, objArr, 54, 2);
                                TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 14, objArr, AbstractC26667Chb.A00);
                            }
                            C27800D4x c27800D4x = (C27800D4x) AbstractC165617oR.A0o(this.A01);
                            FbUserSession fbUserSession = communityMessagingInviteLinkJoinBottomSheetFragment.fbUserSession;
                            CommunityMessagingInviteLinkData communityMessagingInviteLinkData3 = communityMessagingInviteLinkJoinBottomSheetFragment.A03;
                            if (communityMessagingInviteLinkData3 != null) {
                                String str4 = communityMessagingInviteLinkData3.A0G;
                                if (str4 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                Long l2 = communityMessagingInviteLinkData3.A0C;
                                c27800D4x.A02(AbstractC22354AkF.A03(this.A00), fbUserSession, str4, l2 != null ? l2.toString() : null);
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("inviteLinkData");
                throw C0RU.createAndThrow();
            case 5:
                DAS.A00((DAS) this.A02).A03("fetch_join_flow_data_with_link_hash_succeed");
                obj = this.A01;
                AbstractC22352AkD.A1R(obj);
                return C0Es.A00;
            case 6:
                CommunityMessagingInviteLinkData communityMessagingInviteLinkData4 = (CommunityMessagingInviteLinkData) this.A01;
                Long l3 = communityMessagingInviteLinkData4.A0C;
                if (l3 != null) {
                    long jLongValue = l3.longValue();
                    Long l4 = communityMessagingInviteLinkData4.A0A;
                    if (l4 != null) {
                        long jLongValue2 = l4.longValue();
                        DAS das = (DAS) this.A02;
                        C27800D4x c27800D4x2 = (C27800D4x) C273418w.A0D(das.A0A);
                        String strValueOf = String.valueOf(jLongValue);
                        String strValueOf2 = String.valueOf(jLongValue2);
                        Context context3 = das.A00;
                        C24750yX.A0G(context3, 3);
                        Uri uriA0A = AbstractC22356AkH.A0A(AbstractC22363AkO.A09(strValueOf), "threadkey", AbstractC10760Rg.A0Z("GROUP:", strValueOf2));
                        C24750yX.A0C(uriA0A);
                        ((InterfaceC15950gF) C273418w.A0D(c27800D4x2.A02)).Bd4(context3, uriA0A);
                    }
                }
                return C0Es.A00;
            case 7:
                int i3 = ((C24668BjV) this.A02).A03.A00;
                ((C2JG) this.A01).A03(Float.valueOf(i3 == 0 ? 0.03f : i3 / r1.A01));
                C2JG c2jg3 = (C2JG) this.A00;
                c2jg3.A01();
                AnonymousClass001.A09().postDelayed(new RunnableC28589DdH(c2jg3), 300L);
                return null;
            case 8:
                if (((C2X3) this.A01).A01(C18N.A0B(C1CO.A08(), 36602385607629016L) * 60000)) {
                    C24750yX.A0C(C18O.A0e());
                    throw AnonymousClass001.A0R("mailboxCommunity$delegate");
                }
                return C0Es.A00;
            case 9:
                return C25185Brq.A05((C2JG) this.A01, (C113975Wi) this.A00, (C25185Brq) this.A02) ? EnumC25940CKm.A02 : EnumC25940CKm.A03;
            case 10:
                AnonymousClass858 anonymousClass858 = AnonymousClass858.A00;
                C9KF c9kf = (C9KF) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                Resources resourcesA0E = AbstractC22358AkJ.A0E(c479229a.A06);
                C9IA c9ia = new C9IA("https://www.facebook.com/help/messenger-app/786613221989782?ref=learn_more", 2132017891);
                String strA08 = AbstractC480029j.A08(c479229a, 2132017892);
                InterfaceC22036AeY interfaceC22036AeY = c9kf.A01;
                InterfaceC22290AjA interfaceC22290AjA = c9kf.A02;
                return anonymousClass858.A00(resourcesA0E, c9ia, interfaceC22036AeY, strA08, interfaceC22290AjA != null ? interfaceC22290AjA.BHJ(AbstractC480329m.A00(c479229a)) : ((InterfaceC22548AnS) this.A00).CsH(C0RG.A0a));
            case 11:
                A0Q a0q = (A0Q) this.A00;
                C9NV c9nv = (C9NV) this.A02;
                FbUserSession fbUserSession2 = c9nv.A00;
                Message message = c9nv.A02;
                ThreadSummary threadSummary = c9nv.A03;
                C24750yX.A0I(fbUserSession2, message);
                if (message.A1f != null && (participantInfo2 = message.A0L) != null && participantInfo2.A0G.f3830id != null && threadSummary != null) {
                    A0Q.A00(fbUserSession2, a0q, message, threadSummary, AbstractC165597oP.A00(508), "single_tap");
                }
                c2jg = (C2JG) this.A01;
                zA0V = false;
                AbstractC22355AkG.A1P(c2jg, zA0V);
                return C0Es.A00;
            case 12:
                A0Q a0q2 = (A0Q) this.A00;
                C9NV c9nv2 = (C9NV) this.A02;
                FbUserSession fbUserSession3 = c9nv2.A00;
                Message message2 = c9nv2.A02;
                ThreadSummary threadSummary2 = c9nv2.A03;
                zA0V = C24750yX.A0V(fbUserSession3, message2);
                if (message2.A1f != null && (participantInfo = message2.A0L) != null && participantInfo.A0G.f3830id != null && threadSummary2 != null) {
                    A0Q.A00(fbUserSession3, a0q2, message2, threadSummary2, AbstractC165597oP.A00(507), "single_tap");
                }
                c2jg = (C2JG) this.A01;
                AbstractC22355AkG.A1P(c2jg, zA0V);
                return C0Es.A00;
            case 13:
                int i4 = B45.A03;
                interfaceC875145mA00 = AbstractC44921yC.A00((View) this.A01);
                ThreadKey threadKey = (ThreadKey) this.A00;
                C18P.A1I(interfaceC875145mA00, threadKey);
                bundleA0A = AbstractC22359AkK.A0A(threadKey);
                str = "thread_type";
                str2 = "COMMUNITY_MESSAGING";
                bundleA0A.putString(str, str2);
                B45 b45 = new B45();
                b45.setArguments(bundleA0A);
                interfaceC875145mA00.DA5(b45, "CommunityMemberWrapperFragment");
                return C0Es.A00;
            case 14:
                int i5 = B45.A03;
                interfaceC875145mA00 = AbstractC44921yC.A00((View) this.A01);
                ThreadKey threadKey2 = (ThreadKey) this.A00;
                C18P.A1I(interfaceC875145mA00, threadKey2);
                bundleA0A = AbstractC22359AkK.A0A(threadKey2);
                str = "thread_type";
                str2 = "PUBLIC_CHATS";
                bundleA0A.putString(str, str2);
                B45 b452 = new B45();
                b452.setArguments(bundleA0A);
                interfaceC875145mA00.DA5(b452, "CommunityMemberWrapperFragment");
                return C0Es.A00;
            case 15:
                C273418w.A0E(((C27809D5j) this.A02).A06).execute(new RunnableC28724Dfl((InterfaceC88804Cb) this.A00, (ThreadViewParams) this.A01));
                return C0Es.A00;
            case 16:
                view2 = (View) this.A01;
                if (view2 != null && view2.getParent() != null && (context = (c23377B5y = (C23377B5y) this.A02).getContext()) != null) {
                    i2 = 2132022894;
                    string = context.getString(i2);
                    if (string != null) {
                        ((C93834aM) AbstractC165617oR.A0o(this.A00)).A03(view2, AbstractC165627oS.A0o(c23377B5y.A07), string);
                    }
                }
                return C0Es.A00;
            case 17:
                view2 = (View) this.A01;
                if (view2 != null && view2.getParent() != null && (context = (c23377B5y = (C23377B5y) this.A02).getContext()) != null) {
                    i2 = 2132019769;
                    string = context.getString(i2);
                    if (string != null) {
                    }
                }
                return C0Es.A00;
            case 18:
                view = (View) this.A01;
                if (view != null && view.getParent() != null) {
                    c93834aM = (C93834aM) AbstractC165617oR.A0o(this.A00);
                    B3b b3b = (B3b) this.A02;
                    migColorSchemeA0o = AbstractC165627oS.A0o(b3b.A02);
                    contextRequireContext = b3b.requireContext();
                    i = 2132022894;
                    AbstractC22359AkK.A17(contextRequireContext, view, migColorSchemeA0o, c93834aM, i);
                }
                return C0Es.A00;
            case 19:
                view = (View) this.A01;
                if (view != null && view.getParent() != null) {
                    c93834aM = (C93834aM) AbstractC165617oR.A0o(this.A00);
                    B3b b3b2 = (B3b) this.A02;
                    migColorSchemeA0o = AbstractC165627oS.A0o(b3b2.A02);
                    contextRequireContext = b3b2.requireContext();
                    i = 2132019769;
                    AbstractC22359AkK.A17(contextRequireContext, view, migColorSchemeA0o, c93834aM, i);
                }
                return C0Es.A00;
            case 20:
                c23155Ay7 = (C23155Ay7) this.A02;
                bqg = (BQG) this.A01;
                enumC25918CJq = EnumC25918CJq.A03;
                C23155Ay7.A03(c23155Ay7, enumC25918CJq, bqg);
                obj = this.A00;
                AbstractC22352AkD.A1R(obj);
                return C0Es.A00;
            case 21:
            case 23:
            case 26:
            default:
                C23155Ay7.A04((C23155Ay7) this.A02, (EnumC25918CJq) this.A01, (BQG) this.A00);
                return C0Es.A00;
            case 22:
                c23155Ay7 = (C23155Ay7) this.A02;
                bqg = (BQG) this.A01;
                enumC25918CJq = EnumC25918CJq.A02;
                C23155Ay7.A03(c23155Ay7, enumC25918CJq, bqg);
                obj = this.A00;
                AbstractC22352AkD.A1R(obj);
                return C0Es.A00;
            case 24:
            case 25:
                C23155Ay7.A02((C23931BRi) this.A00, (EnumC25917CJp) this.A01, (C23155Ay7) this.A02);
                return C0Es.A00;
            case 27:
                E3Z e3zA00 = E3Z.A00(this.A00, 18);
                C25220BsX c25220BsX = (C25220BsX) this.A02;
                C26151CUg c26151CUg = c25220BsX.A05;
                DGL.A00(c26151CUg.A00, AbstractC22353AkE.A0I(c26151CUg.A03), new C29970E3l(44, this.A01, c25220BsX), 83);
                DGL.A00(c26151CUg.A00, c26151CUg.A01, e3zA00, 83);
                return AbstractC22352AkD.A0K(new C29678DwX(31, c25220BsX, e3zA00));
            case 28:
                C2QR c2qr = (C2QR) this.A02;
                ((AuthLockChatState) C273418w.A0D(c2qr.A06)).A00.set(true);
                C2QR.A09(c2qr, (ThreadKey) this.A01, (C78453ki) this.A00);
                return C0Es.A00;
            case 29:
                C84883x4 c84883x4 = (C84883x4) C272118f.A01(81950);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                C38403IKa c38403IKa = (C38403IKa) this.A02;
                boolean zA1V = AbstractC22360AkL.A1V(graphQlQueryParamSetA0U, c38403IKa.A01);
                graphQlQueryParamSetA0U.A01(c84883x4.A00(), "nt_context");
                C84783ws c84783ws = new C84783ws(BCM.class, null, "EmojiPongPostPlayComponentQuery", null, "fbandroid", null, 1140835699, zA1V ? 1 : 0, 126791228L, 126791228L, zA1V, true);
                c84783ws.A00 = graphQlQueryParamSetA0U;
                C1F6 c1f6 = new C1F6();
                c1f6.A08(-338181066);
                c1f6.build();
                SettableFuture settableFutureA0k = AbstractC22360AkL.A0k(c38403IKa.A00, AbstractC22354AkF.A07(c84783ws));
                Executor executorA1F = AbstractC93734aB.A1F(16437);
                Object obj2 = this.A00;
                C1E6.A0E(C28534DcO.A00(obj2, 37), settableFutureA0k, executorA1F);
                return AbstractC22352AkD.A0K(new C29102DnB(obj2, 17));
            case 30:
                C23361B5h c23361B5h = (C23361B5h) this.A02;
                c23361B5h.A03 = AnonymousClass001.A0K();
                C23361B5h.A01((Bundle) this.A00, (View) this.A01, c23361B5h);
                return C0Es.A00;
            case 31:
                Handler handlerA0H = AbstractC22358AkJ.A0H();
                RunnableC28804Dh3 runnableC28804Dh3 = new RunnableC28804Dh3((C2JG) this.A01, (C2JG) this.A00, (C24081Ba2) this.A02);
                handlerA0H.postDelayed(runnableC28804Dh3, 750L);
                return AbstractC22352AkD.A0K(new C29678DwX(36, handlerA0H, runnableC28804Dh3));
            case 32:
                CLU clu = (CLU) this.A00;
                if (clu != null && ((iOrdinal = clu.ordinal()) == 0 || iOrdinal == 1)) {
                    C25214BsR c25214BsR = (C25214BsR) this.A02;
                    Typeface typeface = C25214BsR.A06;
                    C22710AqA.A06(CO4.A09, null, c25214BsR.A02.A00(AbstractC22355AkG.A08(this.A01)), null, c25214BsR.A03);
                }
                C25214BsR c25214BsR2 = (C25214BsR) this.A02;
                Typeface typeface2 = C25214BsR.A06;
                AbstractC27692D0b.A01(c25214BsR2.A01, c25214BsR2.A03, null, true);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C25214BsR c25214BsR3 = (C25214BsR) this.A02;
                Typeface typeface3 = C25214BsR.A06;
                C22711AqC c22711AqC = c25214BsR3.A02;
                Context contextA08 = AbstractC22355AkG.A08(this.A01);
                C22710AqA c22710AqAA00 = c22711AqC.A00(contextA08);
                HighlightsFeedContent highlightsFeedContent = c25214BsR3.A03;
                C22710AqA.A06(CO4.A0H, null, c22710AqAA00, null, highlightsFeedContent);
                String str5 = highlightsFeedContent.A0N;
                if (str5 != null) {
                    FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                    C24750yX.A0C(contextA08);
                    AbstractC27692D0b.A00(contextA08, fbUserSession4, EnumC93794aH.A1V, str5);
                }
                return C0Es.A00;
            case 34:
                AnonymousClass636 anonymousClass636 = (AnonymousClass636) this.A01;
                if (anonymousClass636 != AnonymousClass636.A09) {
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A00;
                    C24750yX.A0G(anonymousClass636, 0);
                    fbSharedPreferences.DH1((InterfaceC75403cz) this.A02, C18O.A0K(C1DM.A1q.A06("/"), anonymousClass636.name()));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C25202BsE c25202BsE = (C25202BsE) this.A02;
                long j = C25202BsE.A0H;
                c25202BsE.A05.A00();
                ((Handler) AbstractC165617oR.A0o(this.A01)).postDelayed(new DdY((C120855mo) this.A00), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                return C0Es.A00;
            case 36:
                throw AnonymousClass001.A0R("fbUserSession");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24610BiZ c24610BiZ = (C24610BiZ) this.A02;
                C479229a c479229a2 = (C479229a) this.A00;
                HighlightsAttachmentContent highlightsAttachmentContent = (HighlightsAttachmentContent) this.A01;
                C22710AqA c22710AqAA002 = c24610BiZ.A02.A00(AbstractC480329m.A00(c479229a2));
                HighlightsFeedContent highlightsFeedContent2 = c24610BiZ.A03;
                C22710AqA.A06(CO4.A0P, null, c22710AqAA002, highlightsAttachmentContent, highlightsFeedContent2);
                DB4 db4 = DB4.A00;
                FbUserSession fbUserSession5 = c24610BiZ.A00;
                Context contextA00 = AbstractC480329m.A00(c479229a2);
                C22485AmP c22485AmP = c24610BiZ.A01;
                C18Q.A0J(0, fbUserSession5, highlightsAttachmentContent, highlightsFeedContent2, c22485AmP);
                String str6 = highlightsAttachmentContent.A07;
                if (str6 == null || AbstractC18130li.A0Q(str6)) {
                    String str7 = highlightsFeedContent2.A0N;
                    if (str7 == null || AbstractC18130li.A0Q(str7) || AbstractC27691D0a.A00(highlightsFeedContent2) == CLU.A0N) {
                        DB4.A04(c22485AmP, highlightsFeedContent2);
                    } else {
                        AbstractC27692D0b.A00(contextA00, fbUserSession5, EnumC93794aH.A1V, str7);
                    }
                } else if (AbstractC061004r.A0I(Integer.valueOf(highlightsFeedContent2.A01), new Integer[]{Integer.valueOf(CLU.A0A.value)})) {
                    AbstractC22359AkK.A0d().A0L(contextA00, AbstractC93734aB.A0F(str6), fbUserSession5, EnumC93794aH.A1V);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C25222BsZ c25222BsZ = (C25222BsZ) this.A02;
                C22710AqA c22710AqAA003 = c25222BsZ.A03.A00(AbstractC22355AkG.A08(this.A00));
                HighlightsFeedContent highlightsFeedContent3 = c25222BsZ.A05;
                CO4 co4 = CO4.A0M;
                HighlightsAttachmentContent highlightsAttachmentContent2 = c25222BsZ.A04;
                C22710AqA.A06(co4, null, c22710AqAA003, highlightsAttachmentContent2, highlightsFeedContent3);
                c25222BsZ.A02.A01((BTS) this.A01, highlightsAttachmentContent2, highlightsFeedContent3);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C35401fu c35401fu = ((C120615mJ) this.A02).A04;
                Object obj3 = this.A00;
                if (obj3 != null) {
                    c35401fu.A02.remove(obj3);
                }
                ((C4EB) C18N.A0q((C0K4) this.A01)).DGl();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C1Dq c1DqA00 = C1Dq.A00(C28231Dh.A01(AbstractC165617oR.A09(this.A00), 65619));
                c1DqA00.A05(new EG5(this.A02, this.A01, 3), AnonymousClass000.A00(219));
                return c1DqA00.A02();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C32129EzT.A00((InterfaceC36417HRx) this.A00, (C32129EzT) this.A02, (C31057EgM) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                D3S d3s = (D3S) this.A02;
                Message message3 = (Message) ((C03G) this.A01).element;
                NavigationTrigger navigationTriggerA00 = (NavigationTrigger) this.A00;
                GDE gde = (GDE) C273418w.A0D(d3s.A02);
                Context context4 = d3s.A00;
                if (navigationTriggerA00 == null) {
                    navigationTriggerA00 = NavigationTrigger.A00(C51R.A60, AbstractC93724aA.A00(92));
                }
                gde.A02(context4, message3, navigationTriggerA00, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                List list = (List) this.A01;
                int size = list.size();
                C58396TCx c58396TCx = (C58396TCx) this.A02;
                ArrayList arrayListA0u = AnonymousClass001.A0u(size);
                for (int i6 = 0; i6 < size; i6++) {
                    arrayListA0u.add(c58396TCx.A03);
                }
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c58396TCx.A02);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(mailboxFeatureA0Z);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
                C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new C59012Tgj(4, mailboxFeatureA0Z, arrayListA0u, mailboxFutureImplA04, list));
                mailboxFutureImplA04.addResultCallback(C22463Am3.A00(this.A00, c58396TCx, 54));
                return C0Es.A00;
            case 44:
                C25055Bpk c25055Bpk = (C25055Bpk) this.A02;
                C120065lK c120065lK = c25055Bpk.A02;
                MemoryViewModel memoryViewModel = c25055Bpk.A03;
                Integer num2 = memoryViewModel.A08;
                if (num2 == null || (iIntValue = num2.intValue()) == 15) {
                    z = true;
                    C120065lK.A02(c120065lK, memoryViewModel, 4L, 8L, z);
                    ((C209559xq) this.A01).A01();
                } else {
                    z = false;
                    if (iIntValue == 16) {
                    }
                    C120065lK.A02(c120065lK, memoryViewModel, 4L, 8L, z);
                    ((C209559xq) this.A01).A01();
                }
                return C0Es.A00;
            case 45:
                C25056Bpl c25056Bpl = (C25056Bpl) this.A02;
                C120065lK c120065lK2 = c25056Bpl.A01;
                MemoryViewModel memoryViewModel2 = c25056Bpl.A02;
                C24750yX.A0G(memoryViewModel2, 0);
                C120065lK.A02(c120065lK2, memoryViewModel2, 4L, 5L, false);
                C120065lK.A02(c120065lK2, memoryViewModel2, 3L, 6L, false);
                AbstractC272018e.A05(82670);
                FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                long j2 = memoryViewModel2.A05;
                long j3 = memoryViewModel2.A04;
                C27819D5u.A01(fbUserSession6, "memory_presend_click", j3 == 0 ? "notification" : j3 == 1 ? "highlights_tab" : j3 == 4 ? C18M.A00(110) : j3 == 3 ? "thread_view" : j3 == 5 ? "memory_list" : j3 == 2 ? "thread_detail" : j3 == 10 ? "inbox_tray" : j3 == 8 ? "consent_sheet" : j3 == 9 ? "global_settings" : AbstractC165597oP.A00(229), j2);
                ((C209559xq) this.A01).A01();
                return C0Es.A00;
            case 46:
                D9D d9d = (D9D) this.A00;
                C25162BrT c25162BrT = (C25162BrT) this.A02;
                long j4 = C25162BrT.A04;
                d9d.A03(c25162BrT.A00, (MemoryViewModel) this.A01);
                return C0Es.A00;
            case 47:
                D9D d9d2 = (D9D) this.A00;
                long j5 = C25162BrT.A04;
                d9d2.A04((MemoryViewModel) this.A01);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C479229a c479229a3 = (C479229a) this.A01;
                long jA06 = AbstractC22357AkI.A06();
                C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A09, 0, jA06), 0, jA06), C0RG.A0D, 0, Double.doubleToRawLongBits(52.0d));
                C24814Blr c24814Blr = (C24814Blr) this.A02;
                C1GB c1gb = (C1GB) this.A00;
                C41681s6 c41681s6 = c479229a3.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                D5S d5s = c24814Blr.A04;
                if (C24750yX.areEqual(d5s.A00, C25879CHz.A00)) {
                    ir7 = new IOE();
                } else {
                    C29X c29x = IR7.A0F;
                    FbUserSession fbUserSession7 = c24814Blr.A01;
                    C24750yX.A0G(fbUserSession7, 0);
                    ir7 = new IR7(c24814Blr.A00, null, c1gb, IR7.A0F, c24814Blr.A02, fbUserSession7, c24814Blr.A03, d5s, c24814Blr.A09 ? EnumC39949IxW.A03 : EnumC39949IxW.A02, c24814Blr.A05, c24814Blr.A06, C29368DrV.A00, c24814Blr.A07, c24814Blr.A08, c24814Blr.A0A);
                }
                return AbstractC165617oR.A0J(ir7, c41681s6, c2h4A0V, c29xA00);
            case 49:
                C1282161z c1282161z = (C1282161z) this.A02;
                C37771kB c37771kB = (C37771kB) c1282161z.A01.A00.get();
                ThreadKey threadKey3 = c1282161z.A02;
                int iA00 = C5SD.A00(threadKey3);
                long j6 = threadKey3.A01;
                Number number = (Number) this.A01;
                Map map = (Map) this.A00;
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                int iA002 = AbstractC1070851f.A00("orcaThreadBannerListWithQuickPromotionsObserverCreate", "mca");
                c1070751e.A00 = iA002;
                boolean zCtE = interfaceExecutorC879147rARm.CtE(new C22564Anj(c1070751e, new C22562Anh(interfaceExecutorC879147rARm, c37771kB), c37771kB, number, map, iA002, iA00, j6));
                if (!zCtE) {
                    c1070751e.cancel(false);
                }
                AbstractC1070851f.A07(Boolean.valueOf(zCtE), iA002);
                return c1070751e;
        }
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.bottomsheet.dialog.UnfriendBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.messaging.publicchats.plugins.sharetostory.sharetostorybutton.ShareToStoryButtonDecoration;
import com.facebook.messaging.publicchats.prompts.PromptResponseEntryMenuBottomSheetFragment;
import com.facebook.messaging.publicchats.prompts.PromptResponseEntryReactionOverlayFragment;
import com.facebook.messaging.publicchats.prompts.PromptUnsendResponseBottomSheetFragment;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetDialogFragment;
import com.facebook.messaging.publicchats.takedowns.bottomsheet.ChannelTakedownBottomSheetModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.MailboxObservableImpl;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Al4 */
/* loaded from: classes6.dex */
public final class C22404Al4 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f884$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22404Al4(Object obj, int i) {
        super(1);
        this.f884$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj) {
        ImmutableList immutableListM410of;
        HT4 ht4;
        HT4 ht4A0K;
        HT4 ht4A0J;
        HT4 ht42 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht42 == null || (ht4 = (HT4) ht42.A0V(BIQ.class, -2091373333)) == null || (ht4A0K = AbstractC165647oU.A0K(ht4, BIP.class, -771735168, 1096363335)) == null || (ht4A0J = C18N.A0J(ht4A0K, BIO.class, 1003689066, 602819457)) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList immutableListA0p = AbstractC22353AkE.A0p(ht4A0J, BIN.class, -2000215240);
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableListA0p);
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                if (ht4A0V != null) {
                    String strA0l = ht4A0V.A0l();
                    HT4 ht43 = (HT4) ht4A0V.A0P(BIM.class, -1412333836);
                    String strA0n = ht43 != null ? ht43.A0n() : null;
                    if (strA0l != null && strA0n != null) {
                        builderA0x.add((Object) new BTR(AbstractC93734aB.A0y(C0C4.A04(strA0n)), strA0l, 13));
                    }
                }
            }
            immutableListM410of = builderA0x.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public static Object A01(Object obj) {
        ImmutableList immutableListM410of;
        HT4 ht4A0J;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1K;
        ImmutableList immutableListBuild;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, 2031978459, -940437040)) == null || (c58462jcA0K = C18N.A0K(ht4A0J, 934004839, -1981372208)) == null || (immutableListA1K = c58462jcA0K.A1K(1563798003, 1210275347)) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableListA1K);
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                if (ht4A0V != null) {
                    String strA0l = ht4A0V.A0l();
                    ImmutableList immutableListA0Z = ht4A0V.A0Z(-588264462);
                    if (immutableListA0Z == null) {
                        immutableListBuild = null;
                    } else {
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        C4GG c4ggA0e2 = C18N.A0e(immutableListA0Z);
                        while (c4ggA0e2.hasNext()) {
                            builderA0x2.add((Object) C0C4.A04(AnonymousClass001.A0h(c4ggA0e2)));
                        }
                        immutableListBuild = builderA0x2.build();
                    }
                    if (strA0l != null && immutableListBuild != null) {
                        builderA0x.add((Object) new BTR(immutableListBuild, strA0l, 13));
                    }
                }
            }
            immutableListM410of = builderA0x.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    public static Object A02(Object obj) {
        ImmutableList immutableListM410of;
        HT4 ht4A0J;
        C58462jc c58462jcA0K;
        ImmutableList immutableListA1K;
        ImmutableList immutableListBuild;
        HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C58462jc.class, 2031978459, 342582202)) == null || (c58462jcA0K = C18N.A0K(ht4A0J, 934004839, -978124503)) == null || (immutableListA1K = c58462jcA0K.A1K(445974727, 390625803)) == null) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            C4GG c4ggA0e = C18N.A0e(immutableListA1K);
            while (c4ggA0e.hasNext()) {
                HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                if (ht4A0V != null) {
                    String strA0l = ht4A0V.A0l();
                    ImmutableList immutableListA0Z = ht4A0V.A0Z(-588264462);
                    if (immutableListA0Z == null) {
                        immutableListBuild = null;
                    } else {
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        C4GG c4ggA0e2 = C18N.A0e(immutableListA0Z);
                        while (c4ggA0e2.hasNext()) {
                            builderA0x2.add((Object) C0C4.A04(AnonymousClass001.A0h(c4ggA0e2)));
                        }
                        immutableListBuild = builderA0x2.build();
                    }
                    if (strA0l != null && immutableListBuild != null) {
                        builderA0x.add((Object) new BTR(immutableListBuild, strA0l, 13));
                    }
                }
            }
            immutableListM410of = builderA0x.build();
        }
        C24750yX.A0C(immutableListM410of);
        return immutableListM410of;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(Object obj, C22404Al4 c22404Al4) {
        String strValueOf;
        C118265hN c118265hNBG0;
        C138736ef c138736efAyI;
        C119085j7 c119085j7A0x;
        String strA0t;
        C4b5 c4b5 = (C4b5) obj;
        C24750yX.A0G(c4b5, 0);
        ShareToStoryButtonDecoration shareToStoryButtonDecoration = (ShareToStoryButtonDecoration) c22404Al4.A00;
        FbUserSession fbUserSession = shareToStoryButtonDecoration.A00;
        Context contextA0B = AbstractC93734aB.A0B(c4b5.A00());
        C181488gO c181488gO = shareToStoryButtonDecoration.A02;
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null) {
            C272118f.A01(68126);
            long j = threadSummary.A0i.A04;
            Message message = c181488gO.A03;
            ImmutableList immutableList = message.A18;
            C22369AkV.A08(Long.valueOf(j), C05A.A03(AbstractC93754aD.A1b(AbstractC165597oP.A00(133), !AbstractC165607oQ.A1a(immutableList) ? "Photo" : "Text")), 224, 117, 2);
            if (immutableList.isEmpty()) {
                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                strValueOf = (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c138736efAyI = c118265hNBG0.AyI()) == null || (c119085j7A0x = c138736efAyI.A0x()) == null || (strA0t = c119085j7A0x.A0t(116076)) == null) ? null : String.valueOf(strA0t);
            } else {
                strValueOf = ((MediaResource) immutableList.get(0)).A0G.toString();
            }
            C272118f.A01(69123);
            String str = threadSummary.A1s;
            GroupThreadData groupThreadDataAqk = threadSummary.Aqk();
            String str2 = groupThreadDataAqk != null ? groupThreadDataAqk.A0A : null;
            int i = (int) threadSummary.A0E;
            String strA0z = AbstractC22358AkJ.A0z(threadSummary.A0S);
            String strA0r = AbstractC165617oR.A0r(j);
            Integer num = C0RG.A01;
            SecretString secretString = c181488gO.A0A;
            if (secretString != null) {
                String str3 = secretString.A00;
                if (AbstractC29281Ij.A0A(str3)) {
                    str3 = "";
                }
                String str4 = c181488gO.A0Q;
                SecretString secretString2 = c181488gO.A0B;
                GFU.A00(contextA0B, EnumC52224Pgn.TEXT, fbUserSession, num, str, str2, strA0z, strA0r, str3, str4, secretString2 != null ? secretString2.A00 : null, c181488gO.A0M, strValueOf, i);
            }
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22404Al4 c22404Al4) {
        C25170Brb c25170Brb = (C25170Brb) c22404Al4.A00;
        B5M b5m = c25170Brb.A01;
        BQR bqr = c25170Brb.A03;
        MotionEvent motionEvent = ((C9sR) obj).A00;
        if (motionEvent == null) {
            C24750yX.A0O("motionEvent");
            throw C0RU.createAndThrow();
        }
        int rawY = (int) motionEvent.getRawY();
        C24750yX.A0G(bqr, 0);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b5m.A01);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(b5m);
        C24750yX.A0G(interfaceC875145mA00, 1);
        PromptResponseEntryReactionOverlayFragment promptResponseEntryReactionOverlayFragment = new PromptResponseEntryReactionOverlayFragment();
        AbstractC22362AkN.A19(promptResponseEntryReactionOverlayFragment, "reaction_bar_vertical_offset", Integer.valueOf(rawY));
        promptResponseEntryReactionOverlayFragment.A01 = bqr;
        promptResponseEntryReactionOverlayFragment.A00 = interfaceC875145mA00;
        promptResponseEntryReactionOverlayFragment.A0x(c0x0A09, "PromptResponseEntryReactionOverlayFragment");
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22404Al4 c22404Al4, int i) throws Resources.NotFoundException, NumberFormatException {
        String str;
        String str2;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A08(c22404Al4);
            case 44:
                PromptUnsendResponseBottomSheetFragment promptUnsendResponseBottomSheetFragment = ((C24264Bcz) c22404Al4.A00).A01;
                CYZ cyz = promptUnsendResponseBottomSheetFragment.A00;
                if (cyz != null) {
                    ThreadKey threadKeyA00 = cyz.A00();
                    if (threadKeyA00 != null) {
                        long jA0w = threadKeyA00.A0w();
                        C273418w.A0G(promptUnsendResponseBottomSheetFragment.A02);
                        FbUserSession fbUserSession = promptUnsendResponseBottomSheetFragment.fbUserSession;
                        String str3 = promptUnsendResponseBottomSheetFragment.A01;
                        if (str3 == null) {
                            str = "promptResponseId";
                        } else {
                            C24750yX.A0G(fbUserSession, 0);
                            AbstractC22354AkF.A18(CO7.A0B, Long.valueOf(jA0w), C18O.A0x("prompt_submission_id", str3), 309, 160);
                        }
                    }
                    return C0Es.A00;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 45:
                B57 b57 = ((C24403BfE) c22404Al4.A00).A01;
                CYZ cyz2 = b57.A03;
                str2 = "presenter";
                if (cyz2 != null) {
                    ThreadKey threadKeyA002 = cyz2.A00();
                    if (threadKeyA002 != null && AbstractC93744aC.A0r(b57.A05).length() != 0) {
                        if (b57.A01 == null) {
                            str = "logger";
                        } else if (b57.A00 == null) {
                            str = "fbUserSession";
                        } else {
                            long jA0w2 = threadKeyA002.A0w();
                            CYZ cyz3 = b57.A03;
                            if (cyz3 != null) {
                                PromptArgs promptArgs = cyz3.A06;
                                if (promptArgs != null) {
                                    String str4 = promptArgs.A03;
                                    BQR bqr = b57.A02;
                                    str = "responseEntry";
                                    if (bqr != null) {
                                        String str5 = bqr.A04;
                                        int iA0A = AbstractC165627oS.A0A(str4, str5, 2);
                                        AbstractC22354AkF.A18(CO7.A0D, Long.valueOf(jA0w2), AbstractC93754aD.A0y("prompt_id", str4, C18N.A17("prompt_submission_id", str5)), 308, 17);
                                        CT4 ct4 = b57.A04;
                                        if (ct4 == null) {
                                            str2 = "promptService";
                                        } else {
                                            BQR bqr2 = b57.A02;
                                            if (bqr2 != null) {
                                                long j = Long.parseLong(bqr2.A04);
                                                String str6 = b57.A05;
                                                C24750yX.A0G(str6, 2);
                                                MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(ct4.A00, 68617);
                                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DTE(mailboxFeature, mailboxFutureImplA04, str6, iA0A, jA0w2, j), false);
                                                b57.mFragmentManager.A0v();
                                                AbstractC22361AkM.A0X(b57).A03(b57.requireView(), AbstractC165627oS.A0o(b57.A06), AbstractC22354AkF.A0x(b57, 2132031118));
                                            }
                                        }
                                    }
                                } else {
                                    str = "promptArgs";
                                }
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 46:
                B57 b572 = ((C24403BfE) c22404Al4.A00).A01;
                if (b572.A01 == null) {
                    str2 = "logger";
                } else {
                    if (b572.A00 != null) {
                        BQR bqr3 = b572.A02;
                        str = "responseEntry";
                        if (bqr3 != null) {
                            String str7 = bqr3.A04;
                            long j2 = Long.parseLong(str7);
                            CYZ cyz4 = b572.A03;
                            if (cyz4 == null) {
                                str2 = "presenter";
                            } else {
                                PromptArgs promptArgs2 = cyz4.A06;
                                if (promptArgs2 != null) {
                                    String str8 = promptArgs2.A03;
                                    C24750yX.A0J(str8, str7);
                                    AbstractC22354AkF.A18(CO7.A0B, Long.valueOf(j2), AbstractC93754aD.A0y("prompt_id", str8, C18N.A17("prompt_submission_id", str7)), 307, 159);
                                    return C0Es.A00;
                                }
                                str = "promptArgs";
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    str2 = "fbUserSession";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 47:
                C24750yX.A0G(obj, 0);
                ((C1926796q) c22404Al4.A00).A00.A00(obj);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C27239CrD c27239CrD = ((C24528BhF) c22404Al4.A00).A01;
                C34678GdW c34678GdW = (C34678GdW) AbstractC165607oQ.A13(c27239CrD.A01.A0C, 100157);
                FbUserSession fbUserSession2 = c27239CrD.A00;
                ChannelTakedownBottomSheetDialogFragment channelTakedownBottomSheetDialogFragment = c27239CrD.A02;
                C0X0 c0x0 = channelTakedownBottomSheetDialogFragment.mFragmentManager;
                if (c0x0 == null) {
                    throw AnonymousClass001.A0O();
                }
                C27412Cub c27412Cub = ChannelTakedownBottomSheetDialogFragment.A03;
                ChannelTakedownBottomSheetModel channelTakedownBottomSheetModel = channelTakedownBottomSheetDialogFragment.A00;
                if (channelTakedownBottomSheetModel == null) {
                    str = "model";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                ThreadSummary threadSummary = channelTakedownBottomSheetModel.A00;
                C24750yX.A0C(threadSummary);
                C24750yX.A0G(fbUserSession2, 0);
                c34678GdW.A02(c0x0, fbUserSession2, null, threadSummary, null);
                channelTakedownBottomSheetDialogFragment.A10();
                return C0Es.A00;
            case 49:
                C26978Cmg c26978Cmg = ((C24529BhG) c22404Al4.A00).A01;
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(StringFormatUtil.formatStrLocaleSafe(AbstractC10760Rg.A0Z(C33651cP.A1C, "support")));
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                Intent intent = new Intent("android.intent.action.VIEW", uriA04);
                ChannelTakedownBottomSheetDialogFragment channelTakedownBottomSheetDialogFragment2 = c26978Cmg.A00;
                if (GPM.A01(channelTakedownBottomSheetDialogFragment2.getContext(), intent)) {
                    AbstractC10200Or.A0A(channelTakedownBottomSheetDialogFragment2.getContext(), intent);
                }
                return C0Es.A00;
            default:
                AbstractC22355AkG.A1P((C2JG) c22404Al4.A00, C18O.A1T(AbstractC93744aC.A0r(AbstractC22356AkH.A0v(obj)).length()));
                return C0Es.A00;
        }
    }

    public static Object A06(C22404Al4 c22404Al4) {
        C24931Bnk c24931Bnk = (C24931Bnk) c22404Al4.A00;
        float f = C24931Bnk.A03;
        UnfriendBottomSheetDialogFragment unfriendBottomSheetDialogFragment = c24931Bnk.A01;
        UnfriendBottomSheetDialogFragment.A06(EnumC81693qi.A1w, unfriendBottomSheetDialogFragment);
        AbstractC272018e.A05(68401);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(unfriendBottomSheetDialogFragment);
        Context contextRequireContext = unfriendBottomSheetDialogFragment.requireContext();
        C24750yX.A0I(contextRequireContext, migColorSchemeA0V);
        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorSchemeA0V);
        Context contextRequireContext2 = unfriendBottomSheetDialogFragment.requireContext();
        String str = unfriendBottomSheetDialogFragment.A06;
        if (str == null) {
            C24750yX.A0O("loadedUserProfileName");
            throw C0RU.createAndThrow();
        }
        c23061AwO.A0J(C18O.A0f(contextRequireContext2, str, 2132020929));
        DDF.A04(c23061AwO, unfriendBottomSheetDialogFragment, 110, 2132020911);
        DDF.A02(c23061AwO, unfriendBottomSheetDialogFragment, 111, 2132020894);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(C22404Al4 c22404Al4) {
        B4Y b4y = ((C25142Br9) c22404Al4.A00).A04.A00;
        AbstractC22354AkF.A17(b4y);
        int i = B4Y.A0O;
        String str = "fbUserSession";
        if (b4y.A08) {
            C27387Cu9 c27387Cu9 = C23350B4w.A0H;
            if (b4y.A00 != null) {
            }
        } else {
            C273418w.A0G(b4y.A0I);
            FbUserSession fbUserSession = b4y.A00;
            if (fbUserSession != null) {
                C30185ECc.A05(fbUserSession, null, 55, 4, 2);
                C27387Cu9 c27387Cu92 = C23350B4w.A0H;
                if (b4y.A00 != null) {
                    InterfaceC875145m interfaceC875145m = b4y.A01;
                    if (interfaceC875145m == null) {
                        str = "contentViewManager";
                    } else {
                        b4y.requireContext();
                        String str2 = b4y.A06;
                        ImmutableList immutableList = b4y.A05;
                        if (immutableList != null) {
                            c27387Cu92.A00(interfaceC875145m, b4y.A08 ? CJM.A04 : CJM.A03, immutableList, str2);
                            return C0Es.A00;
                        }
                        str = "selectedGradientColors";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A08(C22404Al4 c22404Al4) {
        B5M b5m = ((C24629Bis) c22404Al4.A00).A03;
        PromptArgs promptArgs = b5m.A02;
        String str = "promptArgs";
        if (promptArgs != null) {
            ThreadKey threadKey = promptArgs.A01;
            if (threadKey != null) {
                long jA0w = threadKey.A0w();
                C273418w.A0G(b5m.A05);
                if (b5m.A00 == null) {
                    str = "fbUserSession";
                } else {
                    PromptArgs promptArgs2 = b5m.A02;
                    if (promptArgs2 != null) {
                        String str2 = promptArgs2.A03;
                        C24750yX.A0G(str2, 2);
                        C22369AkV.A04(CO7.A0Y, Long.valueOf(jA0w), null, null, C18O.A0x("prompt_id", str2), 306, 2, 157, C22369AkV.A00());
                    }
                }
            }
            return C0Es.A00;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A09(C22404Al4 c22404Al4) {
        int i;
        B5A b5a = ((C24628Bir) c22404Al4.A00).A01;
        PromptArgs promptArgs = b5a.A02;
        String str = "promptArgs";
        if (promptArgs != null) {
            ThreadKey threadKey = promptArgs.A01;
            if (threadKey != null) {
                long jA0w = threadKey.A0w();
                C273418w.A0G(b5a.A06);
                if (b5a.A00 == null) {
                    str = "fbUserSession";
                } else {
                    PromptArgs promptArgs2 = b5a.A02;
                    if (promptArgs2 != null) {
                        String str2 = promptArgs2.A03;
                        Integer num = b5a.A04;
                        if (num == null) {
                            str = "entryPoint";
                        } else {
                            C24750yX.A0G(str2, 2);
                            int iIntValue = num.intValue();
                            if (iIntValue != 1) {
                                i = 157;
                                if (iIntValue != 0) {
                                    i = 16;
                                }
                            } else {
                                i = 163;
                            }
                            C22369AkV.A04(CO7.A0C, Long.valueOf(jA0w), null, null, C18O.A0x("prompt_id", str2), 314, 2, i, C22369AkV.A00());
                        }
                    }
                }
            }
            C18N.A1I(C273418w.A0A(b5a.A07), C1DM.A1I, false);
            return C0Es.A00;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static Object A0A(C22404Al4 c22404Al4) {
        String str;
        C23374B5v c23374B5v = (C23374B5v) c22404Al4.A00;
        List list = (List) ((C23130Axh) c23374B5v.A0E.getValue()).A00.getValue();
        if (list != null && !list.isEmpty() && c23374B5v.A06) {
            c23374B5v.A06 = false;
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                } else {
                    BQI bqi = (BQI) obj;
                    C273418w.A0G(c23374B5v.A0B);
                    if (c23374B5v.A00 == null) {
                        str = "fbUserSession";
                    } else {
                        long j = bqi.A01;
                        EnumC28021Bz enumC28021Bz = c23374B5v.A04;
                        if (enumC28021Bz == null) {
                            str = "entryPoint";
                        } else {
                            int i3 = 20;
                            if (enumC28021Bz.ordinal() == 65) {
                                i3 = 23;
                            }
                            C27821D5x.A01(C27821D5x.A00(Integer.valueOf(i), Long.valueOf(j)), 0, i3);
                            i = i2;
                        }
                    }
                    C24750yX.A0O(str);
                }
                throw C0RU.createAndThrow();
            }
        }
        return C0Es.A00;
    }

    public static C22404Al4 A0B(Object obj, int i) {
        return new C22404Al4(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A0C(BTJ btj) {
        B5M b5m;
        LithoView lithoView;
        boolean z;
        String str;
        if (btj == null || (lithoView = (b5m = (B5M) this.A00).A01) == null) {
            return;
        }
        FbUserSession fbUserSession = b5m.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5m.A06);
            CYZ cyz = b5m.A03;
            if (cyz != null) {
                C120855mo c120855mo = cyz.A05;
                if (btj.A02) {
                    z = C18N.A1X(C273418w.A08(b5m.A04), 36318990787885912L);
                }
                C18O.A1N(migColorSchemeA0o, 2, c120855mo);
                C24629Bis c24629Bis = new C24629Bis();
                c24629Bis.A00 = fbUserSession;
                c24629Bis.A04 = migColorSchemeA0o;
                c24629Bis.A01 = btj;
                c24629Bis.A03 = b5m;
                c24629Bis.A02 = c120855mo;
                c24629Bis.A05 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24629Bis);
                return;
            }
            str = "presenter";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:213:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0207  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        C27484Cvt c27484Cvt;
        Function1 function1;
        Function1 function12;
        Object obj2;
        ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment;
        int i;
        String strA00;
        InterfaceC36373HPy interfaceC36373HPy;
        int i2;
        C34820Gfu c34820Gfu;
        B4Y b4y;
        int i3 = this.f884$t;
        switch (i3) {
            case 0:
                List list = (List) obj;
                C24750yX.A0F(list);
                if (!list.isEmpty()) {
                    TSA tsa = (TSA) this.A00;
                    if (tsa.A08 != null) {
                        TSA.A02(tsa, list);
                        tsa.A03();
                    }
                }
                return C0Es.A00;
            case 1:
                ThreadSummary threadSummary = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary != null) {
                    ((TSA) this.A00).A0H = threadSummary.A2L;
                }
                return C0Es.A00;
            case 2:
                C36550HYd c36550HYd = (C36550HYd) obj;
                C24750yX.A0G(c36550HYd, 0);
                InterfaceC30119E9f interfaceC30119E9f = ((D3Z) this.A00).A02;
                if (interfaceC30119E9f != null) {
                    interfaceC30119E9f.CTM((C200949g7) c36550HYd.A00, c36550HYd.A02);
                }
                return C0Es.A00;
            case 3:
                EnumC113145Sj enumC113145Sj = (EnumC113145Sj) obj;
                C24750yX.A0G(enumC113145Sj, 0);
                C208679vp c208679vp = (C208679vp) this.A00;
                AbstractC57565Sqz abstractC57565Sqz = AbstractC57565Sqz.$redex_init_class;
                int iOrdinal = enumC113145Sj.ordinal();
                boolean z = true;
                if (iOrdinal == 1 || iOrdinal == 2) {
                    C273418w.A0G(c208679vp.A00);
                } else if (iOrdinal != 3 && iOrdinal != 4) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                C196259Mu c196259Mu = (C196259Mu) this.A00;
                function12 = c196259Mu.A02;
                obj2 = c196259Mu.A01;
                function12.invoke(obj2);
                return C0Es.A00;
            case 5:
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                C56432fa c56432fa = (C56432fa) obj;
                C24750yX.A0F(c56432fa);
                return AbstractC57502hs.A00(c56432fa, AbstractC22352AkD.A02(this.A00));
            case 6:
                AbstractC22354AkF.A15(((C24398Bf9) this.A00).A00, AbstractC165617oR.A0F(obj));
                return C0Es.A00;
            case 7:
                C6W c6w = (C6W) this.A00;
                c6w.A02 = (Boolean) obj;
                c6w.A1d();
                return C0Es.A00;
            case 8:
                E9B e9b = (E9B) obj;
                C24750yX.A0G(e9b, 0);
                BTN btn = (BTN) this.A00;
                if (btn.A01) {
                    e9b.Bcn(AbstractC26650ChK.A00);
                } else {
                    List list2 = (List) btn.A00;
                    e9b.Bcp(null, new C28926Dj1(list2, (Function1) C28939DjF.A00, 10), AbstractC58461THe.A01(new C59842TyY(list2, 2), 802480018, true), list2.size());
                }
                return C0Es.A00;
            case 9:
                return A06(this);
            case 10:
                return A01(obj);
            case 11:
                return A02(obj);
            case 12:
                return A00(obj);
            case 13:
                return D3p.A00((CCW) ((MailboxNullable) obj).value);
            case 14:
                C24401BfC c24401BfC = (C24401BfC) this.A00;
                EAG eag = c24401BfC.A01;
                BQI bqi = c24401BfC.A02;
                eag.CNC(bqi.A01, bqi.A03, bqi.A00, bqi.A02);
                return C0Es.A00;
            case 15:
                C24401BfC c24401BfC2 = (C24401BfC) this.A00;
                EAG eag2 = c24401BfC2.A01;
                BQI bqi2 = c24401BfC2.A02;
                eag2.CNB(bqi2.A01, bqi2.A03, bqi2.A00, bqi2.A02);
                return C0Es.A00;
            case 16:
                return A0A(this);
            case 17:
                ((C2JG) this.A00).A05(C29897E0q.A00);
                return C0Es.A00;
            case 18:
                C22369AkV.A03(CO7.A02, null, 352, 2, 170, 3);
                return C0Es.A00;
            case 19:
                MailboxObservableImpl mailboxObservableImpl = (MailboxObservableImpl) obj;
                C24750yX.A0G(mailboxObservableImpl, 0);
                mailboxObservableImpl.addResultCallback(C22463Am3.A00(mailboxObservableImpl, this.A00, 62));
                return C0Es.A00;
            case 20:
            case 21:
                return A07(this);
            case 22:
                C27484Cvt c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                C26974Cmc c26974Cmc = ((C25142Br9) this.A00).A04;
                String strA002 = c27484CvtA0P.A00();
                b4y = c26974Cmc.A00;
                b4y.A07 = strA002;
                B4Y.A01(b4y);
                return C0Es.A00;
            case 23:
                C25142Br9 c25142Br9 = (C25142Br9) this.A00;
                C26974Cmc c26974Cmc2 = c25142Br9.A04;
                boolean z2 = !c25142Br9.A0D;
                b4y = c26974Cmc2.A00;
                b4y.A0B = z2;
                B4Y.A01(b4y);
                return C0Es.A00;
            case 24:
                C25142Br9 c25142Br92 = (C25142Br9) this.A00;
                C26974Cmc c26974Cmc3 = c25142Br92.A04;
                boolean z3 = !c25142Br92.A0E;
                b4y = c26974Cmc3.A00;
                b4y.A0C = z3;
                B4Y.A01(b4y);
                return C0Es.A00;
            case 25:
                C25142Br9 c25142Br93 = (C25142Br9) this.A00;
                C26974Cmc c26974Cmc4 = c25142Br93.A04;
                boolean z4 = !c25142Br93.A0C;
                b4y = c26974Cmc4.A00;
                b4y.A0A = z4;
                B4Y.A01(b4y);
                return C0Es.A00;
            case 26:
                String strA0v = AbstractC22356AkH.A0v(obj);
                channelNotificationGroupInviteFragment = (ChannelNotificationGroupInviteFragment) this.A00;
                ChannelNotificationGroupInviteFragment.A0D(channelNotificationGroupInviteFragment, true);
                channelNotificationGroupInviteFragment.A1h(strA0v);
                c34820Gfu = ((BaseGroupInviteLinkJoinFragment) channelNotificationGroupInviteFragment).A00;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                return C0Es.A00;
            case 27:
                EnumC32447FKp enumC32447FKp = (EnumC32447FKp) obj;
                C24750yX.A0G(enumC32447FKp, 0);
                channelNotificationGroupInviteFragment = (ChannelNotificationGroupInviteFragment) this.A00;
                ChannelNotificationGroupInviteFragment.A0D(channelNotificationGroupInviteFragment, false);
                int iOrdinal2 = enumC32447FKp.ordinal();
                if (iOrdinal2 == 2) {
                    i = 496;
                } else {
                    if (iOrdinal2 == 1) {
                        strA00 = "thread_full";
                        channelNotificationGroupInviteFragment.A1g(strA00);
                        channelNotificationGroupInviteFragment.A10();
                        interfaceC36373HPy = ((BaseGroupInviteLinkJoinFragment) channelNotificationGroupInviteFragment).A01;
                        if (interfaceC36373HPy != null) {
                            if (iOrdinal2 != 2) {
                                i2 = 2132023348;
                                if (iOrdinal2 != 1) {
                                    i2 = 2132023306;
                                }
                            } else {
                                i2 = 2132023314;
                            }
                            interfaceC36373HPy.DAX(i2);
                        }
                        c34820Gfu = ((BaseGroupInviteLinkJoinFragment) channelNotificationGroupInviteFragment).A00;
                        if (c34820Gfu != null) {
                        }
                        return C0Es.A00;
                    }
                    i = 497;
                }
                strA00 = ECE.A00(i);
                channelNotificationGroupInviteFragment.A1g(strA00);
                channelNotificationGroupInviteFragment.A10();
                interfaceC36373HPy = ((BaseGroupInviteLinkJoinFragment) channelNotificationGroupInviteFragment).A01;
                if (interfaceC36373HPy != null) {
                }
                c34820Gfu = ((BaseGroupInviteLinkJoinFragment) channelNotificationGroupInviteFragment).A00;
                if (c34820Gfu != null) {
                }
                return C0Es.A00;
            case 28:
                B63 b63 = (B63) this.A00;
                ThreadSummary threadSummary2 = ((ThreadSummaryDataModel) obj).A00;
                b63.A05 = threadSummary2;
                if (threadSummary2 != null) {
                    b63.A05 = threadSummary2;
                    C134896Ul c134896Ul = b63.A07;
                    if (c134896Ul == null) {
                        str = "messengerContactRowMenuHelper";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c134896Ul.A04(threadSummary2);
                }
                return C0Es.A00;
            case 29:
                ThreadKey threadKey = (ThreadKey) obj;
                E9N e9n = (E9N) C273418w.A0D(((B63) this.A00).A0F);
                C24750yX.A0F(threadKey);
                return e9n.AU7(threadKey);
            case 30:
                return A03(obj, this);
            case 31:
                B4H b4h = ((C24770Bl9) this.A00).A01.A00;
                ThreadSummary threadSummary3 = b4h.A03;
                if (threadSummary3 == null) {
                    str = "threadSummary";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                long j = threadSummary3.A0i.A04;
                boolean zA1U = AnonymousClass001.A1U(C273418w.A0D(b4h.A0A));
                C118315hS c118315hS = (C118315hS) C273418w.A0D(b4h.A08);
                if (zA1U) {
                    if (b4h.A00 != null) {
                        C22369AkV.A03(CO7.A0Y, Long.valueOf(j), 276, 2, 27, 2);
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c118315hS.A0I(C0RG.A01, j, true);
                return C0Es.A00;
            case 32:
                A0C((BTJ) obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c27484Cvt = (C27484Cvt) obj;
                function1 = ((C9LK) this.A00).A03;
                function1.invoke(c27484Cvt.A00());
                return C0Es.A00;
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            default:
                return A05(obj, this, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C23363B5j c23363B5j = ((C9LL) this.A00).A01;
                Bundle bundle = c23363B5j.mArguments;
                if (bundle != null) {
                    long j2 = bundle.getLong("thread_id");
                    if (c23363B5j.A02 == null) {
                        str = "logger";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    if (c23363B5j.A00 != null) {
                        C22369AkV.A03(CO7.A0Y, Long.valueOf(j2), 301, 2, 156, C22369AkV.A00());
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 36:
                C24995Bom c24995Bom = (C24995Bom) this.A00;
                function12 = c24995Bom.A02;
                obj2 = c24995Bom.A01;
                function12.invoke(obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c27484Cvt = (C27484Cvt) obj;
                function1 = ((C24402BfD) this.A00).A03;
                function1.invoke(c27484Cvt.A00());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A09(this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25170Brb c25170Brb = (C25170Brb) this.A00;
                B5M b5m = c25170Brb.A01;
                if (b5m != null) {
                    BQR bqr = c25170Brb.A03;
                    C24750yX.A0G(bqr, 0);
                    InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(b5m.A01);
                    if (b5m.A00 != null) {
                        AbstractC26479CeE.A00(interfaceC875145mA00, bqr);
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C25170Brb c25170Brb2 = (C25170Brb) this.A00;
                B5M b5m2 = c25170Brb2.A01;
                if (b5m2 != null) {
                    BQR bqr2 = c25170Brb2.A03;
                    C24750yX.A0G(bqr2, 0);
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    C0X0 c0x0A09 = AbstractC22352AkD.A09(b5m2);
                    PromptResponseEntryMenuBottomSheetFragment promptResponseEntryMenuBottomSheetFragment = new PromptResponseEntryMenuBottomSheetFragment();
                    promptResponseEntryMenuBottomSheetFragment.A00 = bqr2;
                    promptResponseEntryMenuBottomSheetFragment.A0x(c0x0A09, "PROMPT_RESPONSES_ENTRY_MENU_FRAGMENT");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A04(obj, this);
        }
    }
}

package com.facebook.mig.nux;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.editwithai.nux.EditWithAiMediaEditorNux;
import com.facebook.messaging.communitymessaging.chatcaptain.p036ui.ChatCaptainInviteBottomSheetFragment;
import com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.nux.ThirdPartyChatsUsernameRevocationNuxBottomSheet;
import com.facebook.messaging.encryptedbackups.web2mobile.p047ui.bottomsheet.Web2MobileResetSuccessBottomSheetFragment;
import com.facebook.messaging.familycenter.dailytimelimit.reminder.DailyTimeLimitReminderBottomSheet;
import com.facebook.messaging.memories.nux.MemoriesTemplatesMessagesNuxFragment;
import com.facebook.messaging.msys.thread.nux.ThreadDetailsNuxFragment;
import com.facebook.messaging.publicchats.creatorcue.membershipmilestone.component.BroadcastChannelMembershipMilestoneBottomsheet;
import com.facebook.messaging.publicchats.privacydisclaimer.component.BroadcastChannelNonCreatorAdminNuxBottomsheet;
import com.facebook.messaging.publicchats.quickpromotion.pollsdiscoverability.PollsDiscoverabilityNuxFragment;
import com.facebook.messaging.quickpromotion.interstitial.p059ui.bottomsheet.MessengerQpBottomSheetFragment;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.messaging.quicksnap.consumption.nux.QuicksnapConsumptionOnboardingNuxBottomSheetFragment;
import com.facebook.messaging.quicksnap.creation.nux.QuicksnapCreationOnboardingNuxBottomSheetFragment;
import com.facebook.messaging.quicksnap.creation.nux.QuicksnapInstructionsNuxBottomSheetFragment;
import com.facebook.messaging.threadlist.pin.nux.PinNuxBottomSheetFragment;
import com.facebook.messaging.viewonce.nux.ViewOnceMessageNuxFragment;
import com.facebook.messaging.viewonce.nux.ViewOnceMessageViewedEducationFragment;
import com.facebook.messaging.viewonce.nux.ViewOncePermanentNuxFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.playground.apps.migplayground.scenarios.mignux.p094ui.ExampleNuxBottomSheet;
import com.facebook.playground.apps.migplayground.scenarios.mignux.p094ui.ExampleRestrictedNuxBottomSheet;
import com.facebook.presence.note.p096ui.nux.launcher.NotesMigNuxBottomSheet;
import com.facebook.rtc.activities.upgradepolicy.msgr.MsgrRUPBlockBottomSheet;
import com.facebook.rtc.localmediashare.p106ui.LmsNuxBottomSheetFragment;
import com.facebook.xapp.messaging.publicchats.join.jointointeract.ChannelJoinToInteractBottomSheetFragment;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import p000X.A8B;
import p000X.AbstractC16250gj;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC26053CPw;
import p000X.AbstractC26571Cfu;
import p000X.AbstractC27649CzK;
import p000X.AbstractC27852DAf;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BSR;
import p000X.BT7;
import p000X.BTP;
import p000X.BW5;
import p000X.BW6;
import p000X.C0DK;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C22477AmH;
import p000X.C24750yX;
import p000X.C24926Bnf;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29927E1u;
import p000X.C29928E1v;
import p000X.C29T;
import p000X.C29V;
import p000X.C33291be;
import p000X.C41681s6;
import p000X.CAX;
import p000X.CAY;
import p000X.CAZ;
import p000X.CAa;
import p000X.CLO;
import p000X.CLV;
import p000X.CO9;
import p000X.COA;
import p000X.D9f;
import p000X.DFG;
import p000X.DFH;
import p000X.DFI;
import p000X.EnumC25948CKu;
import p000X.EnumC25959CLf;
import p000X.EnumC34131dQ;
import p000X.InterfaceC60214UDw;
import p000X.K09;
import p000X.ViewOnClickListenerC27913DEm;
import p000X.ViewOnClickListenerC27924DEx;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class MigNuxBottomSheet extends MigBottomSheetDialogFragment {
    /* JADX WARN: Removed duplicated region for block: B:172:0x0840  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BW5 A1e() {
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        int i2;
        Object next;
        Object next2;
        String str5;
        String str6;
        if (this instanceof NotesMigNuxBottomSheet) {
            NotesMigNuxBottomSheet notesMigNuxBottomSheet = (NotesMigNuxBottomSheet) this;
            AbstractC27649CzK abstractC27649CzK = notesMigNuxBottomSheet.A00;
            str = "nuxContent";
            if (abstractC27649CzK != null) {
                String strA05 = abstractC27649CzK.A05(notesMigNuxBottomSheet.requireContext());
                AbstractC27649CzK abstractC27649CzK2 = notesMigNuxBottomSheet.A00;
                if (abstractC27649CzK2 != null) {
                    AbstractC26053CPw abstractC26053CPwA03 = abstractC27649CzK2.A03();
                    AbstractC27649CzK abstractC27649CzK3 = notesMigNuxBottomSheet.A00;
                    if (abstractC27649CzK3 != null) {
                        String strA04 = abstractC27649CzK3.A04(notesMigNuxBottomSheet.requireContext());
                        AbstractC27649CzK abstractC27649CzK4 = notesMigNuxBottomSheet.A00;
                        ViewOnClickListenerC27913DEm viewOnClickListenerC27913DEm = null;
                        if (abstractC27649CzK4 != null) {
                            InterfaceC60214UDw interfaceC60214UDwA02 = abstractC27649CzK4.A02(notesMigNuxBottomSheet.requireContext(), C29927E1u.A00, C29928E1v.A00);
                            Iterator<E> it = interfaceC60214UDwA02.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                if (((BTP) next).A01 == C0RG.A00) {
                                    break;
                                }
                            }
                            BTP btp = (BTP) next;
                            Iterator<E> it2 = interfaceC60214UDwA02.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                if (((BTP) next2).A01 == C0RG.A01) {
                                    break;
                                }
                            }
                            BTP btp2 = (BTP) next2;
                            Bundle bundleA0G = C18N.A0G();
                            CLO clo = notesMigNuxBottomSheet.A01;
                            if (clo != null) {
                                bundleA0G.putSerializable("notes_nux_result_type", clo);
                                if (btp == null || (str5 = btp.A02) == null) {
                                    str5 = "";
                                }
                                DFI dfiA01 = DFI.A01(bundleA0G, notesMigNuxBottomSheet, 74);
                                if (btp2 != null) {
                                    str6 = btp2.A02;
                                    viewOnClickListenerC27913DEm = new ViewOnClickListenerC27913DEm(new C22477AmH(3, notesMigNuxBottomSheet, bundleA0G), 2);
                                } else {
                                    str6 = null;
                                }
                                return new BW5(new BT7(dfiA01, viewOnClickListenerC27913DEm, str5, str6, true), abstractC26053CPwA03, strA04, null, strA05, null, true, true);
                            }
                            str = "nuxType";
                        }
                    }
                }
            }
        } else {
            if (this instanceof PinNuxBottomSheetFragment) {
                String string = AbstractC93744aC.A05(this).getString(2132030534);
                String string2 = AbstractC93744aC.A05(this).getString(2132030532);
                D9f d9fA0T = AbstractC22359AkK.A0T();
                return new BW5(new BT7(DFH.A01(this, 131), null, AbstractC93744aC.A0k(AbstractC93744aC.A05(this), 2132030533), null), new CAY(null, Integer.valueOf(d9fA0T.A03(CO9.A0Y, A1U())), d9fA0T.A03(CO9.A0Z, A1U()), 196, true), string2, null, string, null, true, true);
            }
            if (this instanceof ThreadDetailsNuxFragment) {
                String string3 = AbstractC93744aC.A05(this).getString(2132034147);
                String string4 = AbstractC93744aC.A05(this).getString(2132034146);
                D9f d9fA0T2 = AbstractC22359AkK.A0T();
                return new BW5(new BT7(DFH.A01(this, 46), null, AbstractC93744aC.A0k(AbstractC93744aC.A05(this), 2132021612), null), new CAY(null, Integer.valueOf(d9fA0T2.A03(CO9.A0g, A1U())), d9fA0T2.A03(CO9.A0h, A1U()), 356, false), string4, null, string3, null, true, true);
            }
            if (this instanceof ChannelJoinToInteractBottomSheetFragment) {
                return new BW5(new BT7(DFI.A01(requireContext(), this, 76), new ViewOnClickListenerC27913DEm(this, 17), AbstractC22354AkF.A0x(this, 2132031187), getString(2132031188), false), CAZ.A00(COA.A0P, null), getString(2132031189), null, getString(2132031190), null, true, true);
            }
            if (this instanceof LmsNuxBottomSheetFragment) {
                Resources resourcesA05 = AbstractC93744aC.A05(this);
                String string5 = resourcesA05.getString(2132024788);
                CAZ cazA00 = CAZ.A00(COA.A0G, null);
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5g;
                String string6 = resourcesA05.getString(2132024786);
                C29V c29v = C29V.A09;
                C29T c29t = C29T.A0D;
                return new BW5(new BT7(new ViewOnClickListenerC27913DEm(this, 7), new ViewOnClickListenerC27913DEm(this, 8), AbstractC93744aC.A0k(resourcesA05, 2132024785), resourcesA05.getString(2132024784)), cazA00, null, null, string5, AbstractC22355AkG.A0w(BSR.A00(enumC34131dQ, c29v, c29t, string6), BSR.A00(EnumC34131dQ.A30, c29v, c29t, resourcesA05.getString(2132024787))), true, true);
            }
            if (this instanceof MsgrRUPBlockBottomSheet) {
                return AbstractC26571Cfu.A00(this);
            }
            if (this instanceof ExampleNuxBottomSheet) {
                Context contextRequireContext = requireContext();
                MigColorScheme migColorSchemeA1U = A1U();
                for (EnumC25959CLf enumC25959CLf : EnumC25959CLf.values()) {
                    if (enumC25959CLf.f1145id == requireArguments().getInt("EXAMPLE_ID_KEY")) {
                        return AbstractC27852DAf.A01(contextRequireContext, migColorSchemeA1U, EnumC25948CKu.A02, enumC25959CLf);
                    }
                }
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
            if (this instanceof ViewOncePermanentNuxFragment) {
                BT7 bt7A01 = BT7.A01(DFH.A01(this, 142), AbstractC22354AkF.A0x(this, 2132035275), getString(2132035279), this, 143);
                String string7 = getString(2132035299);
                CAZ cazA002 = CAZ.A00(COA.A0o, null);
                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A7q;
                String string8 = getString(2132035291);
                String string9 = getString(2132035290);
                C29V c29v2 = C29V.A09;
                C29T c29t2 = C29T.A0D;
                return BW5.A00(bt7A01, cazA002, string7, AbstractC22356AkH.A10(new BSR(enumC34131dQ2, c29v2, c29t2, string8, string9, null), new BSR(EnumC34131dQ.A31, c29v2, c29t2, getString(2132035294), getString(2132035297), null), new BSR(EnumC34131dQ.A1h, c29v2, c29t2, getString(2132035296), getString(2132035295), null)));
            }
            if (this instanceof ViewOnceMessageViewedEducationFragment) {
                BT7 bt7 = new BT7(DFH.A01(this, 141), null, AbstractC22354AkF.A0x(this, 2132035275), null);
                String string10 = getString(2132035280);
                CAZ cazA003 = CAZ.A00(COA.A0o, null);
                Context contextRequireContext2 = requireContext();
                FbUserSession fbUserSession = this.fbUserSession;
                MigColorScheme migColorSchemeA1U2 = A1U();
                Bundle bundle = this.mArguments;
                if (bundle != null) {
                    i2 = !bundle.getBoolean("IS_PHOTO_MESSAGE") ? 2132035282 : 2132035281;
                }
                String strA0v = AbstractC22353AkE.A0v(contextRequireContext2, i2);
                String strA0t = C18N.A0t(contextRequireContext2, 2132035279);
                return new BW5(bt7, cazA003, AbstractC22359AkK.A0D(AbstractC22361AkM.A0D(contextRequireContext2, strA0v), AbstractC22356AkH.A0c(contextRequireContext2, DFI.A01(fbUserSession, this, 66), migColorSchemeA1U2, AbstractC165627oS.A0p(), strA0t), "[[learn-more]]", strA0t), null, string10, null, true, true);
            }
            if (this instanceof ViewOnceMessageNuxFragment) {
                ViewOnceMessageNuxFragment viewOnceMessageNuxFragment = (ViewOnceMessageNuxFragment) this;
                FbUserSession fbUserSessionA0L = C18P.A0L(viewOnceMessageNuxFragment);
                Bundle bundle2 = viewOnceMessageNuxFragment.mArguments;
                if (bundle2 == null || !bundle2.getBoolean("IS_SENDER")) {
                    AbstractC22360AkL.A1B(viewOnceMessageNuxFragment.A00, fbUserSessionA0L);
                    if (C18N.A1X(C1CO.A08(), 36323023756283645L)) {
                        BT7 bt72 = new BT7(DFH.A01(viewOnceMessageNuxFragment, 139), DFI.A01(fbUserSessionA0L, viewOnceMessageNuxFragment, 63), AbstractC22354AkF.A0x(viewOnceMessageNuxFragment, 2132035275), viewOnceMessageNuxFragment.getString(2132035279));
                        String string11 = viewOnceMessageNuxFragment.getString(2132035292);
                        CAZ cazA004 = CAZ.A00(COA.A0o, null);
                        EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A7q;
                        String string12 = viewOnceMessageNuxFragment.getString(2132035291);
                        String string13 = viewOnceMessageNuxFragment.getString(2132035290);
                        C29V c29v3 = C29V.A09;
                        C29T c29t3 = C29T.A0D;
                        return BW5.A00(bt72, cazA004, string11, AbstractC22356AkH.A10(new BSR(enumC34131dQ3, c29v3, c29t3, string12, string13, null), new BSR(EnumC34131dQ.A31, c29v3, c29t3, viewOnceMessageNuxFragment.getString(2132035294), viewOnceMessageNuxFragment.getString(2132035293), null), new BSR(EnumC34131dQ.A1h, c29v3, c29t3, viewOnceMessageNuxFragment.getString(2132035296), viewOnceMessageNuxFragment.getString(2132035295), null)));
                    }
                    BT7 bt73 = new BT7(DFH.A01(viewOnceMessageNuxFragment, 137), null, AbstractC22354AkF.A0x(viewOnceMessageNuxFragment, 2132035275), null);
                    String string14 = viewOnceMessageNuxFragment.getString(2132035280);
                    CAZ cazA005 = CAZ.A00(COA.A0o, null);
                    Context contextRequireContext3 = viewOnceMessageNuxFragment.requireContext();
                    MigColorScheme migColorSchemeA1U3 = viewOnceMessageNuxFragment.A1U();
                    Bundle bundle3 = viewOnceMessageNuxFragment.mArguments;
                    if (bundle3 != null) {
                        i = !bundle3.getBoolean("IS_PHOTO_MESSAGE") ? 2132035282 : 2132035281;
                    }
                    String strA0v2 = AbstractC22353AkE.A0v(contextRequireContext3, i);
                    String strA0t2 = C18N.A0t(contextRequireContext3, 2132035279);
                    return new BW5(bt73, cazA005, AbstractC22359AkK.A0D(AbstractC22361AkM.A0D(contextRequireContext3, strA0v2), AbstractC22356AkH.A0c(contextRequireContext3, DFI.A01(fbUserSessionA0L, viewOnceMessageNuxFragment, 65), migColorSchemeA1U3, AbstractC165627oS.A0p(), strA0t2), "[[learn-more]]", strA0t2), null, string14, null, true, true);
                }
                AbstractC22360AkL.A1B(viewOnceMessageNuxFragment.A00, fbUserSessionA0L);
                boolean zA1X = C18N.A1X(C1CO.A08(), 36323023756283645L);
                String string15 = viewOnceMessageNuxFragment.getString(2132035275);
                if (zA1X) {
                    C24750yX.A0C(string15);
                    BT7 bt74 = new BT7(DFH.A01(viewOnceMessageNuxFragment, 140), DFI.A01(fbUserSessionA0L, viewOnceMessageNuxFragment, 64), string15, viewOnceMessageNuxFragment.getString(2132035279));
                    String string16 = viewOnceMessageNuxFragment.getString(2132035289);
                    CAZ cazA006 = CAZ.A00(COA.A0o, null);
                    EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A7q;
                    String string17 = viewOnceMessageNuxFragment.getString(2132035288);
                    String string18 = viewOnceMessageNuxFragment.getString(2132035287);
                    C29V c29v4 = C29V.A09;
                    C29T c29t4 = C29T.A0D;
                    return new BW5(bt74, cazA006, null, null, string16, AbstractC22355AkG.A0w(new BSR(enumC34131dQ4, c29v4, c29t4, string17, string18, null), new BSR(EnumC34131dQ.A31, c29v4, c29t4, viewOnceMessageNuxFragment.getString(2132035298), viewOnceMessageNuxFragment.getString(2132035297), null)), true, true);
                }
                C24750yX.A0C(string15);
                BT7 bt75 = new BT7(DFH.A01(viewOnceMessageNuxFragment, 138), DFI.A01(fbUserSessionA0L, viewOnceMessageNuxFragment, 62), string15, viewOnceMessageNuxFragment.getString(2132035279));
                String string19 = viewOnceMessageNuxFragment.getString(2132035278);
                CAZ cazA007 = CAZ.A00(COA.A0o, null);
                EnumC34131dQ enumC34131dQ5 = EnumC34131dQ.A7q;
                String string20 = viewOnceMessageNuxFragment.getString(2132035277);
                String string21 = viewOnceMessageNuxFragment.getString(2132035276);
                C29V c29v5 = C29V.A09;
                C29T c29t5 = C29T.A0D;
                return new BW5(bt75, cazA007, null, null, string19, AbstractC22356AkH.A10(new BSR(enumC34131dQ5, c29v5, c29t5, string20, string21, null), new BSR(EnumC34131dQ.A31, c29v5, c29t5, viewOnceMessageNuxFragment.getString(2132035284), viewOnceMessageNuxFragment.getString(2132035283), null), new BSR(EnumC34131dQ.A1h, c29v5, c29t5, viewOnceMessageNuxFragment.getString(2132035286), viewOnceMessageNuxFragment.getString(2132035285), null)), true, true);
            }
            if (this instanceof MessengerQpBottomSheetFragment) {
                MessengerQpBottomSheetFragment messengerQpBottomSheetFragment = (MessengerQpBottomSheetFragment) this;
                String str7 = messengerQpBottomSheetFragment.A1g().A09;
                if (str7 == null) {
                    str7 = "";
                }
                String str8 = messengerQpBottomSheetFragment.A1g().A06;
                CAa cAa = str8 != null ? new CAa(null, null, null, str8) : null;
                String str9 = messengerQpBottomSheetFragment.A1g().A05;
                String str10 = str9 != null ? str9 : "";
                ImmutableList immutableList = messengerQpBottomSheetFragment.A1g().A01;
                ArrayList arrayList = null;
                if (immutableList != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator<E> it3 = immutableList.iterator();
                    while (it3.hasNext()) {
                        MessengerQuickPromotionViewModel.BulletListItem bulletListItem = (MessengerQuickPromotionViewModel.BulletListItem) it3.next();
                        String str11 = bulletListItem.A01;
                        if (str11 != null && (str2 = bulletListItem.A00) != null) {
                            MigColorScheme migColorSchemeA1U4 = messengerQpBottomSheetFragment.A1U();
                            C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
                            c33291beA0Z.A01 = str11;
                            c33291beA0Z.A00 = str2;
                            String str12 = (String) migColorSchemeA1U4.CsK(c33291beA0Z.A00());
                            if (str12 != null && !AbstractC18130li.A0Q(str12) && (((str3 = bulletListItem.A03) != null && !AbstractC18130li.A0Q(str3)) || ((str4 = bulletListItem.A02) != null && !AbstractC18130li.A0Q(str4)))) {
                                arrayListA0t.add(new BSR(null, C29V.A09, C29T.A0D, str3, bulletListItem.A02, str12));
                            }
                        }
                    }
                    arrayList = arrayListA0t;
                }
                String str13 = messengerQpBottomSheetFragment.A1g().A07;
                if (str13 == null) {
                    str13 = "";
                }
                return new BW5(new BT7(DFH.A01(messengerQpBottomSheetFragment, 106), messengerQpBottomSheetFragment.A1g().A08 != null ? DFH.A01(messengerQpBottomSheetFragment, 107) : null, str13, messengerQpBottomSheetFragment.A1g().A08), cAa, str10, null, str7, arrayList, true, true);
            }
            if (this instanceof PollsDiscoverabilityNuxFragment) {
                String string22 = getString(2132030632);
                CAX cax = new CAX(CO9.A0a, 1.5957f, false);
                EnumC34131dQ enumC34131dQ6 = EnumC34131dQ.A28;
                String string23 = getString(2132030625);
                String string24 = getString(2132030624);
                C29V c29v6 = C29V.A09;
                C29T c29t6 = C29T.A0D;
                return BW5.A00(BT7.A01(new A8B(this, 30), AbstractC22354AkF.A0x(this, 2132030626), getString(2132030629), this, 98), cax, string22, AbstractC22356AkH.A10(new BSR(enumC34131dQ6, c29v6, c29t6, string23, string24, null), new BSR(EnumC34131dQ.A47, c29v6, c29t6, getString(2132030628), getString(2132030627), null), new BSR(EnumC34131dQ.A1T, c29v6, c29t6, getString(2132030631), getString(2132030630), null)));
            }
            if (this instanceof BroadcastChannelNonCreatorAdminNuxBottomsheet) {
                String string25 = getString(2132019914);
                String string26 = getString(2132019912);
                CAZ cazA008 = CAZ.A00(COA.A0P, null);
                C0DK c0dkA0H = AbstractC165637oT.A0H(requireContext());
                c0dkA0H.A03(getString(2132019916));
                return new BW5(new BT7(DFH.A01(this, 97), null, AbstractC22354AkF.A0x(this, 2132019913), null), cazA008, string26, AbstractC22362AkN.A07(c0dkA0H, getString(2132019915)), string25, null, true, true);
            }
            if (this instanceof BroadcastChannelMembershipMilestoneBottomsheet) {
                BroadcastChannelMembershipMilestoneBottomsheet broadcastChannelMembershipMilestoneBottomsheet = (BroadcastChannelMembershipMilestoneBottomsheet) this;
                return new BW5(new BT7(DFI.A01(C1BN.A08(AbstractC165617oR.A0l(broadcastChannelMembershipMilestoneBottomsheet, 65552)), broadcastChannelMembershipMilestoneBottomsheet, 50), null, AbstractC22354AkF.A0x(broadcastChannelMembershipMilestoneBottomsheet, 2132021191), null), CAZ.A00(COA.A0x, null), AbstractC22356AkH.A0q(broadcastChannelMembershipMilestoneBottomsheet, "\u1f389", 2132021190), null, broadcastChannelMembershipMilestoneBottomsheet.getString(2132021192, AnonymousClass001.A1Z(broadcastChannelMembershipMilestoneBottomsheet.A00)), null, true, true);
            }
            if (this instanceof MemoriesTemplatesMessagesNuxFragment) {
                MemoriesTemplatesMessagesNuxFragment memoriesTemplatesMessagesNuxFragment = (MemoriesTemplatesMessagesNuxFragment) this;
                BT7 bt76 = new BT7(DFH.A01(memoriesTemplatesMessagesNuxFragment, 33), null, AbstractC22354AkF.A0x(memoriesTemplatesMessagesNuxFragment, R.string.ok), null);
                String string27 = memoriesTemplatesMessagesNuxFragment.getString(2132025537);
                FbUserSession fbUserSession2 = memoriesTemplatesMessagesNuxFragment.fbUserSession;
                Context contextRequireContext4 = memoriesTemplatesMessagesNuxFragment.requireContext();
                C0DK c0dkA0H2 = AbstractC165637oT.A0H(contextRequireContext4);
                c0dkA0H2.A03(memoriesTemplatesMessagesNuxFragment.getString(2132025536));
                c0dkA0H2.A03(" ");
                C273418w.A0G(memoriesTemplatesMessagesNuxFragment.A00);
                c0dkA0H2.A05(AbstractC22352AkD.A0h(contextRequireContext4, new ViewOnClickListenerC27924DEx(contextRequireContext4, fbUserSession2, AbstractC22354AkF.A0T(), C18O.A0k(C1CO.A0B(fbUserSession2, 0), 36885475494463096L), 0), memoriesTemplatesMessagesNuxFragment.A1U(), AbstractC165627oS.A0p()), 33);
                return new BW5(bt76, null, AbstractC22359AkK.A0C(c0dkA0H2, memoriesTemplatesMessagesNuxFragment.getString(2132025535)), null, string27, null, true, true);
            }
            if (this instanceof DailyTimeLimitReminderBottomSheet) {
                return new BW5(new BT7(DFH.A01(this, 7), null, AbstractC22354AkF.A0x(this, R.string.ok), null), CAZ.A00(COA.A0A, null), getString(2132021314), null, AbstractC22360AkL.A0r(AbstractC93744aC.A05(this), requireArguments().getInt("time_left_key"), com.facebook.orca.R.plurals._name_removed__res_0x7f120030), null, true, true);
            }
            if (this instanceof Web2MobileResetSuccessBottomSheetFragment) {
                Web2MobileResetSuccessBottomSheetFragment web2MobileResetSuccessBottomSheetFragment = (Web2MobileResetSuccessBottomSheetFragment) this;
                return new BW5(new BT7(web2MobileResetSuccessBottomSheetFragment.A01, null, AbstractC22354AkF.A0x(web2MobileResetSuccessBottomSheetFragment, 2132022241), null), CAZ.A00(COA.A05, null), web2MobileResetSuccessBottomSheetFragment.getString(2132022242), null, web2MobileResetSuccessBottomSheetFragment.getString(2132022243), null, true, true);
            }
            if (this instanceof ThirdPartyChatsUsernameRevocationNuxBottomSheet) {
                ThirdPartyChatsUsernameRevocationNuxBottomSheet thirdPartyChatsUsernameRevocationNuxBottomSheet = (ThirdPartyChatsUsernameRevocationNuxBottomSheet) this;
                return new BW5(new BT7(thirdPartyChatsUsernameRevocationNuxBottomSheet.A00, null, AbstractC22354AkF.A0x(thirdPartyChatsUsernameRevocationNuxBottomSheet, 2132034034), null), CAZ.A00(COA.A0U, null), thirdPartyChatsUsernameRevocationNuxBottomSheet.getString(2132034070), null, thirdPartyChatsUsernameRevocationNuxBottomSheet.getString(2132034071), null, true, true);
            }
            if (!(this instanceof ChatCaptainInviteBottomSheetFragment)) {
                if (this instanceof EditWithAiMediaEditorNux) {
                    return new BW5(new BT7(new K09(this, 31), null, AbstractC22354AkF.A0x(this, 2132021949), null), new CAX(CO9.A0Q, 1.6652542f, true), getString(2132021950), null, getString(2132021951), null, true, true);
                }
                return null;
            }
            ChatCaptainInviteBottomSheetFragment chatCaptainInviteBottomSheetFragment = (ChatCaptainInviteBottomSheetFragment) this;
            ChatCaptainInviteBottomSheetFragment.A06(chatCaptainInviteBottomSheetFragment, "chat_host_edu_bottom_sheet", "channel_list", "view_chat_host_invite_bottom_sheet_rendered");
            String str14 = chatCaptainInviteBottomSheetFragment.A05;
            if (str14 != null) {
                String strA0q = AbstractC22356AkH.A0q(chatCaptainInviteBottomSheetFragment, str14, 2132024483);
                CAZ cazA009 = CAZ.A00(COA.A0R, null);
                EnumC34131dQ enumC34131dQ7 = EnumC34131dQ.A47;
                String string28 = chatCaptainInviteBottomSheetFragment.getString(2132019961);
                String string29 = chatCaptainInviteBottomSheetFragment.getString(2132019962);
                C29V c29v7 = C29V.A09;
                C29T c29t7 = C29T.A0D;
                return new BW5(new BT7(DFG.A00(chatCaptainInviteBottomSheetFragment, 48), DFG.A00(chatCaptainInviteBottomSheetFragment, 49), AbstractC22354AkF.A0x(chatCaptainInviteBottomSheetFragment, 2132017745), chatCaptainInviteBottomSheetFragment.getString(2132021473), false), cazA009, null, null, strA0q, AbstractC22356AkH.A10(new BSR(enumC34131dQ7, c29v7, c29t7, string28, string29, null), new BSR(EnumC34131dQ.A6m, c29v7, c29t7, chatCaptainInviteBottomSheetFragment.getString(2132019958), chatCaptainInviteBottomSheetFragment.getString(2132019959), null), new BSR(EnumC34131dQ.A1k, c29v7, c29t7, chatCaptainInviteBottomSheetFragment.getString(2132019963), chatCaptainInviteBottomSheetFragment.getString(2132019964), null)), true, true);
            }
            str = "threadName";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public BW6 A1f(C41681s6 c41681s6) {
        if (this instanceof ExampleRestrictedNuxBottomSheet) {
            MigColorScheme migColorSchemeA1U = A1U();
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
            for (CLV clv : CLV.values()) {
                if (clv.f1143id == requireArguments().getInt("EXAMPLE_ID_KEY")) {
                    return AbstractC27852DAf.A03(c0x0A0C, c41681s6, migColorSchemeA1U, clv);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        if (this instanceof QuicksnapInstructionsNuxBottomSheetFragment) {
            String string = getString(2132031341);
            CAX cax = new CAX(CO9.A0c, 0.97402596f, false);
            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A7q;
            String string2 = getString(2132031339);
            C29V c29v = C29V.A09;
            C29T c29t = C29T.A0D;
            BSR bsrA00 = BSR.A00(enumC34131dQ, c29v, c29t, string2);
            BSR bsrA002 = BSR.A00(EnumC34131dQ.A3m, c29v, c29t, getString(2132031340));
            BSR bsrA003 = BSR.A00(EnumC34131dQ.A7J, c29v, c29t, getString(2132031338));
            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A4N;
            C0DK c0dkA0H = AbstractC165637oT.A0H(requireContext());
            c0dkA0H.A03(getString(2132031343));
            return new BW6(null, null, null, cax, string, null, null, null, null, AbstractC16250gj.A1H(bsrA00, bsrA002, bsrA003, BSR.A00(enumC34131dQ2, c29v, c29t, AbstractC22362AkN.A07(c0dkA0H, getString(2132031342)))), true, true);
        }
        if (this instanceof QuicksnapCreationOnboardingNuxBottomSheetFragment) {
            String string3 = getString(2132031351);
            String string4 = getString(2132031348);
            return new BW6(null, new BT7(DFI.A01(C273318u.A00(82757), this, 54), null, AbstractC22354AkF.A0x(this, 2132031350), null), null, new CAX(CO9.A0b, 1.6981132f, false), string3, string4, null, null, null, null, true, true);
        }
        if (!(this instanceof QuicksnapConsumptionOnboardingNuxBottomSheetFragment)) {
            return null;
        }
        QuicksnapConsumptionOnboardingNuxBottomSheetFragment quicksnapConsumptionOnboardingNuxBottomSheetFragment = (QuicksnapConsumptionOnboardingNuxBottomSheetFragment) this;
        FbUserSession fbUserSessionA0L = C18P.A0L(quicksnapConsumptionOnboardingNuxBottomSheetFragment);
        long j = C24926Bnf.A03;
        MigColorScheme migColorSchemeA1U2 = quicksnapConsumptionOnboardingNuxBottomSheetFragment.A1U();
        List list = quicksnapConsumptionOnboardingNuxBottomSheetFragment.A00;
        C18Q.A0W(fbUserSessionA0L, migColorSchemeA1U2, list);
        C24926Bnf c24926Bnf = new C24926Bnf();
        c24926Bnf.A00 = fbUserSessionA0L;
        c24926Bnf.A01 = migColorSchemeA1U2;
        c24926Bnf.A02 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new BW6(c24926Bnf, new BT7(DFH.A01(quicksnapConsumptionOnboardingNuxBottomSheetFragment, MinidumpReader.MODULE_FULL_SIZE), null, AbstractC22354AkF.A0x(quicksnapConsumptionOnboardingNuxBottomSheetFragment, 2132031349), null), null, null, null, null, null, null, null, null, true, true);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1399794050);
        super.onCreate(bundle);
        this.addNestedScrollContainer = true;
        C0DX.A08(-1207419172, iA02);
    }
}

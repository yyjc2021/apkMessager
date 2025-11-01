package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.memberlistitem.bannedmemberscountlistitem.BannedMembersCountListItemImplementation;
import com.facebook.messaging.communitymessaging.plugins.memberrequest.memberrequestlistitem.MemberRequestListItemImplementation;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.quicksnap.consumption.overflowmenu.MsgrQuicksnapArchiveGridOverflowMenuFragment;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DS7 implements S2B {

    /* renamed from: $t */
    public final int f1304$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DS7(int i, Object obj, Object obj2, Object obj3) {
        this.f1304$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:332:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x02a7 A[LOOP:4: B:372:0x02a1->B:374:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x061c  */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) throws NumberFormatException {
        JY9 jy9A01;
        MenuItem menuItemAdd;
        MenuItem.OnMenuItemClickListener dEf;
        C0C c0c;
        String str;
        CYZ cyz;
        C0WC c0wc;
        C22456Alw c22456AlwA0Y;
        C22454Alu c22454Alu;
        Object value;
        C23061AwO c23061AwO;
        int i;
        int i2;
        DialogInterface.OnClickListener ddf;
        String strA0g;
        Long lValueOf;
        User user;
        User user2;
        ThreadKey threadKey;
        C2JG c2jg;
        Function1 function1A01;
        int i3;
        FbUserSession fbUserSession;
        CTQ ctq;
        D9D d9d;
        MemoryViewModel memoryViewModel;
        InterfaceC44202Ksk c27944DFr;
        InterfaceC90164Io interfaceC90164IoA09;
        long j;
        int i4;
        Drawable drawableA00;
        switch (this.f1304$t) {
            case 0:
                HTZ htz = (HTZ) this.A01;
                AbstractC22360AkL.A1M(htz, AbstractC22355AkG.A0k(htz), (InterfaceC44543KyP) this.A02, this.A00);
                return;
            case 1:
                C24779BlI c24779BlI = (C24779BlI) this.A02;
                if (c24779BlI.A07) {
                    AbstractC27651CzM abstractC27651CzM = c24779BlI.A03;
                    C03R c03rA17 = C18N.A17(AbstractC22352AkD.A0n(this.A00), AbstractC22352AkD.A0n(this.A01));
                    c0c = (C0C) abstractC27651CzM;
                    AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                    if (aiBotCreationViewModel != null) {
                        C0WC c0wc2 = aiBotCreationViewModel.A0F;
                        ArrayList arrayListA0r = AbstractC22352AkD.A0r(AbstractC22353AkE.A0P(c0wc2).A01);
                        arrayListA0r.add(c03rA17);
                        while (!C22455Alv.A02(arrayListA0r, c0wc2)) {
                        }
                    }
                } else {
                    if (c24779BlI.A08) {
                        String str2 = c24779BlI.A05;
                        if (str2 != null) {
                            C2JG c2jg2 = (C2JG) this.A00;
                            C2JG c2jg3 = (C2JG) this.A01;
                            C0C c0c2 = (C0C) c24779BlI.A03;
                            C29114DnN c29114DnN = new C29114DnN(C18N.A17(c2jg2.A00(), c2jg3.A00()), c0c2, str2, 0, c24779BlI.A09);
                            AiBotCreationViewModel aiBotCreationViewModel2 = c0c2.A0A;
                            if (aiBotCreationViewModel2 == null || !aiBotCreationViewModel2.A0Y()) {
                                C0C.A07(c0c2, c29114DnN);
                                return;
                            } else {
                                c29114DnN.invoke();
                                return;
                            }
                        }
                        return;
                    }
                    AbstractC27651CzM abstractC27651CzM2 = c24779BlI.A03;
                    C03R c03rA172 = C18N.A17(AbstractC22352AkD.A0n(this.A00), AbstractC22352AkD.A0n(this.A01));
                    c0c = (C0C) abstractC27651CzM2;
                    AiBotCreationViewModel aiBotCreationViewModel3 = c0c.A0A;
                    if (aiBotCreationViewModel3 != null) {
                        aiBotCreationViewModel3.A0Q(c03rA172);
                    }
                }
                c0c.A04.Coh(c0c.A0D);
                return;
            case 2:
                C24779BlI c24779BlI2 = (C24779BlI) this.A02;
                boolean z = c24779BlI2.A07;
                AbstractC27651CzM abstractC27651CzM3 = c24779BlI2.A03;
                int i5 = c24779BlI2.A00;
                C03R c03rA173 = C18N.A17(AbstractC22352AkD.A0n(this.A00), AbstractC22352AkD.A0n(this.A01));
                c0c = (C0C) abstractC27651CzM3;
                AiBotCreationViewModel aiBotCreationViewModel4 = c0c.A0A;
                if (z) {
                    if (aiBotCreationViewModel4 != null) {
                        C0WC c0wc3 = aiBotCreationViewModel4.A0F;
                        ArrayList arrayListA0r2 = AbstractC22352AkD.A0r(AbstractC22353AkE.A0P(c0wc3).A01);
                        if (i5 < arrayListA0r2.size()) {
                            arrayListA0r2.set(i5, c03rA173);
                            while (!C22455Alv.A02(arrayListA0r2, c0wc3)) {
                            }
                        }
                    }
                } else if (aiBotCreationViewModel4 != null && (c22456AlwA0Y = AbstractC22353AkE.A0Y((c0wc = aiBotCreationViewModel4.A0G))) != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
                    ArrayList arrayListA0r3 = AbstractC22352AkD.A0r(c22454Alu.A03);
                    if (i5 < arrayListA0r3.size()) {
                        arrayListA0r3.set(i5, c03rA173);
                        C22454Alu c22454AluA00 = C22454Alu.A00(c22454Alu, null, null, null, null, AbstractC12100Xa.A0m(arrayListA0r3), null, null, 495);
                        do {
                            value = c0wc.getValue();
                        } while (!c0wc.AH4(value, AbstractC22360AkL.A0Z(c22454AluA00, value)));
                    }
                }
                c0c.A04.Coh(c0c.A0D);
                return;
            case 3:
                C24803Blg c24803Blg = (C24803Blg) this.A02;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A01;
                MigColorScheme migColorScheme = c24803Blg.A02;
                boolean z2 = c24803Blg.A07;
                AbstractC272018e.A05(68401);
                Context contextA08 = AbstractC22356AkH.A08(interfaceC881248q);
                C24750yX.A0I(contextA08, migColorScheme);
                c23061AwO = new C23061AwO(contextA08, migColorScheme);
                c23061AwO.A0M(z2 ? 2132025059 : 2132025060);
                if (c24803Blg.A0A) {
                    i = 2132025072;
                    if (z2) {
                        i = 2132025071;
                    }
                } else {
                    i = 2132025055;
                    if (z2) {
                        i = 2132025054;
                    }
                }
                c23061AwO.A0J(AbstractC480029j.A08(interfaceC881248q, i));
                c23061AwO.A0C(DC3.A00, 2132025062);
                i2 = z2 ? 2132025064 : 2132025065;
                ddf = new DDF(c24803Blg, 17);
                c23061AwO.A0B(ddf, i2);
                AbstractC22355AkG.A17(c23061AwO);
                return;
            case 4:
                C24750yX.A0G(view, 0);
                GQ3 gq3 = (GQ3) this.A00;
                C24803Blg c24803Blg2 = (C24803Blg) this.A02;
                jy9A01 = gq3.A01(view, c24803Blg2.A02);
                menuItemAdd = jy9A01.A04.add(c24803Blg2.A07 ? 2132025080 : 2132025079);
                dEf = new DEf(c24803Blg2, 0);
                menuItemAdd.setOnMenuItemClickListener(dEf);
                jy9A01.A01();
                return;
            case 5:
                C24750yX.A0G(view, 0);
                D4P d4p = (D4P) AbstractC22353AkE.A0u(this.A01, 82695);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                Parcelable parcelableA01 = ParcelableSecondaryData.A01((ParcelableSecondaryData) this.A00, Community.class, null);
                if (parcelableA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                Community community = (Community) parcelableA01;
                int iA04 = AbstractC93754aD.A04(community, interfaceC875145mA00, 1);
                CommunityEditingProfileFragment communityEditingProfileFragment = new CommunityEditingProfileFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("community", community);
                communityEditingProfileFragment.setArguments(bundleA0G);
                interfaceC875145mA00.DA5(communityEditingProfileFragment, "CommunityEditingProfileFragment");
                D4P.A00(d4p, null, null, iA04, 0, AbstractC22357AkI.A0B(community), AbstractC22358AkJ.A09(community), AbstractC22358AkJ.A0B((User) this.A02));
                return;
            case 6:
                C24750yX.A0G(view, 0);
                BannedMembersCountListItemImplementation bannedMembersCountListItemImplementation = (BannedMembersCountListItemImplementation) this.A02;
                FbUserSession fbUserSession2 = bannedMembersCountListItemImplementation.A02;
                C177708Wo c177708Wo = (C177708Wo) AbstractC165617oR.A0o(this.A00);
                C28565Dct c28565Dct = bannedMembersCountListItemImplementation.A05;
                if (c28565Dct == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long jA0B = AbstractC22358AkJ.A0B(c28565Dct.A03);
                ThreadSummary threadSummary = bannedMembersCountListItemImplementation.A04;
                if (threadSummary == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                long j2 = threadSummary.A0i.A04;
                Fragment fragment = (Fragment) this.A01;
                C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(bannedMembersCountListItemImplementation.A03);
                ThreadSummary threadSummary2 = bannedMembersCountListItemImplementation.A04;
                if (threadSummary2 == null || (threadKey = threadSummary2.A0g) == null) {
                    strA0g = null;
                    if (threadSummary2 == null) {
                        lValueOf = null;
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    if (threadSummary2 != null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0g2 = C18O.A0g(threadSummary2.A0i);
                    C28565Dct c28565Dct2 = bannedMembersCountListItemImplementation.A05;
                    c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g2, (c28565Dct2 == null || (user2 = c28565Dct2.A03) == null) ? null : user2.A17, "unban_button", "chat_member_list", "unban_chat_member_initiated", null, null, AbstractC26305CbE.A00(bannedMembersCountListItemImplementation.A00, fbUserSession2, threadSummary2)));
                    AbstractC272018e.A05(68401);
                    FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
                    MigColorScheme migColorScheme2 = bannedMembersCountListItemImplementation.A06;
                    C24750yX.A0I(fragmentActivityRequireActivity, migColorScheme2);
                    c23061AwO = new C23061AwO(fragmentActivityRequireActivity, migColorScheme2);
                    Context context = bannedMembersCountListItemImplementation.A00;
                    Resources resources = context.getResources();
                    C28565Dct c28565Dct3 = bannedMembersCountListItemImplementation.A05;
                    Name name = (c28565Dct3 == null || (user = c28565Dct3.A03) == null) ? null : user.A0a;
                    ThreadSummary threadSummary3 = bannedMembersCountListItemImplementation.A04;
                    c23061AwO.A0P(AbstractC165617oR.A0t(resources, name, threadSummary3 != null ? threadSummary3.A1s : null, 2132019079));
                    AbstractC22354AkF.A13(context.getResources(), c23061AwO, 2132019077);
                    c23061AwO.A0D(new DBd(view, fragment, fbUserSession2, c177708Wo, bannedMembersCountListItemImplementation, jA0B, j2), 2132019076);
                    i2 = 2132019078;
                    ddf = DCX.A00;
                    c23061AwO.A0B(ddf, i2);
                    AbstractC22355AkG.A17(c23061AwO);
                    return;
                }
                strA0g = C18O.A0g(threadKey);
                lValueOf = Long.valueOf(threadSummary2.A06);
                String strValueOf2 = String.valueOf(lValueOf);
                if (threadSummary2 != null) {
                }
                break;
            case 7:
                MemberRequestListItemImplementation memberRequestListItemImplementation = (MemberRequestListItemImplementation) this.A02;
                FbUserSession fbUserSession3 = memberRequestListItemImplementation.A02;
                MemberRequestListItemImplementation.A00(memberRequestListItemImplementation, "decline_button", "decline_member_join_request");
                C27639Cz9 c27639Cz9 = (C27639Cz9) C273418w.A0D(memberRequestListItemImplementation.A04);
                CommunityExtraData communityExtraData = (CommunityExtraData) this.A00;
                long j3 = Long.parseLong(communityExtraData.A07);
                long j4 = communityExtraData.A00;
                C28565Dct c28565Dct4 = memberRequestListItemImplementation.A07;
                if (c28565Dct4 == null) {
                    throw AnonymousClass001.A0O();
                }
                c27639Cz9.A02(fbUserSession3, new DLP(this.A01, memberRequestListItemImplementation, 1), null, j3, j4, AbstractC22358AkJ.A0B(c28565Dct4.A03));
                return;
            case 8:
                MemberRequestListItemImplementation memberRequestListItemImplementation2 = (MemberRequestListItemImplementation) this.A02;
                FbUserSession fbUserSession4 = memberRequestListItemImplementation2.A02;
                MemberRequestListItemImplementation.A00(memberRequestListItemImplementation2, "approve_button", "approve_member_join_request");
                C27639Cz9 c27639Cz92 = (C27639Cz9) C273418w.A0D(memberRequestListItemImplementation2.A04);
                CommunityExtraData communityExtraData2 = (CommunityExtraData) this.A00;
                long j5 = Long.parseLong(communityExtraData2.A07);
                long j6 = communityExtraData2.A00;
                C28565Dct c28565Dct5 = memberRequestListItemImplementation2.A07;
                if (c28565Dct5 == null) {
                    throw AnonymousClass001.A0O();
                }
                c27639Cz92.A01(fbUserSession4, new DLP(this.A01, memberRequestListItemImplementation2, 2), null, j5, j6, AbstractC22358AkJ.A0B(c28565Dct5.A03));
                return;
            case 9:
                C24379Beq c24379Beq = (C24379Beq) this.A02;
                ThreadKey threadKey2 = (ThreadKey) this.A01;
                c2jg = (C2JG) this.A00;
                c24379Beq.A03.invoke(c2jg.A00(), C18O.A0g(threadKey2));
                function1A01 = E07.A00;
                c2jg.A05(function1A01);
                return;
            case 10:
                i3 = 0;
                C24750yX.A0G(view, 0);
                InterfaceC881248q interfaceC881248q2 = (InterfaceC881248q) this.A01;
                fbUserSession = (FbUserSession) this.A00;
                C24383Beu c24383Beu = (C24383Beu) this.A02;
                ctq = (CTQ) AbstractC22355AkG.A0q(interfaceC881248q2, 82364);
                d9d = c24383Beu.A02;
                memoryViewModel = c24383Beu.A01;
                AbstractC93764aE.A0j(i3, fbUserSession, d9d, memoryViewModel);
                Context context2 = view.getContext();
                jy9A01 = ((GQ3) AbstractC93744aC.A0f(ctq.A00, 68400)).A01(view, ctq.A02);
                C24750yX.A0F(context2);
                CLY[] clyArrValues = CLY.values();
                ArrayList<CLY> arrayListA0t = AnonymousClass001.A0t();
                for (CLY cly : clyArrValues) {
                    if (memoryViewModel.A0L) {
                        int i6 = cly.buttonId;
                        if (i6 != 0) {
                            if (i6 == 1 || i6 == 2) {
                                arrayListA0t.add(cly);
                            }
                        } else if (AbstractC22361AkM.A1U()) {
                        }
                    } else if (cly.buttonId == 0) {
                    }
                }
                for (CLY cly2 : arrayListA0t) {
                    jy9A01.A04.add(i3, cly2.buttonId, i3, cly2.stringResId);
                }
                c27944DFr = new C27944DFr(i3, context2, d9d, fbUserSession, memoryViewModel, ctq);
                jy9A01.A01 = c27944DFr;
                jy9A01.A01();
                return;
            case 11:
                i3 = 0;
                C24750yX.A0G(view, 0);
                InterfaceC881248q interfaceC881248q3 = (InterfaceC881248q) this.A01;
                fbUserSession = (FbUserSession) this.A00;
                C24508Bgv c24508Bgv = (C24508Bgv) this.A02;
                ctq = (CTQ) AbstractC22355AkG.A0q(interfaceC881248q3, 82364);
                d9d = c24508Bgv.A02;
                memoryViewModel = c24508Bgv.A01;
                AbstractC93764aE.A0j(i3, fbUserSession, d9d, memoryViewModel);
                Context context22 = view.getContext();
                jy9A01 = ((GQ3) AbstractC93744aC.A0f(ctq.A00, 68400)).A01(view, ctq.A02);
                C24750yX.A0F(context22);
                CLY[] clyArrValues2 = CLY.values();
                ArrayList<CLY> arrayListA0t2 = AnonymousClass001.A0t();
                while (i < r3) {
                }
                while (r3.hasNext()) {
                }
                c27944DFr = new C27944DFr(i3, context22, d9d, fbUserSession, memoryViewModel, ctq);
                jy9A01.A01 = c27944DFr;
                jy9A01.A01();
                return;
            case 12:
                C23363B5j c23363B5j = ((C9LL) this.A02).A01;
                CharSequence charSequenceA08 = C169037vG.A08(((C2H4) this.A01).A00, (C57162hE) this.A00);
                C24750yX.A0C(charSequenceA08);
                Bundle bundle = c23363B5j.mArguments;
                if (bundle != null) {
                    long j7 = bundle.getLong("thread_id");
                    if (c23363B5j.A02 == null) {
                        str = "logger";
                    } else if (c23363B5j.A00 == null) {
                        str = "fbUserSession";
                    } else {
                        C22369AkV.A02(CO7.A0A, Long.valueOf(j7), 304, 17, C22369AkV.A00());
                        CT4 ct4 = c23363B5j.A03;
                        if (ct4 != null) {
                            ThreadKey threadKeyA07 = ThreadKey.A07(j7);
                            String string = charSequenceA08.toString();
                            C24750yX.A0G(string, 1);
                            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(ct4.A00, 82300);
                            long j8 = threadKeyA07.A04;
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59117TiU((Object) mailboxFeature, (Object) 1, (Object) mailboxFutureImplA04, string, 3, j8), false);
                            InterfaceC44599KzJ interfaceC44599KzJ = c23363B5j.A01;
                            if (interfaceC44599KzJ != null) {
                                interfaceC44599KzJ.AOh(null, C0RG.A0I);
                                return;
                            }
                            return;
                        }
                        str = "promptService";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 13:
                C52052Sj eventTrigger = C1GB.getEventTrigger(((C2H4) this.A01).A00, -727841488, (C57162hE) this.A00);
                CharSequence charSequence = eventTrigger == null ? null : (CharSequence) AbstractC22361AkM.A0m(eventTrigger);
                C24628Bir c24628Bir = (C24628Bir) this.A02;
                B5A b5a = c24628Bir.A01;
                String str3 = c24628Bir.A04;
                String string2 = charSequence.toString();
                boolean zA0Q = C24750yX.A0Q(0, str3, string2);
                PromptArgs promptArgs = b5a.A02;
                String str4 = "promptArgs";
                if (promptArgs != null) {
                    ThreadKey threadKey3 = promptArgs.A01;
                    str = "fbUserSession";
                    if (threadKey3 != null) {
                        long jA0w = threadKey3.A0w();
                        C273418w.A0G(b5a.A06);
                        if (b5a.A00 != null) {
                            AbstractC22354AkF.A18(CO7.A0C, Long.valueOf(jA0w), C18O.A0x("prompt_id", str3), 315, 8);
                            cyz = b5a.A03;
                            if (cyz != null) {
                                str4 = "presenter";
                            } else {
                                FbUserSession fbUserSession5 = b5a.A00;
                                if (fbUserSession5 != null) {
                                    CTg cTg = (CTg) C273418w.A0D(cyz.A04);
                                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str3, "prompt_id");
                                    C06T.A00(c06tA0Q, string2, AbstractC50862Ofx.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS));
                                    GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
                                    C273418w.A0J(cTg.A01, new C28532DcM(fbUserSession5, cTg, str3, 5), AbstractC22359AkK.A0t(fbUserSession5, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BNM.class, "ResponseCreationMutation", null, null, "fbandroid", -1900067442, 0, 3107652617L, 3107652617L, false, zA0Q))));
                                    cyz.A05.A02(C0RG.A00, 0, 0);
                                    b5a.mFragmentManager.A0v();
                                    InterfaceC875145m interfaceC875145mA002 = AbstractC44921yC.A00(b5a.A01);
                                    if (!interfaceC875145mA002.Baj()) {
                                        return;
                                    }
                                    C27411Cua c27411Cua = B5M.A07;
                                    PromptArgs promptArgs2 = b5a.A02;
                                    if (promptArgs2 != null) {
                                        c27411Cua.A00(interfaceC875145mA002, promptArgs2);
                                        return;
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str);
                    } else {
                        cyz = b5a.A03;
                        if (cyz != null) {
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 14:
                C25133Br0 c25133Br0 = (C25133Br0) this.A02;
                long j9 = C25133Br0.A0D;
                C23082Awn c23082Awn = c25133Br0.A05;
                C0WC c0wc4 = c23082Awn.A07;
                c0wc4.D60(AbstractC22360AkL.A0l(c0wc4.getValue()));
                if (!AbstractC22359AkK.A1a(c0wc4)) {
                    c23082Awn.A08.D60(C18170lm.A00);
                }
                ((C2JG) this.A00).A05(C22690Apq.A01(c25133Br0, 10));
                c2jg = (C2JG) this.A01;
                function1A01 = C22690Apq.A01(c25133Br0, 11);
                c2jg.A05(function1A01);
                return;
            case 15:
                CHG chg = MigBottomSheetDialogFragment.A00;
                C25133Br0 c25133Br02 = (C25133Br0) this.A02;
                long j10 = C25133Br0.A0D;
                C0X0 c0x0 = c25133Br02.A02;
                MigColorScheme migColorScheme3 = c25133Br02.A07;
                int size = ((Set) AbstractC22352AkD.A0n(this.A01)).size();
                C27160Cpr c27160Cpr = (C27160Cpr) this.A00;
                C24750yX.A0I(c0x0, migColorScheme3);
                if (c0x0.A0a("MsgrQuicksnapArchiveGridOverflowMenuFragment") == null) {
                    MsgrQuicksnapArchiveGridOverflowMenuFragment msgrQuicksnapArchiveGridOverflowMenuFragment = new MsgrQuicksnapArchiveGridOverflowMenuFragment();
                    msgrQuicksnapArchiveGridOverflowMenuFragment.overrideColorScheme = migColorScheme3;
                    msgrQuicksnapArchiveGridOverflowMenuFragment.A01 = c27160Cpr;
                    msgrQuicksnapArchiveGridOverflowMenuFragment.A00 = size;
                    msgrQuicksnapArchiveGridOverflowMenuFragment.A0x(c0x0, "MsgrQuicksnapArchiveGridOverflowMenuFragment");
                    return;
                }
                return;
            case 16:
                ((View) this.A00).setVisibility(8);
                MsgrQuicksnapComposerFragment.A08((View) this.A01, (MsgrQuicksnapComposerFragment) this.A02);
                return;
            case 17:
                C24750yX.A0G(view, 0);
                InterfaceC881248q interfaceC881248q4 = (InterfaceC881248q) this.A01;
                Object obj = this.A00;
                C24699Bk0 c24699Bk0 = (C24699Bk0) this.A02;
                C26118CSp c26118CSp = (C26118CSp) AbstractC22355AkG.A0q(interfaceC881248q4, 82452);
                MigColorScheme migColorScheme4 = c24699Bk0.A02;
                AbstractC26194CXw abstractC26194CXw = c24699Bk0.A01;
                boolean z3 = c24699Bk0.A06;
                int iA0A = AbstractC165627oS.A0A(migColorScheme4, abstractC26194CXw, 2);
                Context context3 = view.getContext();
                jy9A01 = ((GQ3) AbstractC93744aC.A0f(c26118CSp.A00, 68400)).A01(view, migColorScheme4);
                C24750yX.A0F(context3);
                C273418w.A0G(c26118CSp.A01);
                EnumC25956CLc[] enumC25956CLcArrValues = EnumC25956CLc.values();
                ArrayList<EnumC25956CLc> arrayListA0t3 = AnonymousClass001.A0t();
                for (EnumC25956CLc enumC25956CLc : enumC25956CLcArrValues) {
                    int i7 = enumC25956CLc.buttonId;
                    if (i7 == 0) {
                        interfaceC90164IoA09 = C273418w.A09(c26118CSp.A01);
                        j = 36320811845960556L;
                    } else if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 == iA0A) {
                                interfaceC90164IoA09 = C273418w.A09(c26118CSp.A01);
                                j = 36320811846681461L;
                            } else if (i7 == 4) {
                                interfaceC90164IoA09 = C273418w.A09(c26118CSp.A01);
                                j = 36320811847730047L;
                            }
                        } else if (C18N.A1X(C273418w.A09(c26118CSp.A01), 36320811846091630L) && !z3) {
                            arrayListA0t3.add(enumC25956CLc);
                        }
                    } else {
                        interfaceC90164IoA09 = C273418w.A09(c26118CSp.A01);
                        j = 36320811846026093L;
                    }
                    if (C18N.A1X(interfaceC90164IoA09, j)) {
                    }
                }
                for (EnumC25956CLc enumC25956CLc2 : arrayListA0t3) {
                    jy9A01.A04.add(0, enumC25956CLc2.buttonId, 0, enumC25956CLc2.stringResId);
                }
                c27944DFr = new C27942DFp(abstractC26194CXw, obj, 1);
                jy9A01.A01 = c27944DFr;
                jy9A01.A01();
                return;
            case 18:
                C24750yX.A0G(view, 0);
                C24640Bj3 c24640Bj3 = (C24640Bj3) this.A02;
                Object obj2 = this.A01;
                jy9A01 = AbstractC22359AkK.A0f().A01(view, c24640Bj3.A05);
                K2O k2o = jy9A01.A04;
                if (obj2 == CKC.A06) {
                    i4 = 2132025381;
                    if (c24640Bj3.A04.A05()) {
                        i4 = 2132025371;
                    }
                } else {
                    i4 = 2132025383;
                }
                menuItemAdd = k2o.add(i4);
                dEf = new DEg(obj2, c24640Bj3, 2);
                menuItemAdd.setOnMenuItemClickListener(dEf);
                jy9A01.A01();
                return;
            default:
                C22798Arq c22798Arq = (C22798Arq) this.A00;
                int i8 = AbstractC93944aY.A00;
                E8D e8d = c22798Arq.A07;
                if (e8d != null) {
                    e8d.CEf();
                }
                if (c22798Arq.A00 == null) {
                    ImmutableList immutableListAz2 = c22798Arq.A06.Az2();
                    c22798Arq.A01 = immutableListAz2;
                    Object obj3 = this.A02;
                    C41681s6 c41681s6 = (C41681s6) this.A01;
                    EOX eoxA01 = ((GQ3) AbstractC272018e.A05(68400)).A01(view, AbstractC22354AkF.A0i(c22798Arq.A04));
                    c22798Arq.A00 = eoxA01;
                    eoxA01.A01 = new C27942DFp(view, c22798Arq, 4);
                    ((JY9) eoxA01).A00 = c22798Arq.A03;
                    K2O k2o2 = eoxA01.A04;
                    C4GG it = immutableListAz2.iterator();
                    while (it.hasNext()) {
                        C22805Ary c22805Ary = (C22805Ary) it.next();
                        int i9 = c22805Ary.A02;
                        int i10 = c22805Ary.A03;
                        MenuItem menuItemAdd2 = k2o2.add(0, i9, 0, i10);
                        Context context4 = c41681s6.A0C;
                        int i11 = c22798Arq.A02;
                        menuItemAdd2.setTitle(i10).setEnabled(true).setVisible(true);
                        int i12 = c22805Ary.A00;
                        if (i12 != 0) {
                            C0UX.A00(menuItemAdd2, context4.getString(i12));
                        }
                        int i13 = c22805Ary.A01;
                        if (i13 != 0) {
                            if (i11 != 0) {
                                drawableA00 = context4.getDrawable(i13);
                                drawableA00.setTint(i11);
                            } else {
                                C24750yX.A0G(obj3, 0);
                                C24750yX.A0G(context4, 1);
                                ContextThemeWrapper contextThemeWrapperA06 = C0DE.A06(context4, R.attr._name_removed__res_0x7f04001a, C01942._name_removed__res_0x7f1f04dd);
                                drawableA00 = C133596Pk.A00(contextThemeWrapperA06.getDrawable(i13), C0DE.A00(contextThemeWrapperA06), C0DE.A01(contextThemeWrapperA06, R.attr._name_removed__res_0x7f04023f, -1));
                            }
                            menuItemAdd2.setIcon(drawableA00);
                        }
                    }
                    ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36313493221285121L);
                    jy9A01 = c22798Arq.A00;
                    jy9A01.A01();
                    return;
                }
                return;
        }
    }
}

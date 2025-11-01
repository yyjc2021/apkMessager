package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.copylinkomnipickercomponent.CopyLinkOmnipickerComponentImplementation;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.selectmessages.ReviewSelectedMessagesFragment;
import com.facebook.messaging.integrity.frx.selectmessages.SelectMessagesFragment;
import com.facebook.messaging.locationsharing.dialog.LocationSharingReminderEditTimeDialogFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.friction.bottomsheet.ForwardFrictionBottomSheetFragment;
import com.facebook.messaging.wellbeing.selfremediation.globalblock.redesign.BlockPeoplePickerActivityV2;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gw3 implements S2B {

    /* renamed from: $t */
    public final int f1938$t;
    public final Object A00;

    public Gw3(Object obj, int i) {
        this.f1938$t = i;
        this.A00 = obj;
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        CommunityMessagingLoggerModel communityMessagingLoggerModel;
        String str;
        InterfaceC875145m interfaceC875145m;
        Fragment eVh;
        String str2;
        ThreadKey threadKey;
        C32879Fdt c32879Fdt;
        Fragment fragment;
        C89744Gn c89744Gn;
        View.OnClickListener onClickListener;
        switch (this.f1938$t) {
            case 0:
                C24750yX.A0G(view, 0);
                CopyLinkOmnipickerComponentImplementation copyLinkOmnipickerComponentImplementation = (CopyLinkOmnipickerComponentImplementation) this.A00;
                Context contextA00 = C41681s6.A00(copyLinkOmnipickerComponentImplementation.A01);
                MigColorScheme migColorScheme = copyLinkOmnipickerComponentImplementation.A06;
                String strA00 = GSl.A00(Pj8.A02, copyLinkOmnipickerComponentImplementation.A07);
                if (strA00 == null) {
                    strA00 = "";
                }
                GSl.A03(contextA00, view, migColorScheme, strA00);
                C30604EVu c30604EVu = copyLinkOmnipickerComponentImplementation.A03.A00;
                int i = C30604EVu.A0e;
                C34558GbV c34558GbV = c30604EVu.A05;
                if (c34558GbV == null) {
                    str = "viewDataModel";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                c34558GbV.A0j.put("COPY_LINK", false);
                C30604EVu.A0C(c30604EVu);
                boolean zA1K = copyLinkOmnipickerComponentImplementation.A04.A1K();
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                if (zA1K) {
                    ThreadSummary threadSummary = copyLinkOmnipickerComponentImplementation.A05;
                    communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, C18O.A0g(threadSummary.A0i), AbstractC22353AkE.A0y(threadSummary), null, null, "copy_link_button", "community_direct_invite_sheet", AbstractC22351AkC.A00(505), copyLinkOmnipickerComponentImplementation.A02.parentSurface, null, null);
                } else {
                    String strA0g = C18O.A0g(copyLinkOmnipickerComponentImplementation.A04);
                    ThreadSummary threadSummary2 = copyLinkOmnipickerComponentImplementation.A05;
                    communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, AbstractC22362AkN.A10(threadSummary2), AbstractC22353AkE.A0y(threadSummary2), strA0g, null, "copy_link_button", "direct_invite_sheet", AbstractC22351AkC.A00(504), copyLinkOmnipickerComponentImplementation.A02.parentSurface, null, null);
                }
                c22724AqUA0a.A03(communityMessagingLoggerModel);
                return;
            case 1:
                F4P f4p = (F4P) this.A00;
                InterfaceC875145m interfaceC875145m2 = f4p.A01;
                str = "contentViewManager";
                if (interfaceC875145m2 != null) {
                    if (!interfaceC875145m2.Baj()) {
                        return;
                    }
                    if (f4p.A00 != null) {
                        interfaceC875145m = f4p.A01;
                        if (interfaceC875145m != null) {
                            eVh = new EVh();
                            str2 = EVh.__redex_internal_original_name;
                            interfaceC875145m.DA6(eVh, C0RG.A01, str2);
                            return;
                        }
                    } else {
                        str = "fbUserSession";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                C24750yX.A0G(view, 0);
                onClickListener = ((C31946EwC) this.A00).A01;
                onClickListener.onClick(view);
                return;
            case 3:
                SelectMessagesFragment selectMessagesFragment = ((C33782Fvd) this.A00).A00;
                F0h f0h = selectMessagesFragment.A03;
                if (f0h != null) {
                    FbUserSession fbUserSession = selectMessagesFragment.A00;
                    if (fbUserSession != null) {
                        if (f0h.A0B) {
                            ThreadSummary threadSummary3 = f0h.A06;
                            C209109wp c209109wp = f0h.A03;
                            List list = f0h.A09;
                            if (list.isEmpty() || threadSummary3 == null || c209109wp == null) {
                                return;
                            }
                            ThreadKey threadKey2 = threadSummary3.A0i;
                            MessagesCollection messagesCollection = c209109wp.A01;
                            C32881Fdv c32881Fdv = new C32881Fdv();
                            c32881Fdv.A01 = threadKey2;
                            c32881Fdv.A02 = list;
                            c32881Fdv.A00 = messagesCollection;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            f0h.A02 = c32881Fdv;
                            FRXParams fRXParams = f0h.A01;
                            if (fRXParams == null) {
                                throw AnonymousClass001.A0O();
                            }
                            ThreadSummary threadSummary4 = f0h.A06;
                            String str3 = f0h.A08;
                            ThreadKey threadKey3 = fRXParams.A04;
                            if (str3 == null || threadKey3 == null || threadSummary4 == null) {
                                return;
                            }
                            ImmutableList immutableList = messagesCollection.A01;
                            C24750yX.A0C(immutableList);
                            if (((EDI) f0h).A00 != null) {
                                f0h.A0A = true;
                                F0h.A01(f0h, false);
                            }
                            C35158GlY c35158GlY = new C35158GlY(f0h);
                            InterfaceC76673fl interfaceC76673fl = f0h.A00.A00.A00;
                            HTL htl = (HTL) AbstractC272018e.A09(interfaceC76673fl, 592);
                            Context contextA09 = ECI.A09(interfaceC76673fl);
                            UserKey userKey = fRXParams.A08;
                            GIU.A01(fbUserSession, c35158GlY, htl.A0W(contextA09, fRXParams, userKey != null ? userKey.f3830id : null), threadKey3, C18N.A0d(f0h.A09), str3, GIU.A00(immutableList));
                            C135286Vy c135286Vy = (C135286Vy) AbstractC272018e.A09(interfaceC76673fl, 83189);
                            ThreadKey threadKey4 = fRXParams.A04;
                            EnumC113335Tj enumC113335Tj = fRXParams.A00;
                            C24750yX.A0C(enumC113335Tj);
                            String str4 = f0h.A07;
                            int size = f0h.A09.size();
                            EnumC113315Th enumC113315Th = fRXParams.A09;
                            C24750yX.A0C(enumC113315Th);
                            c135286Vy.A09(fbUserSession, enumC113335Tj, threadKey4, enumC113315Th, str4, size);
                            return;
                        }
                        String str5 = f0h.A08;
                        FRXParams fRXParams2 = f0h.A01;
                        if (((EDI) f0h).A00 != null && str5 != null) {
                            SelectMessagesFragment selectMessagesFragment2 = (SelectMessagesFragment) f0h.A04();
                            ImmutableList immutableListA0d = C18N.A0d(f0h.A09);
                            C34122G7y c34122G7y = selectMessagesFragment2.A05;
                            if (fRXParams2 != null && c34122G7y != null) {
                                ArrayList<String> arrayListA0v = AnonymousClass001.A0v(immutableListA0d);
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable("frx_params_key", fRXParams2);
                                bundleA0G.putStringArrayList("selected_message_ids_params_key", arrayListA0v);
                                bundleA0G.putString("prompt_token_id_key", str5);
                                bundleA0G.putParcelable("frx_params_key", fRXParams2);
                                Fragment fragment2 = selectMessagesFragment2.mParentFragment;
                                if (fragment2 == null || (fragment = fragment2.mParentFragment) == null) {
                                    c32879Fdt = new C32879Fdt();
                                    c32879Fdt.A02 = -1;
                                    c32879Fdt.A01 = -1;
                                    c32879Fdt.A00 = -1;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c32879Fdt = AbstractC33083Fjf.A00(fragment);
                                }
                                c32879Fdt.A00(bundleA0G);
                                ReviewSelectedMessagesFragment reviewSelectedMessagesFragment = new ReviewSelectedMessagesFragment();
                                reviewSelectedMessagesFragment.setArguments(bundleA0G);
                                reviewSelectedMessagesFragment.A05 = c34122G7y;
                                reviewSelectedMessagesFragment.A0x(selectMessagesFragment2.getParentFragmentManager(), C03T.A00(reviewSelectedMessagesFragment.getClass()));
                            }
                        }
                        C209109wp c209109wp2 = f0h.A03;
                        if (fRXParams2 == null || (threadKey = fRXParams2.A04) == null || c209109wp2 == null) {
                            return;
                        }
                        List list2 = f0h.A09;
                        MessagesCollection messagesCollection2 = c209109wp2.A01;
                        C24750yX.A0G(list2, 2);
                        C32881Fdv c32881Fdv2 = new C32881Fdv();
                        c32881Fdv2.A01 = threadKey;
                        c32881Fdv2.A02 = list2;
                        c32881Fdv2.A00 = messagesCollection2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        Message messageA04 = c32881Fdv2.A00().A04();
                        if (messageA04 != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - messageA04.A05;
                            C135286Vy c135286Vy2 = (C135286Vy) AbstractC93744aC.A0f(f0h.A00, 83189);
                            EnumC113335Tj enumC113335Tj2 = fRXParams2.A00;
                            C24750yX.A0C(enumC113335Tj2);
                            String str6 = f0h.A07;
                            long size2 = list2.size();
                            double d = jCurrentTimeMillis;
                            EnumC113315Th enumC113315Th2 = fRXParams2.A09;
                            C24750yX.A0C(enumC113315Th2);
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_preview_report_tapped");
                            if (c62112rgA0A.isSampled()) {
                                C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy2);
                                c62112rgA0A.A6X("selected_message_count", Long.valueOf(size2));
                                c62112rgA0A.A7f("thread_type", C135296Vz.A00(fbUserSession, enumC113335Tj2, threadKey));
                                c62112rgA0A.A5g("time_to_report", Double.valueOf(d));
                                c62112rgA0A.A6X("thread_id", AbstractC34432GRn.A00(threadKey));
                                C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315Th2, str6);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    str = "fbUserSession";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 4:
                C24750yX.A0G(view, 0);
                Fx2 fx2 = (Fx2) this.A00;
                LocationSharingReminderEditTimeDialogFragment locationSharingReminderEditTimeDialogFragment = new LocationSharingReminderEditTimeDialogFragment();
                locationSharingReminderEditTimeDialogFragment.A1R(fx2.A00.mFragmentManager);
                locationSharingReminderEditTimeDialogFragment.A00 = new C33857Fx0(fx2);
                return;
            case 5:
                C1GB c1gb = ((C41681s6) this.A00).A02;
                if (c1gb == null || (c89744Gn = ((C32016Exc) c1gb).A02) == null) {
                    return;
                }
                C4b5 c4b5 = new C4b5();
                c4b5.A00 = view;
                c89744Gn.A00(c4b5);
                return;
            case 6:
                C24750yX.A0G(view, 0);
                onClickListener = ((C31902EvT) this.A00).A00;
                onClickListener.onClick(view);
                return;
            case 7:
                LobbyRootView lobbyRootView = (LobbyRootView) this.A00;
                C273418w.A0G(lobbyRootView.A0G);
                Context context = lobbyRootView.A03;
                C24750yX.A0G(context, 0);
                if (context instanceof FragmentActivity) {
                    C0X0 c0x0BH4 = ((FragmentActivity) context).BH4();
                    C24750yX.A0C(c0x0BH4);
                    if (C0A8.A01(c0x0BH4)) {
                        c0x0BH4.A0s();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ((HQB) this.A00).BwA();
                return;
            case 9:
                ((InterfaceC36300HNb) this.A00).C78();
                return;
            case 10:
                C24750yX.A0G(view, 0);
                onClickListener = (View.OnClickListener) this.A00;
                if (onClickListener == null) {
                    return;
                }
                onClickListener.onClick(view);
                return;
            case 11:
                ((InterfaceC36383HQi) this.A00).Cfs();
                return;
            case 12:
                ForwardFrictionBottomSheetFragment forwardFrictionBottomSheetFragment = ((C31927Evt) this.A00).A01.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C200689fd c200689fd = forwardFrictionBottomSheetFragment.A02;
                if (c200689fd != null) {
                    ForwardFrictionBottomSheetFragment forwardFrictionBottomSheetFragment2 = c200689fd.A05;
                    if (forwardFrictionBottomSheetFragment2 != null) {
                        forwardFrictionBottomSheetFragment2.A0z();
                        return;
                    }
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 13:
                C09Z c09z = (C09Z) this.A00;
                c09z.A10();
                FragmentActivity activity = c09z.getActivity();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            case 14:
                ((GD5) this.A00).A00();
                return;
            case 15:
            case 16:
            default:
                ((GD5) this.A00).A01();
                return;
            case 17:
                C24750yX.A0G(view, 0);
                onClickListener = (View.OnClickListener) this.A00;
                onClickListener.onClick(view);
                return;
            case 18:
                C34664GdI c34664GdI = ((EVd) this.A00).A01;
                if (c34664GdI != null) {
                    EVd eVd = c34664GdI.A0D;
                    FragmentActivity activity2 = eVd.getActivity();
                    if (activity2 != null) {
                        Intent intentA0E = C18N.A0E(activity2, BlockPeoplePickerActivityV2.class);
                        intentA0E.putExtra("block_people_type", eVd.A00);
                        C18O.A0M().A0A(activity2, intentA0E, 101);
                        return;
                    }
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 19:
                G5s g5s = ((EVW) this.A00).A01;
                if (g5s != null) {
                    EVW evw = g5s.A0B;
                    if (evw == null || !((InterfaceC875145m) evw.A04.getValue()).Baj()) {
                        return;
                    }
                    interfaceC875145m = (InterfaceC875145m) evw.A04.getValue();
                    eVh = new EVV();
                    str2 = "restricted_list_picker_fragment";
                    interfaceC875145m.DA6(eVh, C0RG.A01, str2);
                    return;
                }
                str = "presenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
    }
}

package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.aidialog.dialogs.AiBotBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.adminactions.banmemberfromchat.BanMemberFromChatBottomSheet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.invitelink.CommunityMessagingInviteLinkJoinBottomSheetFragment;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.quickfilterchip.SharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.SharedFilesTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.links.tabcontent.SharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.media.quickfilterchip.OmSharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DGE implements Observer {

    /* renamed from: $t */
    public final int f1207$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public DGE(Object obj, Object obj2, int i) {
        this.f1207$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02f2  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        LiveData liveData;
        LifecycleOwner lifecycleOwner;
        C29975E3q c29975E3qA01;
        int i;
        Window window;
        String str;
        LithoView lithoViewA1d;
        FbUserSession fbUserSession;
        MigColorScheme migColorSchemeA1U;
        ImmutableList immutableList;
        Set set;
        C28260DSg c28260DSgA00;
        int i2;
        MemoryViewModel memoryViewModel;
        SharedByParticipantPickerFragment sharedByParticipantPickerFragment;
        LiveData liveData2;
        String strA0g;
        Long lValueOf;
        User user;
        ThreadKey threadKey;
        ThreadKey threadKey2;
        switch (this.f1207$t) {
            case 0:
                C61622qr c61622qr = (C61622qr) obj;
                if (c61622qr != null) {
                    AiBotBottomSheetDialogFragment aiBotBottomSheetDialogFragment = (AiBotBottomSheetDialogFragment) this.A01;
                    View view = (View) this.A00;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    Object parent = view.getParent();
                    C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    View viewFindViewById = ((View) parent).findViewById(R.id._name_removed__res_0x7f0b09ba);
                    Dialog dialog = aiBotBottomSheetDialogFragment.mDialog;
                    if (dialog == null || (window = dialog.getWindow()) == null) {
                        return;
                    }
                    Number number = (Number) c61622qr.A00;
                    if (number != null) {
                        AbstractC43401vU.A03(window, number.intValue());
                        C26745Cis c26745Cis = aiBotBottomSheetDialogFragment.A02;
                        if (c26745Cis != null) {
                            c26745Cis.A00.invoke(number);
                        }
                    }
                    Number number2 = (Number) c61622qr.A01;
                    if (number2 != null) {
                        int iIntValue = number2.intValue();
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        float[] fArr = new float[8];
                        int i3 = 0;
                        do {
                            fArr[i3] = 0.0f;
                            i3++;
                        } while (i3 < 8);
                        fArr[0] = 70.0f;
                        fArr[1] = 60.0f;
                        fArr[2] = 70.0f;
                        fArr[3] = 60.0f;
                        gradientDrawable.setCornerRadii(fArr);
                        gradientDrawable.setColor(iIntValue);
                        viewFindViewById.setBackground(gradientDrawable);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                BanMemberFromChatBottomSheet banMemberFromChatBottomSheet = (BanMemberFromChatBottomSheet) this.A01;
                banMemberFromChatBottomSheet.A01 = threadSummaryDataModel.A00;
                C22724AqU c22724AqU = (C22724AqU) banMemberFromChatBottomSheet.A03.getValue();
                ThreadSummary threadSummary = banMemberFromChatBottomSheet.A01;
                Map mapA00 = null;
                if (threadSummary == null || (threadKey2 = threadSummary.A0g) == null) {
                    strA0g = null;
                    if (threadSummary == null) {
                        lValueOf = null;
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    ThreadSummary threadSummary2 = banMemberFromChatBottomSheet.A01;
                    String strA0g2 = (threadSummary2 != null || (threadKey = threadSummary2.A0i) == null) ? null : C18O.A0g(threadKey);
                    user = banMemberFromChatBottomSheet.A02;
                    if (user != null) {
                        str = "user";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    String str2 = user.A17;
                    if (threadSummary2 != null) {
                        FbUserSession fbUserSession2 = banMemberFromChatBottomSheet.fbUserSession;
                        Context contextRequireContext = banMemberFromChatBottomSheet.requireContext();
                        ThreadSummary threadSummary3 = banMemberFromChatBottomSheet.A01;
                        if (threadSummary3 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        mapA00 = AbstractC26305CbE.A00(contextRequireContext, fbUserSession2, threadSummary3);
                    }
                    c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, strA0g, strValueOf, strA0g2, str2, null, "ban_from_chat_bottom_sheet", "ban_from_chat_bottom_sheet_rendered", "thread_view", null, mapA00));
                    liveData2 = (LiveData) this.A00;
                    liveData2.removeObserver(this);
                    return;
                }
                strA0g = C18O.A0g(threadKey2);
                lValueOf = Long.valueOf(threadSummary.A06);
                String strValueOf2 = String.valueOf(lValueOf);
                ThreadSummary threadSummary22 = banMemberFromChatBottomSheet.A01;
                if (threadSummary22 != null) {
                    user = banMemberFromChatBottomSheet.A02;
                    if (user != null) {
                    }
                }
                liveData2.removeObserver(this);
                return;
            case 2:
                ThreadSummary threadSummaryA0j = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j != null) {
                    C23351B4x c23351B4x = (C23351B4x) this.A01;
                    FbUserSession fbUserSession3 = c23351B4x.A00;
                    if (fbUserSession3 == null) {
                        str = "fbUserSession";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    c23351B4x.A02 = ((C36571hz) C1C7.A05(fbUserSession3, 16670)).A0P(threadSummaryA0j);
                    c23351B4x.A07 = threadSummaryA0j.A1s;
                    C23351B4x.A03(c23351B4x);
                    liveData2 = (LiveData) this.A00;
                    liveData2.removeObserver(this);
                    return;
                }
                return;
            case 3:
                List listA0x = AbstractC22355AkG.A0x(obj);
                C27616Cyg c27616Cyg = (C27616Cyg) this.A01;
                if (c27616Cyg.A0B.getAndSet(true) && C24750yX.areEqual(c27616Cyg.A00, listA0x)) {
                    return;
                }
                c27616Cyg.A00 = listA0x;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj2 : listA0x) {
                    if (((BT0) obj2).A01) {
                        arrayListA0t.add(obj2);
                    }
                }
                C1F6 c1f6 = new C1F6();
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    c1f6.add((Object) ((BT0) it.next()).A00);
                }
                c27616Cyg.A02 = c1f6.build();
                List list = c27616Cyg.A00;
                C1F6 c1f62 = new C1F6();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    c1f62.add((Object) ((BT0) it2.next()).A00);
                }
                c27616Cyg.A01 = c1f62.build();
                E7P e7p = (E7P) this.A00;
                if (e7p != null) {
                    e7p.Blk();
                    return;
                }
                return;
            case 4:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel2, 0);
                CommunityMessagingInviteLinkJoinBottomSheetFragment communityMessagingInviteLinkJoinBottomSheetFragment = (CommunityMessagingInviteLinkJoinBottomSheetFragment) this.A01;
                ThreadSummary threadSummary4 = threadSummaryDataModel2.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                communityMessagingInviteLinkJoinBottomSheetFragment.A05 = threadSummary4;
                liveData2 = (LiveData) this.A00;
                liveData2.removeObserver(this);
                return;
            case 5:
                BTS bts = (BTS) obj;
                if (bts != null) {
                    MemoryPresendViewerFragment memoryPresendViewerFragment = (MemoryPresendViewerFragment) this.A01;
                    MontageProgressIndicatorView montageProgressIndicatorView = memoryPresendViewerFragment.A07;
                    if (montageProgressIndicatorView != null) {
                        montageProgressIndicatorView.A04();
                    }
                    AbstractC93754aD.A17(memoryPresendViewerFragment.A07);
                    MemoryViewModel memoryViewModel2 = memoryPresendViewerFragment.A06;
                    if (memoryViewModel2 != null) {
                        int i4 = ((EnumC198219Yb) bts.A01).modeId;
                        if (i4 == memoryViewModel2.A03) {
                            return;
                        }
                        List list2 = (List) bts.A00;
                        String str3 = memoryViewModel2.A0C;
                        String str4 = memoryViewModel2.A0D;
                        ThreadKey threadKey3 = memoryViewModel2.A07;
                        String str5 = memoryViewModel2.A0E;
                        long j = memoryViewModel2.A05;
                        String str6 = memoryViewModel2.A0B;
                        int i5 = memoryViewModel2.A02;
                        int i6 = memoryViewModel2.A01;
                        List list3 = memoryViewModel2.A0I;
                        List list4 = memoryViewModel2.A0J;
                        long j2 = memoryViewModel2.A06;
                        String str7 = memoryViewModel2.A0F;
                        String str8 = memoryViewModel2.A0G;
                        boolean z = memoryViewModel2.A0L;
                        String str9 = memoryViewModel2.A0H;
                        long j3 = memoryViewModel2.A04;
                        Long l = memoryViewModel2.A0A;
                        Integer num = memoryViewModel2.A08;
                        Long l2 = memoryViewModel2.A09;
                        boolean z2 = memoryViewModel2.A0O;
                        boolean z3 = memoryViewModel2.A0M;
                        C24750yX.A0I(str3, str4);
                        C24750yX.A0G(str6, 5);
                        AbstractC165637oT.A1O(list3, list4);
                        C24750yX.A0G(str8, 12);
                        C24750yX.A0G(list2, 20);
                        memoryViewModel = new MemoryViewModel(threadKey3, num, l, l2, str3, str4, str5, str6, str7, str8, str9, list3, list4, list2, i5, i6, i4, j, j2, j3, z, z2, z3);
                    } else {
                        memoryViewModel = null;
                    }
                    memoryPresendViewerFragment.A06 = memoryViewModel;
                    memoryPresendViewerFragment.A09 = false;
                    MemoryPresendViewerFragment.A09((Context) this.A00, memoryPresendViewerFragment);
                    return;
                }
                return;
            case 6:
                ((Observer) this.A01).onChanged(obj);
                liveData2 = (LiveData) this.A00;
                liveData2.removeObserver(this);
                return;
            case 7:
                ThreadSummary threadSummaryA0j2 = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j2 != null) {
                    LiveData liveData3 = (LiveData) this.A00;
                    SharedByParticipantPickerFragment sharedByParticipantPickerFragment2 = (SharedByParticipantPickerFragment) this.A01;
                    liveData3.removeObserver(this);
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    lithoViewA1d = sharedByParticipantPickerFragment2.A1d();
                    fbUserSession = sharedByParticipantPickerFragment2.fbUserSession;
                    migColorSchemeA1U = sharedByParticipantPickerFragment2.A1U();
                    immutableList = threadSummaryA0j2.A1B;
                    C24750yX.A0C(immutableList);
                    set = sharedByParticipantPickerFragment2.A01;
                    if (set != null) {
                        c28260DSgA00 = C28260DSg.A00(sharedByParticipantPickerFragment2, 42);
                        i2 = 5;
                        sharedByParticipantPickerFragment = sharedByParticipantPickerFragment2;
                        C29975E3q c29975E3qA012 = C29975E3q.A01(sharedByParticipantPickerFragment, i2);
                        C18P.A1I(fbUserSession, migColorSchemeA1U);
                        C24639Bj2 c24639Bj2 = new C24639Bj2();
                        c24639Bj2.A00 = fbUserSession;
                        c24639Bj2.A01 = migColorSchemeA1U;
                        c24639Bj2.A03 = immutableList;
                        c24639Bj2.A04 = set;
                        c24639Bj2.A02 = c28260DSgA00;
                        c24639Bj2.A05 = c29975E3qA012;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoViewA1d.A11(c24639Bj2);
                        return;
                    }
                    str = "initSelectedUsers";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 8:
                SharedFilesTabContentImplementation sharedFilesTabContentImplementation = (SharedFilesTabContentImplementation) this.A01;
                C26196CYc c26196CYc = sharedFilesTabContentImplementation.A0A;
                c26196CYc.A02.removeObserver(this);
                liveData = c26196CYc.A03;
                lifecycleOwner = (LifecycleOwner) this.A00;
                c29975E3qA01 = C29975E3q.A01(sharedFilesTabContentImplementation, 17);
                i = 109;
                DGL.A00(lifecycleOwner, liveData, c29975E3qA01, i);
                return;
            case 9:
                SharedLinksTabContentImplementation sharedLinksTabContentImplementation = (SharedLinksTabContentImplementation) this.A01;
                liveData = sharedLinksTabContentImplementation.A08.A01;
                liveData.removeObserver(this);
                lifecycleOwner = (LifecycleOwner) this.A00;
                c29975E3qA01 = C29975E3q.A01(sharedLinksTabContentImplementation, 19);
                i = 110;
                DGL.A00(lifecycleOwner, liveData, c29975E3qA01, i);
                return;
            case 10:
                ThreadSummary threadSummaryA0j3 = AbstractC22358AkJ.A0j(obj);
                if (threadSummaryA0j3 != null) {
                    LiveData liveData4 = (LiveData) this.A00;
                    OmSharedByParticipantPickerFragment omSharedByParticipantPickerFragment = (OmSharedByParticipantPickerFragment) this.A01;
                    liveData4.removeObserver(this);
                    CHG chg3 = MigBottomSheetDialogFragment.A00;
                    lithoViewA1d = omSharedByParticipantPickerFragment.A1d();
                    fbUserSession = omSharedByParticipantPickerFragment.fbUserSession;
                    migColorSchemeA1U = omSharedByParticipantPickerFragment.A1U();
                    immutableList = threadSummaryA0j3.A1B;
                    C24750yX.A0C(immutableList);
                    set = omSharedByParticipantPickerFragment.A01;
                    if (set != null) {
                        c28260DSgA00 = C28260DSg.A00(omSharedByParticipantPickerFragment, 43);
                        i2 = 20;
                        sharedByParticipantPickerFragment = omSharedByParticipantPickerFragment;
                        C29975E3q c29975E3qA0122 = C29975E3q.A01(sharedByParticipantPickerFragment, i2);
                        C18P.A1I(fbUserSession, migColorSchemeA1U);
                        C24639Bj2 c24639Bj22 = new C24639Bj2();
                        c24639Bj22.A00 = fbUserSession;
                        c24639Bj22.A01 = migColorSchemeA1U;
                        c24639Bj22.A03 = immutableList;
                        c24639Bj22.A04 = set;
                        c24639Bj22.A02 = c28260DSgA00;
                        c24639Bj22.A05 = c29975E3qA0122;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        lithoViewA1d.A11(c24639Bj22);
                        return;
                    }
                    str = "initSelectedUsers";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                return;
            case 11:
                ThreadSummaryDataModel threadSummaryDataModel3 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel3, 0);
                SharedMediaTabContentImplementation sharedMediaTabContentImplementation = (SharedMediaTabContentImplementation) this.A01;
                sharedMediaTabContentImplementation.A0D = threadSummaryDataModel3.A00;
                C26196CYc c26196CYc2 = sharedMediaTabContentImplementation.A0B;
                c26196CYc2.A02.removeObserver(this);
                liveData = c26196CYc2.A03;
                lifecycleOwner = (LifecycleOwner) this.A00;
                c29975E3qA01 = C29975E3q.A01(sharedMediaTabContentImplementation, 24);
                i = 111;
                DGL.A00(lifecycleOwner, liveData, c29975E3qA01, i);
                return;
            default:
                InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) obj;
                C24750yX.A0G(interfaceC30055E6s, 0);
                C0BN c0bn = (C0BN) this.A00;
                if (c0bn.element) {
                    if (interfaceC30055E6s instanceof EC4) {
                        C23105AxC c23105AxC = (C23105AxC) this.A01;
                        c23105AxC.A01 = true;
                        C34415GQg c34415GQg = c23105AxC.A00;
                        CVB cvb = ((DU2) ((EC4) interfaceC30055E6s)).A00.A04;
                        cvb.A04.A01(new RunnableC28834DhX(c34415GQg, cvb, true));
                    }
                } else if (interfaceC30055E6s instanceof C25812CDy) {
                    ((E8U) interfaceC30055E6s).DG2();
                    c0bn.element = true;
                    return;
                }
                C23105AxC c23105AxC2 = (C23105AxC) this.A01;
                c23105AxC2.A02 = false;
                liveData2 = c23105AxC2.A07;
                liveData2.removeObserver(this);
                return;
        }
    }
}

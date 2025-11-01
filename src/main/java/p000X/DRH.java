package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.aiplugins.search.dialog.AISearchSourceBottomSheetDialogFragment;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.suggestedgroupsomnipickercomponent.SuggestedGroupsOmnipickerComponentImplementation;
import com.facebook.messaging.data.communitymessaging.DirectInvitePresetModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;

/* loaded from: classes6.dex */
public final class DRH implements UBW {

    /* renamed from: $t */
    public final int f1284$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public DRH(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f1284$t = i2;
        this.A00 = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        String host;
        switch (this.f1284$t) {
            case 0:
                int i = this.A00;
                if (i > 0) {
                    C273418w.A0G(((G01) C273418w.A0D(((GKJ) this.A03).A03)).A01);
                    EDC.A00(null, C2GN.COUNT, C2GH.SWITCH_ACCOUNT, i);
                }
                ((GAX) C273418w.A0D(((GKJ) this.A03).A02)).A00((Context) this.A01, (FbUserSession) this.A02, GKJ.A06, i);
                break;
            case 1:
                ((E7F) this.A02).CAR((C31737Erc) this.A01, (ThreadKey) this.A03, this.A00);
                break;
            case 2:
                AISearchSourceBottomSheetDialogFragment aISearchSourceBottomSheetDialogFragment = (AISearchSourceBottomSheetDialogFragment) this.A03;
                AISearchSourceBottomSheetDialogFragment.A06((C41681s6) this.A01, aISearchSourceBottomSheetDialogFragment, ((AISearchSource) this.A02).A02);
                int i2 = this.A00;
                C2J8 c2j8A0d = AbstractC22357AkI.A0d(aISearchSourceBottomSheetDialogFragment.A05);
                FbUserSession fbUserSession = aISearchSourceBottomSheetDialogFragment.fbUserSession;
                String str = aISearchSourceBottomSheetDialogFragment.A01;
                String str2 = aISearchSourceBottomSheetDialogFragment.A00;
                String str3 = aISearchSourceBottomSheetDialogFragment.A03;
                String lastPathSegment = null;
                if (str3 != null) {
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str3);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null && (host = uriA04.getHost()) != null && host.endsWith(AnonymousClass000.A00(160)) && (lastPathSegment = uriA04.getLastPathSegment()) != null) {
                        AbstractC18180ln.A0e(lastPathSegment);
                    }
                }
                C24750yX.A0G(fbUserSession, 0);
                C2J8.A04(null, null, null, null, null, c2j8A0d, null, AbstractC10760Rg.A0V("source_", i2), str2, lastPathSegment, null, str, null, null, 0, 13, Integer.MIN_VALUE);
                break;
            case 3:
                C24750yX.A0G(view, 0);
                SuggestedGroupsOmnipickerComponentImplementation suggestedGroupsOmnipickerComponentImplementation = (SuggestedGroupsOmnipickerComponentImplementation) this.A03;
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                DirectInvitePresetModel directInvitePresetModel = (DirectInvitePresetModel) this.A02;
                C24750yX.A0F(directInvitePresetModel);
                int i3 = this.A00;
                ThreadSummary threadSummary = suggestedGroupsOmnipickerComponentImplementation.A06;
                if (C2TH.A08(threadSummary)) {
                    AbstractC22355AkG.A12(67335);
                    C2BJ c2bjA00 = C2B3.A00(suggestedGroupsOmnipickerComponentImplementation.A01, fbUserSession2, C2B8.A0M);
                    C272118f.A01(100340);
                    String str4 = suggestedGroupsOmnipickerComponentImplementation.A0C;
                    if (str4 == null) {
                        C0M4 c0m4 = c2bjA00.A03;
                        if (((C2BP) c0m4.get()).A04 == null) {
                            c2bjA00.A0D(EnumC32536FOm.A03);
                        }
                        str4 = ((C2BP) c0m4.get()).A04;
                        suggestedGroupsOmnipickerComponentImplementation.A0C = str4;
                    }
                    long j = suggestedGroupsOmnipickerComponentImplementation.A05.A04;
                    String str5 = suggestedGroupsOmnipickerComponentImplementation.A04.parentSurface;
                    String str6 = suggestedGroupsOmnipickerComponentImplementation.A0D;
                    String str7 = directInvitePresetModel.A06;
                    C24750yX.A0G(fbUserSession2, 0);
                    AbstractC93764aE.A0k(2, str5, str6, str7);
                    C30185ECc.A0A(fbUserSession2, Long.valueOf(j), str6, null, C05A.A03(AbstractC22356AkH.A1b("search_session_id", str4, C18N.A17("preset_type", str7))), 183, 2, 99, 36, C30185ECc.A00(str5));
                } else if (C2TH.A07(threadSummary)) {
                    AbstractC272018e.A05(67335);
                    C2BJ c2bjA002 = C2B3.A00(suggestedGroupsOmnipickerComponentImplementation.A01, fbUserSession2, C2B8.A0M);
                    C272118f.A01(68126);
                    String str8 = suggestedGroupsOmnipickerComponentImplementation.A0C;
                    if (str8 == null) {
                        C0M4 c0m42 = c2bjA002.A03;
                        if (((C2BP) c0m42.get()).A04 == null) {
                            c2bjA002.A0D(EnumC32536FOm.A03);
                        }
                        str8 = ((C2BP) c0m42.get()).A04;
                        suggestedGroupsOmnipickerComponentImplementation.A0C = str8;
                    }
                    long j2 = suggestedGroupsOmnipickerComponentImplementation.A05.A04;
                    String str9 = suggestedGroupsOmnipickerComponentImplementation.A04.parentSurface;
                    String str10 = suggestedGroupsOmnipickerComponentImplementation.A0D;
                    String str11 = directInvitePresetModel.A06;
                    AbstractC93764aE.A0j(1, str9, str10, str11);
                    C22369AkV.A04(CO7.A07, Long.valueOf(j2), str10, null, C05A.A03(AbstractC22356AkH.A1b("search_session_id", str8, C18N.A17("preset_type", str11))), 122, 1, 72, C118315hS.A02(str9));
                } else {
                    AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, suggestedGroupsOmnipickerComponentImplementation.A0A, suggestedGroupsOmnipickerComponentImplementation.A0B, C18O.A0g(suggestedGroupsOmnipickerComponentImplementation.A05), null, "select_suggested_group_row", suggestedGroupsOmnipickerComponentImplementation.A00 == AbstractC33026Fie.A00(C0RG.A00) ? "direct_invite_sheet" : "community_direct_invite_sheet", "render_suggested_group_members_list", C24750yX.A04(suggestedGroupsOmnipickerComponentImplementation.A04.name()), null, AbstractC165637oT.A0z("search_session_id", suggestedGroupsOmnipickerComponentImplementation.A0D, C18N.A17("preset_type", directInvitePresetModel.A06), C18N.A17("position", String.valueOf(i3)))));
                }
                GJP gjp = C30604EVu.A0d;
                Context context = suggestedGroupsOmnipickerComponentImplementation.A01;
                String str12 = suggestedGroupsOmnipickerComponentImplementation.A0D;
                gjp.A01(context, fbUserSession2, AbstractC44921yC.A00(view), suggestedGroupsOmnipickerComponentImplementation.A04, suggestedGroupsOmnipickerComponentImplementation.A05, null, str12, suggestedGroupsOmnipickerComponentImplementation.A0B, directInvitePresetModel.A08, directInvitePresetModel.A06, suggestedGroupsOmnipickerComponentImplementation.A0A, suggestedGroupsOmnipickerComponentImplementation.A0C, directInvitePresetModel.A00, AnonymousClass001.A1P(suggestedGroupsOmnipickerComponentImplementation.A00, AbstractC33026Fie.A00(C0RG.A0C)));
                break;
            default:
                E9X e9x = (E9X) this.A02;
                int i4 = this.A00;
                if (e9x != null) {
                    if (i4 != 2132035054) {
                        e9x.Bzl();
                        break;
                    } else {
                        e9x.CPS();
                        break;
                    }
                }
                break;
        }
    }
}

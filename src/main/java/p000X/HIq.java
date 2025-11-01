package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.business.plugins.messengercontextualsuggestion.threadviewlifecycle.MessengerInThreadContextualSuggestionsLifeCycleController;
import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.groups.invitelink.join.GroupInviteLinkJoinFragment;
import com.facebook.messaging.wellbeing.enforcementfairness.bottomsheet.takedown.thread.groupthread.GroupThreadLimitWarningBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HIq extends C0L1 implements Function1 {

    /* renamed from: $t */
    public final int f2080$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public HIq(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        int i3;
        String str2;
        this.f2080$t = i;
        switch (i) {
            case 0:
                cls = MessengerInThreadContextualSuggestionsLifeCycleController.class;
                str = "maybeDisplaySuggestion(Ljava/util/List;)V";
                i2 = 0;
                i3 = 1;
                str2 = "maybeDisplaySuggestion";
                break;
            case 1:
                cls = GroupInviteLinkJoinFragment.class;
                str = "onJoinSuccess(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onJoinSuccess";
                break;
            case 2:
                cls = GroupInviteLinkJoinFragment.class;
                str = "onJoinFailure(Lcom/facebook/messaging/groups/invitelink/join/model/InviteLinkJoinResult;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onJoinFailure";
                break;
            default:
                cls = GroupThreadLimitWarningBottomSheetFragment.class;
                str = "onAccountStatusClick(Ljava/lang/String;)V";
                i2 = 0;
                i3 = 1;
                str2 = "onAccountStatusClick";
                break;
        }
        super(i3, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00b0  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        GroupInviteLinkJoinFragment groupInviteLinkJoinFragment;
        C34820Gfu c34820Gfu;
        int i;
        FOV fov;
        switch (this.f2080$t) {
            case 0:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case 1:
                String strA0v = AbstractC22356AkH.A0v(obj);
                groupInviteLinkJoinFragment = (GroupInviteLinkJoinFragment) this.receiver;
                GroupInviteLinkJoinFragment.A0D(groupInviteLinkJoinFragment, true);
                groupInviteLinkJoinFragment.A1h(strA0v);
                c34820Gfu = ((BaseGroupInviteLinkJoinFragment) groupInviteLinkJoinFragment).A00;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                }
                return C0Es.A00;
            case 2:
                EnumC32447FKp enumC32447FKp = (EnumC32447FKp) obj;
                C24750yX.A0G(enumC32447FKp, 0);
                groupInviteLinkJoinFragment = (GroupInviteLinkJoinFragment) this.receiver;
                GroupInviteLinkJoinFragment.A0D(groupInviteLinkJoinFragment, false);
                int iOrdinal = enumC32447FKp.ordinal();
                groupInviteLinkJoinFragment.A1g(iOrdinal != 2 ? iOrdinal != 1 ? "error_server" : "thread_full" : "error_connection");
                groupInviteLinkJoinFragment.A10();
                InterfaceC36373HPy interfaceC36373HPy = ((BaseGroupInviteLinkJoinFragment) groupInviteLinkJoinFragment).A01;
                if (interfaceC36373HPy != null) {
                    if (iOrdinal != 2) {
                        i = 2132023348;
                        if (iOrdinal != 1) {
                            i = 2132023306;
                        }
                    } else {
                        i = 2132023314;
                    }
                    interfaceC36373HPy.DAX(i);
                }
                c34820Gfu = ((BaseGroupInviteLinkJoinFragment) groupInviteLinkJoinFragment).A00;
                if (c34820Gfu != null) {
                }
                return C0Es.A00;
            default:
                String str = (String) obj;
                C24750yX.A0G(str, 0);
                GroupThreadLimitWarningBottomSheetFragment groupThreadLimitWarningBottomSheetFragment = (GroupThreadLimitWarningBottomSheetFragment) this.receiver;
                CHG chg = MigBottomSheetDialogFragment.A00;
                ReqContext reqContextA04 = C03H.A04("CSAMThreadMetadataWarningBottomSheetFragment", 0);
                try {
                    EnumC134146Rn enumC134146Rn = groupThreadLimitWarningBottomSheetFragment.A01;
                    if (enumC134146Rn != null) {
                        GAJ gaj = groupThreadLimitWarningBottomSheetFragment.A03;
                        if (gaj == null) {
                            C24750yX.A0O("logger");
                            throw C0RU.createAndThrow();
                        }
                        C24750yX.A0G(groupThreadLimitWarningBottomSheetFragment.fbUserSession, 0);
                        if (enumC134146Rn.A00()) {
                            fov = FOV.A0Q;
                        } else if (enumC134146Rn.A01()) {
                            fov = FOV.A0X;
                        }
                        GAJ.A00(fov, gaj);
                    }
                    GTB gtbA0W = AbstractC22359AkK.A0W();
                    FbUserSession fbUserSession = groupThreadLimitWarningBottomSheetFragment.fbUserSession;
                    Context context = groupThreadLimitWarningBottomSheetFragment.getContext();
                    Uri uriA04 = null;
                    try {
                        uriA04 = C0C4.A04(str);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    gtbA0W.A0B(context, uriA04, fbUserSession);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    return C0Es.A00;
                } finally {
                }
        }
    }
}

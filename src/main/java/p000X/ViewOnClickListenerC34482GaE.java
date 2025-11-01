package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;

/* renamed from: X.GaE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34482GaE implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1784$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public ViewOnClickListenerC34482GaE(Object obj, Object obj2, String str, int i) {
        this.f1784$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        switch (this.f1784$t) {
            case 0:
                iA05 = C0DX.A05(1332793091);
                FxK fxK = (FxK) AbstractC272018e.A05(99839);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A00;
                long j = Long.parseLong(this.A02);
                C24750yX.A0I(fbUserSession, context);
                Uri uriA0G = AbstractC93734aB.A0G(StringFormatUtil.formatStrLocaleSafe(C33651cP.A0O, Long.valueOf(j), "MENTORSHIP_APPLICATION"));
                if (((AbstractC18840mw) C272118f.A01(16709)).A01("com.facebook.katana", 0) != null) {
                    ((C45611zV) C273418w.A0D(fxK.A00)).A0C(context, uriA0G, null, fbUserSession, C0RG.A15);
                } else {
                    C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
                    if (c111455Kn.A08() && c111455Kn.A09()) {
                        ((C111455Kn) AbstractC272018e.A05(67683)).A06(context, "com.facebook.katana");
                    }
                }
                i = 1174283615;
                break;
            case 1:
                iA05 = C0DX.A05(-1208362170);
                String str = this.A02;
                Uri uri = C0CP.A00;
                ((C06I) this.A01).A02().A0B(((C41681s6) this.A00).A0C, AbstractC93734aB.A0D(Uri.parse(str)));
                i = -1023600943;
                break;
            case 2:
                iA05 = C0DX.A05(-182887054);
                C2JG c2jg = (C2JG) this.A00;
                if (!AbstractC165627oS.A1Y(c2jg)) {
                    c2jg.A01();
                    C34023G0q c34023G0q = ((C31904EvV) this.A01).A02;
                    String str2 = this.A02;
                    ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = c34023G0q.A01;
                    C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
                    if (C18O.A1W(ECF.A0h(channelNotificationGroupInviteFragment), FLX.A06)) {
                        ((C30185ECc) C273418w.A0D(channelNotificationGroupInviteFragment.A05)).A0H(channelNotificationGroupInviteFragment.fbUserSession, "public_chats:direct_invite_accept_notification", ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment));
                    } else if (ECF.A0h(channelNotificationGroupInviteFragment) == FLX.A05) {
                        C22369AkV.A00.A0B(ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment), "public_chats:direct_invite_accept_notification", "NOTIFICATION");
                    }
                    ECJ.A17(channelNotificationGroupInviteFragment.A03, channelNotificationGroupInviteFragment);
                    channelNotificationGroupInviteFragment.A1f();
                    SJ0 sj0 = (SJ0) C273418w.A0D(c34023G0q.A00);
                    Long lValueOf = Long.valueOf(ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment));
                    String str3 = channelNotificationGroupInviteFragment.A1e().A0E;
                    C24750yX.A0C(str3);
                    sj0.A02(new C35633Gwi(str2, channelNotificationGroupInviteFragment, 1), lValueOf, AbstractC34251GEu.A01(str3), "public_chats:direct_invite_accept_notification", 1);
                }
                i = -909936003;
                break;
            default:
                EMP emp = (EMP) this.A00;
                FN5 fn5 = (FN5) this.A01;
                String str4 = this.A02;
                InterfaceC36377HQc interfaceC36377HQc = (InterfaceC36377HQc) emp.A0D.get();
                if (interfaceC36377HQc != null) {
                    interfaceC36377HQc.Cg0(fn5, AbstractC22354AkF.A0r(), "", str4);
                    return;
                }
                return;
        }
        C0DX.A0B(i, iA05);
    }
}

package p000X;

import com.facebook.messaging.groups.invitelink.join.BaseGroupInviteLinkJoinFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.join.ChannelNotificationGroupInviteFragment;
import com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushnotificationhandler.pushnotificationhandler.SecureMessageOverWAPushNotificationHandlerImplementation;
import com.facebook.msys.mca.MailboxCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gwi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35633Gwi implements MailboxCallback {

    /* renamed from: $t */
    public final int f1954$t;
    public final Object A00;
    public final String A01;

    public C35633Gwi(String str, Object obj, int i) {
        this.f1954$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011b  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Long l;
        ArrayList arrayListA0t;
        List list;
        List list2;
        boolean z;
        BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment;
        switch (this.f1954$t) {
            case 0:
                G57 g57 = (G57) obj;
                C24750yX.A0G(g57, 0);
                Number number = g57.A03;
                if (number instanceof Long) {
                    l = (Long) number;
                    ThreadKey threadKeyA02 = l != null ? ThreadKey.A02(l.longValue()) : null;
                    arrayListA0t = AnonymousClass001.A0t();
                    list = g57.A05;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ECI.A1V(arrayListA0t, it);
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    list2 = g57.A06;
                    if (list2 != null) {
                        for (Object obj2 : list2) {
                            if (obj2 != null) {
                                String str = (String) obj2;
                                C24750yX.A0G(str, 1);
                                C33985FzO c33985FzO = new C33985FzO();
                                c33985FzO.A00 = str;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t2.add(c33985FzO);
                            }
                        }
                    }
                    EnumC32484FMc enumC32484FMc = arrayListA0t.size() <= 1 ? EnumC32484FMc.A02 : EnumC32484FMc.A03;
                    InterfaceC09350Kg interfaceC09350Kg = (InterfaceC09350Kg) this.A00;
                    if (arrayListA0t.isEmpty()) {
                        z = threadKeyA02 != null;
                    }
                    String str2 = this.A01;
                    Number number2 = g57.A00;
                    Integer num = number2 instanceof Integer ? (Integer) number2 : null;
                    String str3 = g57.A04;
                    C31736Erb c31736Erb = new C31736Erb();
                    c31736Erb.A09 = z;
                    c31736Erb.A06 = str2;
                    c31736Erb.A00 = threadKeyA02;
                    c31736Erb.A07 = arrayListA0t;
                    c31736Erb.A08 = arrayListA0t2;
                    c31736Erb.A04 = l;
                    c31736Erb.A01 = enumC32484FMc;
                    c31736Erb.A03 = num;
                    c31736Erb.A05 = str3;
                    c31736Erb.A02 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    interfaceC09350Kg.resumeWith(c31736Erb);
                    break;
                } else {
                    l = null;
                }
                arrayListA0t = AnonymousClass001.A0t();
                list = g57.A05;
                if (list != null) {
                }
                ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                list2 = g57.A06;
                if (list2 != null) {
                }
                if (arrayListA0t.size() <= 1) {
                }
                InterfaceC09350Kg interfaceC09350Kg2 = (InterfaceC09350Kg) this.A00;
                if (arrayListA0t.isEmpty()) {
                }
                String str22 = this.A01;
                Number number22 = g57.A00;
                if (number22 instanceof Integer) {
                }
                String str32 = g57.A04;
                C31736Erb c31736Erb2 = new C31736Erb();
                c31736Erb2.A09 = z;
                c31736Erb2.A06 = str22;
                c31736Erb2.A00 = threadKeyA02;
                c31736Erb2.A07 = arrayListA0t;
                c31736Erb2.A08 = arrayListA0t22;
                c31736Erb2.A04 = l;
                c31736Erb2.A01 = enumC32484FMc;
                c31736Erb2.A03 = num;
                c31736Erb2.A05 = str32;
                c31736Erb2.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC09350Kg2.resumeWith(c31736Erb2);
            case 1:
                if (((C5RU) obj).A00 == 0) {
                    C22369AkV c22369AkV = C22369AkV.A00;
                    ChannelNotificationGroupInviteFragment channelNotificationGroupInviteFragment = (ChannelNotificationGroupInviteFragment) this.A00;
                    c22369AkV.A0A(ChannelNotificationGroupInviteFragment.A06(channelNotificationGroupInviteFragment), "public_chats:direct_invite_accept_notification");
                    channelNotificationGroupInviteFragment.A1h(this.A01);
                    baseGroupInviteLinkJoinFragment = channelNotificationGroupInviteFragment;
                } else {
                    BaseGroupInviteLinkJoinFragment baseGroupInviteLinkJoinFragment2 = (BaseGroupInviteLinkJoinFragment) this.A00;
                    baseGroupInviteLinkJoinFragment2.A10();
                    InterfaceC36373HPy interfaceC36373HPy = baseGroupInviteLinkJoinFragment2.A01;
                    baseGroupInviteLinkJoinFragment = baseGroupInviteLinkJoinFragment2;
                    if (interfaceC36373HPy != null) {
                        interfaceC36373HPy.DAX(2132023314);
                        baseGroupInviteLinkJoinFragment = baseGroupInviteLinkJoinFragment2;
                    }
                }
                C0K8[] c0k8Arr = ChannelNotificationGroupInviteFragment.A07;
                C34820Gfu c34820Gfu = baseGroupInviteLinkJoinFragment.A00;
                if (c34820Gfu != null) {
                    c34820Gfu.DDQ();
                    break;
                }
                break;
            default:
                int iA01 = AnonymousClass001.A01(obj);
                if (iA01 == (3 - C0RG.A0Y.intValue() != 0 ? 4 : 3)) {
                    C34347GJe.A00.A00(((SecureMessageOverWAPushNotificationHandlerImplementation) this.A00).A01, this.A01, "connection_state_connected");
                }
                ((SecureMessageOverWAPushNotificationHandlerImplementation) this.A00).A03.Bet("notif_processing", AbstractC10760Rg.A0V("Handle push notification with configs (Mailbox callback), memState: ", iA01));
                AbstractC872243y.A00().C8D(this.A01, iA01);
                break;
        }
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.inbox.units.InboxTrackableItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.thread.MsysThreadTypeMetadata;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.3jN */
/* loaded from: classes3.dex */
public final class C77763jN implements InterfaceC93394Yz, CallerContextable {
    public static final String __redex_internal_original_name = "ThreadListMenuController";
    public C92034Sb A00;
    public D5Q A01;
    public final Context A02;
    public final AbstractC10740Re A03;
    public final C0X0 A04;
    public final FbUserSession A05;
    public final CallerContext A06;
    public final String A0B;
    public final C0M4 A07 = new C271818c(131187);
    public final C0M4 A08 = new C271818c(16618);
    public final C0M4 A0A = new C271918d(68314);
    public final C0M4 A09 = new C271918d(67367);

    public C77763jN(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, String str) {
        this.A0B = str;
        this.A02 = context;
        this.A04 = c0x0;
        this.A06 = callerContext;
        this.A05 = fbUserSession;
        this.A03 = abstractC10740Re;
    }

    public static void A00(InboxTrackableItem inboxTrackableItem, ThreadSummary threadSummary, EnumC35341fo enumC35341fo, final C77763jN c77763jN) {
        User userA00;
        MigColorScheme migColorSchemeA01;
        ThreadParticipant threadParticipantA08;
        FbUserSession fbUserSession = c77763jN.A05;
        C2NJ c2nj = (C2NJ) C1C7.A04(fbUserSession, 16774);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A1F() && threadSummary.A1B.size() == 2 && (threadParticipantA08 = c2nj.A08(threadSummary)) != null) {
            C48332Ba c48332Ba = (C48332Ba) C1C7.A04(fbUserSession, 65744);
            UserKey userKey = threadParticipantA08.A05.A0G;
            C24750yX.A0B(userKey);
            userA00 = c48332Ba.A00(userKey);
        } else {
            userA00 = null;
        }
        C5TE c5te = (C5TE) c77763jN.A09.get();
        Context context = c77763jN.A02;
        Capabilities capabilitiesA02 = c5te.A02(context, fbUserSession, threadSummary, userA00, null);
        MsysThreadTypeMetadata msysThreadTypeMetadata = (MsysThreadTypeMetadata) threadSummary.B06().A00(MsysThreadTypeMetadata.A01);
        String strA00 = (msysThreadTypeMetadata == null || msysThreadTypeMetadata.A00 != 17) ? C18M.A00(294) : enumC35341fo == EnumC35341fo.A08 ? "CommunityMenuItemInDrawerFolder" : "CommunityMenuItems";
        C0X0 c0x0 = c77763jN.A04;
        C33675Ftd c33675Ftd = (C33675Ftd) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_threadmenuitem_ThreadMenuItemInterfaceSpec", strA00, new Object[]{context, threadSummary, c0x0, enumC35341fo, capabilitiesA02, fbUserSession, c77763jN.A06, userA00, inboxTrackableItem, c77763jN.A03});
        final C92034Sb c92034Sb = new C92034Sb();
        c92034Sb.A00 = c33675Ftd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c77763jN.A00 = c92034Sb;
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = c92034Sb.A00.A00.Ayz().iterator();
        while (it.hasNext()) {
            C34420GQm c34420GQm = (C34420GQm) it.next();
            int i = c34420GQm.A00;
            EnumC34131dQ enumC34131dQA02 = c34420GQm.A02();
            CharSequence charSequenceA04 = c34420GQm.A04();
            EnumC1083756x enumC1083756xA03 = c34420GQm.A03();
            String str = c34420GQm.A03;
            String str2 = c34420GQm.A02;
            G2C g2c = c34420GQm.A01;
            C4Wm c4Wm = new C4Wm();
            c4Wm.A00 = i;
            c4Wm.A01 = enumC34131dQA02;
            c4Wm.A04 = charSequenceA04;
            c4Wm.A03 = enumC1083756xA03;
            c4Wm.A06 = str;
            c4Wm.A05 = str2;
            c4Wm.A02 = g2c;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c4Wm);
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return;
        }
        InterfaceC36322HNx interfaceC36322HNx = new InterfaceC36322HNx() { // from class: X.4Wn
            @Override // p000X.InterfaceC36322HNx
            public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
                C77763jN c77763jN2 = c77763jN;
                C92034Sb c92034Sb2 = c92034Sb;
                C4Wm c4Wm2 = (C4Wm) interfaceC36411HRl;
                String str3 = c4Wm2.A05;
                if (str3 == null) {
                    str3 = "not recognized";
                }
                ((C1SJ) c77763jN2.A08.get()).A0D(c77763jN2.A0B, "context_menu_item", str3);
                ((C40371pX) c77763jN2.A07.get()).A00(AbstractC10760Rg.A0Z("CLick on Menu Item: ", str3), C0RG.A01);
                c92034Sb2.A00.A00.CEk(c4Wm2.A00);
                D5Q d5q = c77763jN2.A01;
                if (d5q != null) {
                    d5q.A01();
                    c77763jN2.A01 = null;
                }
            }
        };
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(c0x0);
        boolean zA0k = ThreadKey.A0k(threadKey);
        C135306Wa c135306Wa = (C135306Wa) c77763jN.A0A.get();
        if (zA0k) {
            ThreadKey threadKeyA0N = ThreadKey.A0N(threadKey.A02, threadKey.A05);
            C24750yX.A0H(fbUserSession, 0, context);
            ThreadViewColorScheme threadViewColorSchemeA00 = ((C181208fs) C1Y5.A00(C18M.A00(376), "All", new Object[]{fbUserSession, context, threadKeyA0N, null, null, null})).A00();
            if (threadViewColorSchemeA00 == null || (migColorSchemeA01 = threadViewColorSchemeA00.A0E) == null) {
                migColorSchemeA01 = ((C84443wC) C273418w.A0D(c135306Wa.A00)).A01().A0E;
                C24750yX.A0C(migColorSchemeA01);
            }
        } else {
            migColorSchemeA01 = c135306Wa.A01(context, fbUserSession, threadSummary);
        }
        c32799FcAA00.A04 = migColorSchemeA01;
        c32799FcAA00.A05 = immutableListBuild;
        c32799FcAA00.A03 = interfaceC36322HNx;
        c32799FcAA00.A02 = threadSummary;
        D5Q d5q = new D5Q(c32799FcAA00);
        c77763jN.A01 = d5q;
        d5q.A03();
    }

    public void A01(C29B c29b) {
        A00(c29b.AxD(), c29b.A01, c29b.A02, this);
    }

    @Override // p000X.InterfaceC93394Yz
    public void dismiss() {
        D5Q d5q = this.A01;
        if (d5q != null) {
            d5q.A01();
            this.A01 = null;
        }
        C92034Sb c92034Sb = this.A00;
        if (c92034Sb != null) {
            c92034Sb.A00.A00.AOk();
        }
    }
}

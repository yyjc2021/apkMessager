package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.pinnedmessages.consumption.PinnedMessagesLongClickBottomSheet;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageLocation;
import com.facebook.messaging.pinnedmessages.model.PinnedMessageMetadata;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OU */
/* loaded from: classes5.dex */
public final class C9OU extends C1H4 {
    public final EnumC26007CNh A00;
    public final FbUserSession A01;
    public final AbstractC90674Kz A02;
    public final InterfaceC187048r6 A03;
    public final ThreadSummary A04;
    public final MigColorScheme A05;
    public final InterfaceC36401HRb A06;
    public final C0X0 A07;
    public final C0X0 A08;
    public final BTQ A09;
    public final Integer A0A;
    public final Function1 A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C9OU(C0X0 c0x0, C0X0 c0x02, EnumC26007CNh enumC26007CNh, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, BTQ btq, InterfaceC187048r6 interfaceC187048r6, ThreadSummary threadSummary, MigColorScheme migColorScheme, InterfaceC36401HRb interfaceC36401HRb, Integer num, Function1 function1, boolean z, boolean z2, boolean z3) {
        AbstractC165617oR.A1U(abstractC90674Kz, 3, fbUserSession);
        this.A09 = btq;
        this.A04 = threadSummary;
        this.A02 = abstractC90674Kz;
        this.A03 = interfaceC187048r6;
        this.A05 = migColorScheme;
        this.A08 = c0x0;
        this.A07 = c0x02;
        this.A01 = fbUserSession;
        this.A00 = enumC26007CNh;
        this.A0C = z;
        this.A0D = z2;
        this.A0E = z3;
        this.A06 = interfaceC36401HRb;
        this.A0A = num;
        this.A0B = function1;
    }

    public static final void A05(ThreadSummary threadSummary, C9OU c9ou, C181488gO c181488gO) {
        Message message;
        String str;
        if (c181488gO == null || (message = c181488gO.A03) == null || (str = message.A1f) == null) {
            return;
        }
        c9ou.A0B.invoke(str);
        C27621Cym c27621Cym = (C27621Cym) AbstractC272018e.A05(83228);
        EnumC26007CNh enumC26007CNh = c9ou.A00;
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        c27621Cym.A01(enumC26007CNh, threadKey, str, String.valueOf(c181488gO.A00()));
    }

    public static final boolean A06(View view, C9OU c9ou, InterfaceC22329Ajq interfaceC22329Ajq) {
        C181488gO c181488gO;
        Message message;
        String str;
        ThreadKey threadKey;
        ThreadSummary threadSummary;
        if (!(interfaceC22329Ajq instanceof C181488gO) || (str = (message = (c181488gO = (C181488gO) interfaceC22329Ajq).A03).A1f) == null || (threadKey = message.A0V) == null || c9ou.A0D || (threadSummary = c9ou.A04) == null) {
            return false;
        }
        ThreadSummary threadSummary2 = c181488gO.A05;
        if (threadSummary2 != null) {
            ThreadKey threadKey2 = threadSummary2.A0i;
            if (ThreadKey.A0a(threadKey2)) {
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                ThreadKey threadKey3 = threadSummary2.A0g;
                c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, threadKey3 != null ? C18O.A0g(threadKey3) : null, String.valueOf(threadSummary2.A06), C18O.A0g(threadKey2), null, "three_dot_button", "pinned_message_list", "render_feature_unpin_message_menu", null, null, null));
            }
        }
        C27621Cym c27621Cym = (C27621Cym) AbstractC272018e.A05(83228);
        EnumC26007CNh enumC26007CNh = c9ou.A00;
        ThreadKey threadKey4 = threadSummary.A0i;
        C24750yX.A0C(threadKey4);
        c27621Cym.A02(enumC26007CNh, threadKey4, str, c181488gO.A00().toString());
        PinnedMessageMetadata pinnedMessageMetadata = message.A0Z;
        PinnedMessageLocation pinnedMessageLocation = pinnedMessageMetadata != null ? pinnedMessageMetadata.A01 : null;
        CHG chg = MigBottomSheetDialogFragment.A00;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("message_id", str);
        if (pinnedMessageLocation != null) {
            bundleA0G.putParcelable(ECE.A00(644), pinnedMessageLocation);
        }
        bundleA0G.putParcelable("thread_key", threadKey);
        bundleA0G.putParcelable("thread_summary", threadSummary);
        PinnedMessagesLongClickBottomSheet pinnedMessagesLongClickBottomSheet = new PinnedMessagesLongClickBottomSheet();
        pinnedMessagesLongClickBottomSheet.setArguments(bundleA0G);
        pinnedMessagesLongClickBottomSheet.A0x(c9ou.A07, "pinned_messages_v2_long_press_fragment_tag");
        if (view != null) {
            view.performHapticFeedback(3);
        }
        return true;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29X c29xA0T;
        C1GB c1gbA0a;
        C1GB c2h1;
        C24750yX.A0G(c479229a, 0);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, AY7.A00);
        Integer num = this.A0A;
        C1GB c1gb = null;
        if (num != null) {
            C29Y c29y = C29X.A02;
            c29xA0T = AbstractC165637oT.A0T(null, C0RG.A00, AbstractC165607oQ.A0f(num.intValue()));
        } else {
            c29xA0T = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (this.A0E) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            InterfaceC36401HRb interfaceC36401HRb = this.A06;
            if (interfaceC36401HRb != null) {
                c2h1 = new C25126Bqt(null, this.A05, EnumC93924aW.A02, EnumC34121dP.A02, interfaceC36401HRb, null, c41681s62.A0E.A0C(2132030549), null, 0, true, false, false, false);
            } else {
                C29T c29t = C29T.A07;
                C29V c29v = C29V.A09;
                MigColorScheme migColorScheme = this.A05;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                String strA0C = c41681s62.A0E.A0C(2132030549);
                C29Y c29y2 = C29X.A02;
                c2h1 = new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A07, 0, C18O.A05(EnumC45451zD.A03)), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme, null, strA0C, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
            }
            c1gb = c2h1;
        }
        c2h4A0V.A00(c1gb);
        BTQ btq = this.A09;
        int iA01 = AnonymousClass001.A01(btq.A02);
        if (iA01 == 1) {
            C29Y c29y3 = C29X.A02;
            c1gbA0a = AbstractC165607oQ.A0a(new C24936Bnp(null, EnumC45781zm.A02, this.A05, null), c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1)));
        } else {
            if (iA01 != 2) {
                if (iA01 != 0) {
                    throw C18N.A16();
                }
                return C2H5.A0F(c41681s6, c2h4A0V, c29xA0T);
            }
            ImmutableList immutableList = (ImmutableList) btq.A00;
            if (immutableList.isEmpty()) {
                FbUserSession fbUserSession = this.A01;
                MigColorScheme migColorScheme2 = this.A05;
                C24750yX.A0G(fbUserSession, 1);
                C24750yX.A0G(migColorScheme2, 2);
                C24118Bad c24118Bad = new C24118Bad();
                c24118Bad.A00 = fbUserSession;
                c24118Bad.A01 = migColorScheme2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1gbA0a = c24118Bad;
            } else {
                C0X0 c0x0 = this.A08;
                boolean z = this.A0C;
                ThreadSummary threadSummary = this.A04;
                if (threadSummary == null) {
                    throw AnonymousClass001.A0O();
                }
                C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(163);
                Context context = c41681s6.A0C;
                FbUserSession fbUserSession2 = this.A01;
                C6T5 c6t5A07 = c186188pa.A07(context, fbUserSession2);
                C186188pa c186188pa2 = (C186188pa) AbstractC272018e.A05(168);
                C6T4 c6t4 = (C6T4) AbstractC165607oQ.A13(context, 67072);
                C197399Rm c197399Rm = new C197399Rm(context, threadSummary, this);
                C6T9 c6t9A09 = c186188pa2.A09(context, fbUserSession2, this.A02, new C35553GuG(), c6t5A07, c6t4, C6T8.A03);
                c6t9A09.A06 = true;
                C24750yX.A0G(c0x0, 0);
                c6t9A09.A00 = c0x0;
                new C44101wk(c41681s6);
                C197119Qe c197119Qe = new C197119Qe();
                c197119Qe.A00 = fbUserSession2;
                c197119Qe.A05 = immutableList;
                c197119Qe.A03 = c6t9A09;
                c197119Qe.A02 = c197399Rm;
                c197119Qe.A01 = this.A03;
                c197119Qe.A04 = this.A05;
                c197119Qe.A07 = z;
                c197119Qe.A06 = new C22597AoG(this, 43);
                C2GO c2goA00 = C2GL.A00(c41681s6);
                C29Y c29y4 = C29X.A02;
                AbstractC49322Fi.A00(c2goA00, AbstractC165627oS.A0Y(null, C0RG.A00, new C29974E3p(33, this, c1075453gA00)));
                C2Sd c2SdA05 = C2SV.A05(c41681s6);
                c2SdA05.A0Y(1.0f);
                c2SdA05.A0Z(1.0f);
                c2SdA05.A2a(true);
                C2SW c2sw = new C2SW();
                c2sw.A01 = 1;
                c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
                c2SdA05.A2Y(c2sw.ACS());
                c2SdA05.A2W(c197119Qe);
                c2goA00.A2P(c2SdA05.A2N());
                c1gbA0a = c2goA00.A2N();
            }
        }
        c2h4A0V.A00(c1gbA0a);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0T);
    }
}

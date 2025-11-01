package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.appointments.plugins.consumerbooking.titlebarbutton.ThreadTitleBarPageAppointmentButton;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.AEd */
/* loaded from: classes5.dex */
public final class C21248AEd implements S2B {

    /* renamed from: $t */
    public final int f785$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public C21248AEd(C41681s6 c41681s6, C8V0 c8v0, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO, int i) {
        this.f785$t = i;
        this.A03 = c8v0;
        if (i != 0) {
            this.A02 = c181488gO;
            this.A00 = c41681s6;
            this.A01 = interfaceC141096ir;
        } else {
            this.A00 = c41681s6;
            this.A01 = interfaceC141096ir;
            this.A02 = c181488gO;
        }
    }

    @Override // p000X.S2B
    public final void onClick(View view) {
        String strValueOf;
        List list;
        String str;
        switch (this.f785$t) {
            case 0:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) this.A01;
                C181488gO c181488gO = (C181488gO) this.A02;
                Context contextA00 = C41681s6.A00(c41681s6);
                String strA01 = AbstractC182408iA.A01(contextA00);
                if (strA01 != null && AbstractC30428EMr.A00().A01() != null && (strValueOf = String.valueOf(contextA00.getString(2132018583))) != null && interfaceC141096ir != null) {
                    Message message = c181488gO.A03;
                    C24750yX.A0B(message);
                    interfaceC141096ir.Cg7(message);
                    interfaceC141096ir.Ciu(C2ON.A0h, AbstractC16250gj.A1H(new BTO(C0RG.A0j, strA01), new BTO(C0RG.A00, strValueOf)));
                    break;
                }
                break;
            case 1:
                C2J8 c2j8A00 = C8V0.A00((C8V0) this.A03);
                Message message2 = ((C181488gO) this.A02).A03;
                ThreadKey threadKey = message2.A0V;
                C2J8.A0K(C2J9.A00(threadKey), c2j8A00, AbstractC165647oU.A0W(threadKey), "memu_mustache");
                Context contextA002 = C41681s6.A00((C41681s6) this.A00);
                InterfaceC141096ir interfaceC141096ir2 = (InterfaceC141096ir) this.A01;
                if (AbstractC182408iA.A05(message2)) {
                    BotResponseMetadata botResponseMetadata = message2.A0o;
                    if (botResponseMetadata != null) {
                        str = botResponseMetadata.A0G;
                    }
                } else {
                    AIGeneratedMetadata aIGeneratedMetadata = message2.A0n;
                    if (aIGeneratedMetadata != null && (list = aIGeneratedMetadata.A04) != null) {
                        str = (String) AbstractC12100Xa.A0V(list);
                    }
                }
                if (str != null) {
                    C03R c03rA01 = A2a.A01(contextA002, str);
                    String str2 = (String) c03rA01.first;
                    List list2 = (List) c03rA01.second;
                    if (interfaceC141096ir2 != null) {
                        interfaceC141096ir2.Ciu(C2ON.A0V, list2);
                        interfaceC141096ir2.A8n(str2);
                        interfaceC141096ir2.CfS();
                        break;
                    }
                }
                break;
            case 2:
                C2J8 c2j8A002 = C8V0.A00((C8V0) this.A03);
                ThreadKey threadKey2 = ((C181488gO) this.A02).A03.A0V;
                C2J8.A0K(C2J9.A00(threadKey2), c2j8A002, AbstractC165647oU.A0W(threadKey2), "memu_retake_photos_mustache_text");
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                Context contextA003 = C41681s6.A00((C41681s6) this.A00);
                String strA0i = C18P.A0i();
                if (C18O.A0G() != null) {
                    AbstractC42014Jtp.A05(contextA003, anonymousClass473, new ImagineMEmuParams(EnumC56830SXs.A05, null, null, C0RG.A0C, null, strA0i, null, null, null, null, C17700kr.A00, null, false, false, false, false, true, true), new KOK(0));
                    break;
                }
                break;
            case 3:
                Object obj = this.A02;
                boolean zEquals = obj.equals(EnumC198309Yl.BOOK_NOW);
                C9ZY c9zy = zEquals ? C9ZY.LEAD_FORM_BOOK_NOW : C9ZY.APPOINTMENT_REQUEST;
                Context context = (Context) this.A00;
                ThreadKey threadKey3 = (ThreadKey) this.A03;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC93724aA.A00(192));
                if (c62112rgA0A.isSampled()) {
                    AbstractC93754aD.A19(c62112rgA0A, threadKey3);
                    AbstractC93744aC.A1A(c62112rgA0A, threadKey3.A02);
                    c62112rgA0A.A5q(ThreadTitleBarPageAppointmentButton.A05, "entrypoint");
                    c62112rgA0A.A5q(c9zy, "action_type");
                    c62112rgA0A.Beo();
                }
                AbstractC272018e.A05(69330);
                long j = threadKey3.A02;
                if (!zEquals) {
                    String strValueOf2 = String.valueOf(j);
                    N3I n3iA0D = AbstractC165607oQ.A0D("com.bloks.www.lro.intent_classification.request_time");
                    n3iA0D.A02("page_id", strValueOf2);
                    n3iA0D.A02("referrer_ui_component", "messenger_thread_nav_bar");
                    AbstractC165607oQ.A1F(context, AbstractC76803hP.A06(), n3iA0D);
                    break;
                } else {
                    C209779yY.A00(context, String.valueOf(j), C24750yX.A03(obj), "messenger_thread_nav_bar");
                    break;
                }
            case 4:
                C146046rk c146046rk = (C146046rk) this.A03;
                Context context2 = (Context) this.A01;
                ThreadKey threadKey4 = (ThreadKey) this.A02;
                C8AU c8au = (C8AU) this.A00;
                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                long j2 = threadKey4.A02;
                A0N.A00((A0N) C273418w.A0D(c146046rk.A00), "entrypoint_click", j2);
                InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(c8au.A02);
                String strA00 = AbstractC22351AkC.A00(130);
                AbstractC202289ih.A00(interfaceC12540aGA03, "not_applicable", "click", strA00, j2);
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                mapA0w.put("page_id", String.valueOf(j2));
                bitSetA1D.set(0);
                mapA0w.put("referrer", strA00);
                AbstractC204349mt.A00(context2, c49946O5fA0M, bitSetA1D, mapA0w3, mapA0w2, mapA0w);
                break;
            default:
                C179328br c179328br = (C179328br) this.A03;
                C5w7 c5w7 = (C5w7) C273418w.A0D(c179328br.A07);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Message message3 = ((C181488gO) this.A02).A03;
                C24750yX.A0B(message3);
                String string = EnumC125845w6.A0X.toString();
                Context context3 = ((C41681s6) this.A00).A0C;
                c5w7.A0K(context3, fbUserSession, message3, string);
                C0M4 c0m4 = c179328br.A04.A00;
                if (!((C111455Kn) c0m4.get()).A08() || !((C111455Kn) c0m4.get()).A09()) {
                    ((C06I) C273418w.A0D(c179328br.A06)).A03().A0B(context3, AbstractC93734aB.A0D(Uri.parse("https://play.google.com/store/apps/details?id=com.instagram.barcelona")));
                    break;
                } else {
                    C111455Kn c111455Kn = (C111455Kn) c0m4.get();
                    C24750yX.A0C(context3);
                    c111455Kn.A06(context3, "com.instagram.barcelona");
                    break;
                }
                break;
        }
    }

    public C21248AEd(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f785$t = i;
        this.A02 = obj2;
        this.A01 = obj3;
        this.A00 = obj;
        this.A03 = obj4;
    }
}

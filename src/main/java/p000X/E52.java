package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.graphservice.interfaces.Summary;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p104rp.platform.metaai.messenger.MessengerMetaAiRealTimeSessionController;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.rsys.metaaivoicestate.gen.ClientInstruction;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E52 extends C0RQ implements C08Q {

    /* renamed from: $t */
    public final int f1591$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public E52(Object obj, int i) {
        super(4);
        this.f1591$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:136:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0161  */
    @Override // p000X.C08Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        EnumC26019CNt enumC26019CNt;
        CO1 co1;
        int i;
        Function0 function0;
        String str;
        boolean zA1U;
        String str2;
        C4H5 c4h5Adn;
        String str3;
        String str4;
        C27332Csq c27332Csq;
        EnumC25965CLl enumC25965CLl;
        C27286Cs0 c27286Cs0;
        switch (this.f1591$t) {
            case 0:
                AbstractC22352AkD.A1P(obj);
                int iA01 = AnonymousClass001.A01(obj2);
                AbstractC22352AkD.A1P(obj3);
                int iA012 = AnonymousClass001.A01(obj4);
                if (iA01 > 0) {
                    boolean z = iA01 > iA012;
                    C144316oc c144316oc = (C144316oc) this.A00;
                    int i2 = C144316oc.A18;
                    C53898QiE c53898QiE = c144316oc.A0E;
                    if (c53898QiE != null) {
                        boolean z2 = !z;
                        c53898QiE.A02 = z2;
                        if (!z2) {
                            boolean z3 = c53898QiE.A04;
                            C53898QiE.A01(c53898QiE, z3);
                        }
                    }
                }
                return C0Es.A00;
            case 1:
                CLL cll = (CLL) obj;
                int iA013 = AnonymousClass001.A01(obj2);
                boolean zA1U2 = AnonymousClass001.A1U(obj3);
                Summary summary = (Summary) obj4;
                C24750yX.A0G(cll, 0);
                if (summary != null) {
                    int iOrdinal = cll.ordinal();
                    if (iOrdinal == 0) {
                        enumC25965CLl = EnumC25965CLl.A02;
                    } else if (iOrdinal == 1) {
                        enumC25965CLl = EnumC25965CLl.A03;
                    }
                    str4 = "peopleTabTTRCLogger";
                    if (!C24750yX.areEqual(summary.source, "network")) {
                        C27286Cs0 c27286Cs02 = ((C23368B5o) this.A00).A05;
                        if (c27286Cs02 != null) {
                            InterfaceC140006gt interfaceC140006gt = c27286Cs02.A00;
                            if (interfaceC140006gt != null) {
                                interfaceC140006gt.AD3(summary, enumC25965CLl.identifier);
                            } else {
                                C18960nH.A0F("PeopleTabTTRCLogger", "Cannot mark cached content rendered: No active trace");
                            }
                            if (!C24750yX.areEqual(summary.source, "network")) {
                                c27286Cs0 = ((C23368B5o) this.A00).A05;
                                if (c27286Cs0 != null) {
                                }
                            }
                        }
                        C24750yX.A0O(str4);
                    } else if (!C24750yX.areEqual(summary.source, "network") || summary.isNetworkComplete) {
                        c27286Cs0 = ((C23368B5o) this.A00).A05;
                        if (c27286Cs0 != null) {
                            InterfaceC140006gt interfaceC140006gt2 = c27286Cs0.A00;
                            if (interfaceC140006gt2 != null) {
                                interfaceC140006gt2.BiY("number_of_items", iA013);
                                interfaceC140006gt2.BlE(summary, enumC25965CLl.identifier, zA1U2);
                                c27286Cs0.A01 = false;
                            } else {
                                C18960nH.A0F("PeopleTabTTRCLogger", "Cannot mark network content rendered: No active trace");
                            }
                        }
                        C24750yX.A0O(str4);
                    }
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case 2:
                Note note = (Note) obj;
                User user = (User) obj2;
                ThreadKey threadKey = (ThreadKey) obj3;
                NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) obj4;
                C24750yX.A0G(note, 0);
                C18Q.A0W(user, threadKey, noteViewerDataModel);
                B55 b55 = (B55) this.A00;
                C27507CwN c27507CwN = b55.A0D;
                str4 = "notesMusicPlayerController";
                if (c27507CwN != null) {
                    if (c27507CwN.A01) {
                        Note note2 = b55.A0A;
                        if (note2 == null) {
                            str4 = "note";
                        } else {
                            c27507CwN.A00(String.valueOf(note2.A09));
                            b55.A0A = note;
                            B55.A03(noteViewerDataModel);
                            b55.A0C = B55.A01(threadKey, noteViewerDataModel, b55, user);
                            AbstractC272018e.A05(148096);
                            b55.A0D = new C27507CwN(note);
                            c27332Csq = b55.A0H;
                            if (c27332Csq == null) {
                            }
                        }
                    } else {
                        b55.A0A = note;
                        B55.A03(noteViewerDataModel);
                        b55.A0C = B55.A01(threadKey, noteViewerDataModel, b55, user);
                        AbstractC272018e.A05(148096);
                        b55.A0D = new C27507CwN(note);
                        c27332Csq = b55.A0H;
                        if (c27332Csq == null) {
                            C27332Csq.A00(b55, note, null, B55.A02(b55), (C27186CqH) b55.A0Y.getValue(), c27332Csq);
                            boolean zA08 = B55.A08(b55);
                            b55.A0M = zA08;
                            b55.A0P = zA08;
                            B55.A07(b55);
                            return C0Es.A00;
                        }
                        str4 = "replyComposerController";
                    }
                    throw C0RU.createAndThrow();
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 3:
                String str5 = (String) obj;
                str = (String) obj2;
                zA1U = AnonymousClass001.A1U(obj3);
                str2 = (String) obj4;
                C24750yX.A0G(str5, 0);
                if (str5.length() != 0) {
                    c4h5Adn = ((C140626hx) this.A00).Adn();
                    str3 = "image";
                    AbstractC169187vW.A01(c4h5Adn, str, str3, str2, zA1U);
                }
                return C0Es.A00;
            case 4:
                str = (String) obj2;
                zA1U = AnonymousClass001.A1U(obj3);
                str2 = (String) obj4;
                c4h5Adn = ((C140626hx) this.A00).Adn();
                str3 = "sticker";
                AbstractC169187vW.A01(c4h5Adn, str, str3, str2, zA1U);
                return C0Es.A00;
            case 5:
                View view = (View) obj;
                C113955Wf c113955Wf = (C113955Wf) obj2;
                C130906Du c130906Du = (C130906Du) obj3;
                int iA014 = AnonymousClass001.A01(obj4);
                AbstractC93764aE.A13(view, c113955Wf, c130906Du);
                C25123Bqq c25123Bqq = (C25123Bqq) this.A00;
                if (!c25123Bqq.A06.Buz(view, c130906Du, c113955Wf)) {
                    C18960nH.A0E("HScrollXmaComponent", AbstractC165647oU.A0a(c130906Du));
                }
                OnXmaCtaClicked.A00(c130906Du, c25123Bqq.A02, c113955Wf, Integer.valueOf(iA014));
                return C0Es.A00;
            case 6:
                boolean zA1U3 = AnonymousClass001.A1U(obj2);
                float fA00 = C18N.A00(obj3);
                ((Number) obj4).floatValue();
                C37326Hnd c37326Hnd = (C37326Hnd) this.A00;
                if (!zA1U3) {
                    int i3 = c37326Hnd.A08 + 1;
                    c37326Hnd.A08 = i3;
                    if (fA00 != c37326Hnd.A00) {
                        List list = c37326Hnd.A0C;
                        if (i3 >= list.size()) {
                            i = 0;
                            int i4 = 0;
                            for (Object obj5 : list) {
                                int i5 = i4 + 1;
                                if (i4 < 0) {
                                    AbstractC16250gj.A1L();
                                    throw C0RU.createAndThrow();
                                }
                                C62D c62d = (C62D) obj5;
                                float f = c37326Hnd.A00;
                                C62G c62g = new C62G(f);
                                c62g.A03(850.0f);
                                c62g.A02(0.6f);
                                c62d.A07 = c62g;
                                c62d.A04(f);
                                i4 = i5;
                            }
                        }
                    } else if (i3 == c37326Hnd.A0C.size()) {
                        c37326Hnd.A08 = 0;
                        if (c37326Hnd.A01 > 0.0f && (function0 = c37326Hnd.A0E) != null) {
                            function0.invoke();
                        }
                    }
                    return C0Es.A00;
                }
                i = 0;
                c37326Hnd.A08 = i;
                return C0Es.A00;
            case 7:
                EnumC39904Iwn enumC39904Iwn = (EnumC39904Iwn) obj;
                int iA015 = AnonymousClass001.A01(obj2);
                String str6 = (String) obj3;
                String str7 = (String) obj4;
                AbstractC93764aE.A0j(0, enumC39904Iwn, str6, str7);
                Function1 function1 = ((C38469IMo) this.A00).A03;
                C28554Dci c28554Dci = new C28554Dci();
                c28554Dci.A02 = str6;
                c28554Dci.A03 = str7;
                c28554Dci.A01 = enumC39904Iwn;
                c28554Dci.A00 = iA015;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                function1.invoke(c28554Dci);
                return C0Es.A00;
            case 8:
                J9Y j9y = (J9Y) obj4;
                C24750yX.A0G(obj, 0);
                C18Q.A0W(obj2, obj3, j9y);
                Fragment fragment = (Fragment) this.A00;
                Fragment fragment2 = fragment.mParentFragment;
                C24750yX.A0K(fragment2, AbstractC36434HSp.A00(369));
                C39651Isf c39651Isf = (C39651Isf) fragment2;
                String str8 = j9y.A00;
                C22534AnD c22534AnD = new C22534AnD(44, obj, obj2, j9y, fragment, obj3);
                c39651Isf.A01 = str8;
                c39651Isf.A0J().A05(C0RG.A00, null, c22534AnD);
                return C0Es.A00;
            case 9:
                String str9 = (String) obj;
                boolean zA1U4 = AnonymousClass001.A1U(obj2);
                String str10 = (String) obj3;
                String str11 = (String) obj4;
                C39423Ion c39423Ion = (C39423Ion) this.A00;
                TaskViewModel taskViewModel = (TaskViewModel) c39423Ion.A01.getValue();
                C22384Akk c22384Akk = taskViewModel.A02;
                String strA00 = (taskViewModel.A0D() && zA1U4) ? taskViewModel.A04.A08 : taskViewModel.A04.A00();
                C24750yX.A0G(strA00, 2);
                EnumC40070Izk enumC40070Izk = EnumC40070Izk.A08;
                C4SO c4so = C4SO.A02;
                EnumC26017CNr enumC26017CNrA00 = C22384Akk.A00(c22384Akk.A02.A01);
                if (enumC26017CNrA00 == EnumC26017CNr.FEED_DEEP_DIVE) {
                    enumC26019CNt = EnumC26019CNt.ANSWER_SHEET;
                    co1 = CO1.A0A;
                } else {
                    enumC26019CNt = EnumC26019CNt.BOTTOM_SHEET;
                    co1 = CO1.A09;
                }
                C22384Akk.A01(c4so, enumC26017CNrA00, enumC40070Izk, enumC26019CNt, co1, c22384Akk, str9, str10, str11, strA00);
                C200109dD c200109dD = new C200109dD();
                c200109dD.A01 = zA1U4;
                c200109dD.A00 = str9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((KL3) c39423Ion.A07()).A01.invoke(new C25875CHv(c200109dD));
                C39423Ion.A01(c39423Ion).A00(new C43369KeH(str9, c39423Ion, 6));
                return C0Es.A00;
            case 10:
                return C0Es.A00;
            default:
                String str12 = (String) obj;
                String str13 = (String) obj2;
                EnumC39785Ius enumC39785Ius = (EnumC39785Ius) obj3;
                AbstractC93764aE.A13(str12, str13, enumC39785Ius);
                C23154Ay6 c23154Ay6 = ((IRK) this.A00).A03;
                if (enumC39785Ius.ordinal() == 0) {
                    c23154Ay6.A0P.invoke(str12, str13, obj4);
                } else if (obj4 == C2OO.SUMMARIZE_INBOX_FNF_MESSAGES) {
                    Context context = c23154Ay6.A00;
                    C24750yX.A0G(context, 0);
                    if (str12.equals(C18N.A0t(context, 2132026575))) {
                        InterfaceC30131E9r interfaceC30131E9r = c23154Ay6.A02;
                        ClientInstruction clientInstruction = new ClientInstruction(null, null, 1);
                        MessengerMetaAiRealTimeSessionController messengerMetaAiRealTimeSessionController = (MessengerMetaAiRealTimeSessionController) interfaceC30131E9r;
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSessionAhw = messengerMetaAiRealTimeSessionController.Ahw();
                        if (metaAiRsysSdkRealTimeSessionAhw != null) {
                            D45.A00.A00(messengerMetaAiRealTimeSessionController.A00, metaAiRsysSdkRealTimeSessionAhw, clientInstruction);
                        }
                    } else {
                        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c23154Ay6.A04;
                        if (metaAiRsysSdkRealTimeSession != null) {
                            AbstractC42681u7.A02(null, null, new C29022Dlk(metaAiRsysSdkRealTimeSession, str13, str12, (InterfaceC09350Kg) null, 9), metaAiRsysSdkRealTimeSession.A0K, 3);
                        }
                    }
                    C23154Ay6.A04(c23154Ay6, str12);
                }
                return C0Es.A00;
        }
    }
}

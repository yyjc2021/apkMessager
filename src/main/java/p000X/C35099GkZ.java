package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.polls.plugins.polldeletion.polldetailsaction.PollDetailsActionImplementation;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.GkZ */
/* loaded from: classes7.dex */
public final class C35099GkZ implements InterfaceC21950Ad9 {

    /* renamed from: $t */
    public final int f1859$t;
    public final Object A00;

    public C35099GkZ(Object obj, int i) {
        this.f1859$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC21950Ad9
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) throws NumberFormatException {
        boolean zA0Q;
        InterfaceC56173RxD interfaceC56173RxDBNQ;
        int currentPosition;
        switch (this.f1859$t) {
            case 0:
                C24750yX.A0G(menuDialogItem, 0);
                FT3 ft3 = ((C33735Fuk) this.A00).A00;
                if (ft3 == null) {
                    C24750yX.A0O("pollDetailsPlanningActionsInterface");
                    throw C0RU.createAndThrow();
                }
                int i = menuDialogItem.A02;
                C34098G5d c34098G5d = ft3.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c34098G5d.A07;
                c1ye.A05("messaging.polling.pollplanningactions.PollDetailsPlanningActionsInterfaceSpec", "onClick");
                if (i == 1) {
                    try {
                        if (C34098G5d.A00(c34098G5d)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.polls.polldeletion.polldetailsaction.PollDetailsActionImplementation", "onClick");
                            try {
                                try {
                                    PollDetailsActionImplementation pollDetailsActionImplementation = c34098G5d.A05;
                                    FbUserSession fbUserSession = pollDetailsActionImplementation.A01;
                                    C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(fbUserSession, 65699);
                                    String str = pollDetailsActionImplementation.A05;
                                    if (str == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    c52742Wq.A04(Long.parseLong(str));
                                    ((TTy) C273418w.A0D(pollDetailsActionImplementation.A03)).A08(fbUserSession, pollDetailsActionImplementation.A04, str);
                                    return true;
                                } catch (Exception e) {
                                    throw e;
                                }
                            } finally {
                                C18P.A18(c1ye);
                            }
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                return false;
            case 1:
                zA0Q = false;
                C24750yX.A0G(menuDialogItem, 0);
                InterfaceC36348HOz interfaceC36348HOz = ((C34118G7t) this.A00).A00;
                if (interfaceC36348HOz != null) {
                    int i2 = menuDialogItem.A02;
                    zA0Q = true;
                    if (i2 == 1) {
                        interfaceC36348HOz.CPV();
                        return true;
                    }
                    if (i2 == 0) {
                        interfaceC36348HOz.CPW();
                        return true;
                    }
                }
                return zA0Q;
            default:
                C24750yX.A0G(menuDialogItem, 0);
                ViewOnClickListenerC34501GaZ viewOnClickListenerC34501GaZ = (ViewOnClickListenerC34501GaZ) this.A00;
                String string = menuDialogItem.A06.toString();
                C7ZB c7zb = viewOnClickListenerC34501GaZ.A03;
                FbUserSession fbUserSession2 = viewOnClickListenerC34501GaZ.A01;
                zA0Q = C24750yX.A0Q(0, fbUserSession2, string);
                FbTextView fbTextView = c7zb.A02;
                String strA00 = C7ZB.A00(c7zb, fbTextView.getText().toString());
                fbTextView.setText(string);
                c7zb.A09.A00(string);
                C115545c3 c115545c3 = c7zb.A05;
                VideoPlayerParams videoPlayerParams = c7zb.A04;
                String str2 = videoPlayerParams.A0u;
                C77173i9 c77173i9 = videoPlayerParams.A0d;
                L6Q l6q = c7zb.A08;
                c115545c3.A0j(fbUserSession2, l6q.B6N(), l6q.B6J(), c77173i9, str2, string, strA00, c7zb.A0A, l6q.Ahp(), videoPlayerParams.A1i);
                String strA002 = C7ZB.A00(c7zb, string);
                if (!C24750yX.areEqual(strA002, strA00)) {
                    boolean zAreEqual = C24750yX.areEqual(strA002, AbstractC93744aC.A0k(c7zb.A00.getResources(), 2132035223));
                    C6IC c6ic = c7zb.A06;
                    EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
                    Integer num = C0RG.A0C;
                    if (zAreEqual) {
                        c6ic.A0A(new C6JX(enumC105054wK, num, "AUTO"));
                    } else {
                        c6ic.A0A(new C6JX(enumC105054wK, num, strA002));
                        if (C18N.A1X(C1CO.A08(), 36311586255867318L) && (interfaceC56173RxDBNQ = c7zb.A08.BNQ()) != null && (currentPosition = interfaceC56173RxDBNQ.getCurrentPosition()) > 0) {
                            interfaceC56173RxDBNQ.Cub(EnumC105054wK.A2A, currentPosition + 1);
                            return zA0Q;
                        }
                    }
                }
                return zA0Q;
        }
    }
}

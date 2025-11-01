package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.MessengerMessageReminderNotification;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.push.constants.PushProperty;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gp3 implements InterfaceC162447ik {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    @Override // p000X.InterfaceC162447ik
    public void CjK(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        ThreadKey threadKeyA0N;
        EnumC32484FMc enumC32484FMc;
        Object next;
        C24750yX.A0G(abstractC38141kx, 0);
        C18P.A1I(pushProperty, fbUserSession);
        if (C273418w.A0D(this.A05) == C02P.A0Q) {
            String strA0J = C0FA.A0J(ECF.A13(abstractC38141kx), null);
            String strA0w = ECH.A0w(this.A04, abstractC38141kx);
            AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A04, abstractC38141kx);
            Long lValueOf = null;
            boolean zA0L = C0FA.A0L(abstractC38141kxA0h != null ? abstractC38141kxA0h.A0G("survey_enabled") : null, false);
            String strA0J2 = C0FA.A0J(abstractC38141kxA0h != null ? abstractC38141kxA0h.A0G("notification_type") : null, null);
            if (abstractC38141kxA0h != null) {
                threadKeyA0N = ECI.A0N(fbUserSession, this.A04.A00, abstractC38141kxA0h);
                if (threadKeyA0N != null) {
                    lValueOf = Long.valueOf(threadKeyA0N.A02);
                }
            } else {
                threadKeyA0N = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            if (strA0J2 == null || strA0J2.length() == 0) {
                enumC32484FMc = EnumC32484FMc.A03;
            } else {
                Iterator<E> it = EnumC32484FMc.A00.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (C24750yX.areEqual(((EnumC32484FMc) next).stringValue, strA0J2)) {
                            break;
                        }
                    }
                }
                enumC32484FMc = (EnumC32484FMc) next;
                if (enumC32484FMc == null) {
                    enumC32484FMc = EnumC32484FMc.A03;
                }
            }
            ((C5JT) C273418w.A0D(this.A02)).A05(threadKeyA0N, strValueOf, enumC32484FMc.stringValue, pushProperty.A0C, null);
            if (abstractC38141kxA0h == null || threadKeyA0N == null || strA0w == null || strA0w.length() == 0 || strA0J == null || strA0J.length() == 0) {
                return;
            }
            C1073052h c1073052h = (C1073052h) C273418w.A0D(this.A01);
            InterfaceC90164Io interfaceC90164IoA00 = C1073052h.A00(c1073052h);
            C1DO c1doA01 = C1DO.A01(new C1DO());
            ((AbstractC62132rj) c1doA01).A00 = true;
            boolean zA1V = C18N.A1V(c1doA01.A02(), interfaceC90164IoA00, 36323367350980786L);
            boolean zA1X = C18N.A1X(C1073052h.A00(c1073052h), 36323367351111860L);
            if (!zA1V || zA1X) {
                if (!C24750yX.areEqual(strValueOf, StrictModeDI.empty) && enumC32484FMc == EnumC32484FMc.A03 && C18N.A1X(C1073052h.A00((C1073052h) C273418w.A0D(this.A01)), 36323367351898297L)) {
                    F7m f7m = new F7m((C4GJ) AbstractC93754aD.A0m(this.A00, fbUserSession, 16585));
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7m, 0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35640Gwp(f7m, mailboxFutureImplA04, strValueOf, 13), false);
                    mailboxFutureImplA04.addResultCallback(C273418w.A0E(this.A03), new GxZ(threadKeyA0N, enumC32484FMc, this, pushProperty, strA0J, strA0w, strValueOf, zA0L));
                    return;
                }
                C24750yX.A0G(strValueOf, 7);
                MessengerMessageReminderNotification messengerMessageReminderNotification = new MessengerMessageReminderNotification(EnumC83273tb.A2d, pushProperty);
                messengerMessageReminderNotification.A05 = strA0J;
                messengerMessageReminderNotification.A03 = strA0w;
                messengerMessageReminderNotification.A00 = threadKeyA0N;
                messengerMessageReminderNotification.A01 = enumC32484FMc;
                messengerMessageReminderNotification.A06 = zA0L;
                messengerMessageReminderNotification.A04 = strValueOf;
                messengerMessageReminderNotification.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECJ.A15(this.A00, messengerMessageReminderNotification);
            }
        }
    }
}

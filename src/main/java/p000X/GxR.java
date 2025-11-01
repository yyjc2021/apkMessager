package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.plugins.notifications.unwatchedreplyreminder.pushhandler.UnwatchedReplyReminderNotificationPushDataHandlerImpl;
import com.facebook.messaging.notify.replyreminder.plugins.readreplyreminder.pushdatahandler.ReadReplyReminderPushDataHandlerImpl;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GxR implements MailboxCallback {

    /* renamed from: $t */
    public final int f1980$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public GxR(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f1980$t = i;
        this.A03 = obj4;
        this.A04 = obj2;
        this.A05 = str;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj5;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        ThreadKey threadKeyA0J;
        int iIntValue;
        Long l;
        Integer num;
        ArrayList arrayListA0t;
        List list;
        List list2;
        ReadReplyReminderPushDataHandlerImpl readReplyReminderPushDataHandlerImpl;
        String strA00;
        if (this.f1980$t == 0) {
            C34048G1u c34048G1u = (C34048G1u) obj;
            C24750yX.A0G(c34048G1u, 0);
            Number number = c34048G1u.A02;
            Integer numValueOf = null;
            Long lA0Y = number != null ? AbstractC93744aC.A0Y(number) : null;
            Number number2 = c34048G1u.A00;
            if (number2 != null) {
                long jLongValue = number2.longValue();
                threadKeyA0J = Long.valueOf(jLongValue) != null ? ThreadKey.A0J(jLongValue, AnonymousClass001.A07(this.A03)) : null;
            }
            Number number3 = c34048G1u.A01;
            if ((number3 != null && (numValueOf = Integer.valueOf((iIntValue = number3.intValue()))) != null && iIntValue != 0) || lA0Y == null || threadKeyA0J == null) {
                String strA002 = AbstractC33225Fm1.A00(numValueOf);
                if (strA002 == null) {
                    strA002 = "invalid_payload";
                }
                ((C5JT) C273418w.A0D(((UnwatchedReplyReminderNotificationPushDataHandlerImpl) this.A04).A02)).A06(threadKeyA0J, strA002, this.A05, "unopened", ((PushProperty) this.A02).A0C, null);
                return;
            }
            Object obj2 = this.A04;
            MailboxFeature mailboxFeature = (MailboxFeature) this.A01;
            Executor executor = (Executor) this.A00;
            long jLongValue2 = lA0Y.longValue();
            String str = this.A05;
            Object obj3 = this.A02;
            long j = Long.parseLong(str);
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35682Gyf(3, j, jLongValue2, mailboxFeature, mailboxFutureImplA04), false);
            mailboxFutureImplA04.addResultCallback(executor, new GxF(obj3, threadKeyA0J, obj2, str, 4, jLongValue2));
            return;
        }
        C34094G4q c34094G4q = (C34094G4q) obj;
        C24750yX.A0G(c34094G4q, 0);
        Number number4 = c34094G4q.A03;
        if (number4 instanceof Long) {
            l = (Long) number4;
            ThreadKey threadKeyA02 = l != null ? ThreadKey.A02(l.longValue()) : null;
            Number number5 = c34094G4q.A00;
            num = number5 instanceof Integer ? (Integer) number5 : null;
            arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            list = c34094G4q.A04;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ECI.A1V(arrayListA0t, it);
                }
            }
            list2 = c34094G4q.A05;
            if (list2 != null) {
                for (Object obj4 : list2) {
                    if (obj4 != null) {
                        String str2 = (String) obj4;
                        C24750yX.A0G(str2, 1);
                        C33985FzO c33985FzO = new C33985FzO();
                        c33985FzO.A00 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t2.add(c33985FzO);
                    }
                }
            }
            readReplyReminderPushDataHandlerImpl = (ReadReplyReminderPushDataHandlerImpl) this.A04;
            C5JT c5jt = (C5JT) C273418w.A0D(readReplyReminderPushDataHandlerImpl.A03);
            String str3 = this.A05;
            PushProperty pushProperty = (PushProperty) this.A02;
            String str4 = pushProperty.A0C;
            c5jt.A05(threadKeyA02, str3, "read", str4, null);
            if (!arrayListA0t.isEmpty() || arrayListA0t2.isEmpty() || threadKeyA02 == null || num == null || num.intValue() != 0) {
                C5JT c5jt2 = (C5JT) C273418w.A0D(readReplyReminderPushDataHandlerImpl.A03);
                strA00 = AbstractC33225Fm1.A00(num);
                if (strA00 == null) {
                    c5jt2.A06(threadKeyA02, strA00, str3, "read", str4, null);
                    return;
                }
                return;
            }
            C273418w.A0G(readReplyReminderPushDataHandlerImpl.A02);
            FbUserSession fbUserSession = readReplyReminderPushDataHandlerImpl.A01;
            if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72342560823059336L)) {
                C5JT c5jt3 = (C5JT) C273418w.A0D(readReplyReminderPushDataHandlerImpl.A03);
                String strA003 = AbstractC33225Fm1.A00(15);
                if (strA003 != null) {
                    c5jt3.A06(threadKeyA02, strA003, str3, "read", str4, null);
                    return;
                }
                return;
            }
            C35691Gyp c35691Gyp = new C35691Gyp();
            c35691Gyp.A00 = fbUserSession;
            c35691Gyp.A01 = C1CO.A03();
            c35691Gyp.A02 = C1CO.A08();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C48652NEq c48652NEq = new C48652NEq(c35691Gyp);
            C273418w c273418w = (C273418w) this.A01;
            C0M4 c0m4 = c273418w.A00;
            ECI.A1L(c0m4, new C35947H8l(c273418w, threadKeyA02, readReplyReminderPushDataHandlerImpl, pushProperty, (C5Y9) this.A03, l, str3, arrayListA0t, (Executor) this.A00), EDO.A00((AnonymousClass469) c0m4.get(), c48652NEq, arrayListA0t2, 6));
            return;
        }
        l = null;
        Number number52 = c34094G4q.A00;
        if (number52 instanceof Integer) {
        }
        arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t22 = AnonymousClass001.A0t();
        list = c34094G4q.A04;
        if (list != null) {
        }
        list2 = c34094G4q.A05;
        if (list2 != null) {
        }
        readReplyReminderPushDataHandlerImpl = (ReadReplyReminderPushDataHandlerImpl) this.A04;
        C5JT c5jt4 = (C5JT) C273418w.A0D(readReplyReminderPushDataHandlerImpl.A03);
        String str32 = this.A05;
        PushProperty pushProperty2 = (PushProperty) this.A02;
        String str42 = pushProperty2.A0C;
        c5jt4.A05(threadKeyA02, str32, "read", str42, null);
        if (arrayListA0t.isEmpty()) {
        }
        C5JT c5jt22 = (C5JT) C273418w.A0D(readReplyReminderPushDataHandlerImpl.A03);
        strA00 = AbstractC33225Fm1.A00(num);
        if (strA00 == null) {
        }
    }
}

package p000X;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.NewMessageResult;
import com.facebook.messaging.service.model.SendMessageMethodParams;
import com.facebook.messaging.service.model.SendMessageParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gg3 */
/* loaded from: classes7.dex */
public final class C34828Gg3 implements C4G0 {
    public FbUserSession A00;
    public C5RA A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C32938FfV A06;
    public C34355GJq A07;
    public C34930Ghj A08;
    public GD6 A09;

    private void A00(Message message, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C32938FfV c32938FfV = this.A06;
        boolean zA1N = AnonymousClass001.A1N(z ? 1 : 0);
        C02M.A05("DbSendHandler.handleInsertPendingSentMessage", -727566788);
        try {
            SQLiteDatabase sQLiteDatabaseAVx = c32938FfV.A05.A00.AVx();
            AbstractC058503g.A01(sQLiteDatabaseAVx, -1685736905);
            try {
                c32938FfV.A00();
                C100654n3 c100654n3 = c32938FfV.A04;
                c100654n3.A0Q(message);
                ThreadKey threadKey = message.A0V;
                if (threadKey != null && zA1N) {
                    c100654n3.A0S(threadKey);
                }
                sQLiteDatabaseAVx.setTransactionSuccessful();
                AbstractC058503g.A03(sQLiteDatabaseAVx, 941679201);
                C02M.A00(-1392132701);
                C101074nl c101074nl = ECF.A0g(this.A02).A03;
                C101104no c101104noA05 = C101074nl.A05(c101074nl);
                try {
                    C101074nl.A0N(c101074nl, threadKey);
                    if (C101034ng.A02(message, c101074nl.A0A.A01(threadKey, message.A1q))) {
                        C101074nl.A0M(c101074nl, message, null, C34041G1k.A02, C0RG.A00, -1L);
                        ThreadSummary threadSummaryBJ9 = c101074nl.BJ9(threadKey);
                        if (threadSummaryBJ9 != null) {
                            c101074nl.A0b(null, threadSummaryBJ9);
                        }
                    }
                    if (c101104noA05 != null) {
                        c101104noA05.close();
                    }
                } catch (Throwable th) {
                    if (c101104noA05 != null) {
                        try {
                            c101104noA05.close();
                            throw th;
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                AbstractC058503g.A03(sQLiteDatabaseAVx, -1870443996);
                throw th3;
            }
        } catch (Throwable th4) {
            C02M.A00(697237055);
            throw th4;
        }
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        OperationResult operationResult;
        int i;
        C02M.A05("SendDataServiceHandler", -1517984830);
        try {
            String str = c1nl.A06;
            if (C18M.A00(203).equals(str)) {
                A00((Message) c1nl.A00.getParcelable("outgoingMessage"), true);
                operationResult = OperationResult.A00;
                i = -412671134;
            } else if ("send".equals(str)) {
                SendMessageParams sendMessageParams = (SendMessageParams) c1nl.A00.getParcelable("sendMessageParams");
                Message messageA0g = sendMessageParams.A05;
                if (!messageA0g.A18.isEmpty()) {
                    A00(messageA0g, false);
                }
                ImmutableList immutableList = messageA0g.A18;
                if (!immutableList.isEmpty()) {
                    int length = C5VT.values().length;
                    int[] iArr = new int[length];
                    C4GG it = immutableList.iterator();
                    while (it.hasNext()) {
                        int iOrdinal = AbstractC93734aB.A0q(it).A0P.ordinal();
                        iArr[iOrdinal] = iArr[iOrdinal] + 1;
                    }
                    C5QF c5qfA0k = ECF.A0k(messageA0g);
                    HashMap map = new HashMap(messageA0g.A1B);
                    for (int i2 = 0; i2 < length; i2++) {
                        if (iArr[i2] != 0) {
                            map.put(C5VT.values()[i2].toString(), Integer.toString(iArr[i2]));
                        }
                    }
                    c5qfA0k.A0J(map);
                    messageA0g = AbstractC93734aB.A0g(c5qfA0k);
                }
                this.A06.A00();
                C48c c48cEdit = this.A09.A07.A00.edit();
                c48cEdit.Co4(GHV.A03);
                c48cEdit.commit();
                try {
                    ((C32988Fgm) this.A03.get()).A01(((GQN) this.A04.get()).A03(sendMessageParams));
                    operationResult = OperationResult.A00;
                    i = -333426226;
                } catch (Throwable th) {
                    FQP fqpA00 = this.A07.A00(messageA0g, EnumC114265Ym.UNKNOWN, "send_msg", th);
                    ((C32988Fgm) this.A03.get()).A00(fqpA00, sendMessageParams.A08);
                    throw fqpA00;
                }
            } else if (C18M.A00(1055).equals(str)) {
                Message message = (Message) c1nl.A00.getParcelable("broadcastMessage");
                C51U c51u = (C51U) this.A05.get();
                ThreadKey threadKey = message.A0V;
                String str2 = threadKey == null ? null : (String) c51u.A03.remove(threadKey);
                SendMessageMethodParams sendMessageMethodParams = new SendMessageMethodParams();
                sendMessageMethodParams.A00 = message;
                sendMessageMethodParams.A01 = null;
                sendMessageMethodParams.A02 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01.A01(this.A08, sendMessageMethodParams);
                operationResult = OperationResult.A00;
                i = -371273369;
            } else if ("handle_send_result".equals(str)) {
                Bundle bundle = c1nl.A00;
                SendMessageParams sendMessageParams2 = (SendMessageParams) bundle.getParcelable("sendMessageParams");
                NewMessageResult newMessageResultA0a = ECG.A0a(bundle);
                FQP fqp = (FQP) bundle.getSerializable("sendMessageException");
                if (newMessageResultA0a != null) {
                    ((C32988Fgm) this.A03.get()).A01(newMessageResultA0a);
                } else {
                    Preconditions.checkNotNull(fqp);
                    ((C32988Fgm) this.A03.get()).A00(fqp, sendMessageParams2.A08);
                }
                operationResult = OperationResult.A00;
                i = -788540583;
            } else {
                if (!C18M.A00(452).equals(str)) {
                    throw AbstractC10760Rg.A04("Unknown operation type: ", str);
                }
                Message message2 = ((SendMessageParams) c1nl.A00.getParcelable("sendMessageParams")).A05;
                if (!message2.A18.isEmpty()) {
                    A00(message2, false);
                }
                operationResult = OperationResult.A00;
                i = 665928859;
            }
            C02M.A01(i);
            return operationResult;
        } catch (Throwable th2) {
            C02M.A01(-1563801731);
            throw th2;
        }
    }
}

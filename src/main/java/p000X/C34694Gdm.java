package p000X;

import android.content.Context;
import com.facebook.assistant.stella.ipc.common.model.StellaInboxMessage;
import com.facebook.assistant.stella.ipc.common.model.StellaInboxThread;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.ArrayList;

/* renamed from: X.Gdm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34694Gdm implements C4G2 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C32193F4s A02;
    public final /* synthetic */ SettableFuture A03;

    public C34694Gdm(Context context, FbUserSession fbUserSession, C32193F4s c32193F4s, SettableFuture settableFuture) {
        this.A02 = c32193F4s;
        this.A03 = settableFuture;
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        GSH.A02(FN3.A0E, this.A03);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        String str;
        String str2;
        C37091iv c37091iv = (C37091iv) obj2;
        if (c37091iv != null) {
            ImmutableList immutableList = c37091iv.A02.A01;
            if (!immutableList.isEmpty()) {
                C32193F4s c32193F4s = this.A02;
                FbUserSession fbUserSession = this.A01;
                CallerContext callerContext = C32193F4s.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C271918d c271918dA00 = C271918d.A00(69554);
                int size = 10;
                if (immutableList.size() < 10) {
                    immutableList.size();
                    size = immutableList.size();
                }
                for (int i = 0; i < size; i++) {
                    try {
                        ThreadSummary threadSummary = (ThreadSummary) immutableList.get(i);
                        C4GG it = threadSummary.A1B.iterator();
                        while (it.hasNext() && AbstractC93734aB.A0j(it).A05.A0J != C1CS.A02) {
                        }
                        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                        ParticipantInfo participantInfo = threadSummary.A0e;
                        String str3 = "";
                        if (participantInfo != null) {
                            str = participantInfo.A0A.A00;
                            str2 = participantInfo.A0G.f3830id;
                        } else {
                            str = "";
                            str2 = str;
                        }
                        String str4 = threadSummary.A21;
                        String str5 = ((FbUserSessionImpl) fbUserSession).A02;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        long j = threadSummary.A0N;
                        if (str4 != null) {
                            str3 = str4;
                        }
                        StellaInboxMessage stellaInboxMessage = new StellaInboxMessage();
                        stellaInboxMessage.mid = ConstantsKt.CAMERA_ID_BACK;
                        stellaInboxMessage.prevMid = null;
                        stellaInboxMessage.type = "text";
                        stellaInboxMessage.senderName = str;
                        stellaInboxMessage.senderId = str2;
                        stellaInboxMessage.timestamp = j;
                        stellaInboxMessage.content = str3;
                        stellaInboxMessage.isAdminMessage = false;
                        stellaInboxMessage.adminMessageContentSubTypeId = 0;
                        stellaInboxMessage.attachments = null;
                        stellaInboxMessage.messageDelivery = null;
                        arrayListA0t2.add(stellaInboxMessage);
                        ImmutableList immutableListA00 = ((C209239xC) c271918dA00.get()).A00(fbUserSession, threadSummary);
                        ThreadKey threadKey = threadSummary.A0i;
                        String strA0n = AbstractC93744aC.A0n(threadKey);
                        String str6 = threadSummary.A1s;
                        StellaInboxMessage[] stellaInboxMessageArr = (StellaInboxMessage[]) arrayListA0t2.toArray(new StellaInboxMessage[0]);
                        c271918dA00.get().getClass();
                        String[] strArrA1b = C18O.A1b((AbstractCollection) immutableListA00.get(0), 0);
                        c271918dA00.get().getClass();
                        String[] strArrA1b2 = C18O.A1b((AbstractCollection) immutableListA00.get(1), 0);
                        boolean zA1C = threadKey.A1C();
                        boolean zA19 = threadKey.A19();
                        long j2 = threadSummary.A0O;
                        StellaInboxThread stellaInboxThread = new StellaInboxThread();
                        stellaInboxThread.threadId = strA0n;
                        stellaInboxThread.threadName = str6;
                        stellaInboxThread.messageList = stellaInboxMessageArr;
                        stellaInboxThread.participantIds = strArrA1b;
                        stellaInboxThread.participantNames = strArrA1b2;
                        stellaInboxThread.isE2ee = zA19;
                        stellaInboxThread.isGroup = zA1C;
                        stellaInboxThread.isMuted = false;
                        stellaInboxThread.viewerId = str5;
                        stellaInboxThread.unreadCount = j2;
                        arrayListA0t.add(stellaInboxThread);
                    } catch (IndexOutOfBoundsException e) {
                        C18960nH.A0H(C32193F4s.__redex_internal_original_name, "Thread index out of bounds, stopping processing", e);
                    }
                }
                arrayListA0t.size();
                try {
                    this.A03.set(GSH.success(((C47P) c32193F4s.A00.get()).A0T(arrayListA0t)));
                    return;
                } catch (IOException e2) {
                    C18960nH.A0Q(C32193F4s.__redex_internal_original_name, e2, "Failed to convert threads to JSON string");
                    GSH.A02(FN3.A0E, this.A03);
                    return;
                }
            }
        }
        CallerContext callerContext2 = C32193F4s.A01;
        GSH.A02(FN3.A0E, this.A03);
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
    }
}

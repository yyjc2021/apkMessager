package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.roomtypecalling.gen.CallingAppContextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* renamed from: X.8Pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC176928Pu {
    public static Object A00(FbUserSession fbUserSession, C273418w c273418w, C273418w c273418w2, CallModel callModel, InterfaceC09350Kg interfaceC09350Kg) {
        C78333kU c78333kU;
        String str;
        String str2;
        final ListenableFuture listenableFutureA00;
        Runnable runnable;
        String str3 = C42811uK.__redex_internal_original_name;
        final C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        C0M4 c0m4 = c273418w.A00;
        c0m4.get();
        CallContext callContext = callModel.callContext;
        C24750yX.A0B(callContext);
        int threadType = CallingAppContextUtils.CProxy.getThreadType(callContext);
        ThreadKey threadKeyA0N = null;
        if (threadType != 0) {
            if (threadType == 1) {
                ArrayList arrayList = callModel.remoteParticipants;
                C24750yX.A0B(arrayList);
                if (arrayList.isEmpty()) {
                    c78333kU = C78333kU.A00;
                    str = "RsysThreadKeyUtils";
                    str2 = "getThreadKeyAsync for ONE_TO_ONE: remoteParticipants is empty";
                } else {
                    String str4 = ((CallParticipant) callModel.remoteParticipants.get(0)).userId;
                    C24750yX.A0B(str4);
                    long j = Long.parseLong(str4);
                    String str5 = callModel.selfParticipant.userId;
                    C24750yX.A0B(str5);
                    threadKeyA0N = ThreadKey.A0N(j, Long.parseLong(str5));
                    c42811uK.resumeWith(threadKeyA0N);
                }
            } else if (threadType == 2) {
                Long lValueOf = null;
                try {
                    c0m4.get();
                    CallContext callContext2 = callModel.callContext;
                    C24750yX.A0B(callContext2);
                    String threadId = CallingAppContextUtils.CProxy.getThreadId(callContext2);
                    if (threadId != null) {
                        lValueOf = Long.valueOf(Long.parseLong(threadId));
                    }
                } catch (NumberFormatException unused) {
                }
                if (lValueOf == null) {
                    c78333kU = C78333kU.A00;
                    str = "RsysThreadKeyUtils";
                    str2 = "getThreadKeyAsync for GROUP: threadId is null";
                } else {
                    threadKeyA0N = ThreadKey.A0A(lValueOf.longValue());
                    c42811uK.resumeWith(threadKeyA0N);
                }
            } else if (threadType == 3) {
                ArrayList arrayList2 = callModel.remoteParticipants;
                C24750yX.A0B(arrayList2);
                if (arrayList2.isEmpty()) {
                    c78333kU = C78333kU.A00;
                    str = "RsysThreadKeyUtils";
                    str2 = "getThreadKeyAsync for ADVANCED_CRYPTO_ONE_TO_ONE: remoteParticipants is empty";
                } else {
                    C176938Pv c176938Pv = (C176938Pv) c273418w2.A00.get();
                    String str6 = ((CallParticipant) callModel.remoteParticipants.get(0)).userId;
                    C24750yX.A0B(str6);
                    listenableFutureA00 = c176938Pv.A00(fbUserSession, Long.parseLong(str6));
                    runnable = new Runnable() { // from class: X.8Px
                        public static final String __redex_internal_original_name = "RsysThreadKeyUtils$getThreadKeyAsync$2$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            Number number = (Number) listenableFutureA00.get();
                            if (number == null) {
                                C78333kU.A00.A04("RsysThreadKeyUtils", "getThreadKeyAsync for ADVANCED_CRYPTO_ONE_TO_ONE: threadPk is null", null);
                            }
                            c42811uK.resumeWith(number != null ? ThreadKey.A02(number.longValue()) : null);
                        }
                    };
                    listenableFutureA00.addListener(runnable, C1E5.A01);
                }
            } else if (threadType != 4) {
                c78333kU = C78333kU.A00;
                str = "RsysThreadKeyUtils";
                str2 = "getThreadKeyAsync for unhandled ThreadType";
            } else {
                Long lValueOf2 = null;
                try {
                    c0m4.get();
                    CallContext callContext3 = callModel.callContext;
                    C24750yX.A0B(callContext3);
                    String threadId2 = CallingAppContextUtils.CProxy.getThreadId(callContext3);
                    if (threadId2 != null) {
                        lValueOf2 = Long.valueOf(Long.parseLong(threadId2));
                    }
                } catch (NumberFormatException unused2) {
                }
                if (lValueOf2 == null) {
                    c78333kU = C78333kU.A00;
                    str = "RsysThreadKeyUtils";
                    str2 = "getThreadKeyAsync for ADVANCED_CRYPTO_GROUP: threadId is null";
                } else {
                    listenableFutureA00 = ((C176938Pv) c273418w2.A00.get()).A00(fbUserSession, lValueOf2.longValue());
                    runnable = new Runnable() { // from class: X.98h
                        public static final String __redex_internal_original_name = "RsysThreadKeyUtils$getThreadKeyAsync$2$2";

                        @Override // java.lang.Runnable
                        public final void run() {
                            Number number = (Number) listenableFutureA00.get();
                            if (number == null) {
                                C78333kU.A00.A03("RsysThreadKeyUtils", "getThreadKeyAsync for ADVANCED_CRYPTO_GROUP: threadPk is null");
                            }
                            c42811uK.resumeWith(number != null ? ThreadKey.A01(number.longValue()) : null);
                        }
                    };
                    listenableFutureA00.addListener(runnable, C1E5.A01);
                }
            }
            return c42811uK.A0F();
        }
        c78333kU = C78333kU.A00;
        str = "RsysThreadKeyUtils";
        str2 = "getThreadKeyAsync for ThreadType.UNKNOWN";
        c78333kU.A04(str, str2, null);
        c42811uK.resumeWith(threadKeyA0N);
        return c42811uK.A0F();
    }
}

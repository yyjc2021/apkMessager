package p000X;

import android.content.Context;
import android.os.RemoteException;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.mqtt.request.MqttRetriableRequestHandler;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GB2 {
    public Context A00;
    public final FbNetworkManager A01;
    public final C0Js A02;
    public final MqttRetriableRequestHandler A03;
    public final HOL A04;
    public final C77713jH A05;

    public GB2() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A04 = (HOL) C28231Dh.A01(contextA00, 16843);
        this.A01 = (FbNetworkManager) C272118f.A01(65824);
        this.A02 = (C0Js) C272118f.A01(65751);
        this.A03 = (MqttRetriableRequestHandler) AbstractC93744aC.A0b(100866);
        this.A05 = (C77713jH) C272118f.A01(32774);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:252:0x01ae A[Catch: Exception -> 0x01be, all -> 0x0247, TRY_ENTER, TRY_LEAVE, TryCatch #12 {Exception -> 0x01be, blocks: (B:198:0x005e, B:252:0x01ae, B:258:0x01ba, B:259:0x01bd), top: B:340:0x005e, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0219 A[Catch: all -> 0x0245, TryCatch #2 {all -> 0x0245, blocks: (B:275:0x01fa, B:277:0x020d, B:278:0x0219, B:280:0x021d, B:281:0x022b), top: B:328:0x01fa }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x020d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(HRD hrd, Object obj) {
        C81243pv c81243pvCfH;
        C0C8 c0c8A06;
        C0C8 c0c8A062;
        HNA hnaCGD;
        MqttRetriableRequestHandler mqttRetriableRequestHandler;
        HRC hrcB1C;
        HPF hpfBJO;
        Integer num;
        C81243pv c81243pvCfH2;
        FAq fAqALd;
        C0M4 c0m4;
        long jA0E;
        FbTraceNode fbTraceNodeAo3;
        HPG hpgBD9;
        FbTraceNode fbTraceNode;
        RuntimeException runtimeExceptionA0T;
        hrd.Brc();
        EnumC32527FOd enumC32527FOdBkj = hrd.Bkj(obj);
        if (enumC32527FOdBkj == EnumC32527FOd.A0G) {
            hrd.Brb(obj);
            int i = 1;
            do {
                long jA00 = AbstractC09130Jc.A00();
                hrd.CVy(i, obj);
                C0Js c0Js = this.A02;
                long jNow = c0Js.now();
                boolean zA0R = this.A01.A0R();
                try {
                    c81243pvCfH = this.A04.CfH();
                } catch (Exception e) {
                    e = e;
                    c81243pvCfH = null;
                    c0c8A06 = null;
                }
                try {
                    try {
                        c0c8A06 = c81243pvCfH.A06();
                        try {
                            c81243pvCfH.A08(120000L);
                            try {
                                mqttRetriableRequestHandler = this.A03;
                                hrcB1C = hrd.B1C();
                                hpfBJO = hrcB1C.BJO();
                                try {
                                    c81243pvCfH2 = mqttRetriableRequestHandler.A07.CfH();
                                    try {
                                        fAqALd = hrcB1C.ALd((C0NH) mqttRetriableRequestHandler.A03.get(), hpfBJO, mqttRetriableRequestHandler.A05, c81243pvCfH2, obj);
                                        fAqALd.A01();
                                        try {
                                            c0m4 = mqttRetriableRequestHandler.A02;
                                            jA0E = C18P.A0E(c0m4);
                                            try {
                                                fbTraceNodeAo3 = hrcB1C.Ao3(obj);
                                                hrcB1C.Bra(fbTraceNodeAo3, i);
                                            } catch (C36183HHx e2) {
                                                hnaCGD = e2.mMqttRequestResult;
                                            }
                                        } catch (Throwable th) {
                                            fAqALd.A02();
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        if (c81243pvCfH2 != null) {
                                            c81243pvCfH2.A07();
                                        }
                                        throw th2;
                                    }
                                } catch (Exception e3) {
                                    Iterator it = Throwables.getCausalChain(e3).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            hnaCGD = hrcB1C.CIm(e3);
                                            break;
                                        }
                                        Throwable th3 = (Throwable) it.next();
                                        if (!(th3 instanceof Exception)) {
                                            Throwables.throwIfUnchecked(th3);
                                            throw new RuntimeException(th3);
                                        }
                                        if (th3 instanceof RemoteException) {
                                            hnaCGD = AbstractC34252GEv.A01(e3, EnumC32527FOd.A0F.errorCode);
                                            break;
                                        }
                                        if (th3 instanceof IOException) {
                                            hnaCGD = hrcB1C.C8d(e3);
                                            break;
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Exception e4) {
                            e = e4;
                        }
                    } catch (Throwable th5) {
                        if (c81243pvCfH == null) {
                            throw th5;
                        }
                        c81243pvCfH.A07();
                        throw th5;
                    }
                } catch (Exception e5) {
                    e = e5;
                    c0c8A06 = null;
                    if (c81243pvCfH == null) {
                        c0c8A062 = null;
                    }
                    hnaCGD = hrd.CGD(c0c8A06, c0c8A062, e, obj, i, c0Js.now() - jNow, zA0R);
                    if (c81243pvCfH != null) {
                        c81243pvCfH.A07();
                    }
                    i++;
                }
                if (c81243pvCfH2 == null) {
                    hnaCGD = hrcB1C.CNH();
                    fAqALd.A02();
                    if (c81243pvCfH2 != null) {
                    }
                    long jNow2 = c0Js.now() - jNow;
                    C0C8 c0c8A063 = c81243pvCfH.A06();
                    num = ((C35211Gmw) hnaCGD).A05;
                    if (num != C0RG.A0C) {
                    }
                    c81243pvCfH.A07();
                    break;
                }
                try {
                    hpgBD9 = hrcB1C.BD9();
                    fbTraceNode = fbTraceNodeAo3;
                } catch (RemoteException e6) {
                    EnumC32527FOd enumC32527FOd = EnumC32527FOd.A07;
                    hnaCGD = AbstractC34252GEv.A00(enumC32527FOd, e6.getMessage(), enumC32527FOd.errorCode);
                }
                if (hpgBD9.Bbw(hpfBJO)) {
                    if (fbTraceNodeAo3 == null) {
                        fbTraceNode = FbTraceNode.A03;
                    }
                    C35773H1p c35773H1pACf = hpgBD9.ACf(fbTraceNode, obj, jA00);
                    try {
                        C5GC c5gc = new C5GC(fbTraceNode == FbTraceNode.A03 ? "" : fbTraceNode.A00());
                        C58962lG c58962lGA0e = ECI.A0e();
                        byte[] bArrA00 = c58962lGA0e.A00(c5gc);
                        byte[] bArrA002 = c58962lGA0e.A00(c35773H1pACf);
                        int length = bArrA00.length;
                        int length2 = bArrA002.length;
                        byte[] bArrCopyOf = Arrays.copyOf(bArrA00, length + length2);
                        System.arraycopy(bArrA002, 0, bArrCopyOf, length, length2);
                        String strBAS = hpfBJO.BAS();
                        C0Js c0Js2 = c81243pvCfH2.A02;
                        long jNow3 = c0Js2.now();
                        if (!c81243pvCfH2.A09(strBAS, bArrCopyOf, 60000L)) {
                            AbstractC19000nL.A02("MqttRetriableRequestHandler", "MQTT publish operation failed");
                            hnaCGD = hrcB1C.CNH();
                            fAqALd.A02();
                            if (c81243pvCfH2 != null) {
                            }
                            long jNow22 = c0Js.now() - jNow;
                            C0C8 c0c8A0632 = c81243pvCfH.A06();
                            num = ((C35211Gmw) hnaCGD).A05;
                            if (num != C0RG.A0C) {
                            }
                            c81243pvCfH.A07();
                            break;
                        }
                        hrcB1C.CNL(obj, c0Js2.now() - jNow3);
                        synchronized (fAqALd) {
                            try {
                                fAqALd.A01 = false;
                                fAqALd.notifyAll();
                            } catch (Throwable th6) {
                                runtimeExceptionA0T = th6;
                            }
                        }
                        hrcB1C.Boj(obj, jA0E);
                        long jA0E2 = 70000 - (C18P.A0E(c0m4) - jA0E);
                        try {
                            if (((GEB) fAqALd).A00 == null && jA0E2 < 0) {
                                EnumC32527FOd enumC32527FOd2 = EnumC32527FOd.A0A;
                                hnaCGD = AbstractC34252GEv.A00(enumC32527FOd2, null, enumC32527FOd2.errorCode);
                            } else if (fAqALd.A05(jA0E2)) {
                                FZC fzc = (FZC) ((GEB) fAqALd).A00;
                                Preconditions.checkNotNull(fzc);
                                if (fzc.A03) {
                                    fAqALd.A02();
                                    hnaCGD = hrcB1C.CYQ((FZC) ((GEB) fAqALd).A00, obj);
                                    if (c81243pvCfH2 != null) {
                                        c81243pvCfH2.A07();
                                    }
                                    long jNow222 = c0Js.now() - jNow;
                                    C0C8 c0c8A06322 = c81243pvCfH.A06();
                                    num = ((C35211Gmw) hnaCGD).A05;
                                    if (num != C0RG.A0C) {
                                        hrd.CGG(c0c8A06, c0c8A06322, obj, i, jNow222, zA0R);
                                    } else if (num == C0RG.A00) {
                                        hrd.CGF(hnaCGD, c0c8A06, obj, i, jNow222, zA0R);
                                    } else {
                                        if (num == C0RG.A01) {
                                            try {
                                                hrd.CGE(hnaCGD, c0c8A06, c0c8A06322, obj, i, jNow222, jA00, zA0R);
                                                if (hnaCGD.BcC()) {
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                try {
                                                    throw th;
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    c0c8A062 = c81243pvCfH.A06();
                                                    hnaCGD = hrd.CGD(c0c8A06, c0c8A062, e, obj, i, c0Js.now() - jNow, zA0R);
                                                    if (c81243pvCfH != null) {
                                                    }
                                                    i++;
                                                }
                                            }
                                        }
                                        c81243pvCfH.A07();
                                        i++;
                                    }
                                    c81243pvCfH.A07();
                                    break;
                                }
                                FZC fzc2 = (FZC) ((GEB) fAqALd).A00;
                                hnaCGD = fzc2.A02 ? AbstractC34252GEv.A00(EnumC32527FOd.A08, fzc2.A01, fzc2.A00) : hrcB1C.Cc8(fzc2);
                            } else {
                                long jA0E3 = 70000 - (C18P.A0E(c0m4) - jA0E);
                                if (jA0E3 > 0) {
                                    mqttRetriableRequestHandler.A01.A0O(jA0E3);
                                }
                                EnumC32527FOd enumC32527FOd3 = EnumC32527FOd.A0B;
                                hnaCGD = AbstractC34252GEv.A00(enumC32527FOd3, null, enumC32527FOd3.errorCode);
                            }
                            long jNow2222 = c0Js.now() - jNow;
                            C0C8 c0c8A063222 = c81243pvCfH.A06();
                            num = ((C35211Gmw) hnaCGD).A05;
                            if (num != C0RG.A0C) {
                            }
                            c81243pvCfH.A07();
                            break;
                        } catch (Throwable th8) {
                            th = th8;
                        }
                        fAqALd.A02();
                        if (c81243pvCfH2 != null) {
                        }
                    } catch (C79233mE e8) {
                        C35211Gmw c35211GmwA01 = AbstractC34252GEv.A01(e8, EnumC32527FOd.A09.errorCode);
                        C36183HHx c36183HHx = new C36183HHx();
                        c36183HHx.mMqttRequestResult = c35211GmwA01;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        runtimeExceptionA0T = c36183HHx;
                    }
                } else {
                    runtimeExceptionA0T = AnonymousClass001.A0T("Unsupported send-message serialization protocol");
                }
                throw runtimeExceptionA0T;
            } while (i <= 5);
        } else {
            hnaCGD = hrd.C97(enumC32527FOdBkj, obj);
        }
        if (hnaCGD != null) {
            if (C18O.A1W(((C35211Gmw) hnaCGD).A05, C0RG.A0C)) {
                return hrd.CGH(hnaCGD);
            }
            if (hnaCGD.BcC()) {
                throw hrd.Cc9(hnaCGD, obj);
            }
        }
        return hrd.CG8(hnaCGD);
    }
}

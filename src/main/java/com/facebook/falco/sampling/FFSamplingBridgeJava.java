package com.facebook.falco.sampling;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.logginginfra.falco.Checksum;
import com.facebook.logginginfra.falco.Identity;
import com.facebook.logginginfra.falco.SetQPLConfigDirective;
import com.facebook.systrace.SystraceMessage;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.google.common.base.Throwables;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import p000X.AbstractC30253EFc;
import p000X.AbstractC33482FqL;
import p000X.AbstractC56222fA;
import p000X.AbstractC56339S1j;
import p000X.AbstractC76803hP;
import p000X.AbstractC92334Tk;
import p000X.AnonymousClass001;
import p000X.C06F;
import p000X.C0NH;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C1F2;
import p000X.C1J3;
import p000X.C1UK;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C4D9;
import p000X.C4VL;
import p000X.C4Vv;
import p000X.C4WU;
import p000X.C4ZA;
import p000X.C51280OpE;
import p000X.C51281OpF;
import p000X.C56344S1w;
import p000X.C56345S1y;
import p000X.C58323T9s;
import p000X.C58952lF;
import p000X.C58972lH;
import p000X.C70713Nd;
import p000X.C72283Tu;
import p000X.C863740i;
import p000X.C91764Qe;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC36430HSk;
import p000X.InterfaceC76473fO;
import p000X.InterfaceC88944Cu;
import p000X.InterfaceC93404Za;
import p000X.S30;
import p000X.TRm;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public class FFSamplingBridgeJava {
    public static C51281OpF sHyperThrift;
    public static boolean sIsInitialized;
    public static InterfaceC12750aj sQPLConfigHandlerProvider;
    public static C1F2 sSamplingConfigHandler;
    public static InterfaceC12750aj sTigonServiceHolderProvider;
    public static C4ZA sUploadCallback;
    public static C58323T9s sUploadScheduler;
    public static C4Vv sUploader;

    static {
        C20050pB.loadLibrary("ffqplbridge");
    }

    public static AbstractC30253EFc A00(InterfaceC36430HSk interfaceC36430HSk, ByteBuffer byteBuffer) {
        byte[] bArrArray;
        ByteBuffer byteBuffer2 = AbstractC92334Tk.A00;
        if (byteBuffer == null) {
            bArrArray = AbstractC92334Tk.A01;
        } else if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0 && byteBuffer.position() == 0 && byteBuffer.limit() == byteBuffer.capacity()) {
            bArrArray = byteBuffer.array();
        } else {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            bArrArray = new byte[byteBufferDuplicate.remaining()];
            byteBufferDuplicate.get(bArrArray);
        }
        return AbstractC33482FqL.A00(interfaceC36430HSk, bArrArray);
    }

    public static void doUpload(ByteBuffer byteBuffer, boolean z) throws Throwable {
        IOException iOException;
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        C4Vv c4Vv = sUploader;
        C4ZA c4za = sUploadCallback;
        C24750yX.A0G(c4za, 1);
        if (z) {
            throw AnonymousClass001.A0T("HC upload is not supported");
        }
        C863740i c863740i = new C863740i();
        try {
            C1UK c1uk = (C1UK) C273418w.A0D(c4Vv.A00);
            String str = c4Vv.A01;
            C4WU c4wu = new C4WU();
            c4wu.A01 = str;
            c4wu.A00 = c4za;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            try {
                c1uk.A04(CallerContext.A09(C4Vv.class, C18M.A00(139)), c4wu, c863740i, bArr);
            } catch (IOException e) {
                throw e;
            } catch (CancellationException e2) {
                e = e2;
                iOException = new IOException();
                iOException.initCause(e);
                throw iOException;
            } catch (Exception e3) {
                e = e3;
                Throwables.throwIfUnchecked(e);
                iOException = new IOException();
                iOException.initCause(e);
                throw iOException;
            }
        } catch (Exception unused) {
            c4za.C4q();
        }
    }

    public static byte[] getQPLConfigDirectives(ByteBuffer byteBuffer) {
        Checksum checksum;
        AbstractC30253EFc abstractC30253EFcA00 = A00(new C58952lF(), byteBuffer);
        C70713Nd c70713Nd = (C70713Nd) sQPLConfigHandlerProvider.get();
        HyperThriftBase hyperThriftBaseA00 = sHyperThrift.A00(abstractC30253EFcA00, "com.facebook.logginginfra.falco.PrincipalSubject");
        Object[] objArr = new Object[3];
        objArr[0] = hyperThriftBaseA00;
        objArr[1] = "v1";
        Identity identity = (Identity) hyperThriftBaseA00.A00(3);
        C91764Qe c91764Qe = (C91764Qe) c70713Nd.A01.get();
        if (identity != null && c91764Qe != null) {
            C4VL c4vl = (C4VL) c91764Qe.A07.get();
            if (c4vl == null || !C91764Qe.A00(identity, c4vl.A01)) {
                try {
                    try {
                        C4VL c4vlA00 = C4VL.A00(c91764Qe.A01, identity, (C1J3) c91764Qe.A08.get(), c91764Qe.A05, null);
                        if (c4vlA00 != null) {
                            checksum = c4vlA00.A00;
                        }
                    } catch (IOException e) {
                        C18960nH.A0I("QPLConfig", "failed to load config", e);
                    }
                } catch (Exception e2) {
                    C0NH c0nh = (C0NH) c91764Qe.A09.get();
                    if (c0nh != null) {
                        c0nh.softReport("QPLConfig", "Failed to load config", e2);
                    }
                }
            } else {
                checksum = c4vl.A00;
            }
            if (checksum != null) {
                objArr[2] = checksum;
            }
        }
        Object[] objArrA00 = HyperThriftBase.Builder.A00(objArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C58952lF c58952lF = new C58952lF();
        C58972lH c58972lH = new C58972lH();
        c58972lH.A00 = null;
        c58972lH.A01 = byteArrayOutputStream;
        AbstractC30253EFc abstractC30253EFcB82 = c58952lF.B82(c58972lH);
        C51280OpE c51280OpE = sHyperThrift.A00;
        TRm tRm = new TRm();
        tRm.A00 = c51280OpE;
        tRm.A01 = abstractC30253EFcB82;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SystraceMessage.A00(SystraceMessage.A00, "HyperThriftWriter.write", 4L).A01("com.facebook.logginginfra.falco.GetQPLConfigDirective", "type");
        try {
            C56344S1w c56344S1wA00 = tRm.A00.A00("com.facebook.logginginfra.falco.GetQPLConfigDirective");
            AbstractC30253EFc abstractC30253EFc = tRm.A01;
            abstractC30253EFc.A0r();
            C56345S1y[] c56345S1yArr = c56344S1wA00.A02;
            int length = c56345S1yArr.length;
            for (int i = 0; i < length; i++) {
                C56345S1y c56345S1y = c56345S1yArr[i];
                Object obj = objArrA00[i];
                if (obj != null && obj != HyperThriftBase.A02) {
                    TRm.A01(tRm, c56345S1y, obj);
                }
            }
            abstractC30253EFc.A0q();
            abstractC30253EFc.A0s();
            AbstractC56339S1j.A00();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            AbstractC56339S1j.A00();
            throw th;
        }
    }

    public static synchronized void init(C51281OpF c51281OpF, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, C1F2 c1f2, C4Vv c4Vv, C58323T9s c58323T9s, C4ZA c4za) {
        if (!sIsInitialized) {
            sHyperThrift = c51281OpF;
            sQPLConfigHandlerProvider = interfaceC12750aj;
            sTigonServiceHolderProvider = interfaceC12750aj2;
            sSamplingConfigHandler = c1f2;
            sUploader = c4Vv;
            sUploadScheduler = c58323T9s;
            sUploadCallback = c4za;
            initNative();
            sIsInitialized = true;
        }
    }

    public static native void initNative();

    public static TigonServiceHolder initializeTigonServiceForOneFabric() {
        return (TigonServiceHolder) sTigonServiceHolderProvider.get();
    }

    public static native void onUploadComplete(boolean z, InputStream inputStream, boolean z2);

    public static void scheduleUpload(long j) {
        S30 s30 = sUploadScheduler.A00.A00;
        if (s30 == null) {
            C24750yX.A0O("eventQueue");
            throw C0RU.createAndThrow();
        }
        s30.A01(j);
    }

    public static void setEventConfigs(String str, ByteBuffer[] byteBufferArr) {
        Number number;
        HashMap mapA0w = AnonymousClass001.A0w();
        for (ByteBuffer byteBuffer : byteBufferArr) {
            HyperThriftBase hyperThriftBaseA00 = sHyperThrift.A00(A00(new C58952lF(), byteBuffer), "com.facebook.logginginfra.falco.PigeonEventSamplingConfig");
            HyperThriftBase hyperThriftBaseA09 = AbstractC76803hP.A09(hyperThriftBaseA00, 0);
            String strA00 = hyperThriftBaseA09 != null ? hyperThriftBaseA09.A00(0) : "";
            HyperThriftBase hyperThriftBaseA092 = AbstractC76803hP.A09(hyperThriftBaseA00, 1);
            AnonymousClass001.A1E(strA00, mapA0w, (hyperThriftBaseA092 == null || (number = (Number) hyperThriftBaseA092.A00(1)) == null) ? 1 : number.intValue());
        }
        C1F2 c1f2 = sSamplingConfigHandler;
        if (c1f2 != null) {
            C24750yX.A0G(str, 0);
            C06F c06fAQD = c1f2.A05.AQD();
            c06fAQD.A06();
            Iterator it = mapA0w.keySet().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                Number number2 = (Number) mapA0w.get(strA0h);
                if (number2 != null) {
                    c06fAQD.A08(strA0h, number2.intValue());
                }
            }
            c06fAQD.A0A(AbstractC56222fA.A0L.A01(), str);
            c06fAQD.A0D();
        }
    }

    public static void setQPLConfigDirectives(ByteBuffer byteBuffer) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        C4VL c4vlA02;
        boolean z;
        AbstractC30253EFc abstractC30253EFcA00 = A00(new C58952lF(), byteBuffer);
        C70713Nd c70713Nd = (C70713Nd) sQPLConfigHandlerProvider.get();
        SetQPLConfigDirective setQPLConfigDirective = (SetQPLConfigDirective) sHyperThrift.A00(abstractC30253EFcA00, "com.facebook.logginginfra.falco.SetQPLConfigDirective");
        Object objA00 = setQPLConfigDirective.A00(3);
        if (objA00 != null) {
            InterfaceC12750aj interfaceC12750aj = c70713Nd.A01;
            C4VL c4vl = (C4VL) ((C91764Qe) interfaceC12750aj.get()).A07.get();
            Checksum checksum = c4vl == null ? null : c4vl.A00;
            if ((checksum == null || !checksum.equals(objA00)) && (c4vlA02 = c70713Nd.A00.A02(setQPLConfigDirective)) != null) {
                C91764Qe c91764Qe = (C91764Qe) interfaceC12750aj.get();
                if (C91764Qe.A00(c91764Qe.A04.A00(), c4vlA02.A01)) {
                    c91764Qe.A07.set(c4vlA02);
                    try {
                        if (c91764Qe.A07.get() != null) {
                            synchronized (c91764Qe) {
                            }
                        }
                    } catch (Exception e) {
                        ((C0NH) c91764Qe.A09.get()).softReport("QPLConfig", "Failed to transit to mature stage", e);
                    }
                }
                AwakeTimeSinceBootClock awakeTimeSinceBootClock = c91764Qe.A00;
                long jNowNanos = awakeTimeSinceBootClock.nowNanos();
                C1J3 c1j3 = (C1J3) c91764Qe.A08.get();
                C51281OpF c51281OpF = c91764Qe.A01;
                try {
                    ObjectOutputStream objectOutputStreamA01 = c1j3.A01(C4VL.A01(c4vlA02.A01));
                    try {
                        objectOutputStreamA01.writeInt(1);
                        C72283Tu c72283Tu = new C72283Tu();
                        C58972lH c58972lH = new C58972lH();
                        c58972lH.A00 = null;
                        c58972lH.A01 = objectOutputStreamA01;
                        AbstractC30253EFc abstractC30253EFcB82 = c72283Tu.B82(c58972lH);
                        C51280OpE c51280OpE = c51281OpF.A00;
                        TRm tRm = new TRm();
                        tRm.A00 = c51280OpE;
                        tRm.A01 = abstractC30253EFcB82;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        TRm.A00(setQPLConfigDirective, tRm, "com.facebook.logginginfra.falco.SetQPLConfigDirective");
                        objectOutputStreamA01.close();
                        z = true;
                    } finally {
                    }
                } catch (IOException e2) {
                    C18960nH.A0I("QPLConfig", C18M.A00(1276), e2);
                    z = false;
                }
                long jNowNanos2 = awakeTimeSinceBootClock.nowNanos() - jNowNanos;
                C4D9 c4d9 = c91764Qe.A0I;
                InterfaceC76473fO interfaceC76473fO = c4vlA02.A04.A00;
                int size = interfaceC76473fO != null ? 0 + interfaceC76473fO.size() : 0;
                InterfaceC93404Za interfaceC93404Za = c4vlA02.A03.A00;
                int size2 = size + (interfaceC93404Za != null ? 0 + interfaceC93404Za.size() : 0);
                if (c4d9 != null) {
                    c4d9.AHQ(jNowNanos2, size2, z);
                }
                InterfaceC88944Cu interfaceC88944Cu = c91764Qe.A0J;
                if (interfaceC88944Cu != null) {
                    interfaceC88944Cu.Bwx();
                }
                if (!z) {
                    jNowNanos2 = -jNowNanos2;
                }
                c91764Qe.A0H = jNowNanos2;
                c91764Qe.A0F = size2;
            }
        }
    }
}

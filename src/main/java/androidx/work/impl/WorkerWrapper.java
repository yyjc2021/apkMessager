package androidx.work.impl;

import android.content.Context;
import android.util.Log;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import androidx.work.OverwritingInputMerger;
import androidx.work.WorkerParameters;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import p000X.AbstractC102594qe;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11850Vz;
import p000X.AbstractC12100Xa;
import p000X.AbstractC12320Yq;
import p000X.AbstractC156557Vp;
import p000X.AbstractC16250gj;
import p000X.AbstractC42681u7;
import p000X.AbstractC44838L7w;
import p000X.AbstractC63382tr;
import p000X.AbstractC88744Br;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0LZ;
import p000X.C0RU;
import p000X.C101804pE;
import p000X.C101824pG;
import p000X.C101854pJ;
import p000X.C101864pK;
import p000X.C101944pS;
import p000X.C102044pc;
import p000X.C102894rF;
import p000X.C111415Kj;
import p000X.C186458q2;
import p000X.C186498q8;
import p000X.C187798sa;
import p000X.C24750yX;
import p000X.C2tq;
import p000X.C44859L8v;
import p000X.C45051LMe;
import p000X.C45053LMq;
import p000X.C5KP;
import p000X.C5KS;
import p000X.C5KX;
import p000X.C5KY;
import p000X.C5Ka;
import p000X.C79B;
import p000X.C79G;
import p000X.CallableC44824L7g;
import p000X.EnumC101844pI;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC102504qV;
import p000X.InterfaceC102514qW;
import p000X.InterfaceC161307gu;
import p000X.InterfaceC161327gw;
import p000X.InterfaceC161337gx;
import p000X.InterfaceC50426OSe;
import p000X.InterfaceC880948m;
import p000X.L7X;
import p000X.L7d;
import p000X.L7v;
import p000X.MWH;

/* loaded from: classes4.dex */
public final class WorkerWrapper {
    public final Context A00;
    public final C101944pS A01;
    public final WorkDatabase A02;
    public final InterfaceC102514qW A03;
    public final C101824pG A04;
    public final InterfaceC102504qV A05;
    public final InterfaceC161337gx A06;
    public final String A07;
    public final C2tq A08 = new C2tq(null);
    public final InterfaceC161307gu A09;
    public final C5KP A0A;
    public final InterfaceC161327gw A0B;
    public final String A0C;
    public final List A0D;

    public WorkerWrapper(Context context, C101944pS c101944pS, C5KP c5kp, WorkDatabase workDatabase, InterfaceC161327gw interfaceC161327gw, C101824pG c101824pG, InterfaceC161337gx interfaceC161337gx, List list) {
        this.A04 = c101824pG;
        this.A00 = context;
        this.A07 = c101824pG.A0N;
        this.A0A = c5kp;
        this.A06 = interfaceC161337gx;
        this.A01 = c101944pS;
        this.A09 = c101944pS.A01;
        this.A0B = interfaceC161327gw;
        this.A02 = workDatabase;
        this.A05 = workDatabase.A0M();
        this.A03 = workDatabase.A0H();
        this.A0D = list;
        this.A0C = AbstractC10760Rg.A12("Work [ id=", this.A07, ", tags={ ", AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", list, null, -1), " } ]");
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x01de A[Catch: CancellationException -> 0x01f0, all -> 0x0206, TryCatch #0 {CancellationException -> 0x01f0, blocks: (B:135:0x01d7, B:136:0x01da, B:138:0x01de, B:139:0x01e7, B:140:0x01e8, B:132:0x01be), top: B:154:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01e8 A[Catch: CancellationException -> 0x01f0, all -> 0x0206, TryCatch #0 {CancellationException -> 0x01f0, blocks: (B:135:0x01d7, B:136:0x01da, B:138:0x01de, B:139:0x01e7, B:140:0x01e8, B:132:0x01be), top: B:154:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(WorkerWrapper workerWrapper, InterfaceC09350Kg interfaceC09350Kg) {
        C186458q2 c186458q2;
        OverwritingInputMerger overwritingInputMerger;
        C101854pJ c101854pJA00;
        Object objNewInstance;
        MWH mwh;
        WorkerWrapper workerWrapper2 = workerWrapper;
        if (C186458q2.A00(3, interfaceC09350Kg)) {
            c186458q2 = (C186458q2) interfaceC09350Kg;
            int i = c186458q2.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186458q2.A00 = i - Integer.MIN_VALUE;
            } else {
                c186458q2 = new C186458q2(workerWrapper2, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c186458q2.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c186458q2.A00;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                workerWrapper2 = (WorkerWrapper) c186458q2.A01;
                try {
                    C0AX.A01(objA00);
                    mwh = (MWH) objA00;
                    if (mwh == null) {
                        return new C111415Kj(mwh);
                    }
                    C24750yX.A0L(mwh, "CHECK_CAST");
                    throw C0RU.createAndThrow();
                } catch (Throwable th) {
                    th = th;
                    String str = AbstractC88744Br.A00;
                    C101804pE.A01();
                    Log.e(str, AbstractC10760Rg.A0Z(workerWrapper2.A0C, " failed because it threw an exception/error"), th);
                    return new C45053LMq(null, null, 1);
                }
            }
            C0AX.A01(objA00);
            C101944pS c101944pS = workerWrapper2.A01;
            boolean zA04 = AbstractC12320Yq.A04();
            C101824pG c101824pG = workerWrapper2.A04;
            String str2 = c101824pG.A0I;
            if (zA04 && str2 != null) {
                AbstractC12320Yq.A02(str2, c101824pG.hashCode());
            }
            WorkDatabase workDatabase = workerWrapper2.A02;
            Boolean bool = (Boolean) workDatabase.A05(new CallableC44824L7g(workerWrapper2, 1));
            if (bool == null) {
                C24750yX.A0L(bool, "CHECK_CAST");
                throw C0RU.createAndThrow();
            }
            if (!bool.booleanValue()) {
                if (c101824pG.A06 != 0) {
                    c101854pJA00 = c101824pG.A0C;
                } else {
                    String str3 = c101824pG.A0H;
                    C24750yX.A0G(str3, 0);
                    try {
                        objNewInstance = Class.forName(str3).getDeclaredConstructor(null).newInstance(null);
                    } catch (Exception e) {
                        C101804pE.A01();
                        Log.e(AbstractC156557Vp.A00, AbstractC10760Rg.A0Z("Trouble instantiating ", str3), e);
                        overwritingInputMerger = null;
                    }
                    if (objNewInstance == null) {
                        C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                        throw C0RU.createAndThrow();
                    }
                    overwritingInputMerger = (OverwritingInputMerger) objNewInstance;
                    if (overwritingInputMerger == null) {
                        String str4 = AbstractC88744Br.A00;
                        C101804pE.A01();
                        Log.e(str4, AbstractC10760Rg.A0Z("Could not create Input Merger ", c101824pG.A0H));
                    } else {
                        List listSingletonList = Collections.singletonList(c101824pG.A0C);
                        C24750yX.A0C(listSingletonList);
                        ArrayList arrayListA0e = AbstractC12100Xa.A0e((Iterable) DBUtil__DBUtil_androidKt.A02(((C102894rF) workerWrapper2.A05).A02, new L7X(workerWrapper2.A07, 8), true, false), listSingletonList);
                        C101864pK c101864pK = new C101864pK();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Iterator it = arrayListA0e.iterator();
                        while (it.hasNext()) {
                            Map mapUnmodifiableMap = Collections.unmodifiableMap(((C101854pJ) it.next()).A00);
                            C24750yX.A0C(mapUnmodifiableMap);
                            linkedHashMap.putAll(mapUnmodifiableMap);
                        }
                        c101864pK.A01(linkedHashMap);
                        c101854pJA00 = c101864pK.A00();
                    }
                }
                UUID uuidFromString = UUID.fromString(workerWrapper2.A07);
                List list = workerWrapper2.A0D;
                C5KP c5kp = workerWrapper2.A0A;
                int i3 = c101824pG.A02;
                int i4 = c101824pG.A0L;
                Executor executor = c101944pS.A07;
                InterfaceC09530Lf interfaceC09530Lf = c101944pS.A09;
                InterfaceC161337gx interfaceC161337gx = workerWrapper2.A06;
                L7v l7v = c101944pS.A05;
                C5KX c5kx = new C5KX(workDatabase, interfaceC161337gx);
                C5KY c5ky = new C5KY(workDatabase, workerWrapper2.A0B, interfaceC161337gx);
                WorkerParameters workerParameters = new WorkerParameters();
                workerParameters.A09 = uuidFromString;
                workerParameters.A02 = c101854pJA00;
                workerParameters.A08 = new HashSet(list);
                workerParameters.A06 = c5kp;
                workerParameters.A01 = i3;
                workerParameters.A00 = i4;
                workerParameters.A0A = executor;
                workerParameters.A0B = interfaceC09530Lf;
                workerParameters.A07 = interfaceC161337gx;
                workerParameters.A05 = l7v;
                workerParameters.A04 = c5kx;
                workerParameters.A03 = c5ky;
                try {
                    AbstractC44838L7w abstractC44838L7wA01 = l7v.A01(workerWrapper2.A00, workerParameters, c101824pG.A0J);
                    abstractC44838L7wA01.setUsed();
                    C0LZ c0lz = c186458q2.getContext().get(InterfaceC880948m.A00);
                    C24750yX.A0F(c0lz);
                    InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c0lz;
                    interfaceC880948m.BUu(new C5Ka(abstractC44838L7wA01, workerWrapper2, str2, zA04));
                    Object objA05 = workDatabase.A05(new CallableC44824L7g(workerWrapper2, 2));
                    C24750yX.A0C(objA05);
                    if (((Boolean) objA05).booleanValue() && !interfaceC880948m.isCancelled()) {
                        InterfaceC50426OSe interfaceC50426OSe = workerParameters.A03;
                        C24750yX.A0C(interfaceC50426OSe);
                        Executor executor2 = ((C102044pc) interfaceC161337gx).A02;
                        C24750yX.A0C(executor2);
                        AbstractC63382tr abstractC63382trA00 = AbstractC102594qe.A00(executor2);
                        try {
                            C186498q8 c186498q8 = new C186498q8(workerWrapper2, abstractC44838L7wA01, interfaceC50426OSe, (InterfaceC09350Kg) null, 1);
                            c186458q2.A01 = workerWrapper2;
                            c186458q2.A02 = workerParameters;
                            c186458q2.A00 = 1;
                            objA00 = AbstractC42681u7.A00(c186458q2, abstractC63382trA00, c186498q8);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            mwh = (MWH) objA00;
                            if (mwh == null) {
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            String str5 = AbstractC88744Br.A00;
                            C101804pE.A01();
                            Log.e(str5, AbstractC10760Rg.A0Z(workerWrapper2.A0C, " failed because it threw an exception/error"), th);
                            return new C45053LMq(null, null, 1);
                        }
                    }
                } catch (Throwable unused) {
                    String str6 = AbstractC88744Br.A00;
                    C101804pE.A01();
                    Log.e(str6, AbstractC10760Rg.A0Z("Could not create Worker ", c101824pG.A0J));
                }
            }
            return new C187798sa(-256);
            return new C45053LMq(null, null, 1);
        } catch (CancellationException e2) {
            C101804pE.A01();
            throw e2;
        }
    }

    public static final boolean A01(WorkerWrapper workerWrapper, int i) {
        InterfaceC102504qV interfaceC102504qV = workerWrapper.A05;
        EnumC101844pI enumC101844pI = EnumC101844pI.ENQUEUED;
        String str = workerWrapper.A07;
        interfaceC102504qV.D4t(enumC101844pI, str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C79B c79b = ((C102894rF) interfaceC102504qV).A02;
        DBUtil__DBUtil_androidKt.A02(c79b, new C44859L8v(jCurrentTimeMillis, str), false, true);
        DBUtil__DBUtil_androidKt.A02(c79b, new L7d(workerWrapper.A04.A00, str, 2), false, true);
        interfaceC102504qV.BiW(str, -1L);
        interfaceC102504qV.D4v(str, i);
        return true;
    }

    public final boolean A02(MWH mwh) {
        C24750yX.A0G(mwh, 0);
        String str = this.A07;
        ArrayList arrayListA1E = AbstractC16250gj.A1E(str);
        while (!arrayListA1E.isEmpty()) {
            String str2 = (String) AbstractC11850Vz.A03(arrayListA1E);
            InterfaceC102504qV interfaceC102504qV = this.A05;
            if (interfaceC102504qV.BFL(str2) != EnumC101844pI.CANCELLED) {
                interfaceC102504qV.D4t(EnumC101844pI.FAILED, str2);
            }
            arrayListA1E.addAll((Collection) DBUtil__DBUtil_androidKt.A02(((C5KS) this.A03).A01, new L7X(str2, 0), true, false));
        }
        C101854pJ c101854pJ = ((C45051LMe) mwh).A00;
        C24750yX.A0C(c101854pJ);
        InterfaceC102504qV interfaceC102504qV2 = this.A05;
        int i = this.A04.A00;
        C79B c79b = ((C102894rF) interfaceC102504qV2).A02;
        DBUtil__DBUtil_androidKt.A02(c79b, new L7d(i, str, 2), false, true);
        DBUtil__DBUtil_androidKt.A02(c79b, new C79G(str, c101854pJ, 0), false, true);
        return false;
    }
}

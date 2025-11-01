package p000X;

import androidx.compose.runtime.snapshots.Snapshot;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TRY {
    public static Boolean A00;
    public static final S4M A01 = S4J.A00(new C59815Ty7(4));

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[Catch: RejectedExecutionException -> 0x0085, TryCatch #0 {RejectedExecutionException -> 0x0085, blocks: (B:8:0x0038, B:13:0x0044, B:15:0x0059, B:20:0x0064, B:22:0x0074, B:25:0x0080, B:24:0x0078, B:17:0x005f, B:10:0x003e), top: B:31:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, final C59557TsM c59557TsM, final TNE tne, final U6H u6h, final List list, int i) {
        C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
        Executor executor = (Executor) TUZ.A04(c11000Sk, A01);
        if (executor == null || !A01(c59557TsM.length())) {
            interfaceC10960Sg.DCf(-517807721);
            C11000Sk.A0p(c11000Sk, false);
            return;
        }
        interfaceC10960Sg.DCf(-518708178);
        final EnumC56738STv enumC56738STv = (EnumC56738STv) TUZ.A04(c11000Sk, TRj.A05);
        final InterfaceC60178UCi interfaceC60178UCi = (InterfaceC60178UCi) TUZ.A04(c11000Sk, TRj.A00);
        if (((i & 112) ^ 48) > 32) {
            try {
                if (!interfaceC10960Sg.AEg(tne)) {
                    boolean z = (i & 48) == 32;
                    boolean zA1S = AbstractC56225RyY.A1S(interfaceC10960Sg, u6h, AbstractC56225RyY.A1S(interfaceC10960Sg, list, z, interfaceC10960Sg.AEe(enumC56738STv.ordinal())) | ((((i & 14) ^ 6) > 4 && interfaceC10960Sg.AEg(c59557TsM)) || (i & 6) == 4), interfaceC10960Sg.AEg(interfaceC60178UCi));
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zA1S || objA0G == C10950Sf.A00) {
                        objA0G = new Runnable() { // from class: X.TwT
                            public static final String __redex_internal_original_name = "BasicText_androidKt$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                TNE tne2 = tne;
                                EnumC56738STv enumC56738STv2 = enumC56738STv;
                                List list2 = list;
                                C59557TsM c59557TsM2 = c59557TsM;
                                InterfaceC60178UCi interfaceC60178UCi2 = interfaceC60178UCi;
                                U6H u6h2 = u6h;
                                C0T6.A01("BackgroundTextMeasurement", 62444291);
                                try {
                                    S5M s5mA00 = TUt.A00(null, null);
                                    try {
                                        C58531TMa c58531TMa = TWG.A05;
                                        Snapshot snapshotA00 = C58531TMa.A00(c58531TMa, s5mA00);
                                        try {
                                            TNE tneA00 = AbstractC57421Smz.A00(tne2, enumC56738STv2);
                                            if (list2 == null) {
                                                list2 = C17700kr.A00;
                                            }
                                            new C58744Tbv(c59557TsM2, tneA00, u6h2, interfaceC60178UCi2, list2).Ay1();
                                            SZ4 sz4A0M = s5mA00.A0M();
                                            if (sz4A0M instanceof S5O) {
                                                s5mA00.A0A();
                                                C0T6.A00(1769508448);
                                                return;
                                            }
                                            Snapshot snapshot = ((S5N) sz4A0M).A00;
                                            snapshot.A0A();
                                            C56845SYi c56845SYi = new C56845SYi();
                                            c56845SYi.snapshot = snapshot;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            throw c56845SYi;
                                        } finally {
                                            c58531TMa.A02(snapshotA00);
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            throw th;
                                        } catch (Throwable th2) {
                                            s5mA00.A0A();
                                        }
                                    }
                                } catch (Throwable th3) {
                                    C0T6.A00(-1205320705);
                                    throw th3;
                                }
                            }
                        };
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    executor.execute((Runnable) objA0G);
                }
            } catch (RejectedExecutionException unused) {
            }
        }
        C11000Sk.A0p(c11000Sk, false);
    }

    public static final boolean A01(int i) {
        if (i < 8 || i >= 1000) {
            return false;
        }
        Boolean boolValueOf = A00;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(C18O.A1U(Runtime.getRuntime().availableProcessors(), 4));
            A00 = boolValueOf;
        }
        C24750yX.A0F(boolValueOf);
        return boolValueOf.booleanValue();
    }
}

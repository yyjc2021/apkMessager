package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.Engine;
import com.meta.wearable.comms.calling.hera.engine.base.EngineEnhancer;
import com.meta.wearable.comms.calling.hera.engine.base.ModuleInterface;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* renamed from: X.HYs */
/* loaded from: classes8.dex */
public final class C36565HYs {
    public static final C48M A04 = new C42911uX();
    public boolean A00;
    public final C51179Olz A03;
    public final C48M A02 = new C42911uX();
    public final List A01 = AnonymousClass001.A0t();

    public C36565HYs(C51179Olz c51179Olz) {
        this.A03 = c51179Olz;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A00(InterfaceC09350Kg interfaceC09350Kg, InterfaceC44568Kyo interfaceC44568Kyo, C36565HYs c36565HYs) {
        C43304Kcm c43304Kcm;
        C48M c48m;
        EngineEnhancer nativeEnhancer;
        ModuleInterface nativeModule;
        if (C43304Kcm.A00(3, interfaceC09350Kg)) {
            c43304Kcm = (C43304Kcm) interfaceC09350Kg;
            int i = c43304Kcm.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43304Kcm.A00 = i - Integer.MIN_VALUE;
            } else {
                c43304Kcm = new C43304Kcm(c36565HYs, interfaceC09350Kg, 3);
            }
        }
        Object obj = c43304Kcm.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c43304Kcm.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                c48m = A04;
                c43304Kcm.A01 = c36565HYs;
                c43304Kcm.A02 = interfaceC44568Kyo;
                c43304Kcm.A03 = c48m;
                c43304Kcm.A00 = 1;
                if (c48m.Bej(c43304Kcm) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    interfaceC44568Kyo = (InterfaceC44568Kyo) c43304Kcm.A02;
                    c36565HYs = (C36565HYs) c43304Kcm.A01;
                    C0AX.A01(obj);
                    nativeEnhancer = interfaceC44568Kyo.getNativeEnhancer();
                    if (nativeEnhancer != null) {
                        c36565HYs.A03.A00().attachEnhancer(nativeEnhancer);
                    }
                    nativeModule = interfaceC44568Kyo.getNativeModule();
                    if (nativeModule != null) {
                        c36565HYs.A03.A00().registerModule(nativeModule);
                    }
                    c36565HYs.A01.add(interfaceC44568Kyo);
                    return interfaceC44568Kyo;
                }
                c48m = (C48M) c43304Kcm.A03;
                interfaceC44568Kyo = (InterfaceC44568Kyo) c43304Kcm.A02;
                c36565HYs = (C36565HYs) c43304Kcm.A01;
                C0AX.A01(obj);
            }
            interfaceC44568Kyo.loadNativeLibraries();
            c48m.DGa(null);
            c43304Kcm.A01 = c36565HYs;
            c43304Kcm.A02 = interfaceC44568Kyo;
            c43304Kcm.A03 = null;
            c43304Kcm.A00 = 2;
            if (interfaceC44568Kyo.load(c43304Kcm) == c0ay) {
                return c0ay;
            }
            nativeEnhancer = interfaceC44568Kyo.getNativeEnhancer();
            if (nativeEnhancer != null) {
            }
            nativeModule = interfaceC44568Kyo.getNativeModule();
            if (nativeModule != null) {
            }
            c36565HYs.A01.add(interfaceC44568Kyo);
            return interfaceC44568Kyo;
        } catch (Throwable th) {
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0096 A[Catch: all -> 0x00b5, LOOP:0: B:105:0x0090->B:88:0x0096, LOOP_END, TryCatch #1 {all -> 0x00b5, blocks: (B:86:0x0090, B:88:0x0096, B:89:0x00a2), top: B:105:0x0090 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C43304Kcm c43304Kcm;
        C48M c48m;
        C36565HYs c36565HYs;
        Iterator it;
        if (C43304Kcm.A00(4, interfaceC09350Kg)) {
            c43304Kcm = (C43304Kcm) interfaceC09350Kg;
            int i = c43304Kcm.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43304Kcm.A00 = i - Integer.MIN_VALUE;
            } else {
                c43304Kcm = new C43304Kcm(this, interfaceC09350Kg, 4);
            }
        }
        Object obj = c43304Kcm.A04;
        C0AY c0ay = C0AY.A02;
        int i2 = c43304Kcm.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                c48m = this.A02;
                c43304Kcm.A01 = this;
                c43304Kcm.A02 = c48m;
                c43304Kcm.A00 = 1;
                if (c48m.Bej(c43304Kcm) == c0ay) {
                    return c0ay;
                }
                c36565HYs = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw AnonymousClass001.A0N();
                        }
                        c48m = (C48M) c43304Kcm.A02;
                        c36565HYs = (C36565HYs) c43304Kcm.A01;
                        try {
                            C0AX.A01(obj);
                            c36565HYs.A00 = false;
                            C0Es c0Es = C0Es.A00;
                            c48m.DGa(null);
                            return c0Es;
                        } catch (Throwable th) {
                            th = th;
                            c48m.DGa(null);
                            throw th;
                        }
                    }
                    it = (Iterator) c43304Kcm.A03;
                    c48m = (C48M) c43304Kcm.A02;
                    c36565HYs = (C36565HYs) c43304Kcm.A01;
                    try {
                        C0AX.A01(obj);
                        while (it.hasNext()) {
                            try {
                                it.next();
                                c43304Kcm.A01 = c36565HYs;
                                c43304Kcm.A02 = c48m;
                                c43304Kcm.A03 = it;
                                c43304Kcm.A00 = 2;
                            } catch (Throwable th2) {
                                th = th2;
                                c48m.DGa(null);
                                throw th;
                            }
                        }
                        c43304Kcm.A01 = c36565HYs;
                        c43304Kcm.A02 = c48m;
                        c43304Kcm.A03 = null;
                        c43304Kcm.A00 = 3;
                        c36565HYs.A00 = false;
                        C0Es c0Es2 = C0Es.A00;
                        c48m.DGa(null);
                        return c0Es2;
                    } catch (Throwable th3) {
                        th = th3;
                        c48m.DGa(null);
                        throw th;
                    }
                }
                c48m = (C48M) c43304Kcm.A02;
                c36565HYs = (C36565HYs) c43304Kcm.A01;
                C0AX.A01(obj);
            }
            if (!c36565HYs.A00) {
                C0Es c0Es3 = C0Es.A00;
                c48m.DGa(null);
                return c0Es3;
            }
            c36565HYs.A03.A00().reset();
            List list = c36565HYs.A01;
            C24750yX.A0G(list, 0);
            it = new C22090sl(list).iterator();
            while (it.hasNext()) {
            }
            c43304Kcm.A01 = c36565HYs;
            c43304Kcm.A02 = c48m;
            c43304Kcm.A03 = null;
            c43304Kcm.A00 = 3;
            c36565HYs.A00 = false;
            C0Es c0Es22 = C0Es.A00;
            c48m.DGa(null);
            return c0Es22;
        } catch (Throwable th4) {
            th = th4;
            c48m.DGa(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c7 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg, Function3 function3) throws Throwable {
        C29008Dky c29008Dky;
        C48M c48m;
        C36565HYs c36565HYs;
        C48M c48m2;
        C48M c48m3;
        C48M c48m4;
        Engine engineA00;
        C48M c48m5;
        if (C29008Dky.A02(35, interfaceC09350Kg)) {
            c29008Dky = (C29008Dky) interfaceC09350Kg;
            int i = c29008Dky.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c29008Dky.A00 = i2;
                c48m = i2;
            } else {
                c29008Dky = new C29008Dky(this, interfaceC09350Kg, 35);
                c48m = i;
            }
        }
        Object obj = c29008Dky.A05;
        C0AY c0ay = C0AY.A02;
        int i3 = c29008Dky.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(obj);
                C48M c48m6 = this.A02;
                c29008Dky.A01 = this;
                c29008Dky.A02 = function3;
                c29008Dky.A03 = c48m6;
                c29008Dky.A00 = 1;
                if (c48m6.Bej(c29008Dky) == c0ay) {
                    return c0ay;
                }
                c36565HYs = this;
                c48m2 = c48m6;
            } else {
                if (i3 != 1) {
                    if (i3 == 2) {
                        c48m3 = (C48M) c29008Dky.A04;
                        c48m = (C48M) c29008Dky.A03;
                        function3 = (Function3) c29008Dky.A02;
                        c36565HYs = (C36565HYs) c29008Dky.A01;
                        try {
                            C0AX.A01(obj);
                            c48m = c48m;
                            try {
                                C51179Olz c51179Olz = c36565HYs.A03;
                                C20050pB.loadLibrary("callenginebase");
                                c48m3.DGa(null);
                                c29008Dky.A01 = c36565HYs;
                                C29008Dky.A00(function3, c48m, null, c29008Dky, 3);
                                c51179Olz.load(c29008Dky);
                                c48m4 = c48m;
                                engineA00 = c36565HYs.A03.A00();
                                c29008Dky.A01 = c36565HYs;
                                c29008Dky.A02 = c48m4;
                                c29008Dky.A03 = null;
                                c29008Dky.A00 = 4;
                                c48m5 = c48m4;
                                if (function3.invoke(c36565HYs, engineA00, c29008Dky) == c0ay) {
                                }
                                C51179Olz c51179Olz2 = c36565HYs.A03;
                                c51179Olz2.A00().init();
                                HZ8 hz8 = (HZ8) c51179Olz2.A04;
                                hz8.A00.set(true);
                                AbstractC22355AkG.A1W(hz8.A01, true);
                                c36565HYs.A00 = true;
                                return C0Es.A00;
                            } finally {
                                c48m3.DGa(null);
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                    if (i3 != 3) {
                        if (i3 != 4) {
                            throw AnonymousClass001.A0N();
                        }
                        C48M c48m7 = (C48M) c29008Dky.A02;
                        c36565HYs = (C36565HYs) c29008Dky.A01;
                        C0AX.A01(obj);
                        c48m5 = c48m7;
                        C51179Olz c51179Olz22 = c36565HYs.A03;
                        c51179Olz22.A00().init();
                        HZ8 hz82 = (HZ8) c51179Olz22.A04;
                        hz82.A00.set(true);
                        AbstractC22355AkG.A1W(hz82.A01, true);
                        c36565HYs.A00 = true;
                        return C0Es.A00;
                    }
                    C48M c48m8 = (C48M) c29008Dky.A03;
                    function3 = (Function3) c29008Dky.A02;
                    c36565HYs = (C36565HYs) c29008Dky.A01;
                    C0AX.A01(obj);
                    c48m4 = c48m8;
                    engineA00 = c36565HYs.A03.A00();
                    c29008Dky.A01 = c36565HYs;
                    c29008Dky.A02 = c48m4;
                    c29008Dky.A03 = null;
                    c29008Dky.A00 = 4;
                    c48m5 = c48m4;
                    if (function3.invoke(c36565HYs, engineA00, c29008Dky) == c0ay) {
                        return c0ay;
                    }
                    C51179Olz c51179Olz222 = c36565HYs.A03;
                    c51179Olz222.A00().init();
                    HZ8 hz822 = (HZ8) c51179Olz222.A04;
                    hz822.A00.set(true);
                    AbstractC22355AkG.A1W(hz822.A01, true);
                    c36565HYs.A00 = true;
                    return C0Es.A00;
                }
                C48M c48m9 = (C48M) c29008Dky.A03;
                function3 = (Function3) c29008Dky.A02;
                c36565HYs = (C36565HYs) c29008Dky.A01;
                C0AX.A01(obj);
                c48m2 = c48m9;
            }
            if (c36565HYs.A00) {
                return C0Es.A00;
            }
            c48m3 = A04;
            c29008Dky.A01 = c36565HYs;
            C29008Dky.A00(function3, c48m2, c48m3, c29008Dky, 2);
            c48m = c48m2;
            if (c48m3.Bej(c29008Dky) == c0ay) {
                return c0ay;
            }
            C51179Olz c51179Olz3 = c36565HYs.A03;
            C20050pB.loadLibrary("callenginebase");
            c48m3.DGa(null);
            c29008Dky.A01 = c36565HYs;
            C29008Dky.A00(function3, c48m, null, c29008Dky, 3);
            c51179Olz3.load(c29008Dky);
            c48m4 = c48m;
            engineA00 = c36565HYs.A03.A00();
            c29008Dky.A01 = c36565HYs;
            c29008Dky.A02 = c48m4;
            c29008Dky.A03 = null;
            c29008Dky.A00 = 4;
            c48m5 = c48m4;
            if (function3.invoke(c36565HYs, engineA00, c29008Dky) == c0ay) {
            }
            C51179Olz c51179Olz2222 = c36565HYs.A03;
            c51179Olz2222.A00().init();
            HZ8 hz8222 = (HZ8) c51179Olz2222.A04;
            hz8222.A00.set(true);
            AbstractC22355AkG.A1W(hz8222.A01, true);
            c36565HYs.A00 = true;
            return C0Es.A00;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}

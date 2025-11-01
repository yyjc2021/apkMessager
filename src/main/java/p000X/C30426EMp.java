package p000X;

import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.EMp */
/* loaded from: classes7.dex */
public final class C30426EMp {
    public final C30425EMo A00;

    public C30426EMp(C30425EMo c30425EMo) {
        this.A00 = c30425EMo;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0090 A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #2 {all -> 0x00b7, blocks: (B:69:0x0010, B:71:0x0014, B:102:0x0087, B:99:0x007b, B:116:0x00af, B:117:0x00b2, B:103:0x008a, B:105:0x0090, B:107:0x009a, B:113:0x00a4, B:106:0x0098, B:111:0x00a2, B:72:0x001e, B:74:0x0026, B:88:0x0063, B:89:0x0068, B:75:0x002b, B:77:0x0031, B:79:0x0035, B:80:0x003a, B:86:0x005b, B:83:0x0040, B:85:0x0058, B:93:0x0070, B:94:0x0073, B:96:0x0075, B:97:0x0079), top: B:126:0x0010, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b3 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static GGV A00(C30425EMo c30425EMo) {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        C30427EMq c30427EMq = c30425EMo.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c30427EMq.A02;
        c1ye.A05("messaging.aibot.common.intf.AiBotResourceProviderPluginSpec", "getResourceProvider");
        try {
            if (c30427EMq.A00 == null) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A02("messaging.aibot.common.core.AiBotResourceProviderPluginImpl");
                try {
                    try {
                        Boolean boolBZU = c30427EMq.A01.BZU("com.facebook.messaging.aibot.plugins.common.AiBotCommonKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            int i3 = AbstractC32598FQw.A00;
                            if (i3 != i2 || (bool = AbstractC32598FQw.A01) == null) {
                                if (AbstractC32598FQw.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A03("messaging.aibot.common.AiBotCommonKillSwitch");
                                    try {
                                        try {
                                            AbstractC32598FQw.A01 = Boolean.valueOf(AbstractC22359AkK.A0U().A0x());
                                            AbstractC32598FQw.A00 = i2;
                                        } finally {
                                            c1ye.A01();
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                zBooleanValue = AbstractC32598FQw.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        if (zBooleanValue) {
                            c30427EMq.A00 = C1Y5.A02;
                        } else {
                            c30427EMq.A00 = C1Y5.A03;
                        }
                        C18P.A17(c1ye);
                        if (c30427EMq.A00 != C1Y5.A03) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.common.core.AiBotResourceProviderPluginImpl", "getResourceProvider");
                        try {
                            try {
                                GGV ggv = GGV.A00;
                                C18P.A18(c1ye);
                                return ggv;
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e3) {
                        c30427EMq.A00 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (c30427EMq.A00 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0092 A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #3 {all -> 0x00b9, blocks: (B:69:0x0012, B:71:0x0016, B:102:0x0089, B:99:0x007d, B:116:0x00b1, B:117:0x00b4, B:103:0x008c, B:105:0x0092, B:107:0x009c, B:113:0x00a6, B:106:0x009a, B:111:0x00a4, B:72:0x0020, B:74:0x0028, B:88:0x0065, B:89:0x006a, B:75:0x002d, B:77:0x0033, B:79:0x0037, B:80:0x003c, B:86:0x005d, B:83:0x0042, B:85:0x005a, B:93:0x0072, B:94:0x0075, B:96:0x0077, B:97:0x007b), top: B:126:0x0012, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00b5 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public GGV A01() {
        long j;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        C30427EMq c30427EMq = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c30427EMq.A02;
        c1ye.A05("messaging.aibot.common.intf.AiBotResourceProviderPluginSpec", "getResourceProvider");
        try {
            if (c30427EMq.A00 == null) {
                try {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A02("messaging.aibot.common.core.AiBotResourceProviderPluginImpl");
                    try {
                        Boolean boolBZU = c30427EMq.A01.BZU("com.facebook.messaging.aibot.plugins.common.AiBotCommonKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i2 = C1Y5.A00;
                            int i3 = AbstractC32598FQw.A00;
                            if (i3 != i2 || (bool = AbstractC32598FQw.A01) == null) {
                                if (AbstractC32598FQw.A01 == null || i3 != i2) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A03("messaging.aibot.common.AiBotCommonKillSwitch");
                                    try {
                                        try {
                                            AbstractC32598FQw.A01 = Boolean.valueOf(AbstractC22359AkK.A0U().A0x());
                                            AbstractC32598FQw.A00 = i2;
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                        c1ye.A01();
                                    }
                                }
                                zBooleanValue = AbstractC32598FQw.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        if (zBooleanValue) {
                            c30427EMq.A00 = C1Y5.A02;
                        } else {
                            c30427EMq.A00 = C1Y5.A03;
                        }
                        C18P.A17(c1ye);
                        if (c30427EMq.A00 != C1Y5.A03) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.aibot.common.core.AiBotResourceProviderPluginImpl", "getResourceProvider");
                        try {
                            try {
                                GGV ggv = GGV.A00;
                                C18P.A18(c1ye);
                                return ggv;
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e3) {
                        c30427EMq.A00 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (c30427EMq.A00 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}

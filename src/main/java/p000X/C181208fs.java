package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.customthreads.plugins.core.colorscheme.ThemeForcedColorScheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.messaging.threadview.surfaceoptions.model.ColorSchemeConfig;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemePayloadMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181208fs {
    public final C181218ft A00;

    public C181208fs(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadViewSurfaceOptions threadViewSurfaceOptions, CompositeThreadThemeInfo compositeThreadThemeInfo, ThreadThemePayloadMap threadThemePayloadMap, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C181218ft(context, fbUserSession, threadKey, threadViewSurfaceOptions, compositeThreadThemeInfo, threadThemePayloadMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a A[Catch: all -> 0x01e6, TRY_LEAVE, TryCatch #7 {all -> 0x01e6, blocks: (B:3:0x0011, B:5:0x0016, B:42:0x0086, B:44:0x008e, B:39:0x007c, B:127:0x01de, B:128:0x01e1, B:45:0x0094, B:47:0x009a, B:116:0x01be, B:118:0x01c6, B:124:0x01d3, B:57:0x00bd, B:59:0x00c1, B:81:0x0112, B:83:0x011a, B:78:0x0105, B:84:0x0120, B:86:0x0124, B:100:0x0188, B:106:0x0194, B:109:0x019d, B:111:0x01a3, B:113:0x01b5, B:48:0x00a2, B:50:0x00a8, B:52:0x00ac, B:53:0x00b3, B:54:0x00b7, B:55:0x00b8, B:56:0x00bc, B:122:0x01d1, B:112:0x01ab, B:87:0x012c, B:89:0x0132, B:93:0x0164, B:95:0x016c, B:96:0x0171, B:98:0x0179, B:99:0x017e, B:104:0x0192, B:60:0x00cb, B:62:0x00d3, B:70:0x00ee, B:72:0x00f2, B:73:0x00fd, B:63:0x00d8, B:65:0x00e0, B:66:0x00e5, B:75:0x0101, B:76:0x0103, B:6:0x0020, B:8:0x0028, B:24:0x0061, B:26:0x0065, B:28:0x0069, B:29:0x006b, B:23:0x005e, B:9:0x002d, B:11:0x0033, B:13:0x0037, B:14:0x003c, B:20:0x0055, B:17:0x0042, B:19:0x0052, B:33:0x0071, B:34:0x0074, B:36:0x0076, B:37:0x007a), top: B:141:0x0011, inners: #3, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bd A[Catch: all -> 0x01e6, TRY_ENTER, TryCatch #7 {all -> 0x01e6, blocks: (B:3:0x0011, B:5:0x0016, B:42:0x0086, B:44:0x008e, B:39:0x007c, B:127:0x01de, B:128:0x01e1, B:45:0x0094, B:47:0x009a, B:116:0x01be, B:118:0x01c6, B:124:0x01d3, B:57:0x00bd, B:59:0x00c1, B:81:0x0112, B:83:0x011a, B:78:0x0105, B:84:0x0120, B:86:0x0124, B:100:0x0188, B:106:0x0194, B:109:0x019d, B:111:0x01a3, B:113:0x01b5, B:48:0x00a2, B:50:0x00a8, B:52:0x00ac, B:53:0x00b3, B:54:0x00b7, B:55:0x00b8, B:56:0x00bc, B:122:0x01d1, B:112:0x01ab, B:87:0x012c, B:89:0x0132, B:93:0x0164, B:95:0x016c, B:96:0x0171, B:98:0x0179, B:99:0x017e, B:104:0x0192, B:60:0x00cb, B:62:0x00d3, B:70:0x00ee, B:72:0x00f2, B:73:0x00fd, B:63:0x00d8, B:65:0x00e0, B:66:0x00e5, B:75:0x0101, B:76:0x0103, B:6:0x0020, B:8:0x0028, B:24:0x0061, B:26:0x0065, B:28:0x0069, B:29:0x006b, B:23:0x005e, B:9:0x002d, B:11:0x0033, B:13:0x0037, B:14:0x003c, B:20:0x0055, B:17:0x0042, B:19:0x0052, B:33:0x0071, B:34:0x0074, B:36:0x0076, B:37:0x007a), top: B:141:0x0011, inners: #3, #5, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e A[Catch: Exception -> 0x0191, all -> 0x0193, TRY_LEAVE, TryCatch #10 {Exception -> 0x0191, blocks: (B:87:0x012c, B:89:0x0132, B:93:0x0164, B:95:0x016c, B:96:0x0171, B:98:0x0179, B:99:0x017e), top: B:139:0x012c, outer: #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThreadViewColorScheme A00() {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        ThreadViewColorScheme threadViewColorSchemeA00;
        long j2;
        boolean zBooleanValue;
        Object obj3;
        boolean zBooleanValue2;
        Boolean bool;
        ThreadViewSurfaceOptions threadViewSurfaceOptions;
        C181218ft c181218ft = this.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c181218ft.A07;
        c1ye.A05("messaging.threadview.colorscheme.ThreadViewColorSchemeInterfaceSpec", "getThreadViewColorScheme");
        try {
            if (c181218ft.A03 != null) {
                obj = c181218ft.A03;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                return threadViewColorSchemeA00;
            }
            atomicInteger.getAndIncrement();
            c1ye.A02("messaging.threadview.surfaceoptions.colorscheme.ThreadViewSurfaceOptionsColorScheme");
            try {
                try {
                    Boolean boolBZU = c181218ft.A06.BZU("com.facebook.messaging.threadview.plugins.surfaceoptions.ThreadviewSurfaceoptionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue2 = boolBZU.booleanValue();
                    } else {
                        int i2 = C1Y5.A00;
                        int i3 = AbstractC181228fu.A00;
                        if (i3 != i2 || (bool = AbstractC181228fu.A01) == null) {
                            if (AbstractC181228fu.A01 == null || i3 != i2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.surfaceoptions.ThreadviewSurfaceoptionsKillSwitch");
                                try {
                                    try {
                                        AbstractC181228fu.A01 = true;
                                        AbstractC181228fu.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue2 = AbstractC181228fu.A01.booleanValue();
                        } else {
                            zBooleanValue2 = bool.booleanValue();
                        }
                    }
                    c181218ft.A03 = (!zBooleanValue2 || (threadViewSurfaceOptions = c181218ft.A08) == null || threadViewSurfaceOptions.A00 == null) ? C1Y5.A03 : C1Y5.A02;
                    long j3 = c1ye.A00;
                    if (Systrace.A0F(j3)) {
                        C0CT.A00(j3, -1763805368);
                    }
                    obj = c181218ft.A03;
                    obj2 = C1Y5.A03;
                    try {
                        try {
                            if (obj == obj2) {
                                atomicInteger.getAndIncrement();
                                c1ye.A04("messaging.threadview.surfaceoptions.colorscheme.ThreadViewSurfaceOptionsColorScheme", "getThreadViewColorScheme");
                                ThreadViewSurfaceOptions threadViewSurfaceOptions2 = c181218ft.A08;
                                if (threadViewSurfaceOptions2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                ColorSchemeConfig colorSchemeConfig = threadViewSurfaceOptions2.A00;
                                if (colorSchemeConfig == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                threadViewColorSchemeA00 = colorSchemeConfig.A00;
                                C24750yX.A0C(threadViewColorSchemeA00);
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                            } else {
                                if (c181218ft.A02 == null) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A02("messaging.customthreads.core.colorscheme.ThemeForcedColorScheme");
                                    try {
                                        try {
                                            Boolean boolBZU2 = c181218ft.A06.BZU("com.facebook.messaging.customthreads.plugins.core.CustomthreadsCoreKillSwitch");
                                            if (boolBZU2 != null) {
                                                zBooleanValue = boolBZU2.booleanValue();
                                            } else {
                                                int i4 = C1Y5.A00;
                                                Boolean boolA00 = AbstractC182628ie.A00(i4);
                                                zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182628ie.A01(c1ye, atomicInteger, i4);
                                            }
                                            if (!zBooleanValue || c181218ft.A09 == null) {
                                                obj3 = obj2;
                                            } else {
                                                c181218ft.A00 = new ThemeForcedColorScheme(c181218ft.A05);
                                                obj3 = C1Y5.A02;
                                            }
                                            c181218ft.A02 = obj3;
                                            long j4 = c1ye.A00;
                                            if (Systrace.A0F(j4)) {
                                                C0CT.A00(j4, -1763805368);
                                            }
                                        } finally {
                                            th = th;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } catch (Exception e2) {
                                        c181218ft.A02 = obj2;
                                        throw e2;
                                    }
                                }
                                if (c181218ft.A02 != obj2) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.customthreads.core.colorscheme.ThemeForcedColorScheme", "getThreadViewColorScheme");
                                    try {
                                        try {
                                            ThemeForcedColorScheme themeForcedColorScheme = c181218ft.A00;
                                            CompositeThreadThemeInfo compositeThreadThemeInfo = c181218ft.A09;
                                            if (compositeThreadThemeInfo != null) {
                                                C84443wC c84443wC = (C84443wC) C272118f.A01(68315);
                                                themeForcedColorScheme.A01.A00.get();
                                                String strBJH = C113965Wh.A00(((ThreadViewColorScheme) themeForcedColorScheme.A00.A00.get()).A0E, compositeThreadThemeInfo).BJH();
                                                int iHashCode = strBJH.hashCode();
                                                if (iHashCode != -1886964491) {
                                                    threadViewColorSchemeA00 = (iHashCode == -447718795 && strBJH.equals("DARK_OVERRIDE")) ? c84443wC.A00() : (ThreadViewColorScheme) themeForcedColorScheme.A00.A00.get();
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else {
                                                    if (strBJH.equals("LIGHT_OVERRIDE")) {
                                                        threadViewColorSchemeA00 = c84443wC.A01();
                                                    }
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                }
                                            }
                                        } catch (Exception e3) {
                                            throw e3;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = 820237276;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } else {
                                    if (!C181218ft.A00(c181218ft)) {
                                        return null;
                                    }
                                    atomicInteger.getAndIncrement();
                                    c1ye.A04("messaging.threadview.defaults.colorscheme.UserSelectedThreadViewColorScheme", "getThreadViewColorScheme");
                                    threadViewColorSchemeA00 = (ThreadViewColorScheme) C273418w.A0D(c181218ft.A01.A00);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            }
                            return threadViewColorSchemeA00;
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            i = 820237276;
                        }
                    } catch (Exception e4) {
                        throw e4;
                    }
                } catch (Exception e5) {
                    c181218ft.A03 = C1Y5.A03;
                    throw e5;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}

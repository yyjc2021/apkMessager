package p000X;

import android.os.Build;
import com.facebook.common.dextricks.Constants;
import com.facebook.memorytimeline.renderthread.RenderThreadStatsMemoryTimelineMetricSource$NativeImpl;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class LA1 implements InterfaceC24060wq {
    public String A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public final Pattern A0F = Pattern.compile("(\\d+\\.\\d+)\\s([KkMmGg]B|bytes)");
    public final Pattern A0E = Pattern.compile("numLayers\\s+=\\s+(\\d+)");
    public final C4ZE A0D = new C49548NqP(this);

    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static long A00(Matcher matcher) throws NumberFormatException {
        String strGroup;
        double d;
        String strGroup2;
        if (matcher.groupCount() >= 2 && (strGroup = matcher.group(2)) != null) {
            char cCharAt = strGroup.charAt(0);
            double d2 = 0.0d;
            if (cCharAt == 'G') {
                d = 1048576.0d;
                strGroup2 = matcher.group(1);
                if (strGroup2 != null) {
                    try {
                        d2 = Double.parseDouble(strGroup2);
                    } catch (NumberFormatException unused) {
                    }
                    return Math.round(d2 * d);
                }
            } else if (cCharAt == 'K') {
                d = 1.0d;
                strGroup2 = matcher.group(1);
                if (strGroup2 != null) {
                }
            } else if (cCharAt == 'M') {
                d = 1024.0d;
                strGroup2 = matcher.group(1);
                if (strGroup2 != null) {
                }
            } else {
                if (cCharAt == 'b') {
                    d = 9.765625E-4d;
                } else if (cCharAt != 'g') {
                    if (cCharAt != 'k') {
                        if (cCharAt != 'm') {
                            d = 0.0d;
                        }
                    }
                }
                strGroup2 = matcher.group(1);
                if (strGroup2 != null) {
                }
            }
        }
        return 0L;
    }

    @Override // p000X.InterfaceC24060wq
    public Collection getDataPoints() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        String strGroup;
        String strGroup2;
        String strNativeGetNativeRenderThreadStats = RenderThreadStatsMemoryTimelineMetricSource$NativeImpl.nativeGetNativeRenderThreadStats(Build.VERSION.SDK_INT);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (strNativeGetNativeRenderThreadStats != null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new StringReader(strNativeGetNativeRenderThreadStats));
                try {
                    this.A00 = bufferedReader.readLine();
                    while (true) {
                        String str = this.A00;
                        if (str == null) {
                            break;
                        }
                        if (str.equals("CPU Caches:")) {
                            String line = bufferedReader.readLine();
                            this.A00 = line;
                            boolean z2 = false;
                            long jA00 = 0;
                            while (line != null && line.startsWith(" ")) {
                                Matcher matcher = this.A0F.matcher(line);
                                if (matcher.find()) {
                                    if (this.A00.contains("Glyph Cache:")) {
                                        AbstractC76803hP.A0W(C0G0.A0B, arrayListA0t, A00(matcher));
                                        this.A02 = true;
                                        z2 = true;
                                    } else {
                                        jA00 += A00(matcher);
                                    }
                                }
                                line = bufferedReader.readLine();
                                this.A00 = line;
                            }
                            if (jA00 > 0 || this.A08) {
                                AbstractC76803hP.A0W(C0G0.A0C, arrayListA0t, jA00);
                                this.A08 = true;
                            }
                            if (this.A02 && !z2) {
                                AbstractC76803hP.A0W(C0G0.A0B, arrayListA0t, 0L);
                            }
                        } else if (str.equals("GPU Caches:")) {
                            String line2 = bufferedReader.readLine();
                            this.A00 = line2;
                            char c = 0;
                            long jA002 = 0;
                            long jA003 = 0;
                            long jA004 = 0;
                            long jA005 = 0;
                            while (line2 != null && line2.startsWith(" ")) {
                                if (line2.equals("  Other:")) {
                                    c = 1;
                                } else if (line2.equals("  SW Path Mask:")) {
                                    c = 2;
                                } else if (line2.equals("  Image:")) {
                                    c = 3;
                                } else if (line2.equals("  Scratch:")) {
                                    c = 4;
                                } else {
                                    Matcher matcher2 = this.A0F.matcher(line2);
                                    if (matcher2.find()) {
                                        if (c == 1) {
                                            jA002 += A00(matcher2);
                                        } else if (c == 2) {
                                            jA003 += A00(matcher2);
                                        } else if (c == 3) {
                                            jA004 += A00(matcher2);
                                        } else if (c == 4) {
                                            jA005 += A00(matcher2);
                                        }
                                    }
                                }
                                line2 = bufferedReader.readLine();
                                this.A00 = line2;
                            }
                            if (jA002 > 0 || this.A09) {
                                AbstractC76803hP.A0W(C0G0.A0O, arrayListA0t, jA002);
                                this.A09 = true;
                            }
                            if (jA003 > 0 || this.A04) {
                                AbstractC76803hP.A0W(C0G0.A0N, arrayListA0t, jA003);
                                this.A04 = true;
                            }
                            if (jA004 > 0 || this.A03) {
                                AbstractC76803hP.A0W(C0G0.A0M, arrayListA0t, jA004);
                                this.A03 = true;
                            }
                            if (jA005 > 0 || this.A0A) {
                                AbstractC76803hP.A0W(C0G0.A0P, arrayListA0t, jA005);
                                this.A0A = true;
                            }
                        } else if (str.equals("Total CPU memory usage:")) {
                            String line3 = bufferedReader.readLine();
                            this.A00 = line3;
                            long jA006 = 0;
                            long jA007 = 0;
                            while (line3 != null && line3.startsWith(" ")) {
                                Matcher matcher3 = this.A0F.matcher(line3);
                                if (matcher3.find()) {
                                    jA006 += A00(matcher3);
                                }
                                if (matcher3.find()) {
                                    jA007 += A00(matcher3);
                                }
                                line3 = bufferedReader.readLine();
                                this.A00 = line3;
                            }
                            if (jA006 > 0 || this.A0B) {
                                AbstractC76803hP.A0W(C0G0.A0D, arrayListA0t, jA006);
                                this.A0B = true;
                            }
                            if (jA007 > 0 || this.A01) {
                                AbstractC76803hP.A0W(C0G0.A0E, arrayListA0t, jA006);
                                this.A01 = true;
                            }
                        } else if (str.equals("Total GPU memory usage:")) {
                            String line4 = bufferedReader.readLine();
                            this.A00 = line4;
                            long jA008 = 0;
                            long jA009 = 0;
                            while (line4 != null && line4.startsWith(" ")) {
                                Matcher matcher4 = this.A0F.matcher(line4);
                                if (matcher4.find()) {
                                    jA008 += A00(matcher4);
                                }
                                if (matcher4.find()) {
                                    jA009 += A00(matcher4);
                                }
                                line4 = bufferedReader.readLine();
                                this.A00 = line4;
                            }
                            if (jA008 > 0 || this.A0C) {
                                AbstractC76803hP.A0W(C0G0.A0R, arrayListA0t, jA008);
                                this.A0C = true;
                            }
                            if (jA009 > 0 || this.A05) {
                                AbstractC76803hP.A0W(C0G0.A0Q, arrayListA0t, jA009);
                                this.A05 = true;
                            }
                        } else if (str.equals("Layer Info:")) {
                            String line5 = bufferedReader.readLine();
                            this.A00 = line5;
                            long jA0010 = 0;
                            boolean z3 = false;
                            int i = 0;
                            while (true) {
                                z = true;
                                if (line5 == null || !line5.startsWith(" ")) {
                                    break;
                                }
                                if (!z3) {
                                    Matcher matcher5 = this.A0F.matcher(line5);
                                    if (matcher5.find()) {
                                        jA0010 = A00(matcher5);
                                        Matcher matcher6 = this.A0E.matcher(this.A00);
                                        if (!matcher6.find() || matcher6.groupCount() < 1 || (strGroup = matcher6.group(1)) == null) {
                                            i = 0;
                                            z3 = true;
                                        } else {
                                            try {
                                                i = Integer.parseInt(strGroup);
                                            } catch (NumberFormatException unused) {
                                            }
                                            z3 = true;
                                        }
                                    }
                                }
                                line5 = bufferedReader.readLine();
                                this.A00 = line5;
                            }
                            if (jA0010 > 0 || this.A07) {
                                AbstractC76803hP.A0W(C0G0.A0a, arrayListA0t, jA0010);
                                this.A07 = true;
                            }
                            if (i > 0 || this.A06) {
                                AbstractC76803hP.A0W(C0G0.A0b, arrayListA0t, i);
                                this.A06 = z;
                            }
                        } else if (str.equals("Other Caches:")) {
                            String line6 = bufferedReader.readLine();
                            this.A00 = line6;
                            long jA0011 = 0;
                            boolean z4 = false;
                            int i2 = 0;
                            while (true) {
                                z = true;
                                if (line6 == null || !line6.startsWith(" ")) {
                                    break;
                                }
                                if (!z4 && line6.startsWith("  Layers Total")) {
                                    Matcher matcher7 = this.A0F.matcher(line6);
                                    if (matcher7.find()) {
                                        jA0011 = A00(matcher7);
                                        Matcher matcher8 = this.A0E.matcher(this.A00);
                                        if (!matcher8.find() || matcher8.groupCount() < 1 || (strGroup2 = matcher8.group(1)) == null) {
                                            i2 = 0;
                                            z4 = true;
                                        } else {
                                            try {
                                                i2 = Integer.parseInt(strGroup2);
                                            } catch (NumberFormatException unused2) {
                                            }
                                            z4 = true;
                                        }
                                    }
                                }
                                line6 = bufferedReader.readLine();
                                this.A00 = line6;
                            }
                            if (jA0011 > 0 || this.A07) {
                                AbstractC76803hP.A0W(C0G0.A0a, arrayListA0t, jA0011);
                                this.A07 = true;
                            }
                            if (i2 > 0 || this.A06) {
                                AbstractC76803hP.A0W(C0G0.A0b, arrayListA0t, i2);
                                this.A06 = z;
                            }
                        } else if (str.equals("Font Cache (CPU):")) {
                            String line7 = bufferedReader.readLine();
                            this.A00 = line7;
                            boolean z5 = false;
                            while (line7 != null && line7.startsWith(" ")) {
                                if (!z5) {
                                    Matcher matcher9 = this.A0F.matcher(line7);
                                    if (matcher9.find()) {
                                        AbstractC76803hP.A0W(C0G0.A0B, arrayListA0t, A00(matcher9));
                                        z5 = true;
                                    }
                                }
                                line7 = bufferedReader.readLine();
                                this.A00 = line7;
                            }
                        } else {
                            this.A00 = bufferedReader.readLine();
                        }
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (IOException unused3) {
            }
        }
        this.A00 = null;
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & Constants.LOAD_RESULT_NEED_REOPTIMIZATION) != 0;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean supportsIndexedDataPoints() {
        return false;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
        return AbstractC10450Ps.A00(enumC10440Pr, this, i);
    }
}

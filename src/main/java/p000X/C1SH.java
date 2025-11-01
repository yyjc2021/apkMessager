package p000X;

import android.os.Process;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.QuickEventImpl;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1SH, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1SH extends MarkerEditor implements PointEditor {
    public int A00;
    public long A01;
    public C06S A02;
    public String A03;
    public final InterfaceC25060zl A05;
    public final QuickEventImpl A06;
    public final C28781Gf A07;
    public int A04 = 7;
    public final C1SI A08 = C1SI.A00;

    public C1SH(InterfaceC25060zl interfaceC25060zl, QuickEventImpl quickEventImpl, C28781Gf c28781Gf) {
        this.A07 = c28781Gf;
        this.A05 = interfaceC25060zl;
        this.A06 = quickEventImpl;
    }

    private C06S A00() {
        C06S c06s = this.A02;
        if (c06s != null) {
            return c06s;
        }
        C06S c06s2 = new C06S();
        this.A02 = c06s2;
        return c06s2;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01(String str) {
        boolean z;
        if (str != null) {
            z = false;
            if (str.isEmpty()) {
                z = true;
                InterfaceC25060zl interfaceC25060zl = this.A05;
                if (interfaceC25060zl != null) {
                    interfaceC25060zl.DBP(new NullPointerException());
                }
            }
        }
        return !z;
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public boolean isSampled() {
        return true;
    }

    @Override // com.facebook.quicklog.MarkerEditor, com.facebook.quicklog.PointEditor
    public void markerEditingCompleted() {
        if (this.A03 != null) {
            pointEditingCompleted();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor point(String str, String str2, long j) {
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        int i = this.A04;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Process.myTid();
        c28781Gf.A0d(quickEventImpl, str, str2, timeUnit, i, 0, j);
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor pointCustomTimestamp(long j) {
        if (this.A00 == 1 && j != -1) {
            throw AnonymousClass001.A0P("You can't collect metadata with custom timestamp, as point appeared in the past but metadata is to be collected in the present");
        }
        this.A01 = j;
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public MarkerEditor pointEditingCompleted() {
        if (this.A03 == null) {
            throw AnonymousClass001.A0P("You should not use PointEditor after point was completed");
        }
        C06S c06s = this.A02;
        if (c06s != null) {
            c06s.A03 = true;
        }
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        int i = this.A04;
        String str = this.A03;
        C06S c06s2 = this.A02;
        long j = this.A01;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        int i2 = this.A00;
        Process.myTid();
        AbstractC28911Gu.A04("qpl.markerPointEvent", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                C0FE c0feBjh = c28781Gf.A0b != null ? c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId) : null;
                c28781Gf.A08.A0G(c0feBjh, c06s2, C28781Gf.A07(c28781Gf), quickEventImpl, str, TimeUnit.NANOSECONDS, i, i2, C28781Gf.A01(c28781Gf, timeUnit, j), !(j == -1));
                int i3 = quickEventImpl.mMarkerId;
                if (C28781Gf.A0X(c28781Gf)) {
                    C28781Gf.A0S(c28781Gf, "markerPoint", str, c06s2 == null ? null : c06s2.toString(), i3);
                }
                if (c28781Gf.A0b != null && c0feBjh != null) {
                    c28781Gf.A0b.Cqv(c0feBjh);
                }
            }
            AbstractC28911Gu.A00();
            this.A03 = null;
            this.A02 = null;
            this.A01 = -1L;
            this.A00 = 0;
            return this;
        } catch (Throwable th) {
            AbstractC28911Gu.A00();
            throw th;
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public PointEditor pointEditor(String str) {
        this.A03 = str;
        this.A01 = -1L;
        this.A00 = 0;
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor pointShouldIncludeMetadata(boolean z) {
        int i;
        if (!z) {
            i = 0;
        } else {
            if (this.A01 != -1) {
                throw AnonymousClass001.A0P("You can't collect metadata with custom timestamp, as point appeared in the past but metadata is to be collected in the present");
            }
            i = 1;
        }
        this.A00 = i;
        return this;
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor pointWithMetadata(String str, String str2, long j) {
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        int i = this.A04;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Process.myTid();
        c28781Gf.A0d(quickEventImpl, str, str2, timeUnit, i, 1, j);
        return this;
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor setSurviveUserSwitch(boolean z) {
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerConfigure", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            C29961Lp c29961Lp = quickEventImpl.A0X;
            c29961Lp.A00(null);
            try {
                quickEventImpl.A0R = z;
                c29961Lp.A01(null);
                AbstractC28911Gu.A02("qpl.crashResiliency");
                try {
                    InterfaceC09760Mm interfaceC09760Mm = c28781Gf.A0d;
                    if (interfaceC09760Mm != null) {
                        interfaceC09760Mm.CnE(quickEventImpl.mMarkerId, quickEventImpl.A02, !(quickEventImpl.A0Q || quickEventImpl.A0R));
                    }
                    AbstractC28911Gu.A00();
                    return this;
                } catch (Throwable th) {
                    AbstractC28911Gu.A00();
                    throw th;
                }
            } catch (Throwable th2) {
                c29961Lp.A01(null);
                throw th2;
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor withLevel(int i) {
        this.A04 = i;
        return this;
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, boolean z) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(boolean)", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A05(str, z);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "boolean", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, String str2) {
        this.A07.A0c(this.A06, str, str2);
        return this;
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, long j) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(long)", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A8V(str, j);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "long", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, int i) {
        this.A07.A0b(this.A06, str, i);
        return this;
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, String[] strArr) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(String[])", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A8X(str, strArr);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "string_array", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, String str2) {
        if (A01(str) && str2 != null) {
            A00().A00(str, str2);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, long j) {
        if (A01(str)) {
            A00().A01(str, String.valueOf(j), 3);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, boolean z) {
        if (A01(str)) {
            A00().A01(str, String.valueOf(z), 8);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, long[] jArr) {
        if (A01(str)) {
            A00().A01(str, AbstractC065806v.A02(jArr), 10);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, double d) {
        if (A01(str)) {
            A00().A01(str, String.valueOf(d), 6);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, float f) {
        if (A01(str)) {
            A00().A01(str, String.valueOf(f), 6);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, int i) {
        if (A01(str)) {
            A00().A01(str, String.valueOf(i), 2);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, double[] dArr) {
        if (A01(str)) {
            A00().A01(str, AbstractC065806v.A00(dArr), 7);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, float[] fArr) {
        String string;
        if (A01(str)) {
            C06S c06sA00 = A00();
            int length = fArr.length;
            if (length == 0) {
                string = "";
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int i = 0;
                do {
                    sbA0k.append(fArr[i]);
                    sbA0k.append(",,,");
                    i++;
                } while (i < length);
                sbA0k.setLength(sbA0k.length() - 3);
                string = sbA0k.toString();
            }
            c06sA00.A01(str, string, 7);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, int[] iArr) {
        if (A01(str)) {
            A00().A01(str, AbstractC065806v.A01(iArr), 5);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, String[] strArr) {
        if (strArr != null && A01(str)) {
            A00().A01(str, AbstractC065806v.A03(strArr), 4);
        }
        return this;
    }

    @Override // com.facebook.quicklog.PointEditor
    public PointEditor addPointData(String str, boolean[] zArr) {
        if (A01(str)) {
            A00().A01(str, AbstractC065806v.A04(zArr), 9);
        }
        return this;
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, double d) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(double)", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A03(str, d);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "double", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, double[] dArr) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(double[])", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A06(str, dArr);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "double_array", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, int[] iArr) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(int[])", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A07(str, iArr);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "int_array", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, long[] jArr) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(long[])", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A08(str, jArr);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "long_array", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @Override // com.facebook.quicklog.MarkerEditor
    public MarkerEditor annotate(String str, boolean[] zArr) {
        C0FE c0feBjh;
        C28781Gf c28781Gf = this.A07;
        QuickEventImpl quickEventImpl = this.A06;
        AbstractC28911Gu.A04("qpl.markerAnnotateEvent(boolean[])", Integer.valueOf(quickEventImpl.mMarkerId));
        try {
            if (C28781Gf.A0Z(c28781Gf, str)) {
                if (c28781Gf.A0b != null) {
                    c0feBjh = c28781Gf.A0b.Bjh(quickEventImpl.mMarkerId);
                } else {
                    c0feBjh = null;
                }
                C1HQ c1hqA07 = C28781Gf.A07(c28781Gf);
                C29961Lp c29961Lp = quickEventImpl.A0X;
                c29961Lp.A00(c0feBjh);
                try {
                    quickEventImpl.A09(str, zArr);
                    c1hqA07.A01(c0feBjh, quickEventImpl);
                    if (c0feBjh != null) {
                        c0feBjh.A0N = true;
                    }
                    c29961Lp.A01(c0feBjh);
                    if (c28781Gf.A0b != null && c0feBjh != null) {
                        c28781Gf.A0b.Cqu(c0feBjh, "boolean_array", true);
                    }
                } catch (Throwable th) {
                    c29961Lp.A01(c0feBjh);
                    throw th;
                }
            }
            return this;
        } finally {
            AbstractC28911Gu.A00();
        }
    }
}

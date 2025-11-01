package p000X;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.content.pm.PackageManager;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.facebook.analytics.memory.AddressSpace;
import com.facebook.common.dextricks.Constants;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.IntBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.17Z */
/* loaded from: classes.dex */
public final class C17Z implements InterfaceC20940qo {

    /* renamed from: $t */
    public final int f39$t;

    public C17Z(int i) {
        this.f39$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC20940qo
    public final Object AJC(final C21070r1 c21070r1) {
        C10030Nx c10030Nx;
        switch (this.f39$t) {
            case 0:
            case 19:
            case 36:
                File fileA03 = c21070r1.A05().A03(c21070r1.A05().A07);
                if (fileA03 == null) {
                    return null;
                }
                return new C19950oz(fileA03);
            case 1:
            case 8:
            case 20:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                final File fileA032 = c21070r1.A05().A03(InterfaceC12750aj.A00(c21070r1.A0e));
                if (fileA032 == null) {
                    return null;
                }
                return new InterfaceC13230bV(fileA032) { // from class: X.0ot
                    public final File A00;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A1M;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        Integer num;
                        File fileA0F = AnonymousClass001.A0F(this.A00, "detection_stages.txt");
                        if (fileA0F.exists()) {
                            BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0F);
                            try {
                                for (String line = bufferedReaderA0E.readLine(); line != null; line = bufferedReaderA0E.readLine()) {
                                    String[] strArrSplit = line.split(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                    if (strArrSplit.length == 2) {
                                        try {
                                            String str = strArrSplit[0];
                                            if (str.equals("JAVA_CRASH_DETECTION")) {
                                                num = C0RG.A00;
                                            } else if (str.equals("NATIVE_CRASH_DETECTION")) {
                                                num = C0RG.A01;
                                            } else if (str.equals("UNEXPLAINED_DETECTION")) {
                                                num = C0RG.A0C;
                                            } else if (str.equals("ANR_DETECTION")) {
                                                num = C0RG.A0N;
                                            } else {
                                                if (!str.equals("LIFECYCLE_DETECTION")) {
                                                    throw AnonymousClass001.A0L(str);
                                                }
                                                num = C0RG.A0Y;
                                            }
                                            int i = Integer.parseInt(strArrSplit[1]);
                                            int iIntValue = num.intValue();
                                            if (iIntValue == 3) {
                                                C19700oY.A02(AbstractC19630oQ.A3T, c19700oY, i);
                                            } else if (iIntValue == 0) {
                                                C19700oY.A02(AbstractC19630oQ.A3U, c19700oY, i);
                                            } else if (iIntValue == 1) {
                                                C19700oY.A02(AbstractC19630oQ.A3W, c19700oY, i);
                                            } else if (iIntValue == 4) {
                                                C19700oY.A02(AbstractC19630oQ.A3V, c19700oY, i);
                                            } else if (iIntValue == 2) {
                                                C19700oY.A02(AbstractC19630oQ.A3X, c19700oY, i);
                                            }
                                        } catch (IllegalArgumentException unused) {
                                            continue;
                                        }
                                    }
                                }
                                bufferedReaderA0E.close();
                            } catch (Throwable th) {
                                try {
                                    bufferedReaderA0E.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    throw th;
                                }
                            }
                        }
                    }

                    {
                        this.A00 = fileA032;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 2:
            case 22:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C0v3 c0v3A05 = c21070r1.A0B;
                if (c0v3A05 == null) {
                    c0v3A05 = c21070r1.A05();
                }
                C0v3 c0v3A052 = c21070r1.A0B;
                if (c0v3A052 == null) {
                    c0v3A052 = c21070r1.A05();
                }
                final File fileA033 = c0v3A05.A03(c0v3A052.A07);
                if (fileA033 == null) {
                    return null;
                }
                final C0v3 c0v3A053 = c21070r1.A05();
                return new InterfaceC13230bV(c0v3A053, fileA033) { // from class: X.0ol
                    public final C0v3 A00;
                    public final File A01;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A1O;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        File file = this.A01;
                        File fileA0F = AnonymousClass001.A0F(file, "state.txt");
                        if (fileA0F.exists()) {
                            C20380pj c20380pj = new C20380pj(fileA0F, false);
                            char cA08 = c20380pj.A08();
                            boolean zA00 = AbstractC20400pl.A00(cA08);
                            String strA0K = c20380pj.A0K();
                            c19700oY.A0A(AbstractC19630oQ.A4o, file.getName());
                            C19700oY.A02(AbstractC19630oQ.A34, c19700oY, C0v3.A00(file, ""));
                            c19700oY.A07(AbstractC19630oQ.A03, zA00);
                            c19700oY.A0A(AbstractC19630oQ.A4i, String.valueOf(cA08));
                            c19700oY.A0A(AbstractC19630oQ.A4l, strA0K);
                            C19700oY.A02(AbstractC19630oQ.A1N, c19700oY, c20380pj.A0H());
                            boolean zA06 = C19700oY.A06(c19700oY, c20380pj);
                            File fileA0F2 = AnonymousClass001.A0F(file, "first_intent.txt");
                            if (fileA0F2.exists()) {
                                try {
                                    BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0F2);
                                    try {
                                        c19700oY.A0A(AbstractC19630oQ.A68, bufferedReaderA0E.readLine());
                                        bufferedReaderA0E.close();
                                    } finally {
                                    }
                                } catch (IOException unused) {
                                }
                            }
                            C19610oM c19610oM = AbstractC19630oQ.A3R;
                            C0v3 c0v3 = this.A00;
                            C19700oY.A02(c19610oM, c19700oY, c0v3.A00 - c0v3.A02);
                            c19700oY.A0A(AbstractC19630oQ.A88, c20380pj.A0P());
                            c19700oY.A0A(AbstractC19630oQ.A5v, c20380pj.A0N());
                            c19700oY.A0A(AbstractC19630oQ.A9K, c20380pj.A0Q());
                            C19700oY.A02(AbstractC19630oQ.A26, c19700oY, c20380pj.A0G());
                            C19700oY.A05(c19700oY, c20380pj, file);
                            C19700oY.A02(AbstractC19630oQ.A3S, c19700oY, c20380pj.A0I());
                            c19700oY.A0A(AbstractC19630oQ.A6A, String.valueOf(c20380pj.A0U()));
                            Boolean boolA0J = c20380pj.A0J();
                            if (boolA0J != null) {
                                c19700oY.A07(AbstractC19630oQ.A0h, boolA0J.booleanValue());
                            }
                            C19700oY.A03(c19700oY, c20380pj);
                            C20360ph c20360phA01 = C20380pj.A01(c20380pj, "last OnPause request received time ms", 207L);
                            if (c20360phA01 != null && !c20360phA01.A04) {
                                if (c20360phA01.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2A, c19700oY, c20360phA01.A02);
                                    C19700oY.A02(AbstractC19630oQ.A29, c19700oY, c20360phA01.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key last_on_pause_request_recv is not valid", c20360phA01);
                                    c19700oY.A07(AbstractC19630oQ.A0Y, zA06);
                                }
                            }
                            C20360ph c20360phA012 = C20380pj.A01(c20380pj, "last OnPause request to leave app received time ms", 224L);
                            if (c20360phA012 != null && !c20360phA012.A04) {
                                if (c20360phA012.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2E, c19700oY, c20360phA012.A02);
                                    C19700oY.A02(AbstractC19630oQ.A2D, c19700oY, c20360phA012.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key \"last_on_pause_request_to_leave_app_recv\" is not valid", c20360phA012);
                                    c19700oY.A07(AbstractC19630oQ.A0a, zA06);
                                }
                            }
                            C20380pj.A04(c19700oY, c20380pj);
                            C20360ph c20360phA013 = C20380pj.A01(c20380pj, "last OnPause request execute start time ms", 241L);
                            if (c20360phA013 != null && !c20360phA013.A04) {
                                if (c20360phA013.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A28, c19700oY, c20360phA013.A02);
                                    C19700oY.A02(AbstractC19630oQ.A27, c19700oY, c20360phA013.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key \"last_on_pause_request_exec\" is not valid", c20360phA013);
                                    c19700oY.A07(AbstractC19630oQ.A0X, zA06);
                                }
                            }
                            C20360ph c20360phA014 = C20380pj.A01(c20380pj, "last OnPause request to leave app execute start time ms", 258L);
                            if (c20360phA014 != null && !c20360phA014.A04) {
                                if (c20360phA014.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2C, c19700oY, c20360phA014.A02);
                                    C19700oY.A02(AbstractC19630oQ.A2B, c19700oY, c20360phA014.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key \"last_on_pause_request_to_leave_app_exec\" is not valid", c20360phA014);
                                    c19700oY.A07(AbstractC19630oQ.A0Z, zA06);
                                }
                            }
                            C19700oY.A04(c19700oY, c20380pj);
                            int iA0B = c20380pj.A0B();
                            if (iA0B > 0) {
                                C19700oY.A02(AbstractC19630oQ.A1B, c19700oY, iA0B);
                                C19700oY.A02(AbstractC19630oQ.A1C, c19700oY, c20380pj.A0D());
                                C19700oY.A02(AbstractC19630oQ.A1D, c19700oY, c20380pj.A0E());
                            }
                            C21660s1 c21660s1 = C19510oB.A04;
                            if (c21660s1 != null) {
                                c19700oY.A07(AbstractC19630oQ.A0i, c21660s1.A07);
                            }
                        }
                    }

                    {
                        this.A01 = fileA033;
                        this.A00 = c0v3A053;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 3:
                String str = (String) c21070r1.A0e.get();
                C0v3 c0v3A054 = c21070r1.A0B;
                if (c0v3A054 == null) {
                    c0v3A054 = c21070r1.A05();
                }
                final File fileA034 = c0v3A054.A03(str);
                if (fileA034 == null) {
                    return null;
                }
                return new InterfaceC13230bV(fileA034) { // from class: X.0ot
                    public final File A00;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A1M;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        Integer num;
                        File fileA0F = AnonymousClass001.A0F(this.A00, "detection_stages.txt");
                        if (fileA0F.exists()) {
                            BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0F);
                            try {
                                for (String line = bufferedReaderA0E.readLine(); line != null; line = bufferedReaderA0E.readLine()) {
                                    String[] strArrSplit = line.split(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
                                    if (strArrSplit.length == 2) {
                                        try {
                                            String str2 = strArrSplit[0];
                                            if (str2.equals("JAVA_CRASH_DETECTION")) {
                                                num = C0RG.A00;
                                            } else if (str2.equals("NATIVE_CRASH_DETECTION")) {
                                                num = C0RG.A01;
                                            } else if (str2.equals("UNEXPLAINED_DETECTION")) {
                                                num = C0RG.A0C;
                                            } else if (str2.equals("ANR_DETECTION")) {
                                                num = C0RG.A0N;
                                            } else {
                                                if (!str2.equals("LIFECYCLE_DETECTION")) {
                                                    throw AnonymousClass001.A0L(str2);
                                                }
                                                num = C0RG.A0Y;
                                            }
                                            int i = Integer.parseInt(strArrSplit[1]);
                                            int iIntValue = num.intValue();
                                            if (iIntValue == 3) {
                                                C19700oY.A02(AbstractC19630oQ.A3T, c19700oY, i);
                                            } else if (iIntValue == 0) {
                                                C19700oY.A02(AbstractC19630oQ.A3U, c19700oY, i);
                                            } else if (iIntValue == 1) {
                                                C19700oY.A02(AbstractC19630oQ.A3W, c19700oY, i);
                                            } else if (iIntValue == 4) {
                                                C19700oY.A02(AbstractC19630oQ.A3V, c19700oY, i);
                                            } else if (iIntValue == 2) {
                                                C19700oY.A02(AbstractC19630oQ.A3X, c19700oY, i);
                                            }
                                        } catch (IllegalArgumentException unused) {
                                            continue;
                                        }
                                    }
                                }
                                bufferedReaderA0E.close();
                            } catch (Throwable th) {
                                try {
                                    bufferedReaderA0E.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                    throw th;
                                }
                            }
                        }
                    }

                    {
                        this.A00 = fileA034;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 4:
            case 7:
            case 10:
                C0v3 c0v3A055 = c21070r1.A0B;
                if (c0v3A055 == null) {
                    c0v3A055 = c21070r1.A05();
                }
                final File fileA02 = c0v3A055.A05;
                if (fileA02 == null) {
                    fileA02 = c0v3A055.A02();
                }
                final C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                return new InterfaceC13230bV(c0v3A0D, fileA02) { // from class: X.0ol
                    public final C0v3 A00;
                    public final File A01;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A1O;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        File file = this.A01;
                        File fileA0F = AnonymousClass001.A0F(file, "state.txt");
                        if (fileA0F.exists()) {
                            C20380pj c20380pj = new C20380pj(fileA0F, false);
                            char cA08 = c20380pj.A08();
                            boolean zA00 = AbstractC20400pl.A00(cA08);
                            String strA0K = c20380pj.A0K();
                            c19700oY.A0A(AbstractC19630oQ.A4o, file.getName());
                            C19700oY.A02(AbstractC19630oQ.A34, c19700oY, C0v3.A00(file, ""));
                            c19700oY.A07(AbstractC19630oQ.A03, zA00);
                            c19700oY.A0A(AbstractC19630oQ.A4i, String.valueOf(cA08));
                            c19700oY.A0A(AbstractC19630oQ.A4l, strA0K);
                            C19700oY.A02(AbstractC19630oQ.A1N, c19700oY, c20380pj.A0H());
                            boolean zA06 = C19700oY.A06(c19700oY, c20380pj);
                            File fileA0F2 = AnonymousClass001.A0F(file, "first_intent.txt");
                            if (fileA0F2.exists()) {
                                try {
                                    BufferedReader bufferedReaderA0E = AnonymousClass001.A0E(fileA0F2);
                                    try {
                                        c19700oY.A0A(AbstractC19630oQ.A68, bufferedReaderA0E.readLine());
                                        bufferedReaderA0E.close();
                                    } finally {
                                    }
                                } catch (IOException unused) {
                                }
                            }
                            C19610oM c19610oM = AbstractC19630oQ.A3R;
                            C0v3 c0v3 = this.A00;
                            C19700oY.A02(c19610oM, c19700oY, c0v3.A00 - c0v3.A02);
                            c19700oY.A0A(AbstractC19630oQ.A88, c20380pj.A0P());
                            c19700oY.A0A(AbstractC19630oQ.A5v, c20380pj.A0N());
                            c19700oY.A0A(AbstractC19630oQ.A9K, c20380pj.A0Q());
                            C19700oY.A02(AbstractC19630oQ.A26, c19700oY, c20380pj.A0G());
                            C19700oY.A05(c19700oY, c20380pj, file);
                            C19700oY.A02(AbstractC19630oQ.A3S, c19700oY, c20380pj.A0I());
                            c19700oY.A0A(AbstractC19630oQ.A6A, String.valueOf(c20380pj.A0U()));
                            Boolean boolA0J = c20380pj.A0J();
                            if (boolA0J != null) {
                                c19700oY.A07(AbstractC19630oQ.A0h, boolA0J.booleanValue());
                            }
                            C19700oY.A03(c19700oY, c20380pj);
                            C20360ph c20360phA01 = C20380pj.A01(c20380pj, "last OnPause request received time ms", 207L);
                            if (c20360phA01 != null && !c20360phA01.A04) {
                                if (c20360phA01.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2A, c19700oY, c20360phA01.A02);
                                    C19700oY.A02(AbstractC19630oQ.A29, c19700oY, c20360phA01.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key last_on_pause_request_recv is not valid", c20360phA01);
                                    c19700oY.A07(AbstractC19630oQ.A0Y, zA06);
                                }
                            }
                            C20360ph c20360phA012 = C20380pj.A01(c20380pj, "last OnPause request to leave app received time ms", 224L);
                            if (c20360phA012 != null && !c20360phA012.A04) {
                                if (c20360phA012.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2E, c19700oY, c20360phA012.A02);
                                    C19700oY.A02(AbstractC19630oQ.A2D, c19700oY, c20360phA012.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key \"last_on_pause_request_to_leave_app_recv\" is not valid", c20360phA012);
                                    c19700oY.A07(AbstractC19630oQ.A0a, zA06);
                                }
                            }
                            C20380pj.A04(c19700oY, c20380pj);
                            C20360ph c20360phA013 = C20380pj.A01(c20380pj, "last OnPause request execute start time ms", 241L);
                            if (c20360phA013 != null && !c20360phA013.A04) {
                                if (c20360phA013.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A28, c19700oY, c20360phA013.A02);
                                    C19700oY.A02(AbstractC19630oQ.A27, c19700oY, c20360phA013.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key \"last_on_pause_request_exec\" is not valid", c20360phA013);
                                    c19700oY.A07(AbstractC19630oQ.A0X, zA06);
                                }
                            }
                            C20360ph c20360phA014 = C20380pj.A01(c20380pj, "last OnPause request to leave app execute start time ms", 258L);
                            if (c20360phA014 != null && !c20360phA014.A04) {
                                if (c20360phA014.A03) {
                                    C19700oY.A02(AbstractC19630oQ.A2C, c19700oY, c20360phA014.A02);
                                    C19700oY.A02(AbstractC19630oQ.A2B, c19700oY, c20360phA014.A00);
                                } else {
                                    C18960nH.A0O("lacrima", "Timestamp value %s for base key \"last_on_pause_request_to_leave_app_exec\" is not valid", c20360phA014);
                                    c19700oY.A07(AbstractC19630oQ.A0Z, zA06);
                                }
                            }
                            C19700oY.A04(c19700oY, c20380pj);
                            int iA0B = c20380pj.A0B();
                            if (iA0B > 0) {
                                C19700oY.A02(AbstractC19630oQ.A1B, c19700oY, iA0B);
                                C19700oY.A02(AbstractC19630oQ.A1C, c19700oY, c20380pj.A0D());
                                C19700oY.A02(AbstractC19630oQ.A1D, c19700oY, c20380pj.A0E());
                            }
                            C21660s1 c21660s1 = C19510oB.A04;
                            if (c21660s1 != null) {
                                c19700oY.A07(AbstractC19630oQ.A0i, c21660s1.A07);
                            }
                        }
                    }

                    {
                        this.A01 = fileA02;
                        this.A00 = c0v3A0D;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 5:
                EnumC22360tE enumC22360tE = EnumC22360tE.A0P;
                C0v3 c0v3A056 = c21070r1.A0B;
                if (c0v3A056 == null) {
                    c0v3A056 = c21070r1.A05();
                }
                C19740oc c19740ocA04 = c21070r1.A09;
                if (c19740ocA04 == null) {
                    c19740ocA04 = c21070r1.A04();
                }
                return new C04I(c19740ocA04, enumC22360tE, c0v3A056, C20570q8.A06, 30L);
            case 6:
                Application application = c21070r1.A08;
                C04V c04v = new C04V();
                c04v.A00 = application;
                return c04v;
            case 9:
            case 21:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Application application2 = c21070r1.A08;
                C20000p4 c20000p4 = new C20000p4();
                c20000p4.A00 = application2;
                return c20000p4;
            case 11:
                final boolean z = false;
                return new InterfaceC13230bV(z) { // from class: X.0pO
                    public final boolean A00;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0a;
                    }

                    {
                        this.A00 = z;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x00cf  */
                    @Override // p000X.InterfaceC13230bV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                        C03A.A00();
                        C19610oM c19610oM = AbstractC19630oQ.A3L;
                        long[] jArr = C03A.A01;
                        C19700oY.A02(c19610oM, c19700oY, jArr[0]);
                        C19700oY.A02(AbstractC19630oQ.A3H, c19700oY, jArr[1]);
                        C19700oY.A02(AbstractC19630oQ.A3F, c19700oY, jArr[3]);
                        C19700oY.A02(AbstractC19630oQ.A3D, c19700oY, jArr[6]);
                        C19700oY.A02(AbstractC19630oQ.A3I, c19700oY, jArr[8] + jArr[9] + jArr[10] + jArr[11]);
                        C19700oY.A02(AbstractC19630oQ.A3G, c19700oY, jArr[2] + jArr[4] + jArr[5] + jArr[12]);
                        C19700oY.A02(AbstractC19630oQ.A3K, c19700oY, jArr[7]);
                        C19700oY.A02(AbstractC19630oQ.A3E, c19700oY, jArr[13]);
                        if (this.A00) {
                            C19700oY.A02(AbstractC19630oQ.A20, c19700oY, AddressSpace.getLargestChunkKb());
                        }
                        Runtime runtime = Runtime.getRuntime();
                        C19700oY.A02(AbstractC19630oQ.A1y, c19700oY, runtime.maxMemory());
                        C19700oY.A02(AbstractC19630oQ.A1z, c19700oY, runtime.totalMemory());
                        C19700oY.A02(AbstractC19630oQ.A1x, c19700oY, runtime.freeMemory());
                        if (!C03O.A00) {
                            int[] iArr = {Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED};
                            long[] jArr2 = new long[1];
                            if (AbstractC17930lJ.A01("/dev/memcg/memory.usage_in_bytes", iArr, jArr2)) {
                                long j = jArr2[0];
                                if (AbstractC17930lJ.A01("/dev/memcg/memory.memsw.usage_in_bytes", iArr, jArr2)) {
                                    long j2 = jArr2[0];
                                    C19700oY.A02(AbstractC19630oQ.A2N, c19700oY, j);
                                    C19700oY.A02(AbstractC19630oQ.A2M, c19700oY, j2);
                                } else {
                                    C03O.A00 = true;
                                }
                            }
                        }
                        long[] jArr3 = new long[1];
                        AbstractC17930lJ.A02("/proc/self/status", jArr3, C03P.A00);
                        C19700oY.A02(AbstractC19630oQ.A3M, c19700oY, jArr3[0]);
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num) {
                        return false;
                    }
                };
            case 12:
                Integer num = C0RG.A0M;
                final boolean z2 = true;
                InterfaceC13230bV interfaceC13230bV = new InterfaceC13230bV(z2) { // from class: X.0pO
                    public final boolean A00;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0a;
                    }

                    {
                        this.A00 = z2;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x00cf  */
                    @Override // p000X.InterfaceC13230bV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                        C03A.A00();
                        C19610oM c19610oM = AbstractC19630oQ.A3L;
                        long[] jArr = C03A.A01;
                        C19700oY.A02(c19610oM, c19700oY, jArr[0]);
                        C19700oY.A02(AbstractC19630oQ.A3H, c19700oY, jArr[1]);
                        C19700oY.A02(AbstractC19630oQ.A3F, c19700oY, jArr[3]);
                        C19700oY.A02(AbstractC19630oQ.A3D, c19700oY, jArr[6]);
                        C19700oY.A02(AbstractC19630oQ.A3I, c19700oY, jArr[8] + jArr[9] + jArr[10] + jArr[11]);
                        C19700oY.A02(AbstractC19630oQ.A3G, c19700oY, jArr[2] + jArr[4] + jArr[5] + jArr[12]);
                        C19700oY.A02(AbstractC19630oQ.A3K, c19700oY, jArr[7]);
                        C19700oY.A02(AbstractC19630oQ.A3E, c19700oY, jArr[13]);
                        if (this.A00) {
                            C19700oY.A02(AbstractC19630oQ.A20, c19700oY, AddressSpace.getLargestChunkKb());
                        }
                        Runtime runtime = Runtime.getRuntime();
                        C19700oY.A02(AbstractC19630oQ.A1y, c19700oY, runtime.maxMemory());
                        C19700oY.A02(AbstractC19630oQ.A1z, c19700oY, runtime.totalMemory());
                        C19700oY.A02(AbstractC19630oQ.A1x, c19700oY, runtime.freeMemory());
                        if (!C03O.A00) {
                            int[] iArr = {Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED};
                            long[] jArr2 = new long[1];
                            if (AbstractC17930lJ.A01("/dev/memcg/memory.usage_in_bytes", iArr, jArr2)) {
                                long j = jArr2[0];
                                if (AbstractC17930lJ.A01("/dev/memcg/memory.memsw.usage_in_bytes", iArr, jArr2)) {
                                    long j2 = jArr2[0];
                                    C19700oY.A02(AbstractC19630oQ.A2N, c19700oY, j);
                                    C19700oY.A02(AbstractC19630oQ.A2M, c19700oY, j2);
                                } else {
                                    C03O.A00 = true;
                                }
                            }
                        }
                        long[] jArr3 = new long[1];
                        AbstractC17930lJ.A02("/proc/self/status", jArr3, C03P.A00);
                        C19700oY.A02(AbstractC19630oQ.A3M, c19700oY, jArr3[0]);
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num2) {
                        return false;
                    }
                };
                C20040p9 c20040p9 = new C20040p9();
                Application application3 = c21070r1.A08;
                C19960p0 c19960p0 = new C19960p0();
                c19960p0.A00 = application3;
                return new C19760oe(num, interfaceC13230bV, c20040p9, c19960p0, new C20250pV(), new InterfaceC13230bV() { // from class: X.0pR
                    public final int A00 = Process.myPid();

                    static {
                        String str2 = AbstractC12520aD.A02;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0T;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public boolean BRP(Integer num2) {
                        return num2 == C0RG.A00;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                        C03W c03wA00 = AbstractC12520aD.A00(Integer.toString(this.A00));
                        int i = c03wA00.mOomAdj;
                        if (i != Integer.MIN_VALUE) {
                            C19700oY.A02(AbstractC19630oQ.A2Z, c19700oY, i);
                        }
                        C19700oY.A02(AbstractC19630oQ.A2a, c19700oY, c03wA00.A00);
                        int i2 = c03wA00.mOomScore;
                        if (i2 != Integer.MIN_VALUE) {
                            C19700oY.A02(AbstractC19630oQ.A2b, c19700oY, i2);
                        }
                        C19700oY.A02(AbstractC19630oQ.A2e, c19700oY, c03wA00.A02);
                        int i3 = c03wA00.mOomScoreAdj;
                        if (i3 != Integer.MIN_VALUE) {
                            C19700oY.A02(AbstractC19630oQ.A2c, c19700oY, i3);
                        }
                        C19700oY.A02(AbstractC19630oQ.A2d, c19700oY, c03wA00.A01);
                    }
                });
            case 13:
                Integer num2 = C0RG.A0t;
                InterfaceC12750aj c17t = c21070r1.A0V;
                if (c17t == null) {
                    c17t = new C17T(c21070r1, 10);
                    c21070r1.A0V = c17t;
                }
                C04J c04j = new C04J();
                c04j.A00 = c17t;
                final boolean z3 = true;
                InterfaceC13230bV interfaceC13230bV2 = new InterfaceC13230bV(z3) { // from class: X.0pO
                    public final boolean A00;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0a;
                    }

                    {
                        this.A00 = z3;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:14:0x00cf  */
                    @Override // p000X.InterfaceC13230bV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                        C03A.A00();
                        C19610oM c19610oM = AbstractC19630oQ.A3L;
                        long[] jArr = C03A.A01;
                        C19700oY.A02(c19610oM, c19700oY, jArr[0]);
                        C19700oY.A02(AbstractC19630oQ.A3H, c19700oY, jArr[1]);
                        C19700oY.A02(AbstractC19630oQ.A3F, c19700oY, jArr[3]);
                        C19700oY.A02(AbstractC19630oQ.A3D, c19700oY, jArr[6]);
                        C19700oY.A02(AbstractC19630oQ.A3I, c19700oY, jArr[8] + jArr[9] + jArr[10] + jArr[11]);
                        C19700oY.A02(AbstractC19630oQ.A3G, c19700oY, jArr[2] + jArr[4] + jArr[5] + jArr[12]);
                        C19700oY.A02(AbstractC19630oQ.A3K, c19700oY, jArr[7]);
                        C19700oY.A02(AbstractC19630oQ.A3E, c19700oY, jArr[13]);
                        if (this.A00) {
                            C19700oY.A02(AbstractC19630oQ.A20, c19700oY, AddressSpace.getLargestChunkKb());
                        }
                        Runtime runtime = Runtime.getRuntime();
                        C19700oY.A02(AbstractC19630oQ.A1y, c19700oY, runtime.maxMemory());
                        C19700oY.A02(AbstractC19630oQ.A1z, c19700oY, runtime.totalMemory());
                        C19700oY.A02(AbstractC19630oQ.A1x, c19700oY, runtime.freeMemory());
                        if (!C03O.A00) {
                            int[] iArr = {Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED};
                            long[] jArr2 = new long[1];
                            if (AbstractC17930lJ.A01("/dev/memcg/memory.usage_in_bytes", iArr, jArr2)) {
                                long j = jArr2[0];
                                if (AbstractC17930lJ.A01("/dev/memcg/memory.memsw.usage_in_bytes", iArr, jArr2)) {
                                    long j2 = jArr2[0];
                                    C19700oY.A02(AbstractC19630oQ.A2N, c19700oY, j);
                                    C19700oY.A02(AbstractC19630oQ.A2M, c19700oY, j2);
                                } else {
                                    C03O.A00 = true;
                                }
                            }
                        }
                        long[] jArr3 = new long[1];
                        AbstractC17930lJ.A02("/proc/self/status", jArr3, C03P.A00);
                        C19700oY.A02(AbstractC19630oQ.A3M, c19700oY, jArr3[0]);
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num22) {
                        return false;
                    }
                };
                C20040p9 c20040p92 = new C20040p9();
                Application application4 = c21070r1.A08;
                C19960p0 c19960p02 = new C19960p0();
                c19960p02.A00 = application4;
                return new C19760oe(num2, c04j, interfaceC13230bV2, c20040p92, c19960p02, new C20250pV(), new InterfaceC13230bV() { // from class: X.0pR
                    public final int A00 = Process.myPid();

                    static {
                        String str2 = AbstractC12520aD.A02;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A0T;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public boolean BRP(Integer num22) {
                        return num22 == C0RG.A00;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
                        C03W c03wA00 = AbstractC12520aD.A00(Integer.toString(this.A00));
                        int i = c03wA00.mOomAdj;
                        if (i != Integer.MIN_VALUE) {
                            C19700oY.A02(AbstractC19630oQ.A2Z, c19700oY, i);
                        }
                        C19700oY.A02(AbstractC19630oQ.A2a, c19700oY, c03wA00.A00);
                        int i2 = c03wA00.mOomScore;
                        if (i2 != Integer.MIN_VALUE) {
                            C19700oY.A02(AbstractC19630oQ.A2b, c19700oY, i2);
                        }
                        C19700oY.A02(AbstractC19630oQ.A2e, c19700oY, c03wA00.A02);
                        int i3 = c03wA00.mOomScoreAdj;
                        if (i3 != Integer.MIN_VALUE) {
                            C19700oY.A02(AbstractC19630oQ.A2c, c19700oY, i3);
                        }
                        C19700oY.A02(AbstractC19630oQ.A2d, c19700oY, c03wA00.A01);
                    }
                });
            case 14:
                Integer num3 = C0RG.A14;
                InterfaceC12750aj c17t2 = c21070r1.A0V;
                if (c17t2 == null) {
                    c17t2 = new C17T(c21070r1, 10);
                    c21070r1.A0V = c17t2;
                }
                C04J c04j2 = new C04J();
                c04j2.A00 = c17t2;
                return new C19760oe(num3, c04j2);
            case 15:
            case 16:
                c21070r1.A08.getPackageName();
                return new C08380Ey();
            case 17:
                Application application5 = c21070r1.A08;
                EnumC22360tE enumC22360tE2 = EnumC22360tE.A0K;
                C19740oc c19740ocA042 = c21070r1.A09;
                if (c19740ocA042 == null) {
                    c19740ocA042 = c21070r1.A04();
                }
                return new C04L(application5, c19740ocA042, enumC22360tE2);
            case 18:
                C19740oc c19740ocA043 = c21070r1.A09;
                if (c19740ocA043 == null) {
                    c19740ocA043 = c21070r1.A04();
                }
                return new C04N(c19740ocA043);
            case 23:
                return null;
            case 24:
                final Application application6 = c21070r1.A08;
                final C0v3 c0v3A057 = c21070r1.A0B;
                if (c0v3A057 == null) {
                    c0v3A057 = c21070r1.A05();
                }
                final C19740oc c19740ocA044 = c21070r1.A09;
                if (c19740ocA044 == null) {
                    c19740ocA044 = c21070r1.A04();
                }
                return new InterfaceC21340rU(application6, c19740ocA044, c0v3A057) { // from class: X.0uB
                    public final Application A00;
                    public final C19740oc A01;
                    public final C0v3 A02;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0R;
                    }

                    {
                        this.A00 = application6;
                        this.A02 = c0v3A057;
                        this.A01 = c19740ocA044;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public void start() {
                        C19700oY c19700oYA00 = C19700oY.A00();
                        HashMap mapA03 = AbstractC19550oF.A03();
                        String str2 = (String) mapA03.get("fb.report_source");
                        if (!TextUtils.isEmpty(str2)) {
                            c19700oYA00.A0A(AbstractC19630oQ.A9g, str2);
                            String strA02 = AbstractC19550oF.A02(mapA03);
                            if (TextUtils.isEmpty(strA02)) {
                                File fileA0F = AnonymousClass001.A0F(this.A02.A06, "report_source");
                                c19700oYA00.A0B(C19690oW.A0A, EnumC20320pd.CRITICAL_REPORT, AnonymousClass001.A0F(fileA0F, "report_source_ref.txt"));
                            } else {
                                c19700oYA00.A0A(AbstractC19630oQ.A9i, strA02);
                            }
                        }
                        String str3 = (String) mapA03.get("fb.testing.build_target");
                        if (!TextUtils.isEmpty(str3)) {
                            c19700oYA00.A0A(AbstractC19630oQ.A7m, str3);
                        }
                        String str4 = (String) mapA03.get("ig.ig_server_rev_hash");
                        if (!TextUtils.isEmpty(str4)) {
                            c19700oYA00.A0A(AbstractC19630oQ.A6U, str4);
                        }
                        String strA022 = AbstractC12590aM.A02("fb.fury_stacktraces_filename");
                        if (!TextUtils.isEmpty(strA022)) {
                            File filesDir = this.A00.getFilesDir();
                            c19700oYA00.A0B(C19690oW.A06, EnumC20320pd.CRITICAL_REPORT, AnonymousClass001.A0F(filesDir, strA022));
                        }
                        C19740oc c19740oc = this.A01;
                        c19740oc.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, this);
                        c19740oc.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case 25:
                final Application application7 = c21070r1.A08;
                return new InterfaceC13230bV(application7) { // from class: X.0oy
                    public final Context A00;

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A1E;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:36:0x0136 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #2 {all -> 0x014c, blocks: (B:30:0x00f4, B:32:0x00f8, B:34:0x00fe, B:35:0x0114, B:36:0x0136), top: B:67:0x00f4 }] */
                    @Override // p000X.InterfaceC13230bV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws Throwable {
                        EGLSurface eGLSurface;
                        ActivityManager activityManager = (ActivityManager) this.A00.getSystemService("activity");
                        if (activityManager == null) {
                            return;
                        }
                        ConfigurationInfo deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo();
                        if (deviceConfigurationInfo != null) {
                            c19700oY.A0A(AbstractC19630oQ.A95, deviceConfigurationInfo.getGlEsVersion());
                        }
                        EGL10 egl10 = (EGL10) EGLContext.getEGL();
                        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
                        if (eGLDisplayEglGetDisplay == null || eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                            AbstractC23000uN.A00().C3q("EglDisplay", null, null);
                            return;
                        }
                        try {
                            if (egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                                int[] iArr = new int[1];
                                if (!egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, eGLConfigArr, 1, iArr) || iArr[0] == 0) {
                                    HashMap mapA0w = AnonymousClass001.A0w();
                                    AbstractC23000uN.A01("error", GLUtils.getEGLErrorString(egl10.eglGetError()), mapA0w).C3q("EglChooseConfig", null, mapA0w);
                                } else {
                                    EGLConfig eGLConfig = eGLConfigArr[0];
                                    if (eGLConfig == null) {
                                        AbstractC23000uN.A00().C3q("EglConfig", null, null);
                                    } else {
                                        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                                        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
                                        try {
                                            c19700oY.A0A(AbstractC19630oQ.A5t, egl10.eglQueryString(eGLDisplayEglGetDisplay, 12371));
                                            c19700oY.A0A(AbstractC19630oQ.A5u, egl10.eglQueryString(eGLDisplayEglGetDisplay, 12372));
                                            int[] iArr2 = new int[1];
                                            try {
                                                GLES20.glGenTextures(1, IntBuffer.wrap(iArr2));
                                                GLES20.glBindTexture(36197, iArr2[0]);
                                                int iGlGetError = GLES20.glGetError();
                                                if (iGlGetError != 0) {
                                                    HashMap mapA0w2 = AnonymousClass001.A0w();
                                                    AbstractC23000uN.A01("error", GLU.gluErrorString(iGlGetError), mapA0w2).C3q("GlTexture", null, mapA0w2);
                                                } else {
                                                    EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], new SurfaceTexture(iArr2[0]), null);
                                                    if (eGLSurfaceEglCreateWindowSurface != null) {
                                                        try {
                                                            if (eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE) {
                                                                int iEglGetError = egl10.eglGetError();
                                                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                                                AbstractC23000uN.A01("error", GLUtils.getEGLErrorString(iEglGetError), mapA0w3).C3q("EglCreateSurface", null, mapA0w3);
                                                                if (eGLSurfaceEglCreateWindowSurface != null) {
                                                                }
                                                            } else if (egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext)) {
                                                                c19700oY.A0A(AbstractC19630oQ.A94, GLES20.glGetString(7936));
                                                                c19700oY.A0A(AbstractC19630oQ.A96, GLES20.glGetString(7938));
                                                                c19700oY.A0A(AbstractC19630oQ.A93, GLES20.glGetString(7937));
                                                            } else {
                                                                HashMap mapA0w4 = AnonymousClass001.A0w();
                                                                AbstractC23000uN.A01("error", GLUtils.getEGLErrorString(egl10.eglGetError()), mapA0w4).C3q("EglMakeCurrent", null, mapA0w4);
                                                            }
                                                            EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
                                                            if (eGLSurfaceEglCreateWindowSurface != eGLSurface2) {
                                                                egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface2, eGLSurface2, eGLContext);
                                                                egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            if (eGLSurfaceEglCreateWindowSurface != null && eGLSurfaceEglCreateWindowSurface != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                                                                egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, eGLContext);
                                                                egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
                                                            }
                                                            GLES20.glDeleteTextures(1, IntBuffer.wrap(iArr2));
                                                            if (eGLContextEglCreateContext != null) {
                                                                egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                            }
                                                            egl10.eglTerminate(eGLDisplayEglGetDisplay);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                GLES20.glDeleteTextures(1, IntBuffer.wrap(iArr2));
                                                if (eGLContextEglCreateContext != null) {
                                                    egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                }
                            } else {
                                HashMap mapA0w5 = AnonymousClass001.A0w();
                                AbstractC23000uN.A01("error", GLUtils.getEGLErrorString(egl10.eglGetError()), mapA0w5).C3q("EglInit", null, mapA0w5);
                            }
                            egl10.eglTerminate(eGLDisplayEglGetDisplay);
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }

                    {
                        this.A00 = application7;
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num4) {
                        return false;
                    }
                };
            case 26:
                final Application application8 = c21070r1.A08;
                return new InterfaceC13230bV(application8, c21070r1, this) { // from class: X.0rr
                    public final Context A00;
                    public final /* synthetic */ C21070r1 A01;
                    public final /* synthetic */ C17Z A02;

                    {
                        this.A02 = this;
                        this.A01 = c21070r1;
                        this.A00 = application8;
                    }

                    public static void A01(C19700oY c19700oY) {
                        c19700oY.A0A(AbstractC19630oQ.A9v, Build.VERSION.SECURITY_PATCH);
                    }

                    @Override // p000X.InterfaceC13230bV
                    public Integer B1V() {
                        return C0RG.A07;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:31:0x00cf  */
                    @Override // p000X.InterfaceC13230bV
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws JSONException {
                        String str2;
                        c19700oY.A0A(AbstractC19630oQ.A5i, InterfaceC12750aj.A00(this.A01.A0M));
                        c19700oY.A0A(AbstractC19630oQ.A5k, Build.MODEL);
                        c19700oY.A0A(AbstractC19630oQ.A5l, Build.DEVICE);
                        c19700oY.A0A(AbstractC19630oQ.A5g, Build.BRAND);
                        c19700oY.A0A(AbstractC19630oQ.A5n, Build.VERSION.RELEASE);
                        c19700oY.A0A(AbstractC19630oQ.A5m, "Android");
                        ReportFieldString reportFieldString = AbstractC19630oQ.A3z;
                        String property = System.getProperty("java.boot.class.path");
                        if (property == null) {
                            str2 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        } else if (property.contains("/apex/com.android.art/javalib/core-libart.jar")) {
                            str2 = "ART_APEX";
                        } else if (property.contains("/system/framework/core-libart.jar")) {
                            str2 = "ART";
                        } else if (property.contains("/system/framework/core.jar")) {
                            str2 = "DALVIK";
                        }
                        c19700oY.A0A(reportFieldString, str2);
                        c19700oY.A0A(AbstractC19630oQ.A40, Build.VERSION.RELEASE);
                        ReportFieldString reportFieldString2 = AbstractC19630oQ.AA1;
                        C0GE c0ge = new C0GE();
                        c19700oY.A0A(reportFieldString2, AbstractC10760Rg.A0k(c0ge.A00, ":", c0ge.A01));
                        c19700oY.A07(AbstractC19630oQ.A09, AnonymousClass001.A1V("/apex/com.android.art/lib64/libart.so") ? true : AnonymousClass001.A1V("/apex/com.android.art/lib/libart.so") ? false : AnonymousClass001.A1V("/system/lib64/libc.so"));
                        c19700oY.A0A(AbstractC19630oQ.A3y, System.getProperty("os.version"));
                        int i = Build.VERSION.SDK_INT;
                        if (i < 30) {
                            if (i >= 29) {
                            }
                            A01(c19700oY);
                            A00(this.A00, c19700oY);
                        } else {
                            JSONObject jSONObjectA00 = C0GF.A00();
                            if (jSONObjectA00.length() > 0) {
                                c19700oY.A0A(AbstractC19630oQ.A9u, jSONObjectA00.toString());
                            }
                        }
                        C0GH.A00(this.A00, c19700oY);
                        A01(c19700oY);
                        A00(this.A00, c19700oY);
                    }

                    public static void A00(Context context, C19700oY c19700oY) {
                        PackageManager packageManager = context.getPackageManager();
                        if (packageManager != null) {
                            c19700oY.A07(AbstractC19630oQ.A07, packageManager.hasSystemFeature("android.hardware.ram.low"));
                        }
                    }

                    @Override // p000X.InterfaceC13230bV
                    public /* synthetic */ boolean BRP(Integer num4) {
                        return false;
                    }
                };
            case 27:
                if (C19520oC.A00() == null) {
                    C21590ru c21590ru = new C21590ru(c21070r1, this);
                    synchronized (C19520oC.class) {
                        C19520oC.A00 = c21590ru;
                    }
                }
                final C0v3 c0v3A058 = c21070r1.A0B;
                if (c0v3A058 == null) {
                    c0v3A058 = c21070r1.A05();
                }
                final C19740oc c19740ocA045 = c21070r1.A09;
                if (c19740ocA045 == null) {
                    c19740ocA045 = c21070r1.A04();
                }
                return new InterfaceC21340rU(c19740ocA045, c0v3A058) { // from class: X.0uH
                    public final C19740oc A00;
                    public final C0v3 A01;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0T;
                    }

                    {
                        this.A01 = c0v3A058;
                        this.A00 = c19740ocA045;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public void start() {
                        C19700oY c19700oYA00 = C19700oY.A00();
                        c19700oYA00.A0A(AbstractC19630oQ.A4p, this.A01.A08);
                        C19740oc c19740oc = this.A00;
                        c19740oc.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, this);
                        c19740oc.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case 28:
                C0v3 c0v3A059 = c21070r1.A0B;
                if (c0v3A059 == null) {
                    c0v3A059 = c21070r1.A05();
                }
                C19740oc c19740ocA046 = c21070r1.A09;
                if (c19740ocA046 == null) {
                    c19740ocA046 = c21070r1.A04();
                }
                return new InterfaceC21340rU(c19740ocA046, c0v3A059) { // from class: X.034
                    public final C19740oc A00;
                    public final C0v3 A01;

                    @Override // p000X.InterfaceC21340rU
                    public void start() {
                        C19700oY c19700oY = new C19700oY(null);
                        c19700oY.A0A(AbstractC19630oQ.A4p, this.A01.A08);
                        C19740oc c19740oc = this.A00;
                        EnumC20320pd enumC20320pd = EnumC20320pd.CRITICAL_REPORT;
                        c19740oc.A0E(enumC20320pd, this);
                        c19740oc.A08(c19700oY, enumC20320pd, this);
                        c19740oc.A0D(enumC20320pd, this);
                        EnumC20320pd enumC20320pd2 = EnumC20320pd.LARGE_REPORT;
                        c19740oc.A0E(enumC20320pd2, this);
                        c19740oc.A08(c19700oY, enumC20320pd2, this);
                        c19740oc.A0D(enumC20320pd2, this);
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0H;
                    }

                    public AnonymousClass034(C19740oc c19740ocA0462, C0v3 c0v3A0592) {
                        this.A01 = c0v3A0592;
                        this.A00 = c19740ocA0462;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case 29:
                C19740oc c19740ocA047 = c21070r1.A04();
                C10030Nx c10030Nx2 = new C10030Nx();
                c10030Nx2.A00 = c19740ocA047;
                c10030Nx = c10030Nx2;
                break;
            case 30:
                C19740oc c19740ocA048 = c21070r1.A04();
                C22550tZ c22550tZ = new C22550tZ();
                c22550tZ.A01 = c19740ocA048;
                c10030Nx = c22550tZ;
                break;
            case 31:
                C19740oc c19740ocA049 = c21070r1.A04();
                C21660s1 c21660s1 = C19510oB.A04;
                C22630th c22630th = new C22630th();
                c22630th.A00 = c19740ocA049;
                c22630th.A01 = c21660s1;
                c10030Nx = c22630th;
                break;
            case 32:
                C19740oc c19740ocA0410 = c21070r1.A09;
                if (c19740ocA0410 == null) {
                    c19740ocA0410 = c21070r1.A04();
                }
                return new InterfaceC21340rU(c19740ocA0410) { // from class: X.04W
                    public final C19740oc A00;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0Y;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public void start() {
                        C04X c04x = new C04X(this);
                        C04Y.A01.add(c04x);
                        Set set = C04Y.A00;
                        synchronized (set) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                it.next();
                                C04W c04w = c04x.A00;
                                C19700oY c19700oYA00 = C19700oY.A00();
                                try {
                                    Iterator it2 = Collections.unmodifiableSet(new HashSet(set)).iterator();
                                    if (it2.hasNext()) {
                                        it2.next();
                                        throw AnonymousClass001.A0R("mScopeName");
                                    }
                                    c19700oYA00.A0A(AbstractC19630oQ.AAa, AbstractC10760Rg.A0Z("[", "]").replace(",]", "]"));
                                    C19740oc c19740oc = c04w.A00;
                                    c19740oc.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, c04w);
                                    c19740oc.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, c04w);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }

                    public C04W(C19740oc c19740ocA04102) {
                        this.A00 = c19740ocA04102;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0v3 c0v3A0510 = c21070r1.A0B;
                if (c0v3A0510 == null) {
                    c0v3A0510 = c21070r1.A05();
                }
                C19740oc c19740ocA0411 = c21070r1.A09;
                if (c19740ocA0411 == null) {
                    c19740ocA0411 = c21070r1.A04();
                }
                return new C22840u7(c19740ocA0411, c0v3A0510);
            case 34:
                final C0v3 c0v3A0511 = c21070r1.A0B;
                if (c0v3A0511 == null) {
                    c0v3A0511 = c21070r1.A05();
                }
                return new InterfaceC21340rU(c0v3A0511) { // from class: X.0tP
                    public static C22470tP A01;
                    public final C0v3 A00;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A06;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public void start() {
                        A01 = this;
                    }

                    {
                        this.A00 = c0v3A0511;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Application application9 = c21070r1.A08;
                C19970p1 c19970p1 = new C19970p1();
                c19970p1.A00 = application9;
                return c19970p1;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C19740oc c19740ocA0412 = c21070r1.A09;
                if (c19740ocA0412 == null) {
                    c19740ocA0412 = c21070r1.A04();
                }
                return new AnonymousClass032(c19740ocA0412);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new C19880or(c21070r1.A08, C0RG.A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                File fileA035 = c21070r1.A05().A03("");
                if (fileA035 != null) {
                    C20010p5 c20010p5 = new C20010p5();
                    c20010p5.A00 = fileA035;
                    c10030Nx = c20010p5;
                    break;
                } else {
                    return null;
                }
            default:
                return null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c10030Nx;
    }
}

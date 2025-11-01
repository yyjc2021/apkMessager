package com.facebook.maps;

import android.app.Application;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.delegate.common.interfaces.MapOptions;
import com.facebook.maps.mapbox.common.FbMapboxMapOptions;
import com.facebook.maps.nativegk.GKToggleList;
import com.facebook.maps.ttrc.common.MapboxTTRC;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.LibraryLoader;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.camera.CameraPosition;
import com.mapbox.mapboxsdk.log.Logger;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.storage.FileSource;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.EnumSet;
import java.util.Queue;
import p000X.AbstractC165627oS;
import p000X.AbstractC22363AkO;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36439HSu;
import p000X.AbstractC44812L6r;
import p000X.AbstractC50866Og1;
import p000X.AbstractC50867Og2;
import p000X.AbstractC51389OsH;
import p000X.AbstractC85703yw;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C06D;
import p000X.C0AH;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SN;
import p000X.C125205uu;
import p000X.C125245uy;
import p000X.C14280dL;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C37736Hvn;
import p000X.C4D5;
import p000X.C51401OsX;
import p000X.C51612OwI;
import p000X.C51617OwN;
import p000X.C51620OwQ;
import p000X.C51628OwY;
import p000X.C51629OwZ;
import p000X.C52442PnS;
import p000X.C52629Pqb;
import p000X.C52731PsP;
import p000X.C53368QEd;
import p000X.C53370QEf;
import p000X.C53371QEg;
import p000X.C53507QKs;
import p000X.C53598QQw;
import p000X.C54333R1f;
import p000X.C54417R4z;
import p000X.C62112rg;
import p000X.ComponentCallbacksC54103QpC;
import p000X.EnumC39881IwQ;
import p000X.EnumC39989IyE;
import p000X.InterfaceC44224Kt6;
import p000X.InterfaceC44620Kze;
import p000X.InterfaceC55675Rmc;
import p000X.InterfaceC55973RtZ;
import p000X.InterfaceC56082RvX;
import p000X.NFF;
import p000X.Oqu;
import p000X.PaP;
import p000X.PaU;
import p000X.Pj1;
import p000X.QBV;
import p000X.QBW;
import p000X.QBX;
import p000X.QX3;
import p000X.R1X;
import p000X.R52;
import p000X.RFw;
import p000X.RGC;
import p000X.RGH;
import p000X.RKW;
import p000X.RunnableC54726RKj;
import p000X.ViewOnTouchListenerC54173Qxf;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class FbMapViewDelegate extends FrameLayout implements InterfaceC55675Rmc, InterfaceC44224Kt6 {
    public static boolean A0C;
    public InterfaceC55973RtZ A00;
    public MapOptions A01;
    public R1X A02;
    public boolean A03;
    public boolean A04;
    public NFF A05;
    public final C0M4 A06;
    public final C53368QEd A07;
    public final C37736Hvn A08;
    public final Queue A09;
    public final C0M4 A0A;
    public final C54333R1f A0B;

    public FbMapViewDelegate(Context context) {
        super(context);
        this.A09 = C18N.A11();
        this.A04 = true;
        this.A08 = AbstractC50866Og1.A0V(this, null);
        this.A0A = AbstractC93744aC.A0G();
        this.A07 = (C53368QEd) C272118f.A01(148552);
        this.A06 = C271818c.A00(16463);
        this.A0B = (C54333R1f) C272118f.A01(148497);
        AbstractC44812L6r.A1F(context);
        A00(19152862);
    }

    private void A00(int i) {
        Context context = getContext();
        this.A05 = (NFF) AbstractC272018e.A07(context, 132751);
        C53371QEg c53371QEg = (C53371QEg) AbstractC272018e.A05(148553);
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        UserFlowLogger userFlowLogger = (UserFlowLogger) C272118f.A01(65687);
        C0NH c0nh = (C0NH) this.A0A.get();
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(3, quickPerformanceLogger, userFlowLogger, c0nh, c53371QEg);
        R1X r1x = new R1X();
        Handler handlerA09 = AnonymousClass001.A09();
        r1x.A02 = handlerA09;
        r1x.A09 = new C53370QEf();
        RKW rkw = new RKW();
        rkw.A00 = AbstractC93734aB.A1C(r1x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1x.A07 = rkw;
        r1x.A0D = C0RG.A00;
        MapboxTTRC.initialize(c0nh, c53371QEg);
        r1x.A03 = this;
        C0SN c0sn = QBX.A00;
        MapboxTTRC.initialize(c0nh, c53371QEg);
        C52629Pqb c52629Pqb = new C52629Pqb();
        int i2 = C52629Pqb.A04;
        C52629Pqb.A04 = i2 + 1;
        c52629Pqb.A00 = i2;
        c52629Pqb.A01 = quickPerformanceLogger;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1x.A0A = c52629Pqb;
        C52442PnS c52442PnS = new C52442PnS();
        c52442PnS.A01 = userFlowLogger;
        r1x.A0B = c52442PnS;
        handlerA09.postDelayed(rkw, 500L);
        r1x.A01 = context;
        r1x.A0E = true;
        r1x.A04 = C273318u.A01(context, 65552);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = r1x;
        synchronized (MapboxTTRC.class) {
            C125245uy c125245uyA02 = ((C125205uu) C273418w.A0D(MapboxTTRC.sTTRCTraceProvider.A00)).A02(i);
            if (MapboxTTRC.sTTRCTrace != null) {
                MapboxTTRC.fail("trace in progress already");
            }
            MapboxTTRC.sTTRCTrace = c125245uyA02;
            c125245uyA02.A7e("style_loaded");
            MapboxTTRC.sTTRCTrace.A7e("map_rendered");
        }
        this.A05.A01();
        A06(this);
    }

    public final void A01() {
        InterfaceC44620Kze interfaceC44620Kze;
        R1X r1x = this.A02;
        if (r1x != null && (interfaceC44620Kze = r1x.A06) != null) {
            String str = "mapDelegate";
            LatLngBounds latLngBoundsA00 = C53598QQw.A00(interfaceC44620Kze);
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(r1x.A04);
            QX3 qx3 = r1x.A0C;
            if (qx3 == null) {
                str = "falcoLogger";
            } else {
                InterfaceC44620Kze interfaceC44620Kze2 = r1x.A06;
                if (interfaceC44620Kze2 != null) {
                    double dA00 = R1X.A00(interfaceC44620Kze2);
                    LatLng latLng = latLngBoundsA00.A00;
                    double d = latLng.A00;
                    LatLng latLng2 = latLngBoundsA00.A01;
                    double d2 = latLng2.A01;
                    double d3 = latLng2.A00;
                    double d4 = latLng.A01;
                    if (r1x.A06 != null) {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(qx3.A01), C18M.A00(1288));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("map_sessionid", qx3.A04);
                            c62112rgA0A.A7f("map_type", "fb_vector");
                            c62112rgA0A.A5q(qx3.A00, "surface");
                            c62112rgA0A.A7f("entry_point", qx3.A02);
                            c62112rgA0A.A5g("zoom_level", Double.valueOf(dA00));
                            AbstractC50867Og2.A0v(C51612OwI.A00(d, d2), c62112rgA0A, Double.valueOf(d3), d4);
                            c62112rgA0A.A6Z("presented_ids", null);
                            c62112rgA0A.A7u("presented_cluster_ids", null);
                            c62112rgA0A.A7h(null, "extra_struct");
                            c62112rgA0A.Beo();
                        }
                        C0SN c0sn = QBX.A00;
                        MapboxTTRC.cancel("maps_perf_logger_on_destroy");
                        C52442PnS c52442PnS = r1x.A0B;
                        UserFlowLogger userFlowLogger = c52442PnS.A01;
                        if (userFlowLogger != null) {
                            userFlowLogger.flowEndSuccess(c52442PnS.A00);
                        }
                        c52442PnS.A01 = null;
                        r1x.A02.removeCallbacksAndMessages(null);
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        InterfaceC55973RtZ interfaceC55973RtZ = this.A00;
        if (interfaceC55973RtZ != null) {
            interfaceC55973RtZ.onDestroy();
        }
    }

    public final void A02() {
        R1X r1x;
        if (this.A00 == null || (r1x = this.A02) == null) {
            return;
        }
        r1x.markerStart(19136515);
        this.A02.Bik(19136515);
    }

    public final void A03() {
        R1X r1x;
        if (this.A00 == null || (r1x = this.A02) == null) {
            return;
        }
        r1x.markerStart(19136514);
        try {
            this.A00.onStart();
        } finally {
            this.A02.Bik(19136514);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A04(Bundle bundle) {
        Pj1 pj1;
        InterfaceC55973RtZ paU;
        CameraPosition cameraPositionBuild;
        MapOptions mapOptions = this.A01;
        if (mapOptions == null) {
            throw AnonymousClass001.A0P("Must provide map options before onCreate()");
        }
        R1X r1x = this.A02;
        if (r1x == null) {
            throw AnonymousClass001.A0P("Must call setMapLogger() before onCreate()");
        }
        EnumC39989IyE enumC39989IyE = mapOptions.A04;
        String str = mapOptions.A08;
        if (str == null || str.isEmpty()) {
            throw AnonymousClass001.A0L("Must set a surface in MapOptions");
        }
        if (enumC39989IyE == EnumC39989IyE.UNKNOWN) {
            throw AnonymousClass001.A0L("Must set a renderer in MapOptions");
        }
        Pj1[] pj1ArrValues = Pj1.values();
        int length = pj1ArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                pj1 = Pj1.A01;
                break;
            }
            pj1 = pj1ArrValues[i];
            if (pj1.mValue.equals(str)) {
                break;
            } else {
                i++;
            }
        }
        EnumC39989IyE enumC39989IyE2 = mapOptions.A04;
        EnumC39989IyE enumC39989IyE3 = EnumC39989IyE.MAPBOX;
        String str2 = enumC39989IyE2 == enumC39989IyE3 ? "fb_vector" : "fb_raster";
        boolean z = r1x.A0E;
        QX3 qx3 = new QX3();
        qx3.A00 = pj1;
        qx3.A02 = str;
        qx3.A03 = str2;
        qx3.A05 = z;
        qx3.A01 = AbstractC93734aB.A0X();
        qx3.A04 = C18P.A0i();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1x.A0C = qx3;
        EnumC39989IyE enumC39989IyE4 = mapOptions.A04;
        r1x.A08 = enumC39989IyE4;
        String string = enumC39989IyE4.toString();
        String str3 = mapOptions.A08;
        String str4 = mapOptions.A06;
        C0SN c0sn = QBX.A00;
        boolean zA0Q = C24750yX.A0Q(0, string, str3);
        boolean zContains = c0sn.contains(str3);
        synchronized (MapboxTTRC.class) {
            C4D5 c4d5 = MapboxTTRC.sTTRCTrace;
            if (c4d5 != null) {
                if (zContains) {
                    c4d5.A7e("midgard_data_done");
                }
                MarkerEditor markerEditorDLt = MapboxTTRC.sTTRCTrace.DLt();
                markerEditorDLt.point("map_code_start");
                markerEditorDLt.annotate("surface", str3);
                markerEditorDLt.annotate(Property.SYMBOL_Z_ORDER_SOURCE, string);
                if (str4 == null) {
                    str4 = "unset";
                }
                markerEditorDLt.annotate("entry_point", str4);
                markerEditorDLt.markerEditingCompleted();
            }
        }
        C52629Pqb c52629Pqb = r1x.A0A;
        c52629Pqb.A02 = string;
        c52629Pqb.A03 = str3;
        C52442PnS c52442PnS = r1x.A0B;
        UserFlowLogger userFlowLogger = c52442PnS.A01;
        if (userFlowLogger != null) {
            long jGenerateNewFlowId = userFlowLogger.generateNewFlowId(19146604);
            c52442PnS.A00 = jGenerateNewFlowId;
            userFlowLogger.flowStart(jGenerateNewFlowId, new UserFlowConfig.UserFlowConfigBuilder(str3, false).build());
            UserFlowLogger userFlowLogger2 = c52442PnS.A01;
            if (userFlowLogger2 != null) {
                userFlowLogger2.flowAnnotate(c52442PnS.A00, Property.SYMBOL_Z_ORDER_SOURCE, string);
            }
            UserFlowLogger userFlowLogger3 = c52442PnS.A01;
            if (userFlowLogger3 != null) {
                userFlowLogger3.flowAnnotate(c52442PnS.A00, "surface", str3);
            }
        }
        r1x.markerStart(19136523);
        this.A02.markerStart(19136513);
        try {
            C06D.A02(this.A02);
            if (mapOptions.A04 == enumC39989IyE3) {
                Context context = getContext();
                AbstractC93744aC.A17(context);
                if (!A0C) {
                    A0C = zA0Q;
                    synchronized (QBV.class) {
                        try {
                            if (!QBV.A00) {
                                QBV.A00 = zA0Q;
                                synchronized (QBW.class) {
                                    if (!QBW.A00) {
                                        QBW.A00 = zA0Q;
                                        LibraryLoader.loader = new PaP();
                                        Logger.logger = new RFw();
                                    }
                                }
                                Application applicationA00 = C14280dL.A00();
                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                String strBGD = mobileConfigUnsafeContext.BGD(36875412382548505L);
                                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36312462429328593L);
                                int iAxI = (int) mobileConfigUnsafeContext.AxI(36593937405970325L);
                                boolean zAc42 = mobileConfigUnsafeContext.Ac4(36312462429852882L);
                                GKToggleList.setThreadPriorityValueForAndroidThreadPriorityExperiment(iAxI);
                                GKToggleList.useFbCache(zAc42);
                                FileSource.sPersistCacheAcrossLogouts = zAc4;
                                Mapbox.getInstance(applicationA00, strBGD);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    PaU.A0D = this.A07;
                }
                if (mapOptions.A02 != zA0Q || mapOptions.A0H || mapOptions.A0I) {
                    throw AnonymousClass001.A0q("t21835936");
                }
                FbMapboxMapOptions fbMapboxMapOptions = new FbMapboxMapOptions();
                String strA00 = mapOptions.A07;
                fbMapboxMapOptions.A02 = strA00;
                if (strA00 != null) {
                    strA00 = fbMapboxMapOptions.A00(strA00);
                    fbMapboxMapOptions.A02 = strA00;
                }
                fbMapboxMapOptions.A00 = Boolean.valueOf(mapOptions.A0A);
                fbMapboxMapOptions.A03 = mapOptions.A08;
                if (strA00 != null) {
                    strA00 = fbMapboxMapOptions.A00(strA00);
                    fbMapboxMapOptions.A02 = strA00;
                }
                String str5 = mapOptions.A06;
                if (str5 != null && !str5.isEmpty()) {
                    fbMapboxMapOptions.A01 = str5;
                    if (strA00 != null) {
                        fbMapboxMapOptions.A02 = fbMapboxMapOptions.A00(strA00);
                    }
                }
                fbMapboxMapOptions.A04 = mapOptions.A0B;
                com.facebook.android.maps.model.CameraPosition cameraPosition = mapOptions.A03;
                if (cameraPosition == null) {
                    cameraPositionBuild = null;
                } else {
                    CameraPosition.Builder builder = new CameraPosition.Builder();
                    builder.bearing(cameraPosition.A00);
                    LatLng latLng = cameraPosition.A03;
                    builder.target = latLng == null ? null : new com.mapbox.mapboxsdk.geometry.LatLng(latLng.A00, latLng.A01);
                    builder.tilt(cameraPosition.A01);
                    builder.zoom = cameraPosition.A02;
                    cameraPositionBuild = builder.build();
                }
                fbMapboxMapOptions.cameraPosition = cameraPositionBuild;
                fbMapboxMapOptions.compassEnabled = mapOptions.A09;
                fbMapboxMapOptions.scrollGesturesEnabled = mapOptions.A0E;
                fbMapboxMapOptions.rotateGesturesEnabled = mapOptions.A0D;
                fbMapboxMapOptions.tiltGesturesEnabled = mapOptions.A0G;
                fbMapboxMapOptions.zoomGesturesEnabled = mapOptions.A0J;
                fbMapboxMapOptions.prefetchesTiles = mapOptions.A0C;
                fbMapboxMapOptions.maxZoom = mapOptions.A00;
                fbMapboxMapOptions.minZoom = mapOptions.A01;
                fbMapboxMapOptions.textureMode = mapOptions.A0F;
                paU = new PaU(context, fbMapboxMapOptions, mapOptions.A05);
            } else {
                double d = AbstractC51389OsH.A0p;
                Context context2 = getContext();
                C53507QKs c53507QKs = new C53507QKs();
                c53507QKs.A03 = mapOptions.A03;
                c53507QKs.A07 = mapOptions.A09;
                c53507QKs.A02 = mapOptions.A02;
                c53507QKs.A09 = mapOptions.A0D;
                c53507QKs.A0A = mapOptions.A0E;
                c53507QKs.A0B = mapOptions.A0J;
                c53507QKs.A00 = mapOptions.A00;
                c53507QKs.A01 = mapOptions.A01;
                c53507QKs.A06 = mapOptions.A08;
                String str6 = mapOptions.A06;
                if (str6 != null && str6.length() > 0) {
                    c53507QKs.A05 = str6;
                }
                c53507QKs.A04 = mapOptions.A05;
                c53507QKs.A08 = mapOptions.A0A;
                C24750yX.A0G(context2, zA0Q ? 1 : 0);
                C51620OwQ c51620OwQ = new C51620OwQ(context2);
                c51620OwQ.A0b = EnumSet.of(EnumC39881IwQ.A00);
                c51620OwQ.A0R = new Paint(2);
                c51620OwQ.A0D = -987675;
                c51620OwQ.A0S = AbstractC36435HSq.A0a();
                c51620OwQ.A0P = AbstractC36435HSq.A0T();
                c51620OwQ.A0Q = AbstractC36435HSq.A0T();
                c51620OwQ.A0l = new float[2];
                c51620OwQ.A0m = new float[4];
                ((AbstractC51389OsH) c51620OwQ).A02 = 0.5d;
                ((AbstractC51389OsH) c51620OwQ).A03 = 0.5d;
                c51620OwQ.A0J = SystemClock.uptimeMillis();
                c51620OwQ.A0a = InterfaceC56082RvX.A00;
                c51620OwQ.A0N = new ComponentCallbacksC54103QpC(c51620OwQ);
                c51620OwQ.A0M = new Oqu(c51620OwQ, 0);
                if ("FacebookMapOptions.java".equals(c53507QKs.A05) && "AbstractRasterMapView.java".length() > 0) {
                    c53507QKs.A05 = "AbstractRasterMapView.java";
                }
                c51620OwQ.A0I = System.nanoTime();
                c51620OwQ.setWillNotDraw(false);
                c51620OwQ.A0O = context2;
                c51620OwQ.A0U = c53507QKs;
                boolean z2 = c53507QKs.A08;
                c53507QKs.A08 = z2;
                c51620OwQ.A0D = z2 ? -15789542 : -987675;
                C52731PsP c52731PsP = new C52731PsP();
                c52731PsP.A06 = 1.0f;
                c52731PsP.A0X = new float[2];
                c52731PsP.A09 = 1.0f;
                c52731PsP.A07 = 1.0f;
                c52731PsP.A0Q = new C51628OwY(c52731PsP);
                c52731PsP.A0P = new C51629OwZ(c52731PsP);
                c52731PsP.A0O = c51620OwQ;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
                c52731PsP.A0H = viewConfiguration.getScaledTouchSlop();
                c52731PsP.A0J = ViewConfiguration.getLongPressTimeout();
                c52731PsP.A0F = ViewConfiguration.getDoubleTapTimeout();
                c52731PsP.A0E = viewConfiguration.getScaledDoubleTapSlop();
                c52731PsP.A08 = viewConfiguration.getScaledMinimumFlingVelocity();
                c52731PsP.A0V = context2.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch.distinct");
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51620OwQ.A0Z = c52731PsP;
                Matrix matrix = c51620OwQ.A0Q;
                c52731PsP.A0M = matrix;
                c52731PsP.A09 = 0.87f;
                c52731PsP.A07 = 0.85f;
                C51401OsX c51401OsX = new C51401OsX(c51620OwQ);
                c51401OsX.A00 = c51620OwQ;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51620OwQ.A0W = c51401OsX;
                C0AH.A0B(c51620OwQ, c51401OsX);
                c51620OwQ.A0f = c51620OwQ.A0O.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch.distinct");
                RunnableC54726RKj runnableC54726RKj = new RunnableC54726RKj();
                runnableC54726RKj.A0E = new float[2];
                runnableC54726RKj.A05 = c51620OwQ;
                runnableC54726RKj.A07 = c51620OwQ;
                OverScroller overScroller = new OverScroller(c51620OwQ.getContext());
                runnableC54726RKj.A06 = overScroller;
                overScroller.setFriction(0.035f);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51620OwQ.A0Y = runnableC54726RKj;
                runnableC54726RKj.A04 = matrix;
                AbstractC85703yw.A09.add(AbstractC93734aB.A1C(c51620OwQ));
                AbstractC85703yw.A03(false);
                c51620OwQ.A0k = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51620OwQ.A03 = zA0Q;
                c51620OwQ.Axq(new R52(c51620OwQ, 0));
                C37736Hvn c37736Hvn = this.A08;
                c51620OwQ.A01 = c37736Hvn;
                C51617OwN c51617OwN = c51620OwQ.A00;
                paU = c51620OwQ;
                if (c51617OwN != null) {
                    c51617OwN.A07 = c37736Hvn;
                    paU = c51620OwQ;
                }
            }
            this.A00 = paU;
            paU.onCreate(bundle);
            InterfaceC55973RtZ interfaceC55973RtZ = this.A00;
            interfaceC55973RtZ.D17(this.A02);
            addView((View) interfaceC55973RtZ);
            if (!this.A04) {
                ((View) this.A00).setVisibility(8);
            }
            A06(new R52(this, zA0Q ? 1 : 0));
            EnumC39989IyE enumC39989IyE5 = mapOptions.A04;
            if (EnumC39989IyE.FACEBOOK.equals(enumC39989IyE5)) {
                this.A03 = zA0Q;
            } else {
                InterfaceC55973RtZ interfaceC55973RtZ2 = this.A00;
                PaU paU2 = (interfaceC55973RtZ2 == null || enumC39989IyE5 != enumC39989IyE3) ? null : (PaU) interfaceC55973RtZ2;
                if (enumC39989IyE3.equals(enumC39989IyE5) && paU2 != null) {
                    paU2.setOnTouchListener(new ViewOnTouchListenerC54173Qxf(this, zA0Q ? 1 : 0));
                }
            }
        } finally {
            this.A02.Bik(19136513);
        }
    }

    public final void A05(Bundle bundle) {
        C06D.A02(this.A00);
        MapOptions mapOptions = this.A01;
        C06D.A02(mapOptions);
        bundle.putString("state_map_source", mapOptions.A04.toString());
        this.A00.onSaveInstanceState(bundle);
    }

    public final void A06(InterfaceC55675Rmc interfaceC55675Rmc) {
        InterfaceC55973RtZ interfaceC55973RtZ = this.A00;
        if (interfaceC55973RtZ != null) {
            interfaceC55973RtZ.Axq(interfaceC55675Rmc);
        } else {
            this.A09.add(interfaceC55675Rmc);
        }
    }

    @Override // p000X.InterfaceC44224Kt6
    public boolean ADd(Integer num) {
        return this.A03;
    }

    @Override // p000X.InterfaceC55675Rmc
    public void CDj(InterfaceC44620Kze interfaceC44620Kze) {
        if (this.A01.A04 == EnumC39989IyE.MAPBOX) {
            MapboxMap mapboxMap = ((C54417R4z) interfaceC44620Kze).A04;
            C54333R1f c54333R1f = this.A0B;
            C24750yX.A0G(mapboxMap, 0);
            c54333R1f.A01.add(AbstractC93734aB.A1C(mapboxMap));
            mapboxMap.addOnCameraIdleListener(new RGC(this));
            AbstractC36439HSu.A1A(this);
            mapboxMap.addOnCameraMoveStartedListener(new RGH(this));
        }
    }

    @Override // android.view.View
    public boolean isEnabled() {
        Object obj = this.A00;
        if (obj != null) {
            this.A04 = AnonymousClass001.A1O(((View) obj).getVisibility());
        }
        return this.A04;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.A04 = z;
        InterfaceC55973RtZ interfaceC55973RtZ = this.A00;
        if (interfaceC55973RtZ != null) {
            ((View) interfaceC55973RtZ).setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        }
    }

    public FbMapViewDelegate(Context context, MapOptions mapOptions, int i) {
        super(context);
        this.A09 = C18N.A11();
        this.A04 = true;
        this.A08 = AbstractC50866Og1.A0V(this, mapOptions);
        this.A0A = AbstractC93744aC.A0G();
        this.A07 = (C53368QEd) C272118f.A01(148552);
        this.A06 = C271818c.A00(16463);
        this.A0B = (C54333R1f) C272118f.A01(148497);
        AbstractC44812L6r.A1F(context);
        A00(i);
    }

    public FbMapViewDelegate(Context context, MapOptions mapOptions) {
        super(context);
        this.A09 = C18N.A11();
        this.A04 = true;
        this.A08 = AbstractC50866Og1.A0V(this, mapOptions);
        this.A0A = AbstractC93744aC.A0G();
        this.A07 = (C53368QEd) C272118f.A01(148552);
        this.A06 = C271818c.A00(16463);
        this.A0B = (C54333R1f) C272118f.A01(148497);
        AbstractC44812L6r.A1F(context);
        A00(19152862);
    }

    public FbMapViewDelegate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A09 = C18N.A11();
        this.A04 = true;
        this.A08 = AbstractC50866Og1.A0V(this, MapOptions.A00(attributeSet));
        this.A0A = AbstractC93744aC.A0G();
        this.A07 = (C53368QEd) C272118f.A01(148552);
        this.A06 = C271818c.A00(16463);
        this.A0B = (C54333R1f) C272118f.A01(148497);
        AbstractC44812L6r.A1F(context);
        A00(19152862);
    }
}

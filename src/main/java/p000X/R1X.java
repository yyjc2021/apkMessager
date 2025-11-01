package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.facebook.android.maps.model.LatLngBounds;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.maps.ttrc.common.MapboxTTRC;
import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.reliability.UserFlowLogger;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R1X implements InterfaceC56082RvX, InterfaceC55671RmY {
    public float A00;
    public Context A01;
    public Handler A02;
    public View A03;
    public C273418w A04;
    public InterfaceC44620Kze A05;
    public InterfaceC44620Kze A06;
    public RKW A07;
    public EnumC39989IyE A08;
    public C53370QEf A09;
    public C52629Pqb A0A;
    public C52442PnS A0B;
    public QX3 A0C;
    public Integer A0D;
    public boolean A0E;
    public boolean A0F;
    public CameraPosition A0G;

    public static final double A00(InterfaceC44620Kze interfaceC44620Kze) {
        if (interfaceC44620Kze.Add() != null) {
            return r0.A02;
        }
        return -1.0d;
    }

    public void A01() {
        InterfaceC44620Kze interfaceC44620Kze = this.A06;
        String str = "mapDelegate";
        if (interfaceC44620Kze != null) {
            LatLngBounds latLngBoundsA00 = C53598QQw.A00(interfaceC44620Kze);
            FbUserSession fbUserSession = C19p.A07;
            AbstractC93754aD.A1E(this.A04);
            QX3 qx3 = this.A0C;
            if (qx3 == null) {
                str = "falcoLogger";
            } else {
                InterfaceC44620Kze interfaceC44620Kze2 = this.A06;
                if (interfaceC44620Kze2 != null) {
                    double dA00 = A00(interfaceC44620Kze2);
                    LatLng latLng = latLngBoundsA00.A00;
                    double d = latLng.A00;
                    LatLng latLng2 = latLngBoundsA00.A01;
                    double d2 = latLng2.A01;
                    double d3 = latLng2.A00;
                    double d4 = latLng.A01;
                    InterfaceC44620Kze interfaceC44620Kze3 = this.A06;
                    if (interfaceC44620Kze3 != null) {
                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(qx3.A01), C18M.A00(1289));
                        Map mapA00 = QX3.A00(interfaceC44620Kze3, qx3);
                        if (c62112rgA0A.isSampled()) {
                            QX3.A01(c62112rgA0A, qx3, dA00);
                            AbstractC50867Og2.A0v(C51612OwI.A00(d, d2), c62112rgA0A, Double.valueOf(d3), d4);
                            c62112rgA0A.A6Z("presented_ids", mapA00);
                            c62112rgA0A.A7u("presented_cluster_ids", null);
                            c62112rgA0A.A7h(null, "extra_struct");
                            c62112rgA0A.Beo();
                        }
                        C0SN c0sn = QBX.A00;
                        synchronized (MapboxTTRC.class) {
                            C4D5 c4d5 = MapboxTTRC.sTTRCTrace;
                            if (c4d5 != null) {
                                c4d5.BiY("uncat_unrequested_resp_count", MapboxTTRC.sUncategorizedResponseCount);
                                Iterator itA12 = AnonymousClass001.A12(MapboxTTRC.mSeenUrls);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    MapboxTTRC.sTTRCTrace.BiY(AbstractC10760Rg.A0k(((EnumC52238Phi) entryA13.getKey()).markerName, "_", "unrequested_resp_count"), ((QNY) entryA13.getValue()).A01);
                                }
                                MapboxTTRC.sTTRCTrace.BiY("midgard_unrequested_resp_count", MapboxTTRC.sMidgardRequests.A01);
                                MapboxTTRC.sTTRCTrace.DD5("map_rendered");
                            }
                        }
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56082RvX
    public void Bik(int i) {
        C52629Pqb c52629Pqb = this.A0A;
        c52629Pqb.A01.markerEnd(i, c52629Pqb.A00, (short) 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00c7  */
    @Override // p000X.InterfaceC55671RmY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bsj(CameraPosition cameraPosition) {
        float f;
        float f2;
        C24750yX.A0G(cameraPosition, 0);
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A04);
        CameraPosition cameraPosition2 = this.A0G;
        if (cameraPosition2 != null) {
            if (C24750yX.areEqual(cameraPosition2.A03, cameraPosition.A03)) {
                f = cameraPosition2.A02;
                f2 = cameraPosition.A02;
                if (f < f2) {
                    InterfaceC44620Kze interfaceC44620Kze = this.A06;
                    if (interfaceC44620Kze != null) {
                        LatLngBounds latLngBoundsA00 = C53598QQw.A00(interfaceC44620Kze);
                        QX3 qx3 = this.A0C;
                        if (qx3 != null) {
                            InterfaceC44620Kze interfaceC44620Kze2 = this.A06;
                            if (interfaceC44620Kze2 != null) {
                                double dA00 = A00(interfaceC44620Kze2);
                                LatLng latLng = latLngBoundsA00.A00;
                                double d = latLng.A00;
                                LatLng latLng2 = latLngBoundsA00.A01;
                                double d2 = latLng2.A01;
                                double d3 = latLng2.A00;
                                double d4 = latLng.A01;
                                InterfaceC44620Kze interfaceC44620Kze3 = this.A06;
                                if (interfaceC44620Kze3 != null) {
                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(qx3.A01), C18M.A00(1292));
                                    Map mapA00 = QX3.A00(interfaceC44620Kze3, qx3);
                                    if (c62112rgA0A.isSampled()) {
                                        QX3.A01(c62112rgA0A, qx3, dA00);
                                        AbstractC50867Og2.A0v(C51612OwI.A00(d, d2), c62112rgA0A, Double.valueOf(d3), d4);
                                        c62112rgA0A.A6Z("presented_ids", mapA00);
                                        c62112rgA0A.A7u("presented_cluster_ids", null);
                                        c62112rgA0A.A7h(null, "extra_struct");
                                        c62112rgA0A.Beo();
                                    }
                                    if (f > f2) {
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("falcoLogger");
                    }
                    C24750yX.A0O("mapDelegate");
                } else if (f > f2) {
                    InterfaceC44620Kze interfaceC44620Kze4 = this.A06;
                    if (interfaceC44620Kze4 != null) {
                        LatLngBounds latLngBoundsA002 = C53598QQw.A00(interfaceC44620Kze4);
                        QX3 qx32 = this.A0C;
                        if (qx32 != null) {
                            InterfaceC44620Kze interfaceC44620Kze5 = this.A06;
                            if (interfaceC44620Kze5 != null) {
                                double dA002 = A00(interfaceC44620Kze5);
                                LatLng latLng3 = latLngBoundsA002.A00;
                                double d5 = latLng3.A00;
                                LatLng latLng4 = latLngBoundsA002.A01;
                                double d6 = latLng4.A01;
                                double d7 = latLng4.A00;
                                double d8 = latLng3.A01;
                                InterfaceC44620Kze interfaceC44620Kze6 = this.A06;
                                if (interfaceC44620Kze6 != null) {
                                    C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(qx32.A01), C18M.A00(1293));
                                    Map mapA002 = QX3.A00(interfaceC44620Kze6, qx32);
                                    if (c62112rgA0A2.isSampled()) {
                                        QX3.A01(c62112rgA0A2, qx32, dA002);
                                        AbstractC50867Og2.A0v(C51612OwI.A00(d5, d6), c62112rgA0A2, Double.valueOf(d7), d8);
                                        c62112rgA0A2.A6Z("presented_ids", mapA002);
                                        c62112rgA0A2.A7u("presented_cluster_ids", null);
                                        c62112rgA0A2.A7h(null, "extra_struct");
                                        c62112rgA0A2.Beo();
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("falcoLogger");
                    }
                    C24750yX.A0O("mapDelegate");
                }
            } else {
                InterfaceC44620Kze interfaceC44620Kze7 = this.A06;
                if (interfaceC44620Kze7 != null) {
                    LatLngBounds latLngBoundsA003 = C53598QQw.A00(interfaceC44620Kze7);
                    QX3 qx33 = this.A0C;
                    if (qx33 != null) {
                        InterfaceC44620Kze interfaceC44620Kze8 = this.A06;
                        if (interfaceC44620Kze8 != null) {
                            double dA003 = A00(interfaceC44620Kze8);
                            LatLng latLng5 = latLngBoundsA003.A00;
                            double d9 = latLng5.A00;
                            LatLng latLng6 = latLngBoundsA003.A01;
                            double d10 = latLng6.A01;
                            double d11 = latLng6.A00;
                            double d12 = latLng5.A01;
                            InterfaceC44620Kze interfaceC44620Kze9 = this.A06;
                            if (interfaceC44620Kze9 != null) {
                                LatLng latLng7 = cameraPosition2.A03;
                                double d13 = latLng7.A00;
                                LatLng latLng8 = cameraPosition.A03;
                                double d14 = d13 - latLng8.A00;
                                double d15 = latLng7.A01 - latLng8.A01;
                                String str = Math.abs(d14) > Math.abs(d15) ? d14 < 0.0d ? "N" : "S" : d15 < 0.0d ? "E" : "W";
                                C62112rg c62112rgA0A3 = C18O.A0A(C273418w.A03(qx33.A01), C18M.A00(1291));
                                Map mapA003 = QX3.A00(interfaceC44620Kze9, qx33);
                                if (c62112rgA0A3.isSampled()) {
                                    QX3.A01(c62112rgA0A3, qx33, dA003);
                                    AbstractC50867Og2.A0v(C51612OwI.A00(d9, d10), c62112rgA0A3, Double.valueOf(d11), d12);
                                    c62112rgA0A3.A6Z("presented_ids", mapA003);
                                    c62112rgA0A3.A7u("presented_cluster_ids", null);
                                    C51587Ovt c51587Ovt = new C51587Ovt();
                                    c51587Ovt.A07("pan_direction", str);
                                    c62112rgA0A3.A7h(c51587Ovt, "extra_struct");
                                    c62112rgA0A3.Beo();
                                }
                                f = cameraPosition2.A02;
                                f2 = cameraPosition.A02;
                                if (f < f2) {
                                }
                            }
                        }
                    }
                    C24750yX.A0O("falcoLogger");
                }
                C24750yX.A0O("mapDelegate");
            }
            throw C0RU.createAndThrow();
        }
        this.A0G = cameraPosition;
        if (this.A0F) {
            return;
        }
        this.A0F = true;
        C52442PnS c52442PnS = this.A0B;
        float f3 = cameraPosition.A02;
        UserFlowLogger userFlowLogger = c52442PnS.A01;
        if (userFlowLogger != null) {
            userFlowLogger.flowAnnotate(c52442PnS.A00, "initial_zoom", f3);
        }
        this.A00 = f3;
    }

    @Override // p000X.InterfaceC56082RvX
    public void Cv4(String str) {
        float f;
        PointEditor pointEditorMarkPointWithEditor;
        if (this.A0F) {
            if (str.equals("zoom")) {
                C06D.A02(this.A05);
                CameraPosition cameraPositionAdd = this.A05.Add();
                if (cameraPositionAdd == null) {
                    return;
                }
                f = cameraPositionAdd.A02;
                if (f == Float.MIN_VALUE) {
                    return;
                }
                float f2 = this.A00;
                if (f == f2) {
                    return;
                }
                String str2 = f > f2 ? "zoom_in" : "zoom_out";
                C52442PnS c52442PnS = this.A0B;
                UserFlowLogger userFlowLogger = c52442PnS.A01;
                if (userFlowLogger != null) {
                    pointEditorMarkPointWithEditor = userFlowLogger.markPointWithEditor(c52442PnS.A00, str2);
                    pointEditorMarkPointWithEditor.addPointData("is_interactive", true).addPointData("zoom", f).markerEditingCompleted();
                }
            } else {
                if (!str.equals("rotate")) {
                    C52442PnS c52442PnS2 = this.A0B;
                    UserFlowLogger userFlowLogger2 = c52442PnS2.A01;
                    if (userFlowLogger2 != null) {
                        userFlowLogger2.markPointWithEditor(c52442PnS2.A00, str).addPointData("is_interactive", true).markerEditingCompleted();
                        return;
                    }
                    return;
                }
                C06D.A02(this.A05);
                CameraPosition cameraPositionAdd2 = this.A05.Add();
                if (cameraPositionAdd2 == null) {
                    return;
                }
                f = cameraPositionAdd2.A02;
                if (f == Float.MIN_VALUE) {
                    return;
                }
                C52442PnS c52442PnS3 = this.A0B;
                UserFlowLogger userFlowLogger3 = c52442PnS3.A01;
                if (userFlowLogger3 != null) {
                    pointEditorMarkPointWithEditor = userFlowLogger3.markPointWithEditor(c52442PnS3.A00, str);
                    pointEditorMarkPointWithEditor.addPointData("is_interactive", true).addPointData("zoom", f).markerEditingCompleted();
                }
            }
            this.A00 = f;
        }
    }

    @Override // p000X.InterfaceC56082RvX
    public void markerStart(int i) {
        C52629Pqb c52629Pqb = this.A0A;
        if (c52629Pqb.A03 == null || c52629Pqb.A02 == null) {
            throw AnonymousClass001.A0P("Must call onCreate() before using logger");
        }
        QuickPerformanceLogger quickPerformanceLogger = c52629Pqb.A01;
        int i2 = c52629Pqb.A00;
        quickPerformanceLogger.markerStart(i, i2);
        quickPerformanceLogger.markerAnnotate(i, i2, "surface", c52629Pqb.A03);
        quickPerformanceLogger.markerAnnotate(i, i2, "renderer", c52629Pqb.A02);
    }
}

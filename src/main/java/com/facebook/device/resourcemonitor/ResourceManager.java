package com.facebook.device.resourcemonitor;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.device.DeviceConditionHelper;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentMap;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1GO;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C41431rY;
import p000X.C4IL;
import p000X.C96864gE;
import p000X.C96874gH;

/* loaded from: classes4.dex */
public final class ResourceManager {
    public DataUsageBytes A00;
    public C96874gH A01;
    public boolean A02;
    public final C96864gE A03;
    public final C0M4 A04 = C271818c.A00(65725);
    public final C0M4 A05;
    public final Runtime A06;
    public final ConcurrentMap A07;
    public final C0NH A08;
    public final C4IL A09;
    public final DeviceConditionHelper A0A;
    public final ResourceMonitor A0B;

    public ResourceManager() {
        ResourceMonitor resourceMonitor = (ResourceMonitor) C272118f.A01(49575);
        C271818c c271818cA00 = C271818c.A00(114977);
        Runtime runtime = (Runtime) AbstractC272018e.A05(132497);
        DeviceConditionHelper deviceConditionHelper = (DeviceConditionHelper) C272118f.A01(16809);
        C0NH c0nhA0D = C18O.A0D();
        C96864gE c96864gE = (C96864gE) C272118f.A01(49576);
        this.A0B = resourceMonitor;
        this.A05 = c271818cA00;
        this.A06 = runtime;
        this.A0A = deviceConditionHelper;
        this.A03 = c96864gE;
        C41431rY c41431rY = new C41431rY();
        c41431rY.A01(MapMakerInternalMap.Strength.A01);
        this.A07 = c41431rY.A00();
        this.A00 = this.A03.A02(MonitoredProcess.A01.uid);
        C96874gH c96874gH = new C96874gH();
        c96874gH.A02 = 0L;
        c96874gH.A03 = 0L;
        c96874gH.A00 = 0L;
        c96874gH.A01 = 0L;
        this.A01 = c96874gH;
        this.A08 = c0nhA0D;
        C4IL c4il = new C4IL() { // from class: X.4gI
            @Override // p000X.C4IL
            public void Cer(DeviceConditionHelper deviceConditionHelper2) {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                this.A00.A00();
            }
        };
        this.A09 = c4il;
        C18N.A1O(c4il, true, deviceConditionHelper.A02);
    }

    public synchronized void A00() {
        DataUsageBytes dataUsageBytes;
        MonitoredProcess monitoredProcess = MonitoredProcess.A01;
        DataUsageBytes dataUsageBytesA02 = this.A03.A02(monitoredProcess.uid);
        if (((C1GO) this.A04.get()).A0I() && monitoredProcess.trackForegroundOnly) {
            dataUsageBytes = new DataUsageBytes(0L, 0L);
        } else {
            DataUsageBytes dataUsageBytes2 = this.A00;
            dataUsageBytes = new DataUsageBytes(dataUsageBytesA02.A00 - dataUsageBytes2.A00, dataUsageBytesA02.A01 - dataUsageBytes2.A01);
        }
        this.A00 = dataUsageBytesA02;
        if (this.A02) {
            C96874gH c96874gH = this.A01;
            c96874gH.A02 += dataUsageBytes.A00;
            c96874gH.A03 += dataUsageBytes.A01;
        } else {
            C96874gH c96874gH2 = this.A01;
            c96874gH2.A00 += dataUsageBytes.A00;
            c96874gH2.A01 += dataUsageBytes.A01;
        }
        this.A02 = this.A0A.A02(false);
    }
}

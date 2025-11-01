package com.facebook.device;

import android.content.Context;
import android.net.NetworkInfo;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.google.common.collect.MapMakerInternalMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import p000X.AbstractC272018e;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1F6;
import p000X.C271818c;
import p000X.C27801Bb;
import p000X.C41431rY;
import p000X.C4GG;
import p000X.C4GU;
import p000X.C4IL;
import p000X.C63012tB;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public final class DeviceConditionHelper {
    public C63012tB A00;
    public C4GU A01;
    public ConcurrentMap A02;
    public boolean A03;
    public final Context A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final Context A08;
    public final C0M4 A09;
    public volatile Integer A0A;

    public DeviceConditionHelper() {
        this.A04 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A09 = new C271818c(65824);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A08 = contextA00;
        this.A07 = new C27801Bb(contextA00, 132496);
        this.A06 = new C271818c(65663);
        this.A05 = new C271818c(65727);
        this.A0A = C0RG.A0C;
        C41431rY c41431rY = new C41431rY();
        c41431rY.A01(MapMakerInternalMap.Strength.A01);
        this.A02 = c41431rY.A00();
    }

    public static void A00(DeviceConditionHelper deviceConditionHelper, Integer num) {
        if (deviceConditionHelper.A0A != num) {
            deviceConditionHelper.A0A = num;
            C1F6 c1f6 = new C1F6();
            synchronized (deviceConditionHelper) {
                Iterator it = deviceConditionHelper.A02.keySet().iterator();
                while (it.hasNext()) {
                    c1f6.A08((C4IL) it.next());
                }
            }
            C4GG it2 = c1f6.build().iterator();
            while (it2.hasNext()) {
                ((C4IL) it2.next()).Cer(deviceConditionHelper);
            }
        }
    }

    public NetworkInfo A01() {
        return ((FbNetworkManager) this.A09.get()).A0A();
    }

    public boolean A02(boolean z) {
        if (this.A03) {
            return false;
        }
        if (z || this.A0A == C0RG.A0C) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            NetworkInfo networkInfoA01 = A01();
            A00(this, (networkInfoA01 == null || networkInfoA01.getType() != 1) ? C0RG.A01 : networkInfoA01.isConnected() ? C0RG.A00 : C0RG.A0C);
        }
        return this.A0A == C0RG.A00;
    }
}

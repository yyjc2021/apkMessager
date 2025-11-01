package com.facebook.fbservice.service;

import android.content.Intent;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18O;
import p000X.C1Ei;
import p000X.C1El;
import p000X.C271818c;
import p000X.C4KB;

/* loaded from: classes2.dex */
public class BlueService extends C4KB {
    public final C0M4 A00 = new C271818c(16478);

    @Override // p000X.AbstractServiceC09550Lh
    public IBinder A10(Intent intent) {
        BlueServiceLogic blueServiceLogic = (BlueServiceLogic) this.A00.get();
        blueServiceLogic.asBinder();
        return blueServiceLogic;
    }

    @Override // p000X.C4KB
    public int A11(Intent intent, int i, int i2) {
        int i3;
        int iA04 = C0DX.A04(331459390);
        if (intent == null) {
            i3 = -1467436766;
        } else {
            synchronized (this) {
                try {
                    if ("Orca.DRAIN".equals(intent.getAction())) {
                        BlueServiceLogic blueServiceLogic = (BlueServiceLogic) this.A00.get();
                        int iA03 = C0DX.A03(-583692283);
                        synchronized (blueServiceLogic.A0A) {
                            try {
                                Map map = blueServiceLogic.A0B;
                                ArrayList arrayListA0u = AnonymousClass001.A0u(map.size());
                                Iterator itA0u = C18O.A0u(map);
                                while (itA0u.hasNext()) {
                                    C1El c1El = (C1El) itA0u.next();
                                    if (C1Ei.A00(c1El)) {
                                        arrayListA0u.add(c1El);
                                    } else {
                                        c1El.A01();
                                    }
                                }
                                map.clear();
                                Iterator it = arrayListA0u.iterator();
                                while (it.hasNext()) {
                                    C1El c1El2 = (C1El) it.next();
                                    map.put(c1El2.A0E, c1El2);
                                }
                            } catch (Throwable th) {
                                C0DX.A09(-1250155602, iA03);
                                throw th;
                            }
                        }
                        C0DX.A09(-260163582, iA03);
                    }
                } catch (Throwable th2) {
                    C0DX.A0A(1109176657, iA04);
                    throw th2;
                }
            }
            i3 = -1061573329;
        }
        C0DX.A0A(i3, iA04);
        return 2;
    }

    @Override // p000X.C4KB
    public void A12() {
        int iA04 = C0DX.A04(609419904);
        C02M.A05("BlueService.onCreate", -518753481);
        try {
            super.A12();
            C02M.A00(739801164);
            C0DX.A0A(-1160728893, iA04);
        } catch (Throwable th) {
            C02M.A00(-341424697);
            C0DX.A0A(51356322, iA04);
            throw th;
        }
    }

    @Override // p000X.C4KB
    public void A13() {
        int iA04 = C0DX.A04(1931519140);
        super.A13();
        ((BlueServiceLogic) this.A00.get()).A02();
        C0DX.A0A(-5095172, iA04);
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        int iA04 = C0DX.A04(-1128904757);
        super.onRebind(intent);
        C0DX.A0A(-2064956719, iA04);
    }
}

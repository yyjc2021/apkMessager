package com.facebook.fbservice.service;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC058102y;
import p000X.AbstractServiceC44822L7e;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18O;
import p000X.C1Ei;
import p000X.C1El;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C39511nr;

/* loaded from: classes2.dex */
public class BlueServiceJobIntentService extends AbstractServiceC44822L7e {
    public final C0M4 A00;
    public final C39511nr A01;

    public BlueServiceJobIntentService() {
        super(BlueServiceJobIntentService.class.getName());
        this.A01 = (C39511nr) C272118f.A01(67322);
        this.A00 = C271818c.A00(16478);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
        C02M.A05("BlueService.doCreate", 66965280);
        C02M.A00(-187660593);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A09(Intent intent) {
        if (intent != null) {
            synchronized (this) {
                if ("OrcaIntent.DRAIN".equals(intent.getAction())) {
                    C0M4 c0m4 = this.A00;
                    BlueServiceLogic blueServiceLogic = (BlueServiceLogic) c0m4.get();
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
                            if (this.A01.A00.Ac4(18311940959001644L)) {
                                ((BlueServiceLogic) c0m4.get()).A02();
                            }
                        } catch (Throwable th) {
                            C0DX.A09(-1250155602, iA03);
                            throw th;
                        }
                    }
                    C0DX.A09(-260163582, iA03);
                }
            }
        }
    }

    @Override // p000X.AbstractServiceC44822L7e, p000X.C0T3, android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-71355823);
        super.onDestroy();
        if (!this.A01.A00.Ac4(18311940959001644L)) {
            ((BlueServiceLogic) this.A00.get()).A02();
        }
        C0DX.A0A(-1534763501, iA04);
        AbstractC058102y.A00(this);
    }
}

package com.facebook.conditionalworker;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC44809L6o;
import p000X.AbstractC93744aC;
import p000X.AbstractServiceC21140rA;
import p000X.C0Js;
import p000X.C0M4;
import p000X.C105944yT;
import p000X.C105964yV;
import p000X.C18N;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C28371Dz;
import p000X.C99234kL;
import p000X.InterfaceC163487kX;

/* loaded from: classes4.dex */
public final class ConditionalWorkerManager implements InterfaceC163487kX {
    public final Context A00;
    public final Intent A01;
    public final C99234kL A02;
    public final C28371Dz A03;
    public final C0Js A04;
    public final C105964yV A05;
    public final C105944yT A06;
    public final C0M4 A07;
    public final ConcurrentHashMap A08;

    public ConditionalWorkerManager() {
        Context contextA00 = FbInjector.A00();
        C105944yT c105944yT = (C105944yT) C272118f.A01(49207);
        C99234kL c99234kL = (C99234kL) C272118f.A01(49167);
        C28371Dz c28371Dz = (C28371Dz) C272118f.A01(65728);
        C271818c c271818cA0G = AbstractC93744aC.A0G();
        C105964yV c105964yV = (C105964yV) C272118f.A01(49208);
        C0Js c0Js = (C0Js) C272118f.A01(65751);
        this.A00 = contextA00;
        this.A06 = c105944yT;
        this.A02 = c99234kL;
        this.A01 = C18N.A0E(contextA00, ConditionalWorkerService.class);
        this.A03 = c28371Dz;
        this.A07 = c271818cA0G;
        this.A05 = c105964yV;
        this.A08 = new ConcurrentHashMap();
        this.A04 = c0Js;
    }

    public static boolean A00(ConditionalWorkerManager conditionalWorkerManager, String str) {
        ConcurrentHashMap concurrentHashMap = conditionalWorkerManager.A08;
        Number number = (Number) concurrentHashMap.get(str);
        if (number != null) {
            if (conditionalWorkerManager.A04.now() - number.longValue() <= TimeUnit.SECONDS.toMillis(C18N.A0B(C18N.A0N(conditionalWorkerManager.A05.A00), 36591841464877239L))) {
                return false;
            }
        }
        concurrentHashMap.put(str, Long.valueOf(conditionalWorkerManager.A04.now()));
        return true;
    }

    @NeverInline
    public void A01(String str) {
        try {
            Intent intent = this.A01;
            intent.putExtra("service_start_reason", str);
            AbstractServiceC21140rA.A01(this.A00, intent, ConditionalWorkerService.class);
        } catch (Exception e) {
            C18N.A0I(this.A07).softReport(AbstractC44809L6o.A00(214), "Starting service failure", e);
        }
    }

    @Override // p000X.InterfaceC163487kX
    public void BrH() {
    }

    @Override // p000X.InterfaceC163487kX
    public void CLU(Intent intent) {
        boolean zA04 = this.A02.A04(15);
        if (intent.getAction().equals("android.intent.action.ACTION_POWER_DISCONNECTED") || zA04 || !A00(this, "CHARGING_BATTERY_HIGH")) {
            return;
        }
        A01("on_power_state_changed");
    }
}

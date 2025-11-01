package p000X;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.NdO */
/* loaded from: classes9.dex */
public final class C48922NdO implements OSg, InterfaceC21925Acj {
    public static final String A0A = C101804pE.A00("SystemFgDispatcher");
    public Context A00;
    public C101914pP A01;
    public C102814r1 A02;
    public InterfaceC50429OSi A03;
    public C103674t1 A04;
    public InterfaceC161337gx A05;
    public Object A06;
    public Map A07;
    public Map A08;
    public Map A09;

    public void A00() {
        this.A03 = null;
        synchronized (this.A06) {
            Iterator itA0u = C18O.A0u(this.A08);
            while (itA0u.hasNext()) {
                ((InterfaceC880948m) itA0u.next()).ADv(null);
            }
        }
        this.A01.A03.A02(this);
    }

    public void A01(int i) {
        C101804pE.A01();
        Iterator itA12 = AnonymousClass001.A12(this.A07);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (((C48402N2u) entryA13.getValue()).A00 == i) {
                C103674t1 c103674t1 = (C103674t1) entryA13.getKey();
                C101914pP c101914pP = this.A01;
                InterfaceC161337gx interfaceC161337gx = c101914pP.A06;
                ((C102044pc) interfaceC161337gx).A01.execute(new L8X(c101914pP.A03, new C5KQ(c103674t1), -128, true));
            }
        }
        InterfaceC50429OSi interfaceC50429OSi = this.A03;
        if (interfaceC50429OSi != null) {
            ServiceC45032LLa serviceC45032LLa = (ServiceC45032LLa) interfaceC50429OSi;
            serviceC45032LLa.A02 = true;
            C101804pE.A01();
            AbstractC07770Ce.A05(serviceC45032LLa);
            ServiceC45032LLa.A03 = null;
            serviceC45032LLa.stopSelf();
        }
    }

    public void A02(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            C101804pE.A01();
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            InterfaceC161337gx interfaceC161337gx = this.A05;
            ((C102044pc) interfaceC161337gx).A01.execute(new O9s(this, stringExtra));
        } else if (!"ACTION_NOTIFY".equals(action)) {
            if ("ACTION_CANCEL_WORK".equals(action)) {
                C101804pE.A01();
                String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
                if (stringExtra2 == null || TextUtils.isEmpty(stringExtra2)) {
                    return;
                }
                AbstractC118475hm.A00(this.A01, UUID.fromString(stringExtra2));
                return;
            }
            if (AbstractC93724aA.A00(567).equals(action)) {
                C101804pE.A01();
                InterfaceC50429OSi interfaceC50429OSi = this.A03;
                if (interfaceC50429OSi != null) {
                    ServiceC45032LLa serviceC45032LLa = (ServiceC45032LLa) interfaceC50429OSi;
                    serviceC45032LLa.A02 = true;
                    C101804pE.A01();
                    AbstractC07770Ce.A05(serviceC45032LLa);
                    ServiceC45032LLa.A03 = null;
                    serviceC45032LLa.stopSelf();
                    return;
                }
                return;
            }
            return;
        }
        if (this.A03 == null) {
            throw AnonymousClass001.A0P("handleNotify was called on the destroyed dispatcher");
        }
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        C103674t1 c103674t1 = new C103674t1(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        C101804pE.A01();
        if (notification == null) {
            throw AnonymousClass001.A0L("Notification passed in the intent was null.");
        }
        C48402N2u c48402N2u = new C48402N2u(intExtra, notification, intExtra2);
        Map map = this.A07;
        map.put(c103674t1, c48402N2u);
        C48402N2u c48402N2u2 = (C48402N2u) map.get(this.A04);
        if (c48402N2u2 == null) {
            this.A04 = c103674t1;
        } else {
            ((ServiceC45032LLa) this.A03).A00.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    i |= ((C48402N2u) C18P.A0g(itA12)).A00;
                }
                c48402N2u = new C48402N2u(c48402N2u2.A01, c48402N2u2.A02, i);
            } else {
                c48402N2u = c48402N2u2;
            }
        }
        this.A03.DCC(c48402N2u.A01, c48402N2u.A02, c48402N2u.A00);
    }

    @Override // p000X.InterfaceC21925Acj
    public void Bxk(MMO workSpec, C101824pG state) {
        if (workSpec instanceof C45054LMv) {
            C101804pE.A01();
            C101914pP c101914pP = this.A01;
            C103674t1 c103674t1A00 = AbstractC103664t0.A00(state);
            int i = ((C45054LMv) workSpec).A00;
            InterfaceC161337gx interfaceC161337gx = c101914pP.A06;
            ((C102044pc) interfaceC161337gx).A01.execute(new L8X(c101914pP.A03, new C5KQ(c103674t1A00), i, true));
        }
    }

    @Override // p000X.OSg
    public void C3u(C103674t1 id, boolean needsReschedule) {
        Map.Entry entryA13;
        InterfaceC880948m interfaceC880948m;
        synchronized (this.A06) {
            if (((C101824pG) this.A09.remove(id)) != null && (interfaceC880948m = (InterfaceC880948m) this.A08.remove(id)) != null) {
                interfaceC880948m.ADv(null);
            }
        }
        Map map = this.A07;
        C48402N2u c48402N2u = (C48402N2u) map.remove(id);
        if (id.equals(this.A04)) {
            if (map.size() > 0) {
                Iterator itA12 = AnonymousClass001.A12(map);
                do {
                    entryA13 = AnonymousClass001.A13(itA12);
                } while (itA12.hasNext());
                this.A04 = (C103674t1) entryA13.getKey();
                if (this.A03 != null) {
                    C48402N2u c48402N2u2 = (C48402N2u) entryA13.getValue();
                    InterfaceC50429OSi interfaceC50429OSi = this.A03;
                    int i = c48402N2u2.A01;
                    interfaceC50429OSi.DCC(i, c48402N2u2.A02, c48402N2u2.A00);
                    ((ServiceC45032LLa) this.A03).A00.cancel(i);
                }
            } else {
                this.A04 = null;
            }
        }
        InterfaceC50429OSi interfaceC50429OSi2 = this.A03;
        if (c48402N2u == null || interfaceC50429OSi2 == null) {
            return;
        }
        C101804pE.A01();
        ((ServiceC45032LLa) interfaceC50429OSi2).A00.cancel(c48402N2u.A01);
    }
}

package p000X;

import android.content.Context;
import android.util.Pair;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.16J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C16J implements C0KY {
    public Context A00;
    public C11T A01;
    public InterfaceC258112r A02;
    public CountDownLatch A03;
    public boolean A04;

    @Override // p000X.C0KY
    public synchronized String Ajt() {
        A00(this);
        return (String) ((Pair) ((C258212s) this.A02)).second;
    }

    @Override // p000X.C0KY
    public synchronized String getDeviceId() {
        A00(this);
        return (String) ((Pair) ((C258212s) this.A02)).first;
    }

    public static void A00(C16J c16j) {
        try {
            c16j.A03.await();
        } catch (InterruptedException e) {
            C18960nH.A0H("FbnsServiceIdManager", "Waiting for mqtt device id and secret was interrupted", e);
        }
    }

    @Override // p000X.C0KY
    public String AZO() {
        return "567310203415052";
    }

    @Override // p000X.C0KY
    public String AZR() {
        return "MQTT";
    }

    @Override // p000X.C0KY
    public void BKD() {
        throw AnonymousClass001.A0T("Tokenbinding not implemented for legacy auth");
    }

    @Override // p000X.C0KY
    public void Ch5() {
        throw AnonymousClass001.A0T("Tokenbinding not implemented for legacy auth");
    }

    @Override // p000X.C0KY
    public void ChB() {
        throw AnonymousClass001.A0T("Tokenbinding not implemented for legacy auth");
    }

    @Override // p000X.C0KY
    public void D0O(C13A c13a, boolean z) {
        C13B c13b;
        boolean zBooleanValue = Boolean.valueOf(((C07920Cv) this.A01).contains("/settings/mqtt/id/is_using_secure_auth")).booleanValue();
        C11T c11t = this.A01;
        if (zBooleanValue) {
            boolean zBooleanValue2 = Boolean.valueOf(((C07920Cv) c11t).getBoolean("/settings/mqtt/id/is_using_secure_auth", false)).booleanValue();
            boolean z2 = false;
            if (z != zBooleanValue2) {
                z2 = true;
                C11S c11sAQE = this.A01.AQE();
                c11sAQE.Cjz("/settings/mqtt/id/is_using_secure_auth", z);
                c11sAQE.AGz();
            }
            c13b = c13a.A00;
            if (!z2) {
                return;
            }
        } else {
            C11S c11sAQE2 = c11t.AQE();
            c11sAQE2.Cjz("/settings/mqtt/id/is_using_secure_auth", z);
            c11sAQE2.AGz();
            c13b = c13a.A00;
        }
        c13b.A00.A02.A0N.Byw();
    }

    @Override // p000X.C0KY
    public boolean DHR(InterfaceC258112r interfaceC258112r) {
        A00(this);
        if (this.A02.equals(interfaceC258112r)) {
            return false;
        }
        C11S c11sAQE = this.A01.AQE();
        C258212s c258212s = (C258212s) interfaceC258112r;
        c11sAQE.CkG("/settings/mqtt/id/mqtt_device_id", (String) ((Pair) c258212s).first);
        c11sAQE.CkG("/settings/mqtt/id/mqtt_device_secret", (String) ((Pair) c258212s).second);
        c11sAQE.CkC("/settings/mqtt/id/timestamp", c258212s.A00);
        c11sAQE.AGz();
        this.A02 = interfaceC258112r;
        return true;
    }
}

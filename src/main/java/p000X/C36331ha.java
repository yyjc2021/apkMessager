package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mqtt.service.MqttServiceV2;
import com.facebook.mqttlite.MqttServiceDelegate;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1ha */
/* loaded from: classes2.dex */
public final class C36331ha {
    public boolean A00;
    public final AtomicBoolean A01;
    public final Context A02;
    public final ServiceConnection A03;
    public final C0M4 A04 = new C271818c(68404);

    public C36331ha() {
        this.A02 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = false;
        this.A01 = new AtomicBoolean(false);
        this.A03 = new ServiceConnection() { // from class: X.1hc
            public ServiceConnectionC36351hc() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                C02M.A05("Mqtt:ServiceConnected", 1326680358);
                this.A00.A00 = true;
                C02M.A00(-466188385);
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                this.A00.A00 = false;
            }
        };
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.1ha) */
    public static synchronized void A00(C36331ha c36331ha) {
        synchronized (c36331ha) {
            C02M.A05("Mqtt:ensureServiceIsRunning", 512847127);
            C40011on c40011on = (C40011on) c36331ha.A04.get();
            if (MqttServiceDelegate.A0V != null) {
                C18960nH.A0F("MqttXplatServiceController", "Stopping legacy mqtt whistle service");
                c40011on.A03(c36331ha.A02, new Intent());
            }
            Context context = c36331ha.A02;
            Intent intent = new Intent(context, (Class<?>) MqttServiceV2.class);
            C24750yX.A0G(context, 0);
            C40011on.A01(context, intent, c40011on);
            C072009u c072009u = C072009u.A00;
            C071709r c071709r = c40011on.A02;
            if (AbstractC072209w.A00(intent, new C072109v(context, null, c072009u, c071709r)) == null) {
                ComponentName component = intent.getComponent();
                if (component == null) {
                    C18960nH.A0E("PushServiceTargetingHelper", "Unable to start and verify service in manifest");
                    AbstractC58892l4.A01();
                    throw AnonymousClass001.A0T("Unable to verify service");
                }
                component.flattenToShortString();
                c071709r.A05(component, context);
                AbstractC58892l4.A01();
            }
            if (!c36331ha.A00 && c40011on.A02(context, new Intent(context, (Class<?>) MqttServiceV2.class), c36331ha.A03).A00 != null) {
                c36331ha.A00 = true;
            }
            C02M.A00(-1463411917);
        }
    }

    public void A01() {
        AbstractC33361bp.A00();
        this.A01.set(true);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A00(this);
    }

    public void A02() {
        this.A01.set(false);
        if (this.A00) {
            ((C40011on) this.A04.get()).A04(this.A03);
            this.A00 = false;
        }
        C40011on c40011on = (C40011on) this.A04.get();
        Context context = this.A02;
        c40011on.A03(context, C18N.A0E(context, MqttServiceV2.class));
    }
}

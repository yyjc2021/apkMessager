package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.DeadObjectException;
import android.os.IBinder;
import com.facebook.mqttlite.MqttService;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1on, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C40011on {
    public final C273418w A00 = C273518x.A00(65694);
    public final C273418w A01 = C273518x.A00(131194);
    public final C071709r A02;
    public final Set A03;

    public C40011on() {
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        this.A03 = new HashSet();
        this.A02 = c0nh == null ? C071709r.A02 : new C071709r(c0nh);
    }

    private final void A00(ComponentName componentName) {
        Set set = this.A03;
        synchronized (set) {
            if (set.contains(componentName)) {
                return;
            }
            set.add(componentName);
            ((PackageManager) this.A01.A00.get()).setComponentEnabledSetting(componentName, 1, 1);
        }
    }

    public static final void A01(Context context, Intent intent, C40011on c40011on) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            c40011on.A00(component);
            return;
        }
        C24750yX.A0F(context);
        ComponentName componentName = new ComponentName(context, (Class<?>) MqttService.class);
        c40011on.A00(componentName);
        intent.setComponent(componentName);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.1sm] */
    public final C1tI A02(Context context, Intent intent, ServiceConnection serviceConnection) throws PackageManager.NameNotFoundException {
        C1tI c1tI;
        C24750yX.A0G(serviceConnection, 2);
        A01(context, intent, this);
        ComponentName component = intent.getComponent();
        if (component != null) {
            component.flattenToString();
        }
        try {
            final C42011si c42011si = (C42011si) this.A00.A00.get();
            synchronized (c42011si) {
                ComponentName component2 = intent.getComponent();
                if (component2 == null) {
                    throw AnonymousClass001.A0P("Bindings are cached by specific service components but none was specified");
                }
                Map map = c42011si.A01;
                C42021sj c42021sj = (C42021sj) map.get(component2);
                if (c42021sj == null) {
                    c42021sj = new C42021sj(component2, new ServiceConnection() { // from class: X.1sm
                        @Override // android.content.ServiceConnection
                        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                            C24750yX.A0G(componentName, 0);
                            C24750yX.A0G(iBinder, 1);
                            C42011si.A00(componentName, iBinder, c42011si);
                        }

                        @Override // android.content.ServiceConnection
                        public void onServiceDisconnected(ComponentName componentName) {
                            C24750yX.A0G(componentName, 0);
                            C42011si.A00(componentName, null, c42011si);
                        }
                    });
                    map.put(component2, c42021sj);
                }
                c42021sj.A03.add(serviceConnection);
                if (c42021sj.A01) {
                    c1tI = new C1tI(c42021sj.A00, true);
                } else {
                    boolean zA00 = c42011si.A00.A00(intent, c42021sj.A02);
                    c42021sj.A01 = true;
                    if (!zA00) {
                        map.remove(component2);
                    }
                    c1tI = new C1tI(null, zA00);
                }
            }
        } catch (RuntimeException e) {
            C18960nH.A0H("PushServiceTargetingHelper", "Error binding to service", e);
            c1tI = new C1tI(null, false);
        }
        if (!c1tI.A01 && component != null) {
            C18960nH.A0N("PushServiceTargetingHelper", "Unable to bind to %s", component.flattenToString());
            C071709r c071709r = this.A02;
            C24750yX.A0F(c071709r);
            c071709r.A05(component, context);
        }
        return c1tI;
    }

    public final void A03(Context context, Intent intent) {
        C0NH c0nh;
        String str;
        C24750yX.A0G(context, 0);
        A01(context, intent, this);
        ComponentName component = intent.getComponent();
        if (component != null) {
            component.flattenToString();
        }
        C072009u c072009u = C072009u.A00;
        C071709r c071709r = this.A02;
        C24750yX.A0F(c071709r);
        C072109v c072109v = new C072109v(context, null, c072009u, c071709r);
        C071709r c071709r2 = c072109v.A01;
        Context context2 = c072109v.A00;
        String strA00 = AnonymousClass000.A00(103);
        try {
            context2.stopService(intent);
        } catch (SecurityException e) {
            e = e;
            C18960nH.A0Q(strA00, e, "Failed to stopService");
            c0nh = c071709r2.A01;
            if (c0nh != null) {
                str = "stopService SecurityException";
                c0nh.softReport(strA00, str, e);
            }
        } catch (RuntimeException e2) {
            e = e2;
            if (!(e.getCause() instanceof DeadObjectException)) {
                throw e;
            }
            c0nh = c071709r2.A01;
            if (c0nh != null) {
                str = "stopService DeadObjectException";
                c0nh.softReport(strA00, str, e);
            }
        }
    }

    public final void A04(ServiceConnection serviceConnection) {
        C24750yX.A0G(serviceConnection, 0);
        try {
            C42011si c42011si = (C42011si) this.A00.A00.get();
            synchronized (c42011si) {
                Iterator it = c42011si.A01.values().iterator();
                while (it.hasNext()) {
                    C42021sj c42021sj = (C42021sj) it.next();
                    Set set = c42021sj.A03;
                    if (set.remove(serviceConnection) && set.isEmpty()) {
                        it.remove();
                        C1EU c1eu = c42011si.A00;
                        ServiceConnectionC42031sm serviceConnectionC42031sm = c42021sj.A02;
                        C24750yX.A0G(serviceConnectionC42031sm, 0);
                        c1eu.A00.unbindService(serviceConnectionC42031sm);
                    }
                }
            }
        } catch (RuntimeException e) {
            C18960nH.A0H("PushServiceTargetingHelper", "Error unbinding to service", e);
        }
    }
}

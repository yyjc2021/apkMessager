package com.facebook.fixie.fixes.signal;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import p000X.AbstractC058102y;
import p000X.AbstractC07770Ce;
import p000X.C0DX;
import p000X.C18O;
import p000X.C19510oB;
import p000X.C49295Nla;
import p000X.RunnableC50000O7u;

/* loaded from: classes9.dex */
public class AppDeathSignalService extends Service {
    public static C49295Nla A00;
    public static boolean A01;
    public static boolean A02;
    public static boolean A03;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-1199731635);
        A01 = false;
        if (A00 != null && !A03) {
            C18O.A0C().A02();
            C49295Nla c49295Nla = A00;
            if (!A01 && C19510oB.A09()) {
                c49295Nla.A01.post(new RunnableC50000O7u(c49295Nla));
            }
        }
        C0DX.A0A(1941407366, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, 1719603893);
        int iA04 = C0DX.A04(230026797);
        A01 = true;
        A03 = false;
        C0DX.A0A(204371237, iA04);
        AbstractC07770Ce.A03(-963760644, iA01);
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        A03 = true;
        stopSelf();
    }
}

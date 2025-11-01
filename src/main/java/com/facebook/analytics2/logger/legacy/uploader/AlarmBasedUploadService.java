package com.facebook.analytics2.logger.legacy.uploader;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC07770Ce;
import p000X.C0DX;
import p000X.C0OO;
import p000X.C157057Xu;
import p000X.C80383oE;
import p000X.MLR;

/* loaded from: classes4.dex */
public class AlarmBasedUploadService extends Service {
    public C80383oE A00;

    static {
        TimeUnit.MINUTES.toMillis(5L);
        TimeUnit.HOURS.toMillis(6L);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -267131111);
        int iA04 = C0DX.A04(-108753737);
        this.A00 = C80383oE.A00(this);
        C0DX.A0A(-1964130807, iA04);
        AbstractC07770Ce.A02(-91410830, iA00);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws MLR, RemoteException {
        int iA01 = AbstractC07770Ce.A01(this, 1734182304);
        int iA04 = C0DX.A04(-1167643827);
        if (intent != null && intent.getAction().startsWith("com.facebook.analytics2.logger.UPLOAD_NOW")) {
            intent.setAction("com.facebook.analytics2.logger.UPLOAD_NOW");
        }
        C80383oE c80383oE = this.A00;
        C0OO.A00(c80383oE);
        int iA03 = c80383oE.A03(intent, new C157057Xu(this, i2), 2);
        C0DX.A0A(972277338, iA04);
        AbstractC07770Ce.A03(1582221124, iA01);
        return iA03;
    }
}

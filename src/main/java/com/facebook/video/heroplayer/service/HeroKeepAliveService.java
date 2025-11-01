package com.facebook.video.heroplayer.service;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import p000X.AbstractC07770Ce;
import p000X.BinderC103574sr;
import p000X.C0DX;

/* loaded from: classes4.dex */
public final class HeroKeepAliveService extends Service {
    public final Binder A00 = new BinderC103574sr();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.A00;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iA01 = AbstractC07770Ce.A01(this, 87171365);
        int iA04 = C0DX.A04(-552491219);
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        C0DX.A0A(-1415623181, iA04);
        AbstractC07770Ce.A03(-561151390, iA01);
        return iOnStartCommand;
    }
}

package com.facebook.rti.mqtt.manager;

import android.content.Intent;
import android.os.Looper;
import com.facebook.rti.mqtt.manager.MqttBackgroundServiceDelegate;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p000X.AbstractC09830Mx;
import p000X.AbstractServiceC24500xv;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C13K;

/* loaded from: classes.dex */
public abstract class MqttBackgroundServiceDelegate extends AbstractC09830Mx {
    public boolean A00;
    public final Object A01;
    public volatile C13K A02;

    @Override // p000X.AbstractC09830Mx
    public void A0G(Intent intent, int i) {
        A0D(intent, -1, i);
    }

    public abstract Looper A0M();

    public abstract void A0O();

    public abstract void A0P();

    public abstract void A0Q(int i, int i2, Intent intent);

    public abstract void A0R(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    @Override // p000X.AbstractC09830Mx
    public int A0D(Intent intent, int i, int i2) {
        this.A02.A02(i, i2, intent);
        return 1;
    }

    @Override // p000X.AbstractC09830Mx
    public void A0E() {
        this.A02.A00();
        super.A0E();
    }

    public void A0N() {
        C02M.A05("MqttBackgroundServiceDelegate.ensureInitialized", -1398809912);
        try {
            synchronized (this.A01) {
                if (!this.A00) {
                    A0P();
                    this.A00 = true;
                }
            }
            C02M.A00(282297691);
        } catch (Throwable th) {
            C02M.A00(1268921199);
            throw th;
        }
    }

    public MqttBackgroundServiceDelegate(AbstractServiceC24500xv abstractServiceC24500xv) {
        super(abstractServiceC24500xv);
        this.A01 = AnonymousClass001.A0S();
    }

    @Override // p000X.AbstractC09830Mx
    public final void A0H(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        A0N();
        A0R(fileDescriptor, printWriter, strArr);
    }

    @Override // p000X.AbstractC09830Mx
    public void A0J() {
        C13K c13k;
        A0F();
        Looper looperA0M = A0M();
        if (looperA0M == null || looperA0M == Looper.getMainLooper()) {
            final Looper mainLooper = Looper.getMainLooper();
            c13k = new C13K(mainLooper, this) { // from class: X.13L
                public final /* synthetic */ MqttBackgroundServiceDelegate A00;

                {
                    this.A00 = this;
                }

                @Override // p000X.C13K
                public void A00() {
                    this.A00.A0O();
                }

                @Override // p000X.C13K
                public void A01() {
                    this.A00.A0N();
                }

                @Override // p000X.C13K
                public void A02(int i, int i2, Intent intent) {
                    this.A00.A0Q(i, i2, intent);
                }
            };
        } else {
            c13k = new C13K(looperA0M, this);
        }
        this.A02 = c13k;
        this.A02.A01();
    }
}

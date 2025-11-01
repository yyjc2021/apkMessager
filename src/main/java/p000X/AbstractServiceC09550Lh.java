package p000X;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

/* renamed from: X.0Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceC09550Lh extends Service {
    public String A01;
    public boolean A02 = false;
    public boolean A04 = false;
    public boolean A03 = false;
    public C03m A00 = C03m.A00;

    public abstract void A0z(String str, Object... objArr);

    public int A0w(Intent intent, int i, int i2) {
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        boolean zA00;
        if (C07950Cz.A03().A04(this, intent, this)) {
            synchronized (this) {
                zA00 = this.A00.A00();
            }
            if (zA00) {
                C0D6.A00.A00(intent, this.A01, "onBind", "allow");
                return A10(intent);
            }
        }
        C0D6.A00.A00(intent, this.A01, "onBind", "deny");
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        int i;
        int iA00 = AbstractC07770Ce.A00(this, -1496278324);
        int iA04 = C0DX.A04(2054420569);
        if (this.A02) {
            A0z("Class %s called onCreate twice. This may be due to calling super.onCreate instead of super.onFbCreate", AnonymousClass001.A0Y(this));
            super.onCreate();
            C0DX.A0A(-38598870, iA04);
            i = 63926164;
        } else {
            try {
                this.A02 = true;
                this.A01 = AbstractC10760Rg.A0k(getPackageName(), "/", getClass().getName());
                A0x();
                this.A02 = false;
                C0DX.A0A(-2060508030, iA04);
                i = -479384802;
            } catch (Throwable th) {
                this.A02 = false;
                C0DX.A0A(-1351302033, iA04);
                AbstractC07770Ce.A02(417405015, iA00);
                throw th;
            }
        }
        AbstractC07770Ce.A02(i, iA00);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        int i;
        int iA04 = C0DX.A04(-735003654);
        if (this.A03) {
            A0z("Class %s called onDestroy twice. This may be due to calling super.onDestroy instead of super.onFbDestroy", AnonymousClass001.A0Y(this));
            super.onDestroy();
            i = 1758286758;
        } else {
            try {
                this.A03 = true;
                A0y();
                this.A03 = false;
                i = -990756666;
            } catch (Throwable th) {
                this.A03 = false;
                C0DX.A0A(2106450750, iA04);
                AbstractC058102y.A00(this);
                throw th;
            }
        }
        C0DX.A0A(i, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        boolean zA00;
        int iA0w;
        int i3;
        int iA01 = AbstractC07770Ce.A01(this, 454776282);
        int iA04 = C0DX.A04(685890507);
        if (this.A04) {
            A0z("Class %s called onStartCommand twice. This may be due to calling super.onStartCommand instead of super.onFbStartCommand", AnonymousClass001.A0Y(this));
            C0D6.A00.A00(intent, this.A01, "onStartCommand", "deny");
            iA0w = super.onStartCommand(intent, i, i2);
            C0DX.A0A(44217666, iA04);
            i3 = -1910196169;
        } else if (C07950Cz.A03().A04(this, intent, this)) {
            synchronized (this) {
                zA00 = this.A00.A00();
            }
            if (zA00) {
                try {
                    this.A04 = true;
                    C0D6.A00.A00(intent, this.A01, "onStartCommand", "allow");
                    iA0w = A0w(intent, i, i2);
                    this.A04 = false;
                    C0DX.A0A(236093013, iA04);
                    i3 = -952158947;
                } catch (Throwable th) {
                    this.A04 = false;
                    C0DX.A0A(623898773, iA04);
                    AbstractC07770Ce.A03(-842886466, iA01);
                    throw th;
                }
            } else {
                C0D6.A00.A00(intent, this.A01, "onStartCommand", "deny");
                iA0w = super.onStartCommand(intent, i, i2);
                C0DX.A0A(-610679600, iA04);
                i3 = -280023419;
            }
        } else {
            C0D6.A00.A00(intent, this.A01, "onStartCommand", "deny");
            iA0w = super.onStartCommand(intent, i, i2);
            C0DX.A0A(-436296449, iA04);
            i3 = 1305317445;
        }
        AbstractC07770Ce.A03(i3, iA01);
        return iA0w;
    }

    public void A0x() {
        super.onCreate();
    }

    public void A0y() {
        super.onDestroy();
    }

    public IBinder A10(Intent intent) {
        return null;
    }
}

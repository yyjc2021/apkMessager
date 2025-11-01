package p000X;

import android.content.Intent;
import android.os.IBinder;
import androidx.lifecycle.LifecycleService;
import java.util.Arrays;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.16m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceC267716m extends LifecycleService {
    public C03m A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final AnonymousClass119 A05 = new AnonymousClass154();

    private final void A00(String str, Object... objArr) {
        AnonymousClass119 anonymousClass119 = this.A05;
        String str2 = String.format(Locale.US, str, Arrays.copyOf(new Object[]{objArr}, 1));
        C24750yX.A0C(str2);
        anonymousClass119.CqP("SecureBaseLifecycleServiceWithSwitchOff", str2, new Throwable());
    }

    public abstract IBinder A01();

    public abstract void A04();

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final IBinder onBind(Intent intent) {
        C24750yX.A0G(intent, 0);
        super.onBind(intent);
        if (C07950Cz.A03().A04(this, intent, this)) {
            IBinder iBinderA01 = A01();
            if (iBinderA01 != null) {
                C264115a c264115a = new C264115a(this);
                BinderC266315y binderC266315y = new BinderC266315y();
                binderC266315y.A00 = this;
                binderC266315y.A01 = iBinderA01;
                binderC266315y.A02 = c264115a;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return binderC266315y;
            }
        } else {
            C0D7 c0d7 = C0D6.A00;
            C24750yX.A0D(c0d7);
            String str = this.A01;
            if (str == null) {
                C24750yX.A0O("endpointName");
                throw C0RU.createAndThrow();
            }
            c0d7.A00(intent, str, "onBind", "deny");
        }
        return null;
    }

    public AbstractServiceC267716m() {
        C03m c03m = C03m.A01;
        C24750yX.A0D(c03m);
        this.A00 = c03m;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        int i;
        int iA00 = AbstractC07770Ce.A00(this, -1650889166);
        int iA04 = C0DX.A04(1356842321);
        if (this.A02) {
            A00("Class javaClass called onCreate twice.", new Object[0]);
            super.onCreate();
            C0DX.A0A(354876315, iA04);
            i = 1712109789;
        } else {
            try {
                this.A02 = true;
                this.A01 = AbstractC10760Rg.A0Z(getPackageName(), "/javaClass");
                A02();
                this.A02 = false;
                C0DX.A0A(-80512314, iA04);
                i = -1365420478;
            } catch (Throwable th) {
                this.A02 = false;
                C0DX.A0A(-1691754295, iA04);
                AbstractC07770Ce.A02(-108304346, iA00);
                throw th;
            }
        }
        AbstractC07770Ce.A02(i, iA00);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onDestroy() {
        int i;
        int iA04 = C0DX.A04(1239881210);
        if (this.A03) {
            A00("Class javaClass called onDestroy twice.", new Object[0]);
            super.onDestroy();
            i = 1251363520;
        } else {
            try {
                this.A03 = true;
                A03();
                this.A03 = false;
                i = 5787882;
            } catch (Throwable th) {
                this.A03 = false;
                C0DX.A0A(1115409019, iA04);
                AbstractC058102y.A00(this);
                throw th;
            }
        }
        C0DX.A0A(i, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand;
        int i3;
        int iA01 = AbstractC07770Ce.A01(this, 399160793);
        int iA04 = C0DX.A04(1249133935);
        if (this.A04) {
            A00("Class javaClass called onStartCommand twice.", new Object[0]);
            C0D7 c0d7 = C0D6.A00;
            C24750yX.A0D(c0d7);
            String str = this.A01;
            if (str != null) {
                c0d7.A00(intent, str, "onStartCommand", "deny");
                iOnStartCommand = super.onStartCommand(intent, i, i2);
                C0DX.A0A(-850287889, iA04);
                i3 = -157459124;
                AbstractC07770Ce.A03(i3, iA01);
                return iOnStartCommand;
            }
            C24750yX.A0O("endpointName");
            throw C0RU.createAndThrow();
        }
        if (!C07950Cz.A03().A04(this, intent, this)) {
            C0D7 c0d72 = C0D6.A00;
            C24750yX.A0D(c0d72);
            String str2 = this.A01;
            if (str2 != null) {
                c0d72.A00(intent, str2, "onStartCommand", "deny");
                iOnStartCommand = super.onStartCommand(intent, i, i2);
                C0DX.A0A(1255304309, iA04);
                i3 = 1332405780;
                AbstractC07770Ce.A03(i3, iA01);
                return iOnStartCommand;
            }
            C24750yX.A0O("endpointName");
            throw C0RU.createAndThrow();
        }
        if (!this.A00.A00()) {
            C0D7 c0d73 = C0D6.A00;
            C24750yX.A0D(c0d73);
            String str3 = this.A01;
            if (str3 != null) {
                c0d73.A00(intent, str3, "onStartCommand", "deny");
                iOnStartCommand = super.onStartCommand(intent, i, i2);
                C0DX.A0A(-576271645, iA04);
                i3 = -205972914;
            }
            C24750yX.A0O("endpointName");
            throw C0RU.createAndThrow();
        }
        try {
            this.A04 = true;
            C0D7 c0d74 = C0D6.A00;
            C24750yX.A0D(c0d74);
            String str4 = this.A01;
            if (str4 == null) {
                C24750yX.A0O("endpointName");
                throw C0RU.createAndThrow();
            }
            c0d74.A00(intent, str4, "onStartCommand", "allow");
            iOnStartCommand = onStartCommand(intent, i, i2);
            this.A04 = false;
            C0DX.A0A(-1214551787, iA04);
            i3 = -1400284549;
        } catch (Throwable th) {
            this.A04 = false;
            C0DX.A0A(-120230108, iA04);
            AbstractC07770Ce.A03(-1716425192, iA01);
            throw th;
        }
        AbstractC07770Ce.A03(i3, iA01);
        return iOnStartCommand;
    }

    public void A02() {
        super.onCreate();
    }

    public void A03() {
        super.onDestroy();
    }
}

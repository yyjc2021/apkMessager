package p000X;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.lifecycle.LifecycleService;
import redex.C$StoreFenceHelper;

/* renamed from: X.LLa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ServiceC45032LLa extends LifecycleService implements InterfaceC50429OSi {
    public static ServiceC45032LLa A03;
    public static final String A04 = C101804pE.A00("SystemFgService");
    public NotificationManager A00;
    public C48922NdO A01;
    public boolean A02;

    private void A00() {
        this.A00 = (NotificationManager) getApplicationContext().getSystemService("notification");
        Context applicationContext = getApplicationContext();
        C48922NdO c48922NdO = new C48922NdO();
        c48922NdO.A00 = applicationContext;
        c48922NdO.A06 = AnonymousClass001.A0S();
        C101914pP c101914pPA00 = C101914pP.A00(applicationContext);
        c48922NdO.A01 = c101914pPA00;
        c48922NdO.A05 = c101914pPA00.A06;
        c48922NdO.A04 = null;
        c48922NdO.A07 = C18N.A10();
        c48922NdO.A08 = AnonymousClass001.A0w();
        c48922NdO.A09 = AnonymousClass001.A0w();
        c48922NdO.A02 = new C102814r1(c101914pPA00.A09);
        c48922NdO.A01.A03.A01(c48922NdO);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c48922NdO;
        if (c48922NdO.A03 == null) {
            c48922NdO.A03 = this;
        } else {
            C101804pE.A01();
            Log.e(C48922NdO.A0A, "A callback already exists.");
        }
    }

    @Override // p000X.InterfaceC50429OSi
    public void DCC(final int notificationId, final Notification notificationType, final int notification) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            Ma4.A00(notificationType, this, notificationId, notification);
        } else if (i >= 29) {
            Ma3.A00(notificationType, this, notificationId, notification);
        } else {
            AbstractC07770Ce.A04(notificationType, this, notificationId);
        }
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, 542854367);
        int iA04 = C0DX.A04(-633789508);
        super.onCreate();
        A03 = this;
        A00();
        C0DX.A0A(-1726086435, iA04);
        AbstractC07770Ce.A02(-1718432584, iA00);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        int iA04 = C0DX.A04(-566810271);
        super.onDestroy();
        this.A01.A00();
        C0DX.A0A(1202368101, iA04);
        AbstractC058102y.A00(this);
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        int iA01 = AbstractC07770Ce.A01(this, 657847458);
        int iA04 = C0DX.A04(-2096868043);
        super.onStartCommand(intent, flags, startId);
        if (this.A02) {
            C101804pE.A01();
            this.A01.A00();
            A00();
            this.A02 = false;
        }
        if (intent != null) {
            this.A01.A02(intent);
        }
        C0DX.A0A(-7134153, iA04);
        AbstractC07770Ce.A03(-709340129, iA01);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int startId) {
        if (Build.VERSION.SDK_INT < 35) {
            this.A01.A01(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        }
    }

    public void onTimeout(int startId, int fgsType) {
        this.A01.A01(fgsType);
    }
}

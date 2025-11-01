package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: X.0Mx */
/* loaded from: classes.dex */
public abstract class AbstractC09830Mx implements InterfaceC058803j {
    public boolean A00;
    public final AbstractServiceC24500xv A01;
    public final AnonymousClass071 A02;

    public AbstractC09830Mx(AbstractServiceC24500xv abstractServiceC24500xv) {
        C24750yX.A0G(abstractServiceC24500xv, 1);
        this.A02 = new AnonymousClass071();
        C0RJ.A00();
        this.A01 = abstractServiceC24500xv;
    }

    public abstract int A0D(Intent intent, int i, int i2);

    public final synchronized void A0F() {
        if (!this.A00) {
            this.A00 = true;
            this.A01.A03();
        }
    }

    public abstract IBinder A0I(Intent intent);

    @Override // p000X.InterfaceC058803j
    public Object B80(Object obj) {
        C24750yX.A0G(obj, 0);
        return this.A02.A00(obj);
    }

    public static String A02(AbstractC09830Mx abstractC09830Mx) {
        Context applicationContext = abstractC09830Mx.A01.getApplicationContext();
        C24750yX.A0C(applicationContext);
        return applicationContext.getPackageName();
    }

    public void A0E() {
        this.A01.A04();
    }

    public void A0G(Intent intent, int i) {
        this.A01.A07(intent, i);
    }

    public void A0K(Intent intent) {
        this.A01.A06(intent);
    }

    public boolean A0L(Intent intent) {
        return this.A01.A09(intent);
    }

    public void A0H(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C24750yX.A0I(fileDescriptor, printWriter);
        this.A01.A08(fileDescriptor, printWriter, strArr);
    }

    @Override // p000X.InterfaceC058803j
    public void D3i(Object obj, Object obj2) {
        C24750yX.A0I(obj, obj2);
        this.A02.A01(obj, obj2);
    }

    public void A0J() {
        A0F();
    }
}

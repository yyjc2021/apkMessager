package p000X;

import android.os.Bundle;
import android.util.Log;

/* renamed from: X.4NE, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4NE {
    public final int A00;
    public final int A01;
    public final Bundle A02;
    public final AnonymousClass415 A03 = new AnonymousClass415();

    public C4NE(Bundle bundle, int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = bundle;
    }

    public abstract void A00(Bundle bundle);

    public final void A01(C4SS c4ss) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(c4ss);
            String.valueOf(strValueOf);
            String.valueOf(strValueOf2);
        }
        this.A03.A01(c4ss);
    }

    public final void A02(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(obj);
            String.valueOf(strValueOf);
            String.valueOf(strValueOf2);
        }
        this.A03.A02(obj);
    }

    public abstract boolean A03();

    public String toString() {
        int i = this.A00;
        int i2 = this.A01;
        boolean zA03 = A03();
        StringBuilder sbA0l = AnonymousClass001.A0l(55);
        sbA0l.append("Request { what=");
        sbA0l.append(i);
        sbA0l.append(" id=");
        sbA0l.append(i2);
        sbA0l.append(" oneWay=");
        sbA0l.append(zA03);
        return AnonymousClass001.A0e("}", sbA0l);
    }
}

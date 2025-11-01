package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import androidx.fragment.app.Fragment;

/* renamed from: X.0yA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24570yA extends C10E {
    public C10E A00;
    public InterfaceC24600yD A01;

    @Override // p000X.C10E
    public boolean A0C(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        this.A01.Csq(intent);
        this.A00.A0C(context, intent, serviceConnection, 1);
        throw null;
    }

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        this.A01.Csq(intent);
        return this.A00.A0A(activity, intent, i);
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        InterfaceC24600yD interfaceC24600yD = this.A01;
        fragment.getContext();
        interfaceC24600yD.Csq(intent);
        return this.A00.A0D(intent, fragment, i);
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        C10E.A07(context, intent);
        this.A01.Csq(intent);
        return this.A00.A0B(context, intent);
    }
}

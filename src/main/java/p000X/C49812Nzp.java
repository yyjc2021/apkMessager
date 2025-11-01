package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.ArrayList;

/* renamed from: X.Nzp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49812Nzp implements InterfaceC09600Lq {
    public OWV A00;

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        return AnonymousClass001.A0v(C24750yX.A07(new IntentFilter("com.facebook.orca.location.permission.ACTION_LOCATION_SETTING_DISABLED")));
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        this.A00.CDD();
    }
}

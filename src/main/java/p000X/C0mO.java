package p000X;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;

/* renamed from: X.0mO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0mO implements C0RI {

    /* renamed from: $t */
    public final int f9$t;
    public final Object A00;

    public C0mO(Object obj, int i) {
        this.f9$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0RI
    public final Bundle saveState() {
        return this.f9$t != 0 ? ((FragmentActivity) this.A00).A2Y() : ComponentActivity.A01((ComponentActivity) this.A00);
    }
}

package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.4CN, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4CN implements C4GU {
    public C28051Cd A00;
    public final AtomicBoolean A01 = new AtomicBoolean();
    public final C0M4 A02;

    public C4CN(C0M4 c0m4, C28051Cd c28051Cd) {
        this.A02 = c0m4;
        this.A00 = c28051Cd;
    }

    public abstract void A00(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd, Object obj);

    @Override // p000X.C4GU
    public final void onSharedPreferenceChanged(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        A00(fbSharedPreferences, c28051Cd, this.A02.get());
    }
}

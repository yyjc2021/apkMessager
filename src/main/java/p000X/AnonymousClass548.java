package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.548, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass548 implements InterfaceC90384Js {
    public final Object A00;
    public final Object A01;

    public AnonymousClass548(FbSharedPreferences fbSharedPreferences, C28051Cd c28051Cd) {
        this.A00 = fbSharedPreferences;
        this.A01 = c28051Cd;
    }

    @Override // p000X.InterfaceC90384Js
    public Object get() {
        return Boolean.valueOf(((FbSharedPreferences) this.A00).Ac7((C28051Cd) this.A01, false));
    }
}

package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;

/* renamed from: X.6n0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143366n0 {
    public Context A00;
    public final C0M4 A01;

    public C143366n0() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A00 = contextA00;
        this.A01 = new C27801Bb(contextA00, 65619);
    }

    public void A00() {
        ((C49Y) this.A01.get()).Cur(AnonymousClass001.A08("com.facebook.orca.stickers.STICKER_CONFIG_CHANGED"));
    }
}

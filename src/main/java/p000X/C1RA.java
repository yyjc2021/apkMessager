package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* renamed from: X.1RA, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1RA extends AbstractC88634Bb implements InterfaceC09450Kv {
    public final IntentFilter A00;
    public final C0M4 A01;
    public final C1HN A02;

    public C1RA(IntentFilter intentFilter, C0M4 c0m4, C1HN c1hn) {
        this.A01 = c0m4;
        this.A00 = intentFilter;
        this.A02 = c1hn;
    }

    @Override // p000X.AbstractC09500La
    public final InterfaceC09450Kv A01(String str) {
        if (this.A00.matchAction(str)) {
            return this;
        }
        return null;
    }

    @Override // p000X.AbstractC09500La
    public final boolean A06(String str) {
        return false;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00 = C0D8.A00(2036043051);
        ((InterfaceC09450Kv) this.A01.get()).CO9(context, intent, c0nl);
        this.A02.A02.getAndIncrement();
        C0D8.A01(524568941, iA00);
    }
}

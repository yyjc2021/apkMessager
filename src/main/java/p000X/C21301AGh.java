package p000X;

import android.content.Context;
import android.content.Intent;

/* renamed from: X.AGh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21301AGh implements InterfaceC09450Kv {
    public final /* synthetic */ C8GT A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public C21301AGh(C8GT c8gt, String str, boolean z) {
        this.A02 = z;
        this.A00 = c8gt;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC09450Kv
    public final void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00 = C0D8.A00(-1120038450);
        C8GT c8gt = this.A00;
        ASB asb = new ASB(c8gt, this.A01);
        if (this.A02) {
            C273418w.A07(c8gt.A04).A06(asb);
        } else {
            asb.run();
        }
        C0D8.A01(-1940756289, iA00);
    }
}

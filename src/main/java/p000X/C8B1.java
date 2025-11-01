package p000X;

import android.view.View;

/* renamed from: X.8B1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8B1 implements Runnable {
    public static final String __redex_internal_original_name = "TextDrawable$LongClickRunnable";
    public final C66H A00;
    public final View A01;
    public final /* synthetic */ C2KV A02;

    public C8B1(View view, C2KV c2kv, C66H c66h) {
        C24750yX.A0G(c66h, 2);
        this.A02 = c2kv;
        this.A00 = c66h;
        this.A01 = view;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        C2KV c2kv = this.A02;
        InterfaceC44461Kx3 interfaceC44461Kx3 = c2kv.A0C;
        if (interfaceC44461Kx3 != null) {
            z = interfaceC44461Kx3.CDS(this.A00);
        }
        c2kv.A0G = z;
    }
}

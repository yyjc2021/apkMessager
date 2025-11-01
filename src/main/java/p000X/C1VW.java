package p000X;

import com.facebook.endtoend.EndToEnd;

/* renamed from: X.1VW, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1VW implements C0KI {
    public final /* synthetic */ InterfaceC75763da A00;

    public C1VW(InterfaceC75763da interfaceC75763da) {
        this.A00 = interfaceC75763da;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    @Override // p000X.C0KI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bw7(int i, boolean z) {
        boolean z2;
        InterfaceC75763da interfaceC75763da = this.A00;
        if (EndToEnd.A05() || EndToEnd.A04()) {
            z2 = true;
        } else {
            z2 = false;
            if (EndToEnd.isRunningEndToEndTest()) {
            }
        }
        interfaceC75763da.Bw8(i, z, z2);
    }
}

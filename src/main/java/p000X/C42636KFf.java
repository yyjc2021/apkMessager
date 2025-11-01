package p000X;

import android.content.Context;

/* renamed from: X.KFf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42636KFf implements InterfaceC50527OWy {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C38895Ic1 A02;
    public final /* synthetic */ String A03;

    public C42636KFf(Context context, C38895Ic1 c38895Ic1, String str, int i) {
        this.A00 = i;
        this.A02 = c38895Ic1;
        this.A01 = context;
        this.A03 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    @Override // p000X.InterfaceC50527OWy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C7K(N3O n3o, String str) {
        int i;
        C48215Mw4 c48215Mw4;
        int i2 = this.A00;
        if (i2 == -1 && (c48215Mw4 = n3o.A01) != null) {
            i2 = c48215Mw4.A05;
        }
        C48215Mw4 c48215Mw42 = n3o.A01;
        if (c48215Mw42 != null) {
            String str2 = c48215Mw42.A0g;
            String str3 = c48215Mw42.A0i;
            if (str2 == null || str3 == null) {
                return;
            }
            NjA njA = (NjA) this.A02.A04.get();
            Context context = this.A01;
            String str4 = this.A03;
            if (i2 == -1 || i2 == 0 || i2 == 1) {
                i = i2;
            } else {
                i = -1;
                if (i2 == 2) {
                }
            }
            njA.A00(context, new C42638KFh(), str4, str2, str3, i);
        }
    }

    @Override // p000X.InterfaceC50527OWy
    public void C7M(Throwable th) {
    }
}

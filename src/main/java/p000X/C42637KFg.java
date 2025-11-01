package p000X;

import android.content.Context;

/* renamed from: X.KFg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42637KFg implements InterfaceC50527OWy {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ C38896Ic2 A02;
    public final /* synthetic */ String A03;

    public C42637KFg(Context context, C38896Ic2 c38896Ic2, String str, int i) {
        this.A00 = i;
        this.A02 = c38896Ic2;
        this.A01 = context;
        this.A03 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    @Override // p000X.InterfaceC50527OWy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C7K(N3O n3o, String str) {
        int i;
        int iIntValue = this.A00;
        C48215Mw4 c48215Mw4 = n3o.A01;
        Integer numValueOf = c48215Mw4 != null ? Integer.valueOf(c48215Mw4.A05) : null;
        if (iIntValue == -1 && numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        if (c48215Mw4 != null) {
            String str2 = c48215Mw4.A0g;
            String str3 = c48215Mw4.A0i;
            if (str2 == null || str3 == null) {
                return;
            }
            NjA njA = (NjA) this.A02.A04.get();
            Context context = this.A01;
            String str4 = this.A03;
            if (iIntValue == -1 || iIntValue == 0 || iIntValue == 1) {
                i = iIntValue;
            } else {
                i = -1;
                if (iIntValue == 2) {
                }
            }
            njA.A00(context, new C42639KFi(), str4, str2, str3, i);
        }
    }

    @Override // p000X.InterfaceC50527OWy
    public void C7M(Throwable th) {
    }
}

package p000X;

/* loaded from: classes7.dex */
public final class GzO implements AnonymousClass119 {

    /* renamed from: $t */
    public final int f2000$t;

    public GzO(int i) {
        this.f2000$t = i;
    }

    @Override // p000X.AnonymousClass119
    public void CqO(String str) {
        if (1 - this.f2000$t == 0) {
            C24750yX.A0G(str, 0);
        }
    }

    @Override // p000X.AnonymousClass119
    public void CqP(String str, String str2, Throwable th) {
        if (1 - this.f2000$t == 0) {
            C24750yX.A0I(str, str2);
            if (th != null) {
                C18960nH.A0K("INTER_APP_IDENTITY_SWITCH", str, th, str2);
            }
        }
    }
}

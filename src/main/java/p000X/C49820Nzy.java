package p000X;

import java.util.Set;

/* renamed from: X.Nzy */
/* loaded from: classes9.dex */
public final class C49820Nzy implements C0VE {
    public final /* synthetic */ AbstractC49821Nzz A00;
    public final /* synthetic */ C0VE A01;
    public final /* synthetic */ C0U3 A02;

    public C49820Nzy(AbstractC49821Nzz abstractC49821Nzz, C0VE c0ve, C0U3 c0u3) {
        this.A00 = abstractC49821Nzz;
        this.A02 = c0u3;
        this.A01 = c0ve;
    }

    @Override // p000X.C0VE
    public void onFailure(Throwable th) {
        this.A01.onFailure(th);
    }

    @Override // p000X.C0VE
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        for (C11310Tu c11310Tu : (Set) obj) {
            if (c11310Tu.A00.equals(this.A02)) {
                this.A01.onSuccess(c11310Tu);
                return;
            }
        }
        this.A01.onFailure(AnonymousClass001.A0L("Key does not exist in remote key store"));
    }
}

package p000X;

/* renamed from: X.Niq, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49184Niq implements OW9 {
    public final /* synthetic */ C46945MXm A00;
    public final /* synthetic */ OW9 A01;

    public C49184Niq(C46945MXm c46945MXm, OW9 ow9) {
        this.A00 = c46945MXm;
        this.A01 = ow9;
    }

    @Override // p000X.OW9
    public void C4f(Throwable th, boolean z) {
        this.A01.C4f(th, z);
    }

    @Override // p000X.OW9
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C47487Miw c47487Miw = (C47487Miw) obj;
        this.A00.A04 = c47487Miw;
        this.A01.onSuccess(c47487Miw);
    }
}

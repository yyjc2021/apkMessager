package p000X;

/* renamed from: X.4NK, reason: invalid class name */
/* loaded from: classes3.dex */
public class C4NK implements C4AW {
    public C4AW A00;
    public final Object A01;
    public final /* synthetic */ C5LB A02;

    public C4NK(C4AW c4aw, C5LB c5lb, Object obj) {
        this.A02 = c5lb;
        this.A00 = c4aw;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // p000X.C47S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BWW() {
        boolean z;
        synchronized (this) {
            C4AW c4aw = this.A00;
            if (c4aw != null) {
                z = c4aw.BWW();
            }
        }
        return z;
    }

    @Override // p000X.C4AW
    public void dispose() {
        C5LB.A00(this, this.A02, this.A01);
        synchronized (this) {
            C4AW c4aw = this.A00;
            if (c4aw != null) {
                c4aw.dispose();
            }
            this.A00 = null;
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C5LB.A00(this, this.A02, this.A01);
        synchronized (this) {
            C4AW c4aw = this.A00;
            if (c4aw != null) {
                c4aw.onFailure(th);
            }
        }
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        C5LB.A00(this, this.A02, this.A01);
        synchronized (this) {
            C4AW c4aw = this.A00;
            if (c4aw != null) {
                c4aw.onSuccess(obj);
            }
        }
    }
}

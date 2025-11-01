package p000X;

/* renamed from: X.13c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C259213c extends C13R {
    public int A00;
    public int A01;
    public C12N A02;

    @Override // p000X.C13R
    public void A00() {
        C12N c12n = this.A02;
        if (c12n != null) {
            c12n.cancel(false);
            this.A02 = null;
        }
        super.A00();
    }

    @Override // p000X.C13R
    public void A01() {
        C12N c12n = this.A02;
        if (c12n != null) {
            c12n.cancel(false);
            this.A02 = null;
        }
        super.A01();
    }

    @Override // p000X.C13R
    public void A03(C14W c14w) {
        C12N c12n = this.A02;
        if (c12n != null) {
            c12n.cancel(false);
            this.A02 = null;
        }
        super.A03(c14w);
    }

    @Override // p000X.C13R
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MqttRetriableOperation{mResponseType=");
        sbA0k.append(this.A04);
        sbA0k.append(", mOperationId=");
        sbA0k.append(super.A01);
        sbA0k.append(", mCreationTime=");
        return AnonymousClass002.A09(sbA0k, super.A02);
    }
}

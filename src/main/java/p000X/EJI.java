package p000X;

import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class EJI implements E8K {
    public final /* synthetic */ EDp A00;
    public final /* synthetic */ EE1 A01;
    public final /* synthetic */ EJ2 A02;
    public final /* synthetic */ AnonymousClass644 A03;
    public final /* synthetic */ User A04;

    public EJI(EDp eDp, EE1 ee1, EJ2 ej2, AnonymousClass644 anonymousClass644, User user) {
        this.A01 = ee1;
        this.A04 = user;
        this.A03 = anonymousClass644;
        this.A00 = eDp;
        this.A02 = ej2;
    }

    @Override // p000X.E8K
    public void Buc() throws NumberFormatException {
        User user = this.A04;
        MontageBucketPreview montageBucketPreviewA00 = EE1.A00(this.A03, user);
        EDp eDp = this.A00;
        if (montageBucketPreviewA00 == null) {
            eDp.A01(this.A02, user);
            return;
        }
        long j = montageBucketPreviewA00.A03.A00;
        eDp.A00.A1D.CFj(this.A02, null, AnonymousClass001.A0w(), j);
    }
}

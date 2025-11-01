package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;

/* renamed from: X.GlU */
/* loaded from: classes7.dex */
public final class C35154GlU implements U9Y {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FZt A01;
    public final /* synthetic */ FXz A02;
    public final /* synthetic */ C0CN A03;

    public C35154GlU(FbUserSession fbUserSession, FZt fZt, FXz fXz, C0CN c0cn) {
        this.A02 = fXz;
        this.A03 = c0cn;
        this.A00 = fbUserSession;
        this.A01 = fZt;
    }

    @Override // p000X.U9Y
    public void CFm(AnonymousClass644 anonymousClass644) {
        ImmutableList.Builder builderA0i = ECI.A0i(anonymousClass644);
        FXz fXz = this.A02;
        ArrayList arrayList = fXz.A02;
        boolean zIsEmpty = arrayList.isEmpty();
        C4GG c4ggA0e = C18N.A0e(anonymousClass644.A00.A00);
        while (c4ggA0e.hasNext()) {
            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) c4ggA0e.next();
            if (montageBucketPreview.A0D) {
                this.A03.element++;
            } else {
                if (zIsEmpty) {
                    arrayList.add(montageBucketPreview.A06);
                }
                UserKey userKey = montageBucketPreview.A06;
                FbUserSession fbUserSession = this.A00;
                SettableFuture settableFutureA0f = C18N.A0f();
                AbstractC165617oR.A0L(fXz.A01).A00(fXz.A00, fbUserSession, userKey).A01(new C21188ABs(settableFutureA0f, 3));
                C1E6.A0E(new C30430EMt(10, anonymousClass644, this.A03, this.A01, builderA0i, fXz), settableFutureA0f, AbstractC93734aB.A1F(16437));
            }
        }
    }

    @Override // p000X.U9Y
    public void CFo(AnonymousClass644 anonymousClass644) {
    }
}

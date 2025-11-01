package p000X;

import android.content.Context;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class M0j extends AbstractC21295AGb {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbFragmentActivity A01;
    public final /* synthetic */ C51q A02;
    public final /* synthetic */ C36624HaZ A03;
    public final /* synthetic */ C44871L9k A04;

    @NeverInline
    public M0j(Context context, FbFragmentActivity fbFragmentActivity, C51q c51q, C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        this.A00 = context;
        this.A03 = c36624HaZ;
        this.A01 = fbFragmentActivity;
        this.A04 = c44871L9k;
        this.A02 = c51q;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        Context context = this.A00;
        C36624HaZ c36624HaZ = this.A03;
        FbFragmentActivity fbFragmentActivity = this.A01;
        C44871L9k c44871L9k = this.A04;
        C51q c51q = this.A02;
        C24750yX.A0F(c51q);
        N7J.A00(context, fbFragmentActivity, new C49029NfK(c36624HaZ, c44871L9k), c51q);
    }
}

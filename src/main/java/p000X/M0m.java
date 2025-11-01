package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes9.dex */
public final class M0m extends AbstractC21295AGb {

    /* renamed from: $t */
    public final int f2780$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public M0m(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2780$t = i;
        this.A01 = obj;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A00 = obj4;
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        if (1 - this.f2780$t == 0) {
            AbstractC44810L6p.A1H(AbstractC44810L6p.A0a(AbstractC44810L6p.A0Y(), false, 0), (InterfaceC44543KyP) this.A00, this.A03);
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        switch (this.f2780$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                if (interfaceC44543KyP != null) {
                    C273418w.A0G((C273418w) this.A01);
                    C44871L9k c44871L9kA0U = AbstractC44813L6s.A0U((C118825ig) this.A00, AnonymousClass001.A0K());
                    C36624HaZ c36624HaZ = (C36624HaZ) this.A02;
                    C18P.A1I(c44871L9kA0U, c36624HaZ);
                    AbstractC36680HbT.A00(c36624HaZ, c44871L9kA0U, interfaceC44543KyP);
                    break;
                }
                break;
            case 1:
                N7Q.A00((Context) this.A02, (N1W) AbstractC165617oR.A0o(this.A01), (C36624HaZ) this.A03, (InterfaceC44543KyP) this.A00);
                break;
            default:
                Object obj = this.A01;
                Object obj2 = this.A02;
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A03;
                Object obj3 = this.A00;
                MNO.A00 = false;
                Intent intentPutExtra = AnonymousClass001.A08(ECE.A00(10)).addCategory(AbstractC165597oP.A00(75)).setType("image/*").putExtra("android.intent.extra.ALLOW_MULTIPLE", false);
                C24750yX.A0C(intentPutExtra);
                fbFragmentActivity.A5G(new LWK(0, obj, fbFragmentActivity, obj2, obj3));
                AbstractC44811L6q.A0M().A0A(fbFragmentActivity, intentPutExtra, 1);
                break;
        }
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        switch (this.f2780$t) {
            case 0:
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A03;
                if (interfaceC44543KyP != null) {
                    C273418w.A0G((C273418w) this.A01);
                    C44871L9k c44871L9kA0U = AbstractC44813L6s.A0U((C118825ig) this.A00, false);
                    C36624HaZ c36624HaZ = (C36624HaZ) this.A02;
                    C18P.A1I(c44871L9kA0U, c36624HaZ);
                    AbstractC36680HbT.A00(c36624HaZ, c44871L9kA0U, interfaceC44543KyP);
                    break;
                }
                break;
            case 1:
                ((N1W) AbstractC165617oR.A0o(this.A01)).A01(true, false);
                AbstractC44810L6p.A1H(AbstractC44810L6p.A0a(AbstractC44810L6p.A0Y(), false, 0), (InterfaceC44543KyP) this.A00, this.A03);
                break;
        }
    }
}

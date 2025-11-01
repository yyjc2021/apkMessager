package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.Jkm */
/* loaded from: classes8.dex */
public final class C41631Jkm {
    public C78303kQ A00;
    public InterfaceC44279Ku0 A01;
    public MediaResource A02;
    public final Context A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C6Hx A07;

    public C41631Jkm(Context context) {
        C24750yX.A0G(context, 1);
        this.A03 = context;
        this.A05 = C273518x.A00(49287);
        this.A06 = AbstractC165607oQ.A0K();
        this.A04 = ECF.A0X();
        this.A07 = ((HTL) AbstractC22352AkD.A0J(context, 145).get()).A1R(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900d2));
    }

    public static final void A00(C41631Jkm c41631Jkm) throws Resources.NotFoundException {
        MediaResource mediaResource = c41631Jkm.A02;
        if (mediaResource != null) {
            if (c41631Jkm.A00 == null) {
                int dimensionPixelSize = c41631Jkm.A03.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900b7);
                c41631Jkm.A00 = new C78303kQ(dimensionPixelSize, dimensionPixelSize, 2048.0f, 0.6666667f);
            }
            C2F8 c2f8A01 = C2F8.A01(mediaResource.A0G);
            c2f8A01.A0I = true;
            c2f8A01.A0J = true;
            c2f8A01.A06 = c41631Jkm.A00;
            C6Hx.A00(c41631Jkm.A03, null, c2f8A01.A04(), c41631Jkm.A07);
            InterfaceC44279Ku0 interfaceC44279Ku0 = c41631Jkm.A01;
            if (interfaceC44279Ku0 != null) {
                interfaceC44279Ku0.CMI(true);
            }
        }
    }
}

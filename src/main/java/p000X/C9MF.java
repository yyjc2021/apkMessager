package p000X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.RippleDrawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9MF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MF extends C1H4 {
    public float A00;
    public int A01;
    public FbUserSession A02;
    public EnumC34131dQ A03;
    public C273418w A04;
    public C89744Gn A05;
    public MigColorScheme A06;
    public String A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        boolean z;
        Configuration configuration;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C41731sB c41731sB = c41681s6.A0E;
        float f = this.A00;
        float fA01 = c41731sB.A01(f) / 2.0f;
        int iCsG = this.A06.CsG(EnumC44601xd.A09);
        boolean z2 = this.A08;
        int i = this.A01;
        RippleDrawable rippleDrawableA03 = z2 ? AbstractC50172Iv.A03(fA01, i, iCsG) : AbstractC50172Iv.A03(fA01, iCsG, i);
        Context context = c41681s6.A0C;
        Resources resources = context.getResources();
        if (resources == null || (configuration = resources.getConfiguration()) == null) {
            z = false;
        } else {
            z = true;
            if ((configuration.uiMode & 48) != 32) {
            }
        }
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A0a(f);
        c49312FhA05.A0p(f);
        c49312FhA05.A2S(C45801zo.A03.A03(C18N.A0F(context), AbstractC165617oR.A0D(this.A04).A0A(this.A03, 0), (z2 || z) ? -1 : 0));
        c49312FhA05.A2T(ImageView.ScaleType.CENTER);
        c49312FhA05.A1Q(rippleDrawableA03);
        c49312FhA05.A2E(true);
        c49312FhA05.A2L(this.A07);
        c49312FhA05.A2E(!z2);
        c49312FhA05.A1a(this.A05);
        return c49312FhA05.A2N();
    }
}

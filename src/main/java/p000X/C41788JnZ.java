package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.JnZ */
/* loaded from: classes8.dex */
public class C41788JnZ {
    public final C1Ae A02;
    public final C273418w A00 = C273518x.A00(65574);
    public final C273418w A01 = C273318u.A00(148109);
    public final C273418w A03 = C273518x.A00(115091);

    public C41788JnZ(C1Ae c1Ae) {
        this.A02 = c1Ae;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Drawable A00(Context context, FbUserSession fbUserSession, C41788JnZ c41788JnZ, int i) {
        ColorDrawable colorDrawableA06;
        C273418w.A0G(c41788JnZ.A01);
        Resources resources = (Resources) C273418w.A0D(c41788JnZ.A00);
        C24750yX.A0G(resources, 1);
        C55F c55f = (C55F) AbstractC125515vV.A01(resources.getDrawable(i, context.getTheme()));
        if (c55f != null) {
            C24750yX.A0G(fbUserSession, 1);
            C37121His c37121His = new C37121His();
            c37121His.A00 = fbUserSession;
            c37121His.A01 = c55f;
            c55f.setCallback(c37121His);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            colorDrawableA06 = c37121His;
        } else {
            colorDrawableA06 = AbstractC22352AkD.A06(0);
        }
        return colorDrawableA06;
    }

    public Drawable A01(Context context) {
        return this instanceof M1J ? A04().A04(context, SY2.A28) : A04().A03(context, SY2.A28);
    }

    public Drawable A02(Context context) {
        boolean z = this instanceof M1J;
        K4Z k4zA04 = A04();
        return z ? k4zA04.A03(context, SY2.A2S) : k4zA04.A03(context, SY2.A5N);
    }

    public Drawable A03(Context context) {
        return this instanceof M1J ? A04().A04(context, SY2.A8F) : A04().A03(context, SY2.A8F);
    }

    public final K4Z A04() {
        return (K4Z) C273418w.A0D(this.A03);
    }
}

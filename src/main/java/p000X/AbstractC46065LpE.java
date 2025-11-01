package p000X;

import android.net.Uri;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.LpE */
/* loaded from: classes9.dex */
public abstract class AbstractC46065LpE extends AbstractC878046y {
    public static final Uri A00() {
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        C272118f.A01(131140);
        Uri.Builder builderBuildUpon = AbstractC93734aB.A0H("https://www.facebook.com/mobile/messenger/contacts").buildUpon();
        Locale locale = (Locale) c1d3.A03.get();
        if (locale == null) {
            locale = (Locale) c1d3.A04.get();
        }
        builderBuildUpon.appendQueryParameter("locale", AbstractC33061bF.A02(locale));
        builderBuildUpon.appendQueryParameter("cid", "256002347743983");
        return ECG.A06(builderBuildUpon);
    }

    public static final MXD A01(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        MXD mxd = new MXD();
        mxd.A01 = c1AeA0D;
        mxd.A00 = ECJ.A04(c1AeA0D);
        mxd.A02 = new L70(5);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mxd;
    }
}

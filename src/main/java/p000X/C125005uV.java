package p000X;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import java.util.ArrayList;

/* renamed from: X.5uV */
/* loaded from: classes4.dex */
public final class C125005uV extends C1H4 {
    public FbUserSession A00;
    public C41681s6 A01;
    public C89744Gn A02;
    public C78453ki A03;
    public C2QS A04;
    public C31991Xn A05;
    public C2QP A06;
    public MigColorScheme A07;
    public C35791gc A08;
    public boolean A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int length;
        int i;
        C1GB c2h1;
        C24750yX.A0G(c479229a, 0);
        C78453ki c78453ki = this.A03;
        User userA04 = c78453ki.A04();
        if (userA04 != null) {
            FbUserSession fbUserSession = this.A00;
            boolean zA04 = C35791gc.A04(fbUserSession);
            C31991Xn c31991Xn = this.A05;
            boolean zA02 = c31991Xn.A02();
            int iAxI = (int) ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).AxI(72621484595806864L);
            C124985uT c124985uT = C124985uT.A00;
            C41681s6 c41681s6 = this.A01;
            String strA01 = c124985uT.A01(fbUserSession, c41681s6, c78453ki, this.A04, userA04, iAxI, zA02);
            if (strA01 != null && (length = strA01.length()) != 0) {
                C29Y c29y = C29X.A02;
                C28u c28u = C28u.CENTER;
                Integer num = C0RG.A00;
                C29X c29x = new C29X(null, new C61692qy(num, c28u, 1));
                if (zA04) {
                    c29x = new C29X(c29x, new C61682qx(num, 0, Double.doubleToRawLongBits(AbstractC81563qU.A00(num))));
                    i = 4;
                } else {
                    i = 2;
                }
                C29X c29xA00 = c29x.A00(new C29X(null, new C61672qw(C0RG.A0C, 0.0f, 1)));
                MontageBucketPreview montageBucketPreview = c78453ki.A06;
                C29X c29x2 = new C29X(new C29X(new C29X(null, new C61692qy(num, C28u.STRETCH, 1)), new C61682qx(C0RG.A0A, 0, Double.doubleToRawLongBits(i))), new C61692qy(C0RG.A1G, new C186618qK(this, 42), 2));
                int i2 = 0;
                if (montageBucketPreview != null && montageBucketPreview.A0C) {
                    C272118f.A01(68201);
                    C24750yX.A0G(fbUserSession, 0);
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324836229797821L)) {
                        Drawable drawableA0B = ((C45761zk) C272118f.A01(16710)).A0B(EnumC34131dQ.A1S, EnumC45771zl.SIZE_32, -16776961);
                        Resources resources = c41681s6.A0C.getResources();
                        C24750yX.A0C(resources);
                        C29T c29t = C29T.A0A;
                        int iA04 = C0CS.A04(resources, AbstractC49822Hj.A03(c29t).textSizeSp);
                        drawableA0B.setBounds(0, 0, iA04, iA04);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Spannable.Factory.getInstance().newSpannable(AbstractC10760Rg.A0Z(strA01, " ICON_PLACEHOLDER")));
                        int i3 = length + 1;
                        spannableStringBuilder.setSpan(new C36587HZx(drawableA0B, 2), i3, i3 + 16, 33);
                        C2H1 c2h12 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, C29W.A02, EnumC49722Gy.A04, C29V.A09, null, c29t, this.A07, null, spannableStringBuilder, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
                        C41681s6 c41681s62 = c479229a.A06;
                        C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                        c2h4.A00(c2h12);
                        return C2H5.A0H(c41681s62, c2h4, c29x2, null, null, c28u, enumC49622Gn, null, false);
                    }
                }
                EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
                boolean z = this.A0A;
                if (z) {
                    c29x2 = c29x2.A00(new C29X(null, new C50192Ix(num, new C186618qK(this, 41))));
                }
                C41681s6 c41681s63 = c479229a.A06;
                C2H4 c2h42 = new C2H4(c41681s63, new ArrayList());
                if (z) {
                    MigColorScheme migColorScheme = this.A07;
                    int i4 = c78453ki.A00;
                    if (i4 > 0 && ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).Ac4(72340009621065614L)) {
                        i2 = i4;
                    }
                    c2h1 = new C24918BnX(migColorScheme, strA01, i2);
                } else if (this.A09) {
                    long jAkJ = (long) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) C272118f.A01(68262))).AkJ(73184434552176782L);
                    c2h1 = new BtY(Typeface.DEFAULT, C29V.A09, this.A07, strA01, AbstractC49822Hj.A03(C29T.A0A).textSizeSp, zA04 ? (int) AbstractC81563qU.A00(num) : 72, jAkJ);
                } else {
                    MigColorScheme migColorScheme2 = this.A07;
                    c2h1 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, C29W.A02, EnumC49722Gy.A04, C29V.A09, null, C29T.A0A, migColorScheme2, null, strA01, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                }
                c2h42.A00(c2h1);
                return C2H5.A0H(c41681s63, c2h42, c29x2, null, null, c28u, enumC49622Gn2, null, false);
            }
        }
        return null;
    }
}

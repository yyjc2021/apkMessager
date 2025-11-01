package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.33R, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33R extends C1H4 {
    public static final U9Q A06 = new C2O6(-657931, -15856114);
    public final MigColorScheme A00;
    public final int A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C29T A04;
    public final EnumC681638s A05;

    @NeverInline
    public C33R(Context context, FbUserSession fbUserSession, C29T c29t, EnumC681638s enumC681638s, MigColorScheme migColorScheme, int i) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A05 = enumC681638s;
        this.A04 = c29t;
        this.A01 = i;
        this.A00 = migColorScheme;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int iAlZ;
        Integer numValueOf;
        int i;
        C24750yX.A0G(c479229a, 0);
        EnumC681638s enumC681638s = this.A05;
        if (enumC681638s != null && enumC681638s != EnumC681638s.A05) {
            C41G c41g = (C41G) AbstractC272018e.A05(69569);
            C36711iD c36711iD = (C36711iD) AbstractC272018e.A05(68092);
            if (enumC681638s == EnumC681638s.A0B) {
                FbUserSession fbUserSession = this.A03;
                if (c36711iD.A03(fbUserSession) || c41g.A01(fbUserSession)) {
                    if (enumC681638s != EnumC681638s.A02 || c41g.A00(this.A03)) {
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setShape(0);
                        gradientDrawable.setCornerRadius(30.0f);
                        MigColorScheme migColorScheme = this.A00;
                        gradientDrawable.setColor(migColorScheme.CsG(A06));
                        int iOrdinal = enumC681638s.ordinal();
                        switch (iOrdinal) {
                            case 0:
                                iAlZ = migColorScheme.AlZ();
                                numValueOf = Integer.valueOf(iAlZ);
                                break;
                            case 1:
                            case 8:
                            case 9:
                                iAlZ = migColorScheme.BFb();
                                numValueOf = Integer.valueOf(iAlZ);
                                break;
                            case 2:
                                iAlZ = migColorScheme.Arn();
                                numValueOf = Integer.valueOf(iAlZ);
                                break;
                            case 3:
                                iAlZ = migColorScheme.Axd();
                                numValueOf = Integer.valueOf(iAlZ);
                                break;
                            case 4:
                            case 5:
                                iAlZ = migColorScheme.Agg();
                                numValueOf = Integer.valueOf(iAlZ);
                                break;
                            case 6:
                            case 7:
                                iAlZ = migColorScheme.B54();
                                numValueOf = Integer.valueOf(iAlZ);
                                break;
                            default:
                                numValueOf = null;
                                break;
                        }
                        if (numValueOf == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        switch (iOrdinal) {
                            case 0:
                                i = 2132030232;
                                break;
                            case 1:
                                i = 2132029836;
                                break;
                            case 2:
                                i = 2132029835;
                                break;
                            case 3:
                                i = 2132018653;
                                break;
                            case 4:
                                i = 2132024618;
                                break;
                            case 5:
                                i = 2132018872;
                                break;
                            case 6:
                                i = 2132018904;
                                break;
                            case 7:
                                i = 2132018854;
                                break;
                            case 8:
                                i = 2132029928;
                                break;
                            case 9:
                                i = 2132017946;
                                break;
                            default:
                                throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Integer numValueOf2 = Integer.valueOf(i);
                        if (numValueOf2 != null) {
                            String strA08 = AbstractC480029j.A08(c479229a, numValueOf2.intValue());
                            GradientDrawable gradientDrawable2 = new GradientDrawable();
                            gradientDrawable2.setShape(1);
                            gradientDrawable2.setCornerRadius(4.0f);
                            gradientDrawable2.setColor(numValueOf.intValue());
                            C28u c28u = C28u.FLEX_START;
                            C41681s6 c41681s6 = c479229a.A06;
                            C2H4 c2h4A00 = C1GB.A00(c41681s6);
                            C41681s6 c41681s62 = c2h4A00.A00;
                            C2H4 c2h4A002 = C1GB.A00(c41681s62);
                            C29Y c29y = C29X.A02;
                            long jDoubleToRawLongBits = Double.doubleToRawLongBits(8.0d);
                            C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A06, 0, jDoubleToRawLongBits), C0RG.A07, 0, Double.doubleToRawLongBits(2.0d));
                            Integer num = C0RG.A0B;
                            C29X c29xA002 = C61682qx.A00(c29xA00, num, 0, jDoubleToRawLongBits);
                            Integer num2 = C0RG.A00;
                            C29X c29xA01 = C61692qy.A01(c29xA002, num2, gradientDrawable, 2);
                            C28u c28u2 = C28u.CENTER;
                            C41681s6 c41681s63 = c2h4A002.A00;
                            C2H4 c2h4A003 = C1GB.A00(c41681s63);
                            C41681s6 c41681s64 = c2h4A003.A00;
                            C2H4 c2h4A004 = C1GB.A00(c41681s64);
                            c2h4A004.A00(C2H5.A0Q(c2h4A004.A00, C61692qy.A01(C61692qy.A01(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, num2, 0, jDoubleToRawLongBits), C0RG.A0C, 0, jDoubleToRawLongBits), num, 0, Double.doubleToRawLongBits(6.0d)), num2, gradientDrawable2, 2), num2, c28u2, 1)));
                            C29T c29t = this.A04;
                            int i2 = this.A01;
                            C2O6 c2o6 = new C2O6(i2, i2);
                            c2h4A004.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, c2o6, null, c29t, migColorScheme, null, strA08, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false));
                            c2h4A003.A00(C2H5.A0V(c41681s64, c2h4A004));
                            c2h4A002.A00(C2H5.A0E(c41681s63, c2h4A003, c29xA01));
                            c2h4A00.A00(C2H5.A0T(c41681s62, c2h4A002));
                            return C2H5.A0P(c41681s6, c2h4A00, c28u);
                        }
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
            }
        }
        return null;
    }
}

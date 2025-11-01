package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.2Ng, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Ng extends C1H4 {
    public final long A00;
    public final long A01;
    public final C0X0 A02;
    public final FbUserSession A03;
    public final EnumC28021Bz A04;
    public final MigColorScheme A05;
    public final Function0 A06;
    public final boolean A07;
    public final boolean A08;
    public final C0WF A09;
    public final C0WF A0A;
    public final C0WF A0B;

    public C2Ng(C0X0 c0x0, FbUserSession fbUserSession, EnumC28021Bz enumC28021Bz, MigColorScheme migColorScheme, Function0 function0, C0WF c0wf, C0WF c0wf2, C0WF c0wf3, long j, long j2, boolean z, boolean z2) {
        this.A05 = migColorScheme;
        this.A03 = fbUserSession;
        this.A06 = function0;
        this.A04 = enumC28021Bz;
        this.A02 = c0x0;
        this.A07 = z;
        this.A09 = c0wf;
        this.A08 = z2;
        this.A0B = c0wf2;
        this.A0A = c0wf3;
        this.A00 = j;
        this.A01 = j2;
    }

    public static final Paint A05(C2Ng c2Ng, int i) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i);
        paint.setShadowLayer(16.0f, 0.0f, 0.0f, c2Ng.A05.CsG(new C2O6(855638016, 0)));
        return paint;
    }

    public static final void A06(Context context, C0X0 c0x0, FbUserSession fbUserSession, C2Ng c2Ng, C35171fR c35171fR, EnumC28021Bz enumC28021Bz, OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata, EnumC25905CJd enumC25905CJd, String str, boolean z) {
        BTP btp = c35171fR.A00;
        if (btp == null || !C24750yX.areEqual(str, "fab_expanded")) {
            C22367AkT c22367AkTA0G = C18O.A0G();
            if (c22367AkTA0G != null) {
                c22367AkTA0G.A0D(context, c2Ng.A02, onThreadOpenSendMessageParamsMetadata, enumC25905CJd, null, c2Ng.A04.toString(), null, z);
                return;
            }
            return;
        }
        C23Q c23q = (C23Q) AbstractC29061Hl.A06(fbUserSession, 115545);
        Long l = (Long) btp.A01;
        String str2 = c35171fR.A03;
        if (str2 == null) {
            str2 = "";
        }
        EnumC198429Yx enumC198429Yx = (EnumC198429Yx) btp.A00;
        C24750yX.A0J(c0x0, enumC28021Bz);
        C18O.A1P(enumC25905CJd, 5, enumC198429Yx);
        C3S8 c3s8 = new C3S8();
        c3s8.A00 = context;
        c3s8.A01 = c0x0;
        c3s8.A03 = enumC28021Bz;
        c3s8.A06 = z;
        c3s8.A04 = enumC25905CJd;
        c3s8.A05 = str2;
        c3s8.A02 = enumC198429Yx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c23q.A03(context, l, null, C24750yX.A07(c3s8), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0319  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        String str;
        String str2;
        C2OO c2oo;
        String str3;
        C24750yX.A0G(c479229a, 0);
        C0WF c0vw = this.A09;
        if (c0vw == null) {
            c0vw = new C0VW(new C35171fR(null, null, null, null, null));
        }
        C35171fR c35171fR = (C35171fR) AbstractC51082Nu.A00(c479229a, c0vw);
        C0WF c0vw2 = this.A0B;
        if (c0vw2 == null) {
            c0vw2 = new C0VW(false);
        }
        Boolean bool = (Boolean) AbstractC51082Nu.A00(c479229a, c0vw2);
        boolean zBooleanValue = bool.booleanValue();
        C0WF c0vw3 = this.A0A;
        if (c0vw3 == null) {
            c0vw3 = new C0VW(false);
        }
        boolean zBooleanValue2 = ((Boolean) AbstractC51082Nu.A00(c479229a, c0vw3)).booleanValue();
        C2J8 c2j8 = (C2J8) C2J4.A00(c479229a, C2Nx.A00, new Object[0]);
        Object objA00 = C2J4.A00(c479229a, C51122Nz.A00, new Object[0]);
        C34631eO c34631eO = (C34631eO) C2J4.A00(c479229a, C2O2.A00, new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C2O3.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C2O4.A00);
        switch (this.A04.ordinal()) {
            case 55:
                str = "fab_highlights";
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                str = "fab_stories";
                break;
            case 57:
                str = "fab_people";
                break;
            case 58:
                str = "fab_menu";
                break;
            case 59:
                str = "fab_marketplace_folder";
                break;
            case 60:
                str = "fab_message_request";
                break;
            case 61:
                str = "fab_archived";
                break;
            case 62:
                str = "fab_community_list";
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                str = "fab_facebook_groups";
                break;
            default:
                if (!this.A08) {
                    boolean z = zBooleanValue;
                    if (c0vw3 != null) {
                        boolean z2 = ((Boolean) c0vw3.getValue()).booleanValue();
                        if (!((Boolean) c2jgA00.A00()).booleanValue()) {
                            boolean z3 = zBooleanValue;
                            boolean zBooleanValue3 = ((Boolean) c2jgA002.A00()).booleanValue();
                            if (!z || !z2 || !z3 || zBooleanValue3) {
                                str = "fab";
                                break;
                            } else {
                                str = "fab_expanded";
                                break;
                            }
                        }
                    }
                }
        }
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = (!str.equals("fab_expanded") || (str2 = c35171fR.A03) == null || (c2oo = c35171fR.A01) == null || (str3 = c35171fR.A02) == null) ? null : new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, null, str2, String.valueOf(c2oo), str3, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        final MigColorScheme migColorScheme = this.A05;
        Object objA002 = C2J4.A00(c479229a, new C2r6(this, 29), new Object[]{migColorScheme});
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C61862rG(8, c479229a, this), new Object[0]);
        C273418w c273418wA00 = C273518x.A00(67327);
        boolean zBooleanValue4 = ((Boolean) AbstractC51082Nu.A00(c479229a, ((C2O8) C272118f.A01(67326)).A01)).booleanValue();
        AbstractC51102Nw.A00(c479229a, new C61732r2(c2jgA002, this, c2jgA00, null, 0), new Object[]{C0Es.A00});
        C2JI.A00(c479229a, new C61952rP(0, this, c2jgA002, C2O9.A00(c479229a, C0AR.A00), zBooleanValue), new Object[]{bool});
        C28u c28u = C28u.CENTER;
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(null, new C61682qx(C0RG.A08, 0, Double.doubleToRawLongBits(9.0d))), new C61692qy(C0RG.A05, C2OD.A01(), 2));
        Integer num = C0RG.A0N;
        C29X c29x2 = new C29X(c29x, new C61692qy(num, false, 2));
        Integer num2 = C0RG.A00;
        C29X c29x3 = new C29X(new C29X(c29x2, new C61692qy(num2, objA002, 2)), new C61692qy(num, AbstractC480029j.A08(c479229a, 2132018272), 0));
        Integer num3 = C0RG.A01;
        C29X c29x4 = new C29X(new C29X(new C29X(new C29X(new C29X(c29x3, new C61692qy(num3, "android.widget.Button", 0)), new C61692qy(num3, true, 2)), new C50192Ix(num2, new C62032rX(this, c35171fR, c273418wA00, objA00, c2j8, str, 0))), new C61692qy(C0RG.A1G, new C2OG(c34631eO, c479229a, this, c35171fR, onThreadOpenSendMessageParamsMetadata, c2j8, str), 2)), new C61692qy(C0RG.A03, new C62032rX(this, c35171fR, c479229a, onThreadOpenSendMessageParamsMetadata, c2j8, str, 1), 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        C41681s6 c41681s62 = c2h4.A00;
        C49302Fg c49302FgA2N = null;
        C2H4 c2h42 = new C2H4(c41681s62, new ArrayList());
        if (drawable != null) {
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(36.0d);
            C29X c29x5 = new C29X(new C29X(new C29X(new C29X(null, new C61682qx(num2, 0, jDoubleToRawLongBits)), new C61682qx(C0RG.A0C, 0, jDoubleToRawLongBits)), new C61692qy(num2, c28u, 1)), new C61672qw(C0RG.A0Y, 0.94f, 2));
            ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h42.A00, 0);
            c49312FhA05.A2S(drawable);
            c49312FhA05.A2T(scaleType);
            c49312FhA05.A2P();
            AbstractC49322Fi.A00(c49312FhA05, c29x5);
            c49302FgA2N = c49312FhA05.A2N();
        }
        c2h42.A00(c49302FgA2N);
        c2h4.A00(C2H5.A0H(c41681s62, c2h42, null, null, null, null, null, null, false));
        if (this.A08 && ((Boolean) c2jgA00.A00()).booleanValue() && !zBooleanValue4) {
            final String str4 = c35171fR.A04;
            if (str4 == null) {
                str4 = "";
            }
            if (zBooleanValue2) {
                final boolean z4 = ((Boolean) c2jgA002.A00()).booleanValue() ? false : true;
                c2h4.A00(new C1H4(migColorScheme, str4, z4) { // from class: X.5rF
                    public final InterfaceC89594Fw A00;
                    public final MigColorScheme A01;
                    public final String A02;
                    public final boolean A03;

                    {
                        C24750yX.A0G(migColorScheme, 3);
                        this.A02 = str4;
                        this.A03 = z4;
                        this.A01 = migColorScheme;
                        InterfaceC89594Fw interfaceC89594Fw = AbstractC51872Rq.A01;
                        this.A00 = new C2S0(200);
                    }

                    @Override // p000X.C1H4
                    public C1GB render(C479229a c479229a2) {
                        C29X c29x6;
                        C24750yX.A0G(c479229a2, 0);
                        String str5 = this.A02;
                        if (str5.length() == 0) {
                            return null;
                        }
                        C123285rG c123285rG = new C123285rG();
                        InterfaceC89594Fw interfaceC89594Fw = this.A00;
                        c123285rG.A02 = interfaceC89594Fw;
                        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
                        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "META_AI_FAB_CONVERSATION_STARTERS_ANIMATION_KEY");
                        c51932RwA00.A03(C2IU.A06);
                        c51932RwA00.A01(0.0f);
                        c51932RwA00.A02(0.0f);
                        c51932RwA00.A02 = interfaceC89594Fw;
                        c51932RwA00.A03(C2IU.A00);
                        c51932RwA00.A01(0.0f);
                        c51932RwA00.A02(0.0f);
                        c51932RwA00.A02 = interfaceC89594Fw;
                        C2S1.A00(c479229a2, new C123295rH(c123285rG, c51932RwA00));
                        boolean z5 = this.A03;
                        C29Y c29y2 = C29X.A02;
                        if (z5) {
                            c29x6 = new C29X(null, new C61682qx(C0RG.A06, 0, Double.doubleToRawLongBits(12.0d)));
                        } else {
                            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(0.0d);
                            c29x6 = new C29X(new C29X(null, new C61682qx(C0RG.A00, 0, jDoubleToRawLongBits2)), new C61682qx(C0RG.A06, 0, jDoubleToRawLongBits2));
                        }
                        C29X c29xA00 = new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)).A00(c29x6).A00(new C29X(null, new C123305rI(c479229a2.A06, enumC51922Rv, "META_AI_FAB_CONVERSATION_STARTERS_ANIMATION_KEY")));
                        C29T c29t = C29T.A0C;
                        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, C29V.A09, null, c29t, this.A01, null, str5, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                    }
                });
            }
        }
        if (zBooleanValue && !zBooleanValue4) {
            String str5 = c35171fR.A04;
            final String str6 = str5 != null ? str5 : "";
            if (zBooleanValue2) {
                final boolean z5 = ((Boolean) c2jgA002.A00()).booleanValue() ? false : true;
                c2h4.A00(new C1H4(migColorScheme, str6, z5) { // from class: X.5rF
                    public final InterfaceC89594Fw A00;
                    public final MigColorScheme A01;
                    public final String A02;
                    public final boolean A03;

                    {
                        C24750yX.A0G(migColorScheme, 3);
                        this.A02 = str6;
                        this.A03 = z5;
                        this.A01 = migColorScheme;
                        InterfaceC89594Fw interfaceC89594Fw = AbstractC51872Rq.A01;
                        this.A00 = new C2S0(200);
                    }

                    @Override // p000X.C1H4
                    public C1GB render(C479229a c479229a2) {
                        C29X c29x6;
                        C24750yX.A0G(c479229a2, 0);
                        String str52 = this.A02;
                        if (str52.length() == 0) {
                            return null;
                        }
                        C123285rG c123285rG = new C123285rG();
                        InterfaceC89594Fw interfaceC89594Fw = this.A00;
                        c123285rG.A02 = interfaceC89594Fw;
                        EnumC51922Rv enumC51922Rv = EnumC51922Rv.GLOBAL;
                        C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "META_AI_FAB_CONVERSATION_STARTERS_ANIMATION_KEY");
                        c51932RwA00.A03(C2IU.A06);
                        c51932RwA00.A01(0.0f);
                        c51932RwA00.A02(0.0f);
                        c51932RwA00.A02 = interfaceC89594Fw;
                        c51932RwA00.A03(C2IU.A00);
                        c51932RwA00.A01(0.0f);
                        c51932RwA00.A02(0.0f);
                        c51932RwA00.A02 = interfaceC89594Fw;
                        C2S1.A00(c479229a2, new C123295rH(c123285rG, c51932RwA00));
                        boolean z52 = this.A03;
                        C29Y c29y2 = C29X.A02;
                        if (z52) {
                            c29x6 = new C29X(null, new C61682qx(C0RG.A06, 0, Double.doubleToRawLongBits(12.0d)));
                        } else {
                            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(0.0d);
                            c29x6 = new C29X(new C29X(null, new C61682qx(C0RG.A00, 0, jDoubleToRawLongBits2)), new C61682qx(C0RG.A06, 0, jDoubleToRawLongBits2));
                        }
                        C29X c29xA00 = new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1)).A00(c29x6).A00(new C29X(null, new C123305rI(c479229a2.A06, enumC51922Rv, "META_AI_FAB_CONVERSATION_STARTERS_ANIMATION_KEY")));
                        C29T c29t = C29T.A0C;
                        return new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, c29xA00, null, EnumC49722Gy.A04, C29V.A09, null, c29t, this.A01, null, str52, null, null, 1.0f, Float.MAX_VALUE, 1, true, false, true, false, false, false, false);
                    }
                });
            }
        }
        return C2H5.A0g(c41681s6, c2h4, c29x4, null, null, c28u, enumC49622Gn, null, false);
    }
}

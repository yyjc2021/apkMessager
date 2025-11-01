package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ewp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31985Ewp extends LithoView implements InterfaceC36420HSa {
    public FbUserSession A00;
    public C0M4 A01;
    public C273418w A02;
    public InterfaceC44262Ktj A03;
    public F3E A04;
    public C32709FZo A05;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d4  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        FbUserSession fbUserSession;
        int i;
        int i2;
        int i3;
        PackageManager packageManager;
        C35282GpP c35282GpP = (C35282GpP) interfaceC21880Abz;
        C24750yX.A0G(c35282GpP, 0);
        C273418w.A0G(this.A02);
        C41681s6 c41681s6 = ((LithoView) this).A0A;
        if (this.A05 == null) {
            AbstractC272018e.A05(164110);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                Context context = getContext();
                C0M4 c0m4 = this.A01;
                if (c0m4 == null) {
                    throw AnonymousClass001.A0O();
                }
                MigColorScheme migColorSchemeA00 = ((C33261bZ) c0m4.get()).A00();
                C24750yX.A0C(migColorSchemeA00);
                C24750yX.A0G(context, 2);
                C32709FZo c32709FZo = new C32709FZo();
                c32709FZo.A00 = fbUserSession2;
                c32709FZo.A03 = migColorSchemeA00;
                C273318u.A00(164109).get();
                C34340GIw c34340GIw = new C34340GIw();
                c34340GIw.A00 = context;
                c34340GIw.A05 = migColorSchemeA00;
                c34340GIw.A01 = C273318u.A01(context, 82152);
                C273418w c273418wA01 = C273318u.A01(context, 734);
                c34340GIw.A03 = C273318u.A01(context, 68627);
                c34340GIw.A02 = C273318u.A00(81923);
                AbstractC272018e.A0F((C4MP) C273418w.A0D(c273418wA01));
                try {
                    C34166GAh c34166GAh = new C34166GAh();
                    c34166GAh.A00 = context;
                    c34166GAh.A03 = C273318u.A00(68627);
                    c34166GAh.A01 = C273318u.A01(context, 66427);
                    c34166GAh.A02 = C273518x.A00(82052);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC272018e.A0D();
                    c34340GIw.A04 = c34166GAh;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c32709FZo.A02 = c34340GIw;
                    c32709FZo.A01 = C273518x.A00(82052);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A05 = c32709FZo;
                    C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                    c26uA01.A0b(100.0f);
                    c26uA01.A0q(100.0f);
                    BZC bzcA05 = C25466Bx4.A05(c41681s6);
                    fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        bzcA05.A2P(fbUserSession);
                        bzcA05.A2Q(getResources().getString(2132032184));
                        c26uA01.A2O(bzcA05);
                        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
                        c22826AsKA05.A0K();
                        c22826AsKA05.A01.A03 = this.A03;
                        FbUserSession fbUserSession3 = this.A00;
                        if (fbUserSession3 != null) {
                            String str = c35282GpP.A01;
                            ImmutableList immutableList = c35282GpP.A00;
                            boolean z = c35282GpP.A05;
                            boolean z2 = c35282GpP.A04;
                            String str2 = c35282GpP.A02;
                            boolean z3 = !z;
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            C32709FZo c32709FZo2 = this.A05;
                            if (c32709FZo2 != null) {
                                FbUserSession fbUserSession4 = this.A00;
                                if (fbUserSession4 != null) {
                                    C273418w.A0G(c32709FZo2.A01);
                                    C273418w.A0G(c32709FZo2.A01);
                                    C03S.A01(C18N.A17("surface", "vcl_meetups_scrim"));
                                    ImmutableList.Builder builder = ImmutableList.builder();
                                    LightColorScheme.A00();
                                    MigColorScheme migColorScheme = c32709FZo2.A03;
                                    C24750yX.A0G(migColorScheme, 0);
                                    C1087458v c1087458v = new C1087458v(migColorScheme, 0, 0, 72, 20);
                                    C34340GIw c34340GIw2 = c32709FZo2.A02;
                                    boolean zA01 = C0BV.A01(c34340GIw2.A05.BHB());
                                    C30389EKx c30389EKx = (C30389EKx) C273418w.A0D(c34340GIw2.A01);
                                    Context context2 = c34340GIw2.A00;
                                    Resources resources = context2.getResources();
                                    if (zA01) {
                                        C24750yX.A0C(resources);
                                        i = C01903.vcl_share_button_background_dark;
                                    } else {
                                        C24750yX.A0C(resources);
                                        i = C01903.vcl_share_button_background;
                                    }
                                    C36562HYp c36562HYp = new C36562HYp(AbstractC165617oR.A0D(c30389EKx.A02).A04(EnumC34131dQ.A2H), 0);
                                    C36562HYp c36562HYp2 = new C36562HYp(i, 0);
                                    builder.add((Object) C34340GIw.A00(c34340GIw2, new Gv4(fbUserSession4, c34340GIw2, str2, 4), C158027b5.A00(AbstractC36561HYo.A04(resources, null, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp, c36562HYp, c36562HYp, c36562HYp, false, false), context2.getString(2132032091), z3 ? 0 : 2140905640, 0), 2132032089, z3));
                                    builder.add((Object) c1087458v);
                                    Context context3 = c34340GIw2.A00;
                                    Drawable drawable = context3.getResources().getDrawable(C01892.share_app_sms, null);
                                    if (drawable == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    drawable.setAlpha(z3 ? 255 : 51);
                                    builder.add((Object) C34340GIw.A00(c34340GIw2, new Gv4(fbUserSession4, c34340GIw2, str2, 9), C158027b5.A00(drawable, context3.getString(2132032389), 0, 0), 2132024693, z3));
                                    builder.add((Object) c1087458v);
                                    boolean z4 = false;
                                    try {
                                        packageManager = c34340GIw2.A04.A00.getPackageManager();
                                    } catch (PackageManager.NameNotFoundException unused) {
                                    }
                                    if (packageManager != null) {
                                        z4 = packageManager.getApplicationInfo("com.whatsapp", 0).enabled;
                                        if (z4) {
                                            Context context4 = c34340GIw2.A00;
                                            Drawable drawable2 = context4.getResources().getDrawable(C01892.share_app_whatsapp, null);
                                            if (drawable2 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            drawable2.setAlpha(z3 ? 255 : 51);
                                            builder.add((Object) C34340GIw.A00(c34340GIw2, new Gv4(fbUserSession4, c34340GIw2, str2, 10), C158027b5.A00(drawable2, context4.getString(2132032390), 0, 0), 2132024694, z3));
                                            builder.add((Object) c1087458v);
                                        }
                                    }
                                    if (c34340GIw2.A04.A01(str2)) {
                                        Context context5 = c34340GIw2.A00;
                                        Drawable drawable3 = context5.getResources().getDrawable(C01892.share_app_ig, null);
                                        if (drawable3 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        drawable3.setAlpha(z3 ? 255 : 51);
                                        builder.add((Object) C34340GIw.A00(c34340GIw2, new Gv4(fbUserSession4, c34340GIw2, str2, 7), C158027b5.A00(drawable3, context5.getString(2132032387), 0, 0), 2132024691, z3));
                                        builder.add((Object) c1087458v);
                                    }
                                    boolean zA012 = C0BV.A01(c34340GIw2.A05.BHB());
                                    C30389EKx c30389EKx2 = (C30389EKx) C273418w.A0D(c34340GIw2.A01);
                                    Context context6 = c34340GIw2.A00;
                                    Resources resources2 = context6.getResources();
                                    if (zA012) {
                                        C24750yX.A0C(resources2);
                                        i2 = C01903.vcl_share_button_background_dark;
                                    } else {
                                        C24750yX.A0C(resources2);
                                        i2 = C01903.vcl_share_button_background;
                                    }
                                    C36562HYp c36562HYp3 = new C36562HYp(AbstractC165617oR.A0D(c30389EKx2.A02).A04(EnumC34131dQ.A2t), 0);
                                    C36562HYp c36562HYp4 = new C36562HYp(i2, 0);
                                    builder.add((Object) C34340GIw.A00(c34340GIw2, new Gv4(fbUserSession4, c34340GIw2, str2, 6), C158027b5.A00(AbstractC36561HYo.A04(resources2, null, c36562HYp4, c36562HYp4, c36562HYp4, c36562HYp4, c36562HYp3, c36562HYp3, c36562HYp3, c36562HYp3, false, false), context6.getString(2132032386), z3 ? 0 : 2140905640, 0), 2132024692, z3));
                                    builder.add((Object) c1087458v);
                                    Context context7 = c34340GIw2.A00;
                                    Resources resources3 = context7.getResources();
                                    c34340GIw2.A02.get();
                                    MigColorScheme migColorScheme2 = c34340GIw2.A05;
                                    C33291be c33291be = new C33291be();
                                    c33291be.A01 = false;
                                    c33291be.A00 = AnonymousClass001.A0K();
                                    boolean zA1U = AnonymousClass001.A1U(migColorScheme2.CsK(c33291be.A00()));
                                    int i4 = C01892.messenger_logo_light;
                                    if (zA1U) {
                                        i4 = C01892.messenger_logo_dark;
                                    }
                                    Drawable drawable4 = resources3.getDrawable(i4, null);
                                    if (drawable4 == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    drawable4.setAlpha(z3 ? 255 : 51);
                                    builder.add((Object) C34340GIw.A00(c34340GIw2, new Gv4(fbUserSession4, c34340GIw2, str2, 8), C158027b5.A00(drawable4, context7.getString(2132032388), 0, 0), 2132018603, z3));
                                    builder.add((Object) c1087458v);
                                    boolean zA013 = C0BV.A01(c34340GIw2.A05.BHB());
                                    C30389EKx c30389EKx3 = (C30389EKx) C273418w.A0D(c34340GIw2.A01);
                                    Context context8 = c34340GIw2.A00;
                                    Resources resources4 = context8.getResources();
                                    if (zA013) {
                                        C24750yX.A0C(resources4);
                                        i3 = C01903.vcl_share_button_background_dark;
                                    } else {
                                        C24750yX.A0C(resources4);
                                        i3 = C01903.vcl_share_button_background;
                                    }
                                    builderA0x.addAll(AbstractC22358AkJ.A0r(builder, C34340GIw.A00(c34340GIw2, new Gv4(fbUserSession4, c34340GIw2, str2, 5), C158027b5.A00(c30389EKx3.A03(resources4, i3), context8.getString(2132032385), z3 ? 0 : 2140905640, 0), 2132032466, z3)));
                                }
                            }
                            ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                            C0M4 c0m42 = this.A01;
                            if (c0m42 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            MigColorScheme migColorSchemeA002 = ((C33261bZ) c0m42.get()).A00();
                            C24750yX.A0C(migColorSchemeA002);
                            C24693Bju c24693Bju = new C24693Bju();
                            c24693Bju.A00 = fbUserSession3;
                            c24693Bju.A04 = str;
                            c24693Bju.A03 = immutableList;
                            c24693Bju.A06 = z;
                            c24693Bju.A05 = z2;
                            c24693Bju.A02 = immutableListA01;
                            c24693Bju.A01 = migColorSchemeA002;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c22826AsKA05.A2R(c24693Bju);
                            c26uA01.A2O(c22826AsKA05);
                            c26uA01.A0x(30.0f);
                            A10(c26uA01.A00);
                            return;
                        }
                    }
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            }
        } else {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            c26uA012.A0b(100.0f);
            c26uA012.A0q(100.0f);
            BZC bzcA052 = C25466Bx4.A05(c41681s6);
            fbUserSession = this.A00;
            if (fbUserSession != null) {
            }
        }
        C24750yX.A0O("userSession");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(655622171);
        C273418w.A0G(this.A02);
        super.onAttachedToWindow();
        F3E f3e = this.A04;
        C24750yX.A0F(f3e);
        f3e.A0Z(this);
        C0DX.A0C(-218085963, iA06);
    }

    @Override // com.facebook.litho.BaseMountingView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(439320963);
        F3E f3e = this.A04;
        C24750yX.A0F(f3e);
        f3e.A0X();
        C273418w.A0G(this.A02);
        super.onDetachedFromWindow();
        C0DX.A0C(894403106, iA06);
    }
}

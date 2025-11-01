package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.widget.LithoScrollView;
import com.facebook.messaging.aibot.launcher.activity.AiStudioProfileActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.C0424R;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwl */
/* loaded from: classes6.dex */
public final class C29692Dwl extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1522$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29692Dwl(Function0 function0, Function0 function02, int i) {
        super(0);
        this.f1522$t = i;
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
                this.A01 = function0;
                this.A00 = function02;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 46:
            default:
                this.A00 = function0;
                this.A01 = function02;
                break;
        }
    }

    public static C29692Dwl A00(Object obj, Object obj2, int i) {
        return new C29692Dwl(i, obj, obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x011f A[PHI: r13
      0x011f: PHI (r13v7 boolean) = (r13v4 boolean), (r13v8 boolean) binds: [B:218:0x011d, B:216:0x011a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0126 A[PHI: r13
      0x0126: PHI (r13v6 boolean) = (r13v4 boolean), (r13v7 boolean) binds: [B:218:0x011d, B:220:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        C49352Fl c49352Fl;
        C29X c29x;
        int i;
        C2TK c2tkA0o;
        int i2;
        C4FA c4fa;
        Object obj;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        Object objInvoke;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        EnumC25990CMk enumC25990CMk;
        EnumC25989CMj enumC25989CMj;
        String str;
        int i3;
        BTM btm;
        int i4;
        C479229a c479229a;
        int i5;
        Context context;
        String str2;
        String str3;
        Object obj2;
        switch (this.f1522$t) {
            case 9:
                C25252Bt7 c25252Bt7 = (C25252Bt7) this.A01;
                int i6 = c25252Bt7.A00;
                DVL dvl = new DVL();
                dvl.A00 = i6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c49352Fl = (C49352Fl) this.A00;
                c29x = null;
                i = 0;
                c2tkA0o = AbstractC22353AkE.A0o(C28330DUy.A00, 3, false);
                i2 = 23;
                obj = c25252Bt7;
                c4fa = dvl;
                C49402Fq c49402FqA0o = AbstractC22358AkJ.A0o(c49352Fl, c2tkA0o, C29967E3i.A00(obj, i2));
                long jA06 = AbstractC22357AkI.A06();
                return new C2G1(AbstractC22362AkN.A0Y(c29x, AbstractC22353AkE.A0m(i, jA06), i, jA06), c4fa, c49402FqA0o);
            case 10:
            case 11:
            case 12:
            case 13:
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    return AbstractC22359AkK.A0H(this.A01);
                }
                return objInvoke;
            case 14:
                C4FA c4fa2 = C28335DVd.A00;
                Object obj3 = this.A01;
                c49352Fl = (C49352Fl) this.A00;
                c29x = null;
                i = 0;
                c2tkA0o = AbstractC22353AkE.A0o(C28331DUz.A00, 3, false);
                i2 = 32;
                obj = obj3;
                c4fa = c4fa2;
                C49402Fq c49402FqA0o2 = AbstractC22358AkJ.A0o(c49352Fl, c2tkA0o, C29967E3i.A00(obj, i2));
                long jA062 = AbstractC22357AkI.A06();
                return new C2G1(AbstractC22362AkN.A0Y(c29x, AbstractC22353AkE.A0m(i, jA062), i, jA062), c4fa, c49402FqA0o2);
            case 15:
                C23341B4m c23341B4m = (C23341B4m) this.A01;
                C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23341B4m.A0Y);
                C2ON c2onA01 = C23341B4m.A01(c23341B4m);
                BRU bru = (BRU) this.A00;
                String str4 = bru.A0B;
                Integer num = C23341B4m.A04(c23341B4m).A09;
                String strA02 = C27840D9e.A02(c23341B4m);
                boolean zA1Y = AbstractC22357AkI.A1Y(num);
                C27862DAx.A06(c2onA01, c27862DAxA0N, Long.valueOf(C27862DAx.A02(str4)), "header_more_menu_sheet_view_creator_clicked", strA02, C27862DAx.A04(zA1Y, zA1Y, zA1Y), AbstractC27678Czn.A01(num));
                C23109AxG c23109AxGA04 = C23341B4m.A04(c23341B4m);
                BTM btm2 = bru.A05;
                ThreadKey threadKey = bru.A07;
                C0X0 c0x0BjJ = c23341B4m.A0h.BjJ();
                C2ON c2onA012 = C23341B4m.A01(c23341B4m);
                C24750yX.A0G(btm2, zA1Y ? 1 : 0);
                if (btm2.A01 != null && btm2.A03 != null && threadKey != null) {
                    AbstractC27812D5n.A00(c23109AxGA04.A01, c0x0BjJ, c2onA012, c23109AxGA04.A02, btm2, threadKey);
                }
                return C0Es.A00;
            case 16:
                C23341B4m c23341B4m2 = (C23341B4m) this.A01;
                C27862DAx c27862DAxA0N2 = AbstractC22357AkI.A0N(c23341B4m2.A0Y);
                C2ON c2onA013 = C23341B4m.A01(c23341B4m2);
                String str5 = ((BRU) this.A00).A0B;
                Integer num2 = C23341B4m.A04(c23341B4m2).A09;
                String strA022 = C27840D9e.A02(c23341B4m2);
                boolean zA1Y2 = AbstractC22357AkI.A1Y(num2);
                C27862DAx.A06(c2onA013, c27862DAxA0N2, Long.valueOf(C27862DAx.A02(str5)), "header_more_menu_sheet_edit_ai_clicked", strA022, C27862DAx.A04(zA1Y2, zA1Y2, zA1Y2), AbstractC27678Czn.A01(num2));
                C23109AxG c23109AxGA042 = C23341B4m.A04(c23341B4m2);
                InterfaceC875145m interfaceC875145m = c23341B4m2.A06;
                if (interfaceC875145m == null) {
                    AbstractC22352AkD.A16();
                    throw C0RU.createAndThrow();
                }
                C2ON c2onA014 = C23341B4m.A01(c23341B4m2);
                if (str5 != null && str5.length() != 0) {
                    Context context2 = c23109AxGA042.A01;
                    boolean zA00 = AbstractC31971Xk.A00(context2);
                    C24750yX.A0G(context2, zA1Y2 ? 1 : 0);
                    C22367AkT c22367AkTA00 = AbstractC30195ECn.A00().A00();
                    if (zA00) {
                        if (c22367AkTA00 != null) {
                            c22367AkTA00.A0L(context2, c2onA014, str5);
                        }
                    } else if (c22367AkTA00 != null) {
                        B5X.A0A.A00(c2onA014, interfaceC875145m, EnumC25885CIf.A03, "", str5, zA1Y2);
                    }
                }
                return C0Es.A00;
            case 17:
                String str6 = ((BRU) this.A00).A0B;
                if (str6 != null) {
                    C23341B4m c23341B4m3 = (C23341B4m) this.A01;
                    View view = c23341B4m3.A0d.mView;
                    if (view != null && (context = c23341B4m3.getContext()) != null) {
                        ((C27430Cux) C273418w.A0D(c23341B4m3.A0X)).A00(context, view, C23341B4m.A01(c23341B4m3), AbstractC165607oQ.A0C(c23341B4m3.A0i), str6, C27840D9e.A02(c23341B4m3), new C43376KeO(context, c23341B4m3, str6, 8), false, false, false);
                    }
                }
                return C0Es.A00;
            case 18:
                D8F d8f = (D8F) AbstractC272018e.A05(82352);
                BRU bru2 = (BRU) this.A00;
                String str7 = bru2.A0B;
                long jA0A = AbstractC22360AkL.A0A(str7);
                C56332fO c56332fOA01 = D8F.A01(d8f);
                if (C0JZ.A00(c56332fOA01)) {
                    AbstractC22362AkN.A1E(c56332fOA01, "thread_context_menu_remix_button_clicked", jA0A);
                }
                C23109AxG c23109AxGA043 = C23341B4m.A04((C23341B4m) this.A01);
                String str8 = bru2.A05.A02;
                if (str8 != null && str8.length() != 0) {
                    Context context3 = c23109AxGA043.A01;
                    C24750yX.A0G(context3, 0);
                    if (C18O.A0G() != null) {
                        C06I c06iA0q = AbstractC22359AkK.A0q();
                        Intent intentA0E = C18N.A0E(context3, AiStudioProfileActivity.class);
                        intentA0E.putExtra("AiStudioProfileActivity.bot_creator_name", str8);
                        intentA0E.putExtra("AiStudioProfileActivity.persona_id", str7);
                        intentA0E.putExtra("AiStudioProfileActivity.fragment_type", "AI_BOT_REMIX");
                        AbstractC22354AkF.A10(context3, intentA0E, c06iA0q);
                    }
                }
                return C0Es.A00;
            case 19:
            case 20:
            case 22:
            case 24:
            case 25:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Function0 function02 = (Function0) this.A00;
                if (function02 == null || (objInvoke = function02.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
            case 21:
                ViewModelStoreOwner viewModelStoreOwnerA0E2 = AbstractC22356AkH.A0E(this.A00);
                if (!(viewModelStoreOwnerA0E2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E2) == null || (objInvoke = hasDefaultViewModelProviderFactory2.getDefaultViewModelProviderFactory()) == null) {
                    return ((Fragment) this.A01).getDefaultViewModelProviderFactory();
                }
                return objInvoke;
            case 23:
                B6C b6c = (B6C) this.A01;
                B6C.A01((Fragment) this.A00, b6c, C34231dc.__redex_internal_original_name);
                AbstractC22355AkG.A0Q(b6c).A09();
                return C0Es.A00;
            case 26:
                AbstractC22352AkD.A1R(this.A00);
                ((Cx0) this.A01).A02 = null;
                return C0Es.A00;
            case 27:
                C24717BkI c24717BkI = (C24717BkI) this.A01;
                boolean z = c24717BkI.A06;
                C23924BRb c23924BRb = c24717BkI.A04;
                String str9 = null;
                String str10 = c23924BRb != null ? c23924BRb.A0H : null;
                Uri uri = (Uri) this.A00;
                if (c23924BRb == null || (btm = c23924BRb.A0A) == null) {
                    if (c23924BRb == null) {
                        enumC25990CMk = null;
                        enumC25989CMj = null;
                        str = null;
                        i3 = 0;
                    }
                    BRI bri = new BRI();
                    bri.A07 = z;
                    bri.A06 = str10;
                    bri.A01 = uri;
                    bri.A05 = str9;
                    bri.A03 = enumC25990CMk;
                    bri.A02 = enumC25989CMj;
                    bri.A04 = str;
                    bri.A00 = i3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return bri;
                }
                str9 = btm.A02;
                enumC25990CMk = c23924BRb.A09;
                enumC25989CMj = c23924BRb.A08;
                str = c23924BRb.A0D;
                i3 = c23924BRb.A00;
                BRI bri2 = new BRI();
                bri2.A07 = z;
                bri2.A06 = str10;
                bri2.A01 = uri;
                bri2.A05 = str9;
                bri2.A03 = enumC25990CMk;
                bri2.A02 = enumC25989CMj;
                bri2.A04 = str;
                bri2.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bri2;
            case 28:
                C24820Blx c24820Blx = (C24820Blx) this.A01;
                if (c24820Blx.A05 != null) {
                    C2JG c2jg = (C2JG) this.A00;
                    c2jg.A05(C29768DyB.A00);
                    C29037Dlz.A01(c2jg, c24820Blx.A0A, 26);
                }
                i4 = 7;
                return AbstractC165627oS.A0S(i4);
            case 29:
                C2JG c2jg2 = (C2JG) this.A01;
                if (AbstractC165627oS.A1Y(c2jg2)) {
                    LithoScrollView lithoScrollView = ((JLH) this.A00).A00;
                    if (lithoScrollView != null) {
                        lithoScrollView.A0N(130);
                    }
                    c2jg2.A05(C29770DyD.A00);
                }
                i4 = 8;
                return AbstractC165627oS.A0S(i4);
            case 30:
                DKB dkb = (DKB) this.A01;
                C23924BRb c23924BRb2 = (C23924BRb) this.A00;
                C27862DAx c27862DAxA0N3 = AbstractC22357AkI.A0N(dkb.A07);
                C2ON c2on = dkb.A03;
                String str11 = c23924BRb2.A0I;
                Integer numA01 = dkb.A01();
                String strA023 = dkb.A02();
                boolean z2 = c23924BRb2.A0e;
                boolean zA002 = c23924BRb2.A00();
                boolean zA1Z = AbstractC22357AkI.A1Z(numA01);
                C27862DAx.A06(c2on, c27862DAxA0N3, Long.valueOf(C27862DAx.A02(str11)), "header_more_menu_sheet_share_ai_clicked", strA023, C27862DAx.A04(zA1Z, z2, zA002), AbstractC27678Czn.A01(numA01));
                String str12 = c23924BRb2.A0D;
                if (str11 != null) {
                    C34202GCf c34202GCf = (C34202GCf) AbstractC272018e.A05(101328);
                    FbUserSession fbUserSession = dkb.A04;
                    Context context4 = dkb.A00;
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    c1cpA0g.A04(AbstractC93734aB.A15(c23924BRb2.A0B));
                    c1cpA0g.A20 = zA1Z;
                    c1cpA0g.A0S = new Name(c23924BRb2.A0H);
                    c1cpA0g.A1U = String.valueOf(c23924BRb2.A05);
                    User user = new User(c1cpA0g);
                    BTM btm3 = c23924BRb2.A0A;
                    String str13 = btm3.A02;
                    if (str13 == null) {
                        str13 = "";
                    }
                    String str14 = btm3.A03;
                    String str15 = c23924BRb2.A0L;
                    String str16 = str15 != null ? str15 : "";
                    boolean z3 = false;
                    boolean zA1W = C18O.A1W(c23924BRb2.A08, EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED);
                    if (c23924BRb2.A09 == EnumC25990CMk.YES) {
                        C273418w.A0G(dkb.A05);
                        if (C18N.A1X(C1CO.A05(fbUserSession), 72340890082941057L)) {
                            z3 = true;
                        }
                    }
                    if (c2on == null) {
                        c2on = C2ON.A0B;
                    }
                    c34202GCf.A01(context4, c2on, fbUserSession, user, str11, str13, str14, str16, zA1W, z3);
                } else if (str12 != null) {
                    ((G6H) C273418w.A0D(C273318u.A00(82616))).A00(dkb.A00, dkb.A04, str12, c23924BRb2.A0H, String.valueOf(c23924BRb2.A05), c23924BRb2.A0K);
                }
                return C0Es.A00;
            case 31:
                DKB dkb2 = (DKB) this.A01;
                C23924BRb c23924BRb3 = (C23924BRb) this.A00;
                C27862DAx c27862DAxA0N4 = AbstractC22357AkI.A0N(dkb2.A07);
                C2ON c2on2 = dkb2.A03;
                String str17 = c23924BRb3.A0I;
                Integer numA012 = dkb2.A01();
                C27862DAx.A06(c2on2, c27862DAxA0N4, Long.valueOf(C27862DAx.A02(str17)), "header_more_menu_sheet_view_creator_clicked", dkb2.A02(), C27862DAx.A04(AbstractC22357AkI.A1Z(numA012), c23924BRb3.A0e, c23924BRb3.A00()), AbstractC27678Czn.A01(numA012));
                AbstractC27812D5n.A00(dkb2.A00, dkb2.A02, c2on2, dkb2.A04, c23924BRb3.A0A, c23924BRb3.A0B);
                return C0Es.A00;
            case 32:
                String str18 = ((C23924BRb) this.A00).A0I;
                if (str18 != null) {
                    DKB dkb3 = (DKB) this.A01;
                    C22367AkT c22367AkTA0G = C18O.A0G();
                    if (c22367AkTA0G != null) {
                        c22367AkTA0G.A0L(dkb3.A00, dkb3.A03, str18);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                DKB dkb4 = (DKB) this.A01;
                ThreadKey threadKey2 = (ThreadKey) this.A00;
                C23924BRb c23924BRbA00 = dkb4.A00();
                C27862DAx c27862DAxA0N5 = AbstractC22357AkI.A0N(dkb4.A07);
                C2ON c2on3 = dkb4.A03;
                String str19 = null;
                if (c23924BRbA00 != null) {
                    str2 = c23924BRbA00.A0I;
                    str3 = c23924BRbA00.A0D;
                    str19 = c23924BRbA00.A0H;
                } else {
                    str2 = null;
                    str3 = null;
                }
                Integer numA013 = dkb4.A01();
                String strA024 = dkb4.A02();
                if (c23924BRbA00 != null) {
                    boolean z4 = true;
                    if (!c23924BRbA00.A0e) {
                        z4 = false;
                        if (c23924BRbA00 != null) {
                            boolean z5 = c23924BRbA00.A00();
                            c27862DAxA0N5.A09(c2on3, numA013, str2, str3, str19, strA024, true, z4, z5);
                            AbstractC27812D5n.A02(dkb4.A00, dkb4.A02, dkb4.A04, threadKey2);
                        }
                    }
                }
                return C0Es.A00;
            case 34:
                DKB dkb5 = (DKB) this.A01;
                C23924BRb c23924BRb4 = (C23924BRb) this.A00;
                C24750yX.A0G(c23924BRb4, 0);
                C22367AkT c22367AkTA0G2 = C18O.A0G();
                if (c22367AkTA0G2 != null) {
                    c22367AkTA0G2.A0O(dkb5.A00, c23924BRb4.A0B, c23924BRb4.A0I, c23924BRb4.A0H);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                DKB dkb6 = (DKB) this.A01;
                C23924BRb c23924BRb5 = (C23924BRb) this.A00;
                String str20 = c23924BRb5.A0I;
                if (str20 != null) {
                    ((C27430Cux) AbstractC272018e.A05(82615)).A00(dkb6.A00, dkb6.A01, dkb6.A03, dkb6.A04, str20, dkb6.A02(), new C22410AlA(str20, dkb6, 4), true, c23924BRb5.A0e, c23924BRb5.A00());
                }
                return C0Es.A00;
            case 36:
                DKB dkb7 = (DKB) this.A01;
                C23924BRb c23924BRb6 = (C23924BRb) this.A00;
                C24750yX.A0G(c23924BRb6, 0);
                D8F d8f2 = (D8F) AbstractC272018e.A05(82352);
                String str21 = c23924BRb6.A0I;
                long jA0A2 = AbstractC22360AkL.A0A(str21);
                C56332fO c56332fOA012 = D8F.A01(d8f2);
                if (C0JZ.A00(c56332fOA012)) {
                    AbstractC22362AkN.A1E(c56332fOA012, "thread_context_menu_remix_button_clicked", jA0A2);
                }
                if (C18O.A0G() != null) {
                    Context context5 = dkb7.A00;
                    String str22 = c23924BRb6.A0A.A02;
                    C06I c06iA0q2 = AbstractC22359AkK.A0q();
                    Intent intentA0E2 = C18N.A0E(context5, AiStudioProfileActivity.class);
                    intentA0E2.putExtra("AiStudioProfileActivity.bot_creator_name", str22);
                    intentA0E2.putExtra("AiStudioProfileActivity.persona_id", str21);
                    intentA0E2.putExtra("AiStudioProfileActivity.fragment_type", "AI_BOT_REMIX");
                    AbstractC22354AkF.A10(context5, intentA0E2, c06iA0q2);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                DKB dkb8 = (DKB) this.A01;
                C23924BRb c23924BRb7 = (C23924BRb) this.A00;
                AbstractC27812D5n.A01(dkb8.A00, dkb8.A02, dkb8.A03, dkb8.A04, c23924BRb7.A0B, c23924BRb7.A0H);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                GradientDrawable gradientDrawable = new GradientDrawable();
                C2H4 c2h4 = (C2H4) this.A00;
                C25127Bqu c25127Bqu = (C25127Bqu) this.A01;
                float[] fArr = new float[8];
                int i7 = 0;
                do {
                    fArr[i7] = AbstractC165637oT.A05(c2h4, 12.0d);
                    i7++;
                } while (i7 < 8);
                gradientDrawable.setCornerRadii(fArr);
                C33331bj c33331bj = C5NW.A01;
                gradientDrawable.setColor(ColorStateList.valueOf(AbstractC22355AkG.A0j(c25127Bqu.A02).CsH(C0RG.A0Y)));
                return gradientDrawable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24752Bkr c24752Bkr = (C24752Bkr) this.A01;
                String str23 = c24752Bkr.A04;
                int length = str23.length();
                boolean z6 = c24752Bkr.A08;
                if (length == 0) {
                    if (z6) {
                        c479229a = (C479229a) this.A00;
                        i5 = 2132034755;
                    } else {
                        if (!c24752Bkr.A07) {
                            if (c24752Bkr.A06) {
                                return c24752Bkr.A05;
                            }
                            return null;
                        }
                        c479229a = (C479229a) this.A00;
                        i5 = 2132034757;
                    }
                } else if (z6) {
                    c479229a = (C479229a) this.A00;
                    i5 = 2132034756;
                } else {
                    boolean z7 = c24752Bkr.A07;
                    c479229a = (C479229a) this.A00;
                    i5 = 2132034736;
                    if (z7) {
                        i5 = 2132034758;
                    }
                }
                return AbstractC480029j.A09(c479229a, str23, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
                AbstractC22352AkD.A1R(this.A01);
                obj2 = this.A00;
                AbstractC22352AkD.A1R(obj2);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 46:
                AbstractC22352AkD.A1R(this.A00);
                obj2 = this.A01;
                AbstractC22352AkD.A1R(obj2);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29692Dwl(int i, Object obj, Object obj2) {
        super(0);
        this.f1522$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }
}

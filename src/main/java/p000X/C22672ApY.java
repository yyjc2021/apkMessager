package p000X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountlogin.fragment.AccountLoginFbAccessTokenFromPluginFragment;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSubscriptionsBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: X.ApY */
/* loaded from: classes6.dex */
public final class C22672ApY extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f996$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22672ApY(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f996$t = i;
        this.A01 = obj;
    }

    public static Fragment A00(Object obj, C22672ApY c22672ApY) {
        C0AX.A01(obj);
        return (Fragment) c22672ApY.A01;
    }

    public static C22672ApY A01(Object obj, C22672ApY c22672ApY, int i) {
        C22672ApY c22672ApY2 = new C22672ApY(obj, null, i);
        c22672ApY.A00 = 1;
        return c22672ApY2;
    }

    public static C22390Akq A02(Object obj, C22672ApY c22672ApY, int i) {
        C22390Akq c22390Akq = new C22390Akq(obj, null, i);
        c22672ApY.A00 = 1;
        return c22390Akq;
    }

    @NeverInline
    public static void A03(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22672ApY(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C22672ApY(this.A01, interfaceC09350Kg, AbstractC22363AkO.A01(this.f996$t));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22672ApY) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x002b A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objA00;
        switch (this.f996$t) {
            case 0:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    C40979Ja9 c40979Ja9 = (C40979Ja9) this.A01;
                    InterfaceC17500kW interfaceC17500kW = ((AvatarConfigRepository) C273418w.A0D(c40979Ja9.A00)).A05;
                    HT9 ht9 = new HT9(c40979Ja9, 0);
                    this.A00 = 1;
                    objA00 = interfaceC17500kW.collect(ht9, this);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 1:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    C22627Aop c22627Aop = (C22627Aop) this.A01;
                    InterfaceC17500kW interfaceC17500kW2 = ((AvatarConfigRepository) C273418w.A0D(c22627Aop.A03)).A05;
                    C22412AlC c22412AlCA00 = C22412AlC.A00(c22627Aop, 6);
                    this.A00 = 1;
                    objA00 = interfaceC17500kW2.collect(c22412AlCA00, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Iterator itA10 = AbstractC22353AkE.A10(this.A01);
                while (itA10.hasNext()) {
                    Uri uri = (Uri) itA10.next();
                    try {
                        AnonymousClass001.A0G(uri.getPath()).delete();
                    } catch (Exception e) {
                        InterfaceC09250Jq interfaceC09250JqA01 = ((C51155Ol7) C272118f.A01(99493)).A01("sticker_asset_delete_failure", "InspirationAttachmentOverlayUtil");
                        if (interfaceC09250JqA01 != null) {
                            interfaceC09250JqA01.A8c(TraceFieldType.Uri, uri.toString());
                            interfaceC09250JqA01.CxF(e);
                            interfaceC09250JqA01.report();
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    JYC jyc = (JYC) this.A01;
                    this.A00 = 1;
                    objA00 = jyc.A00(this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 4:
                C0AY c0ay2 = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                } else {
                    C0AX.A01(obj);
                    AccountLoginFbAccessTokenFromPluginFragment accountLoginFbAccessTokenFromPluginFragment = (AccountLoginFbAccessTokenFromPluginFragment) this.A01;
                    accountLoginFbAccessTokenFromPluginFragment.requireContext();
                    this.A00 = 1;
                    obj = AccountLoginFbAccessTokenFromPluginFragment.A03(accountLoginFbAccessTokenFromPluginFragment, this);
                    if (obj == c0ay2) {
                        return c0ay2;
                    }
                }
                ((AbstractC44967LEr) this.A01).A1b((EnumC46585MGs) obj);
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    AiSubscriptionsBottomSheetDialogFragment aiSubscriptionsBottomSheetDialogFragment = (AiSubscriptionsBottomSheetDialogFragment) this.A01;
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    C18A c18a = new C18A((InterfaceC17500kW) ((C23118AxU) aiSubscriptionsBottomSheetDialogFragment.A03.getValue()).A04, 4);
                    C22412AlC c22412AlCA002 = C22412AlC.A00(aiSubscriptionsBottomSheetDialogFragment, 7);
                    this.A00 = 1;
                    objA00 = c18a.collect(c22412AlCA002, this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA00 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA00, Lifecycle.State.CREATED, A02(fragmentA00, this, 10), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5O b5o = (B5O) this.A01;
                    objA00 = C0B1.A00(this, A02(b5o, this, 12), ((C23100Ax7) b5o.A07.getValue()).A07);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA002 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA002, Lifecycle.State.CREATED, A01(fragmentA002, this, 7), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5O b5o2 = (B5O) this.A01;
                    objA00 = C0B1.A00(this, A02(b5o2, this, 13), ((C23100Ax7) b5o2.A07.getValue()).A08);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA003 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA003, Lifecycle.State.CREATED, A01(fragmentA003, this, 9), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5K b5k = (B5K) this.A01;
                    objA00 = C0B1.A00(this, A02(b5k, this, 14), ((C23099Ax6) b5k.A07.getValue()).A07);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA004 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA004, Lifecycle.State.CREATED, A01(fragmentA004, this, 11), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5E b5e = (B5E) this.A01;
                    objA00 = C0B1.A00(this, A02(b5e, this, 15), ((C23085Awq) b5e.A05.getValue()).A04);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 14:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA005 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA005, Lifecycle.State.CREATED, A01(fragmentA005, this, 13), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 15:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    C23099Ax6 c23099Ax6 = (C23099Ax6) this.A01;
                    objA00 = C0B1.A00(this, A02(c23099Ax6, this, 16), C29057DmO.A01(c23099Ax6, c23099Ax6.A07, c23099Ax6.A06, 1));
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 16:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5C b5c = (B5C) this.A01;
                    objA00 = C0B1.A00(this, A02(b5c, this, 31), AbstractC22353AkE.A0Z(b5c.A04).A0b);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 17:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA006 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA006, Lifecycle.State.CREATED, A01(fragmentA006, this, 16), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C23354B5a c23354B5a = (C23354B5a) this.A01;
                LithoView lithoView = c23354B5a.A00;
                if (lithoView != null) {
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c23354B5a.A04);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23354B5a.A01);
                    InterfaceC36401HRb interfaceC36401HRb = c23354B5a.A03;
                    C22424AlO c22424AlO = new C22424AlO(c23354B5a, 44);
                    C29Y c29y = C29X.A02;
                    lithoView.A11(new C24982BoZ(fbUserSessionA0C, AbstractC165627oS.A0Y(null, C0RG.A00, C29967E3i.A00(c23354B5a, 6)), migColorSchemeA0o, interfaceC36401HRb, c22424AlO));
                }
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA007 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA007, Lifecycle.State.CREATED, A01(fragmentA007, this, 18), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 20:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5T b5t = (B5T) this.A01;
                    objA00 = C0B1.A00(this, A02(b5t, this, 32), AbstractC22353AkE.A0Z(b5t.A05).A0a);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 21:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5X b5x = (B5X) this.A01;
                    objA00 = C0B1.A00(this, A02(b5x, this, 35), AbstractC22353AkE.A0Z(b5x.A09).A0Q);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA008 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA008, Lifecycle.State.CREATED, A01(fragmentA008, this, 21), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5X b5x2 = (B5X) this.A01;
                    objA00 = C0B1.A00(this, A02(b5x2, this, 40), AbstractC22353AkE.A0Z(b5x2.A09).A0V);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 24:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA009 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA009, Lifecycle.State.STARTED, A01(fragmentA009, this, 23), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5X b5x3 = (B5X) this.A01;
                    objA00 = C0B1.A00(this, A02(b5x3, this, 41), AbstractC22353AkE.A0Z(b5x3.A09).A0G);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 26:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5B b5b = (B5B) this.A01;
                    objA00 = C0B1.A00(this, A02(b5b, this, 42), AbstractC22353AkE.A0Z(b5b.A08).A0b);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0010 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0010, Lifecycle.State.CREATED, A01(fragmentA0010, this, 26), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5B b5b2 = (B5B) this.A01;
                    objA00 = C0B1.A00(this, A02(b5b2, this, 43), AbstractC22353AkE.A0Z(b5b2.A08).A0a);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0011 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0011, Lifecycle.State.STARTED, A01(fragmentA0011, this, 28), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5F b5f = (B5F) this.A01;
                    objA00 = C0B1.A00(this, A02(b5f, this, 44), AbstractC22353AkE.A0Z(b5f.A06).A0O);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 31:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0012 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0012, Lifecycle.State.CREATED, A01(fragmentA0012, this, 30), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 32:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B3n b3n = (B3n) this.A01;
                    objA00 = C0B1.A00(this, A02(b3n, this, 45), AbstractC22353AkE.A0Z(b3n.A05).A0b);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0013 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0013, Lifecycle.State.CREATED, A01(fragmentA0013, this, 32), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5N b5n = (B5N) this.A01;
                    objA00 = C0B1.A00(this, A02(b5n, this, 46), AbstractC22353AkE.A0Z(b5n.A06).A0M);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0014 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0014, Lifecycle.State.CREATED, A01(fragmentA0014, this, 34), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 36:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5N b5n2 = (B5N) this.A01;
                    objA00 = C0B1.A00(this, A02(b5n2, this, 47), AbstractC22353AkE.A0Z(b5n2.A06).A0G);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B59 b59 = (B59) this.A01;
                    objA00 = C0B1.A00(this, A02(b59, this, 48), AbstractC22353AkE.A0Z(b59.A06).A0P);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0015 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0015, Lifecycle.State.CREATED, A01(fragmentA0015, this, 37), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5L b5l = (B5L) this.A01;
                    objA00 = C0B1.A00(this, A02(b5l, this, 49), AbstractC22353AkE.A0Z(b5l.A06).A0F);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0016 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0016, Lifecycle.State.CREATED, A01(fragmentA0016, this, 39), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5S b5s = (B5S) this.A01;
                    C0WC c0wc = AbstractC22353AkE.A0Z(b5s.A09).A0T;
                    C29038Dm0 c29038Dm0 = new C29038Dm0(b5s, null, 0);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c29038Dm0, c0wc);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0017 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0017, Lifecycle.State.CREATED, A01(fragmentA0017, this, 41), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5P b5p = (B5P) this.A01;
                    C0WF c0wf = AbstractC22353AkE.A0Z(b5p.A07).A0e;
                    C22389Akp c22389Akp = new C22389Akp(b5p, (InterfaceC09350Kg) null);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c22389Akp, c0wf);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 44:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0018 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0018, Lifecycle.State.CREATED, A01(fragmentA0018, this, 43), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 45:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5J b5j = (B5J) this.A01;
                    C0WC c0wc2 = AbstractC22353AkE.A0Z(b5j.A08).A0K;
                    C29038Dm0 c29038Dm02 = new C29038Dm0(b5j, null, 1);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c29038Dm02, c0wc2);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 46:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5Q b5q = (B5Q) this.A01;
                    C0WC c0wc3 = AbstractC22353AkE.A0Z(b5q.A08).A0Q;
                    C29038Dm0 c29038Dm03 = new C29038Dm0(b5q, null, 4);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c29038Dm03, c0wc3);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    Fragment fragmentA0019 = A00(obj, this);
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA0019, Lifecycle.State.CREATED, A01(fragmentA0019, this, 46), this);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5Q b5q2 = (B5Q) this.A01;
                    C0WC c0wc4 = AbstractC22353AkE.A0Z(b5q2.A08).A0G;
                    C29038Dm0 c29038Dm04 = new C29038Dm0(b5q2, null, 9);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c29038Dm04, c0wc4);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            default:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    C0AX.A01(obj);
                    B5Z b5z = (B5Z) this.A01;
                    C0WC c0wc5 = AbstractC22353AkE.A0Z(b5z.A0P).A0L;
                    C29038Dm0 c29038Dm05 = new C29038Dm0(b5z, null, 10);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c29038Dm05, c0wc5);
                    if (objA00 == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
        }
    }
}

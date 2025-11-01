package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.model.ViewState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.incall.impl.profilecard.ProfileCardFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.Sticker;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxL */
/* loaded from: classes6.dex */
public final class C29728DxL extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1538$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29728DxL(int i, Object obj, Object obj2, Object obj3, boolean z) {
        super(1);
        this.f1538$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A03 = z;
        this.A00 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x037c  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        BZS bzsA05;
        C25482BxK c25482BxK;
        InterfaceC22548AnS interfaceC22548AnS;
        C2H9 c2h9A0g;
        int i2;
        C31757Es4 c31757Es4;
        C27543Cx4 c27543Cx4;
        UBW ubw;
        switch (this.f1538$t) {
            case 0:
                List listA0x = AbstractC22355AkG.A0x(obj);
                C41700Jm2 c41700Jm2 = (C41700Jm2) this.A02;
                C41700Jm2.A00(c41700Jm2.A00, c41700Jm2, (ThreadKey) this.A01, (Integer) this.A00, listA0x, this.A03);
                return C0Es.A00;
            case 1:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                C24811Blo c24811Blo = (C24811Blo) this.A02;
                FbUserSession fbUserSession = c24811Blo.A01;
                Object obj2 = this.A00;
                C57162hE c57162hE = (C57162hE) this.A01;
                boolean z = this.A03;
                C41681s6 c41681s6 = c2h4.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                MigColorScheme migColorScheme = c24811Blo.A05;
                C2HE c2heA0i = AbstractC22359AkK.A0i(c2h4A0V.A00, AbstractC480029j.A08(c2h4A0V, 2132029565), false);
                AbstractC22357AkI.A1O(c2heA0i);
                AbstractC165617oR.A1G(c2heA0i, EnumC45451zD.A05);
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC93744aC.A1E(c2heA0i, enumC45451zD);
                AbstractC22358AkJ.A1H(c2h4A0V, migColorScheme, c2heA0i);
                if (!c24811Blo.A06) {
                    String strA08 = AbstractC480029j.A08(c2h4A0V, 2132029563);
                    C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A0V.AgU(), false);
                    AbstractC22358AkJ.A1R(c2heA0o, strA08);
                    c2heA0o.A2Q();
                    AbstractC165617oR.A1H(c2heA0o, enumC45451zD);
                    AbstractC165617oR.A1G(c2heA0o, EnumC45451zD.A03);
                    c2h4A0V.A00(AbstractC22353AkE.A0g(c24811Blo.A05, c2heA0o));
                }
                AbstractC22353AkE.A1I(c41681s6, c2h4A0V, c2h4);
                MigColorScheme migColorScheme2 = c24811Blo.A05;
                C24071BZs c24071BZsA05 = C25487BxP.A05(c41681s6);
                c24071BZsA05.A2P(fbUserSession);
                c24071BZsA05.A1o(C28u.STRETCH);
                c24071BZsA05.A01.A0E = !z;
                c24071BZsA05.A1m(c57162hE);
                c24071BZsA05.A27("EbOneTimeCodeRestoreComponent-input");
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
                AbstractC165617oR.A1F(c24071BZsA05, enumC45451zD2);
                c24071BZsA05.A2Q(migColorScheme2);
                C25487BxP c25487BxP = c24071BZsA05.A01;
                c25487BxP.A0D = true;
                c25487BxP.A03 = 6;
                c24071BZsA05.A01.A06 = AbstractC165607oQ.A0b(new C29970E3l(36, obj2, c24811Blo));
                AbstractC22355AkG.A1H(c24071BZsA05, new C29970E3l(37, c57162hE, c2h4));
                ViewState viewState = c24811Blo.A04;
                if (viewState instanceof ViewState.Error) {
                    switch (((ViewState.Error) viewState).A00.intValue()) {
                        case 0:
                            i2 = 2132029561;
                            break;
                        case 1:
                            i2 = 2132029559;
                            break;
                        case 2:
                            i2 = 2132029560;
                            break;
                        case 3:
                            i2 = 2132029557;
                            break;
                        case 4:
                            i2 = 2132029558;
                            break;
                        case 5:
                            i2 = 2132023194;
                            break;
                        default:
                            throw C18N.A16();
                    }
                    c24071BZsA05.A01.A0B = AbstractC480029j.A08(c2h4, i2);
                }
                C24071BZs.A06(c2h4, c24071BZsA05, c24811Blo.A00);
                C29Y c29y = C29X.A02;
                C29X c29xA0I = AbstractC22361AkM.A0I(null);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                if (z) {
                    C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
                    c22876At8A05.A2Q(c24811Blo.A05);
                    AbstractC165617oR.A1F(c22876At8A05, enumC45451zD2);
                    C22876At8.A06(c2h4A0V2, c22876At8A05);
                }
                c2h4.A00(C2H5.A08(c41681s6, c2h4A0V2, c29xA0I));
                if (c24811Blo.A08) {
                    String strA082 = AbstractC480029j.A08(c2h4, 2132029556);
                    C2HE c2heA0o2 = AbstractC165607oQ.A0o(c2h4.AgU(), false);
                    AbstractC22358AkJ.A1R(c2heA0o2, strA082);
                    c2heA0o2.A2Q();
                    AbstractC165617oR.A1H(c2heA0o2, enumC45451zD);
                    AbstractC165617oR.A1G(c2heA0o2, enumC45451zD2);
                    c2h9A0g = AbstractC22353AkE.A0g(c24811Blo.A05, c2heA0o2);
                } else {
                    c2h9A0g = null;
                }
                c2h4.A00(c2h9A0g);
                return C0Es.A00;
            case 2:
                if (obj == null) {
                    C78343kV.A03.A08(ECE.A00(371), "Failed to fetch user info, not showing profile card", C18N.A1Z());
                } else {
                    C32931FfM c32931FfM = (C32931FfM) this.A02;
                    C273418w.A0G(c32931FfM.A02);
                    Object obj3 = this.A01;
                    Context context = (Context) this.A00;
                    boolean z2 = this.A03;
                    FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(context, FragmentActivity.class);
                    if (fragmentActivity != null) {
                        C0X0 c0x0BH4 = fragmentActivity.BH4();
                        C24750yX.A0C(c0x0BH4);
                        C09Z c09z = (C09Z) c0x0BH4.A0a("ProfileCardFragment");
                        if (c09z != null) {
                            c09z.A10();
                        }
                        CJ4 cj4 = z2 ? CJ4.A03 : CJ4.A02;
                        ProfileCardFragment profileCardFragment = new ProfileCardFragment();
                        AbstractC22362AkN.A1A(profileCardFragment, "style", cj4, C18N.A17("user_info", obj));
                        c0x0BH4.A1M(new C34551GbO(1, obj3, profileCardFragment, obj, c32931FfM), fragmentActivity, AbstractC165597oP.A00(690));
                        C0A7 c0a7 = new C0A7(c0x0BH4);
                        c0a7.A0R(profileCardFragment, "ProfileCardFragment");
                        c0a7.A07();
                    }
                }
                return C0Es.A00;
            case 3:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C25234Bsl c25234Bsl = (C25234Bsl) this.A02;
                Object obj4 = this.A00;
                C2JG c2jg = (C2JG) this.A01;
                boolean z3 = this.A03;
                C29T c29t = C25234Bsl.A06;
                C272118f.A01(67762);
                if (C18N.A1X(C1CO.A0B(obj4, 0), 36321052379268265L) || (!AbstractC165627oS.A1Y(c2jg) && z3)) {
                    if (!AbstractC165627oS.A1Y(c2jg) && (c27543Cx4 = (c31757Es4 = c25234Bsl.A02).A01) != null) {
                        c27543Cx4.A00(c31757Es4);
                    }
                    c2jg.A05(E1K.A00);
                }
                C31757Es4 c31757Es42 = c25234Bsl.A02;
                C27543Cx4 c27543Cx42 = c31757Es42.A01;
                if (c27543Cx42 != null) {
                    View viewA00 = c4b5.A00();
                    if (!AbstractC165627oS.A1Y(c2jg)) {
                        boolean z4 = z3 ? false : true;
                        boolean z5 = c27543Cx42.A04;
                        if (z5 && z4 && (ubw = c27543Cx42.A03) != null) {
                            C35347GqU c35347GqU = c27543Cx42.A02;
                            c35347GqU.A06.get();
                            if (C18N.A1X(AbstractC93734aB.A0o(c35347GqU.A03, 0), 72342058312802480L)) {
                                ubw.onClick(viewA00);
                            }
                        } else {
                            HRI hri = c27543Cx42.A02.A0C;
                            if (hri != null) {
                                hri.Boq(c31757Es42.A04, c31757Es42.A08, c31757Es42.A07, c31757Es42.A06, c31757Es42.A0A, c31757Es42.A0B, c31757Es42.A09, c31757Es42.A0E, c31757Es42.A0D, c27543Cx42.A00, z4, z5);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 4:
                try {
                    ((C479529d) this.A01).A00.setFuture((ListenableFuture) ((Function1) this.A00).invoke(obj));
                } catch (Throwable th) {
                    ((C479529d) this.A02).A00.setException(th);
                    if (this.A03) {
                        throw th;
                    }
                }
                return C0Es.A00;
            case 5:
                C120955my c120955my = (C120955my) obj;
                C24750yX.A0G(c120955my, 0);
                C24861Bmc c24861Bmc = (C24861Bmc) this.A02;
                CGK cgk = (CGK) ((CQ3) this.A00);
                Sticker sticker = cgk.A01;
                COR cor = cgk.A02;
                C4H5 c4h5 = c24861Bmc.A0C;
                boolean z6 = sticker.A01() ? this.A03 : false;
                Object obj5 = this.A01;
                i = cgk.A00;
                bzsA05 = C25482BxK.A05(c120955my.A00);
                bzsA05.A2Q(c24861Bmc.A08);
                bzsA05.A2R(sticker);
                C25482BxK c25482BxK2 = bzsA05.A01;
                c25482BxK2.A0G = z6;
                c25482BxK2.A01 = C01882._name_removed__res_0x7f190004;
                bzsA05.A27(sticker);
                C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22394Aku(19, c4h5, c24861Bmc, obj5));
                c25482BxK = bzsA05.A01;
                c25482BxK.A08 = c49332FjA0b;
                c25482BxK.A0C = cor;
                c25482BxK.A09 = c24861Bmc.A0A;
                c25482BxK.A0D = c24861Bmc.A0E;
                c25482BxK.A04 = c24861Bmc.A06;
                c25482BxK.A05 = c24861Bmc.A07;
                interfaceC22548AnS = c24861Bmc.A0B;
                break;
            case 6:
                AbstractC272018e.A05(83302);
                C71M c71m = (C71M) this.A02;
                FbUserSession fbUserSession2 = c71m.A05;
                Context contextA03 = AbstractC22354AkF.A03(this.A00);
                ThreadKey threadKey = c71m.A09;
                boolean z7 = this.A03;
                Fragment fragment = c71m.A03;
                D1E.A00(contextA03, fragment.getChildFragmentManager(), fragment.getViewLifecycleOwner(), fbUserSession2, threadKey, null, new C22405Al5(this.A01, 24), z7);
                return C0Es.A00;
            case 7:
                C120955my c120955my2 = (C120955my) obj;
                C24750yX.A0G(c120955my2, 0);
                C24826Bm3 c24826Bm3 = (C24826Bm3) this.A02;
                C25845CGn c25845CGn = (C25845CGn) ((CQ7) this.A00);
                Sticker sticker2 = c25845CGn.A01;
                COR cor2 = c25845CGn.A02;
                Object obj6 = this.A01;
                i = c25845CGn.A00;
                if (sticker2.A01()) {
                    boolean z8 = this.A03;
                    bzsA05 = C25482BxK.A05(c120955my2.A00);
                    bzsA05.A2Q(c24826Bm3.A04);
                    bzsA05.A2R(sticker2);
                    C25482BxK c25482BxK3 = bzsA05.A01;
                    c25482BxK3.A0G = z8;
                    c25482BxK3.A01 = C01882._name_removed__res_0x7f190004;
                    bzsA05.A27(sticker2);
                    C49332Fj c49332FjA00 = C22405Al5.A00(obj6, 34);
                    c25482BxK = bzsA05.A01;
                    c25482BxK.A08 = c49332FjA00;
                    c25482BxK.A0C = cor2;
                    c25482BxK.A09 = c24826Bm3.A05;
                    c25482BxK.A0D = c24826Bm3.A0B;
                    c25482BxK.A04 = c24826Bm3.A01;
                    c25482BxK.A05 = c24826Bm3.A02;
                    interfaceC22548AnS = c24826Bm3.A06;
                    break;
                }
            case 8:
                if (this.A03) {
                    Handler handler = (Handler) this.A01;
                    handler.post(AbstractC22359AkK.A10(this.A02));
                    handler.post(AbstractC22359AkK.A10(this.A00));
                }
                return C0Es.A00;
            default:
                if (this.A03) {
                    Handler handler2 = (Handler) this.A01;
                    handler2.removeCallbacks(AbstractC22359AkK.A10(this.A02));
                    handler2.removeCallbacks(AbstractC22359AkK.A10(this.A00));
                }
                return C0Es.A00;
        }
        c25482BxK.A0B = interfaceC22548AnS;
        c25482BxK.A0E = CKJ.A07;
        bzsA05.A2P(i);
        C25482BxK c25482BxKA2N = bzsA05.A2N();
        C24750yX.A0C(c25482BxKA2N);
        return c25482BxKA2N;
    }
}

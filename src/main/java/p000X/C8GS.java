package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.8GS */
/* loaded from: classes5.dex */
public final class C8GS {
    public DialogC37024HhJ A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C49W A0E;
    public final C0K4 A0F;

    public C8GS(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 66475);
        this.A0D = AbstractC29061Hl.A02(fbUserSession, 66079);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66939);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66396);
        this.A03 = C273318u.A00(69391);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = C273318u.A01(contextA00, 66769);
        this.A0A = C273318u.A00(68401);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 68174);
        this.A0F = AnonymousClass016.A01(new C186548qD(this, 17));
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A0B = C273318u.A01(contextA002, 66985);
        this.A0E = (C49W) C1C7.A02(null, fbUserSession, 65713);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 66472);
    }

    public static final void A00(Context context, C207029ru c207029ru, C8GS c8gs) {
        C0M4 c0m4 = c8gs.A06.A00;
        if (!((C8I7) c0m4.get()).A0F() || AbstractC165637oT.A1Y(c8gs.A08)) {
            if (((C8I7) c0m4.get()).A0F()) {
                ((C8I7) c0m4.get()).A0A(c207029ru, null, true);
                return;
            } else {
                ((A5W) C273418w.A0D(c8gs.A05)).A04(context, c207029ru, null, true, true, true, false);
                return;
            }
        }
        C0M4 c0m42 = c8gs.A02.A00;
        if (((A2B) c0m42.get()).A08 == null) {
            C273418w.A0G(c8gs.A03);
            if (C123985sb.A00(c8gs.A01)) {
                ((A2B) c0m42.get()).A02();
            }
        }
        ((C8I7) c0m4.get()).A08 = false;
        AbstractC165627oS.A0v(c8gs.A07).A0r(false);
        ((C8GQ) C273418w.A0D(c8gs.A09)).A04("AvatarInRtcPresenteravatar_toggle", false);
    }

    public static final void A01(Context context, C207029ru c207029ru, C8GS c8gs, String str, boolean z) {
        AnonymousClass001.A09().post(new AVB(context, c207029ru, c8gs, str, z));
    }

    public final void A02(Context context, C207029ru c207029ru, String str) {
        C24750yX.A0G(context, 0);
        BTC btcA06 = AbstractC165627oS.A0f(this.A06).A06();
        if (btcA06.A01 && !btcA06.A00) {
            C111455Kn c111455Kn = (C111455Kn) AbstractC272018e.A05(67683);
            boolean z = c111455Kn.A08() && c111455Kn.A09();
            Number number = (Number) btcA06.A02;
            if (number != null) {
                int iIntValue = number.intValue();
                C21064A0u.A00(this.A01, (C21064A0u) C273418w.A0D(this.A04), "avatar_upgrade_upsell_shown", "");
                C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A0A)).A04(context);
                c23061AwOA04.A05(iIntValue);
                c23061AwOA04.A0D(new A6c(context, c111455Kn, z), z ? 2132019023 : 2132019022);
                c23061AwOA04.A0H(new DialogInterfaceOnDismissListenerC21089A6x(this, 0));
                c23061AwOA04.A03();
                return;
            }
            return;
        }
        C80023nd c80023ndA0r = AbstractC165627oS.A0r(str);
        if (c80023ndA0r == null || !C8JG.A00(c80023ndA0r).A00()) {
            A00(context, c207029ru, this);
            return;
        }
        DialogC37024HhJ dialogC37024HhJ = this.A00;
        if (dialogC37024HhJ != null) {
            dialogC37024HhJ.dismiss();
        }
        C37893Hzj c37893Hzj = new C37893Hzj(context);
        c37893Hzj.A03(2132033531);
        c37893Hzj.A02(2132033530);
        c37893Hzj.A05(new A6g(context, this, str, 2), 2132033529);
        c37893Hzj.A04(null, 2132033528);
        ((C41804Jnv) c37893Hzj).A01.A06 = new DialogInterfaceOnDismissListenerC21089A6x(this, 1);
        this.A00 = c37893Hzj.A01();
    }

    public final boolean A03() {
        return AbstractC165637oT.A1Y(this.A08) && C8I7.A05(this.A06);
    }
}

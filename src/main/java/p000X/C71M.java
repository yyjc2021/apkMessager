package p000X;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.71M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C71M implements InterfaceC164367m2 {
    public final ColorStateList A00;
    public final ColorStateList A01;
    public final View A02;
    public final Fragment A03;
    public final AbstractC89334Eq A04;
    public final FbUserSession A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final ThreadKey A09;
    public final C141166iz A0A;
    public final C146676sx A0B;
    public final C146426sY A0C;
    public final InterfaceC30135E9v A0D;
    public final InterfaceC163967lM A0E;
    public final InterfaceC30112E8y A0F;
    public final InterfaceC30112E8y A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final int A0J;
    public final int A0K;
    public final int A0L;
    public final C145766rE A0M;
    public final C146616sr A0N;
    public final boolean A0O;

    public C71M(ColorStateList colorStateList, ColorStateList colorStateList2, View view, Fragment fragment, AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, ThreadKey threadKey, C141166iz c141166iz, C146676sx c146676sx, C146426sY c146426sY, InterfaceC30135E9v interfaceC30135E9v, C146616sr c146616sr, InterfaceC163967lM interfaceC163967lM, InterfaceC30112E8y interfaceC30112E8y, InterfaceC30112E8y interfaceC30112E8y2, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        C24750yX.A0G(interfaceC30135E9v, 2);
        this.A05 = fbUserSession;
        this.A0D = interfaceC30135E9v;
        this.A09 = threadKey;
        this.A0J = i;
        this.A0K = i2;
        this.A0L = i3;
        this.A00 = colorStateList;
        this.A01 = colorStateList2;
        this.A0O = z;
        this.A03 = fragment;
        this.A02 = view;
        this.A0C = c146426sY;
        this.A0G = interfaceC30112E8y;
        this.A0F = interfaceC30112E8y2;
        this.A0I = z2;
        this.A0H = z3;
        this.A0A = c141166iz;
        this.A0B = c146676sx;
        this.A0E = interfaceC163967lM;
        this.A04 = abstractC89334Eq;
        this.A0N = c146616sr;
        this.A0M = new C145766rE(EnumC145746rC.A02);
        this.A06 = C273518x.A00(68452);
        this.A08 = C273518x.A00(68494);
        this.A07 = C273318u.A00(69189);
    }

    @Override // p000X.InterfaceC164367m2
    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s6, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0H(interfaceC1518978u, 1, capabilities);
        C24750yX.A0G(abstractC89334Eq, 3);
        C24750yX.A0G(c4h5, 4);
        C22405Al5 c22405Al5 = new C22405Al5(this, 23);
        C70H c70h = (C70H) interfaceC1518978u.AW9(C70H.class);
        InterfaceC22548AnS interfaceC22548AnS = InterfaceC1518978u.A01(interfaceC1518978u).A03;
        C24750yX.A0C(interfaceC22548AnS);
        C49332Fj c49332Fj = new C49332Fj(new C22405Al5(c4h5, 22));
        ThreadKey threadKey = this.A09;
        boolean zA15 = threadKey.A15();
        boolean zA07 = zA15 ? ((C146606sq) C273418w.A0D(this.A06)).A07(capabilities) : threadKey.A1T() ? ((C146606sq) C273418w.A0D(this.A06)).A05(threadKey, capabilities) : false;
        boolean zA08 = zA15 ? ((C146606sq) C273418w.A0D(this.A06)).A08(capabilities) : threadKey.A1T() ? ((C146606sq) C273418w.A0D(this.A06)).A06(threadKey, capabilities) : false;
        boolean zA02 = ((C146606sq) C273418w.A0D(this.A06)).A02();
        C273418w.A0G(this.A08);
        FbUserSession fbUserSession = this.A05;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341598750580002L);
        C145766rE c145766rE = this.A0M;
        Boolean boolValueOf = Boolean.valueOf(zA07);
        Fragment fragment = this.A03;
        Function1 function1 = (Function1) c145766rE.A00("generatedStickerEntryPoint", new C36642Har(5, c4h5, c41681s6, this, zA07), new Object[]{boolValueOf, c4h5, fbUserSession, threadKey, fragment});
        if (this.A0N == null || !C18N.A1X(C1CO.A03(), 72340486353851661L)) {
            C24052BYz c24052BYzA05 = C25430BwU.A05(c41681s6);
            c24052BYzA05.A01.A07 = fbUserSession;
            c24052BYzA05.A02.set(0);
            c24052BYzA05.A15(interfaceC22548AnS.CsH(C0RG.A0u));
            Integer numValueOf = Integer.valueOf(R.attr._name_removed__res_0x7f040bc9);
            C25430BwU c25430BwU = c24052BYzA05.A01;
            c25430BwU.A0E = numValueOf;
            c25430BwU.A0C = c70h;
            c24052BYzA05.A02.set(1);
            c25430BwU.A0F = c22405Al5;
            c25430BwU.A02 = this.A0K;
            c25430BwU.A03 = this.A0L;
            c25430BwU.A00 = this.A0J;
            c25430BwU.A01 = 0;
            c25430BwU.A06 = abstractC89334Eq;
            c25430BwU.A08 = c49332Fj;
            c25430BwU.A0I = zA1X;
            c25430BwU.A0H = true;
            C49332Fj c49332Fj2 = new C49332Fj(new C29741Dxa(abstractC89334Eq, interfaceC22548AnS, c4h5, this, c22405Al5, zA07, zA1X, zA08));
            C25430BwU c25430BwU2 = c24052BYzA05.A01;
            c25430BwU2.A09 = c49332Fj2;
            c25430BwU2.A0G = true;
            c25430BwU2.A0J = this.A0O;
            c25430BwU2.A05 = fragment;
            c25430BwU2.A04 = this.A02;
            c25430BwU2.A0A = this.A0C;
            c25430BwU2.A0B = interfaceC22548AnS;
            c25430BwU2.A0D = this.A0E;
            C25430BwU c25430BwUA2N = c24052BYzA05.A2N();
            C24750yX.A0C(c25430BwUA2N);
            return c25430BwUA2N;
        }
        C141166iz c141166iz = this.A0A;
        boolean z = c141166iz == null || (c141166iz.A00() ^ true);
        D1C d1c = (D1C) C273418w.A0D(this.A07);
        int i = this.A0K;
        int i2 = this.A0L;
        View view = this.A02;
        InterfaceC30135E9v interfaceC30135E9v = this.A0D;
        boolean z2 = this.A0O;
        C146426sY c146426sY = this.A0C;
        InterfaceC163967lM interfaceC163967lM = this.A0E;
        ColorStateList colorStateList = this.A00;
        ColorStateList colorStateList2 = this.A01;
        InterfaceC30112E8y interfaceC30112E8y = this.A0G;
        InterfaceC30112E8y interfaceC30112E8y2 = zA07 ? this.A0F : null;
        C24750yX.A0G(c70h, 3);
        C24750yX.A0G(d1c, 4);
        C24859Bma c24859Bma = new C24859Bma();
        c24859Bma.A07 = fbUserSession;
        c24859Bma.A08 = threadKey;
        c24859Bma.A0E = c70h;
        c24859Bma.A0D = d1c;
        c24859Bma.A0A = interfaceC22548AnS;
        c24859Bma.A00 = i;
        c24859Bma.A01 = i2;
        c24859Bma.A05 = fragment;
        c24859Bma.A04 = view;
        c24859Bma.A06 = abstractC89334Eq;
        c24859Bma.A0B = c4h5;
        c24859Bma.A0C = interfaceC30135E9v;
        c24859Bma.A0P = z2;
        c24859Bma.A0O = z;
        c24859Bma.A09 = c146426sY;
        c24859Bma.A0F = interfaceC163967lM;
        c24859Bma.A0I = c22405Al5;
        c24859Bma.A0J = function1;
        c24859Bma.A0M = zA08;
        c24859Bma.A0N = zA1X;
        c24859Bma.A0K = zA07;
        c24859Bma.A0L = zA02;
        c24859Bma.A02 = colorStateList;
        c24859Bma.A03 = colorStateList2;
        c24859Bma.A0H = interfaceC30112E8y;
        c24859Bma.A0G = interfaceC30112E8y2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24859Bma;
    }

    @Override // p000X.InterfaceC164367m2
    public /* synthetic */ C1GB AKY(C41681s6 c41681s6, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        return null;
    }

    @Override // p000X.InterfaceC164367m2
    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        return ((C70H) interfaceC1518978u.AW9(C70H.class)).A05;
    }
}

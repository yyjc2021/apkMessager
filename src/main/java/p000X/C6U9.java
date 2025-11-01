package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* renamed from: X.6U9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6U9 extends C79Z implements InterfaceC163727kv {
    public C34820Gfu A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C0M4 A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A07;
    public final C273418w A08;
    public final InterfaceC141096ir A0A;
    public final InterfaceC164467mE A0B;
    public final InterfaceC12750aj A0C;
    public final InterfaceC12750aj A0D;
    public final C273418w A09 = C273518x.A00(16424);
    public final C273418w A06 = C273518x.A00(65727);

    public C6U9(Context context, FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC141096ir interfaceC141096ir, InterfaceC164467mE interfaceC164467mE) {
        this.A02 = fbUserSession;
        this.A08 = C273318u.A01(context, 100965);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A01 = contextA00;
        this.A05 = C273318u.A01(context, 82473);
        this.A07 = C273318u.A00(148125);
        this.A04 = C273318u.A00(68492);
        this.A0D = new C187298rX(context, 33);
        this.A03 = C27791Ba.A00(context, 49494);
        this.A0C = new C187298rX(context, 34);
        interfaceC163697ks.Cm5(this);
        this.A0B = interfaceC164467mE;
        this.A0A = interfaceC141096ir;
    }

    public static final void A00(C6U9 c6u9) {
        c6u9.A0A.BjS(AbstractC93764aE.A0Q(new C27797D4s(), C0RG.A0C), "stickers_ls");
    }

    @Override // p000X.InterfaceC163727kv
    public void DKP(C7US c7us, String str, boolean z) {
        if (C5x9.A04(str) || str == null) {
            return;
        }
        C32649FTj c32649FTj = new C32649FTj();
        c32649FTj.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0M4 c0m4 = this.A08.A00;
        ((C30454ENx) c0m4.get()).AEA();
        ((C30454ENx) c0m4.get()).A01 = new C49204Nji(c7us, this, z);
        ((C30454ENx) c0m4.get()).A00(c32649FTj);
    }

    @Override // p000X.InterfaceC163727kv
    public void DKQ(String str) {
        DKP(null, str, true);
    }
}

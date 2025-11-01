package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AN8 implements InterfaceC22152Agc {
    public final FbUserSession A00;
    public final AnonymousClass709 A01;
    public final InterfaceC21904AcO A02;
    public final C7t9 A03;
    public final InterfaceC22290AjA A04;
    public final InterfaceC22151Agb A05;
    public final InterfaceC147926v3 A06;
    public final boolean A07;
    public final C167897tL A08;

    @NeverInline
    public AN8(FbUserSession fbUserSession, InterfaceC21904AcO interfaceC21904AcO, C7t9 c7t9, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22151Agb interfaceC22151Agb, InterfaceC147926v3 interfaceC147926v3, boolean z) {
        C18Q.A0W(fbUserSession, interfaceC22290AjA, interfaceC147926v3);
        C24750yX.A0G(interfaceC21904AcO, 8);
        this.A00 = fbUserSession;
        this.A04 = interfaceC22290AjA;
        this.A06 = interfaceC147926v3;
        this.A03 = c7t9;
        this.A05 = interfaceC22151Agb;
        this.A07 = z;
        this.A02 = interfaceC21904AcO;
        this.A01 = AnonymousClass709.A0M;
        this.A08 = new C167897tL();
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        boolean z;
        C4ZN c4znAsW;
        CharSequence charSequence;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A1P(c6ba, interfaceC21908AcS, list);
        Boolean boolValueOf = null;
        if (!this.A08.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C5WZ c5wz = (C5WZ) c131016Ek.A00;
        String strA03 = c5wz.A0A;
        if (strA03 == null || strA03.length() == 0) {
            strA03 = C24750yX.A03(c5wz.A01);
        }
        InterfaceC22290AjA interfaceC22290AjA = this.A04;
        int iB5N = interfaceC22290AjA.B5N();
        Context context = c44101wk.A0C;
        JZA jza = new JZA(context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f), 0.0f, iB5N, false);
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = c5wz.A01;
        C186288pk c186288pk = (C186288pk) c5wz.B09(C1298569k.A00);
        if (c186288pk == null || (charSequence = (CharSequence) c186288pk.A00) == null) {
            z = true;
        } else {
            int length = charSequence.length();
            z = false;
            if (length == 0) {
            }
        }
        boolean z2 = !z;
        boolean z3 = c5wz.A0F;
        C6ER c6er = c131016Ek.A01.A02;
        int iB5R = interfaceC22290AjA.B5R(context);
        InterfaceC22151Agb interfaceC22151Agb = this.A05;
        if (interfaceC22151Agb != null) {
            c4znAsW = interfaceC22151Agb.AsW(c5wz);
            boolValueOf = Boolean.valueOf(interfaceC22151Agb.D7o(c5wz));
        } else {
            c4znAsW = null;
        }
        int iBMQ = interfaceC22290AjA.BMQ(context, c5wz);
        boolean z4 = this.A07;
        boolean zA02 = C6E4.A02(c5wz);
        InterfaceC21904AcO interfaceC21904AcO = this.A02;
        C187128rE c187128rEA00 = C187128rE.A00(this, c5wz, 33);
        C36627Hac c36627Hac = new C36627Hac(11, interfaceC21908AcS, this);
        C24750yX.A0G(immutableList, 1);
        C9MX c9mx = new C9MX();
        c9mx.A08 = immutableList;
        c9mx.A0E = z3;
        c9mx.A02 = fbUserSession;
        c9mx.A0A = c187128rEA00;
        c9mx.A0D = z2;
        c9mx.A07 = c6er;
        c9mx.A05 = c6ba;
        c9mx.A01 = iBMQ;
        c9mx.A00 = iB5R;
        c9mx.A03 = jza;
        c9mx.A0F = z4;
        c9mx.A04 = c4znAsW;
        c9mx.A09 = boolValueOf;
        c9mx.A0B = c36627Hac;
        c9mx.A0C = zA02;
        c9mx.A06 = interfaceC21904AcO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC138016dJ.A01(c9mx, strA03);
        return c9mx;
    }
}

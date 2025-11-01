package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.85B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85B implements InterfaceC22152Agc {
    public final float A00;
    public final float A01;
    public final int A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final C144716pH A05;
    public final EnumC53302Zg A06;
    public final MigColorScheme A07;
    public final C4H5 A08;
    public final InterfaceC21903AcN A09;
    public final InterfaceC875945w A0A;
    public final InterfaceC22181AhA A0B;
    public final InterfaceC22290AjA A0C;
    public final InterfaceC90084Ig A0D;
    public final C145406qe A0E;
    public final boolean A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;

    public C85B(FbUserSession fbUserSession, ThreadKey threadKey, C144716pH c144716pH, EnumC53302Zg enumC53302Zg, MigColorScheme migColorScheme, C4H5 c4h5, InterfaceC875945w interfaceC875945w, InterfaceC22181AhA interfaceC22181AhA, InterfaceC22290AjA interfaceC22290AjA, InterfaceC90084Ig interfaceC90084Ig, C145406qe c145406qe, float f, float f2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        C24750yX.A0G(migColorScheme, 1);
        C24750yX.A0G(interfaceC22290AjA, 2);
        C24750yX.A0G(c145406qe, 4);
        C24750yX.A0G(threadKey, 14);
        C24750yX.A0G(interfaceC875945w, 15);
        C24750yX.A0G(interfaceC90084Ig, 16);
        C24750yX.A0G(c4h5, 17);
        C24750yX.A0G(fbUserSession, 18);
        this.A07 = migColorScheme;
        this.A0C = interfaceC22290AjA;
        this.A02 = i;
        this.A0E = c145406qe;
        this.A0I = z;
        this.A0H = z2;
        this.A0F = z3;
        this.A05 = c144716pH;
        this.A0B = interfaceC22181AhA;
        this.A0G = z4;
        this.A06 = enumC53302Zg;
        this.A00 = f;
        this.A01 = f2;
        this.A04 = threadKey;
        this.A0A = interfaceC875945w;
        this.A0D = interfaceC90084Ig;
        this.A08 = c4h5;
        this.A03 = fbUserSession;
        this.A0J = z5;
        this.A09 = AnonymousClass709.A0g;
    }

    @Override // p000X.InterfaceC22152Agc
    public InterfaceC21903AcN B9o() {
        return this.A09;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C130476Cb c130476Cb;
        boolean z;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C6Fb c6Fb = (C6Fb) c131016Ek.A00;
        C131006Ej c131006Ej = c131016Ek.A01;
        C130966Ea c130966Ea = (C130966Ea) c131006Ej.A01.A00(C130966Ea.A01);
        if (c130966Ea == null || (c130476Cb = c130966Ea.A00) == null) {
            c130476Cb = new C130476Cb(false, false, false, false);
        }
        if (this.A0G) {
            z = c130476Cb.A00();
        }
        ImmutableList immutableListBuild = c6Fb.A01;
        if (immutableListBuild.isEmpty()) {
            immutableListBuild = ImmutableList.m411of((Object) ((AbstractC187088rA) c6Fb).A05);
        } else {
            int i2 = this.A02;
            if (i2 == 2 || i2 == 8 || i2 == 11 || i2 == 16) {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(immutableListBuild);
                builder.add((Object) ((AbstractC187088rA) c6Fb).A05);
                immutableListBuild = builder.build();
            }
        }
        InterfaceC22290AjA interfaceC22290AjA = this.A0C;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        int iBK4 = interfaceC22290AjA.BK4(context);
        FbUserSession fbUserSession = this.A03;
        boolean zA01 = C5TP.A01(c131006Ej.A00);
        C85D c85d = new C85D(c44101wk, new C85C());
        C85C c85c = c85d.A01;
        c85c.A05 = fbUserSession;
        BitSet bitSet = c85d.A02;
        bitSet.set(3);
        InterfaceC22181AhA interfaceC22181AhA = this.A0B;
        c85c.A0D = interfaceC22181AhA.BVO(interfaceC21908AcS) ? interfaceC22181AhA : null;
        c85c.A0F = interfaceC21908AcS;
        bitSet.set(6);
        c85c.A0E = c6Fb;
        bitSet.set(5);
        c85c.A09 = this.A07;
        bitSet.set(0);
        c85c.A07 = this.A05;
        c85c.A0H = immutableListBuild;
        bitSet.set(8);
        C145406qe c145406qe = this.A0E;
        c85c.A0G = c145406qe;
        bitSet.set(9);
        C24750yX.A0F(immutableListBuild);
        int i3 = this.A02;
        c85c.A0A = c145406qe.A00(immutableListBuild, i3);
        bitSet.set(10);
        c85c.A0M = this.A0I;
        c85c.A0L = this.A0H;
        bitSet.set(4);
        c85c.A0J = this.A0F;
        bitSet.set(1);
        c85c.A0I = c6Fb.A03;
        c85c.A0K = z;
        c85c.A00 = this.A00;
        c85c.A01 = this.A01;
        EnumC53302Zg enumC53302Zg = this.A06;
        if (enumC53302Zg == null) {
            enumC53302Zg = EnumC53302Zg.CIRCULAR;
        }
        c85c.A08 = enumC53302Zg;
        c85c.A03 = i3;
        c85c.A02 = iBK4;
        c85c.A0N = zA01;
        c85c.A06 = this.A04;
        bitSet.set(7);
        c85c.A0C = this.A0A;
        bitSet.set(2);
        c85c.A04 = this.A0D.BjJ();
        c85c.A0B = this.A08;
        c85c.A0O = this.A0J;
        AbstractC88894Cm.A05(bitSet, c85d.A03, 11);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c85d.A0D();
        }
        return c85c;
    }
}

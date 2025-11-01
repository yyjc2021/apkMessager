package p000X;

import android.view.View;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;

/* renamed from: X.Hcc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36748Hcc {
    public static final C865641e A08 = C865641e.A01();
    public static final C865641e A09 = C865641e.A03(220.0d, 15.0d);
    public View A00;
    public InterfaceC44415KwJ A01;
    public C36748Hcc A02;
    public C113475Ty A03;
    public C113475Ty A04;
    public SettableFuture A05;
    public Set A06;
    public C41603JkJ A07;

    public static SettableFuture A00(C36748Hcc c36748Hcc, float f, float f2) {
        A01(c36748Hcc);
        A03(c36748Hcc);
        c36748Hcc.A05 = C18N.A0f();
        C113475Ty c113475Ty = c36748Hcc.A03;
        C865641e c865641e = A08;
        c113475Ty.A09(c865641e);
        c113475Ty.A05 = false;
        c113475Ty.A07(f);
        C113475Ty c113475Ty2 = c36748Hcc.A04;
        c113475Ty2.A09(c865641e);
        c113475Ty2.A05 = false;
        c113475Ty2.A07(f2);
        return c36748Hcc.A05;
    }

    public static void A01(C36748Hcc c36748Hcc) {
        SettableFuture settableFuture = c36748Hcc.A05;
        if (settableFuture != null) {
            settableFuture.cancel(false);
            c36748Hcc.A05 = null;
        }
    }

    public static void A02(C36748Hcc c36748Hcc) {
        if (c36748Hcc.A03.A0C() && c36748Hcc.A04.A0C()) {
            SettableFuture settableFuture = c36748Hcc.A05;
            if (settableFuture != null) {
                settableFuture.set(null);
            }
            InterfaceC44415KwJ interfaceC44415KwJ = c36748Hcc.A01;
            if (interfaceC44415KwJ != null) {
                interfaceC44415KwJ.Bpc();
            }
        }
    }

    public static void A03(C36748Hcc c36748Hcc) {
        C41603JkJ c41603JkJ;
        C36748Hcc c36748Hcc2 = c36748Hcc.A02;
        if (c36748Hcc2 == null || (c41603JkJ = c36748Hcc.A07) == null) {
            return;
        }
        c36748Hcc2.A06.remove(c41603JkJ);
        c36748Hcc.A02 = null;
    }

    public SettableFuture A04(float f, float f2, float f3, float f4) {
        SettableFuture settableFutureA00 = A00(this, f, f2);
        this.A03.A08(f3);
        this.A04.A08(f4);
        A02(this);
        return settableFutureA00;
    }

    public SettableFuture A05(C36748Hcc c36748Hcc, float f, float f2) {
        A03(this);
        A01(this);
        this.A05 = C18N.A0f();
        C113475Ty c113475Ty = this.A03;
        C865641e c865641e = A09;
        c113475Ty.A09(c865641e);
        this.A04.A09(c865641e);
        C41603JkJ c41603JkJ = new C41603JkJ(this, f, f2);
        this.A07 = c41603JkJ;
        this.A02 = c36748Hcc;
        c36748Hcc.A06.add(c41603JkJ);
        C41603JkJ.A00(c41603JkJ, c36748Hcc);
        return this.A05;
    }

    public void A06(float f, float f2) {
        if (this.A05 != null) {
            A01(this);
        }
        if (this.A02 != null) {
            A03(this);
        }
        C113475Ty c113475Ty = this.A03;
        c113475Ty.A06(f);
        c113475Ty.A02();
        C113475Ty c113475Ty2 = this.A04;
        c113475Ty2.A06(f2);
        c113475Ty2.A02();
    }
}

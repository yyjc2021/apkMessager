package p000X;

import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class GLJ {
    public C0Js A00;
    public GLS A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A07;
    public boolean A08;
    public C44811xz A09;
    public final ArrayList A0B = AnonymousClass001.A0t();
    public final Predicate A0F = new EEX(this, 16);
    public final Function A0E = ECW.A00(this, 28);
    public final C4M3 A0A = new C30272EGa(this, 0);
    public final C0M4 A0D = C271918d.A00(115473);
    public final C0M4 A0C = C271918d.A00(99820);
    public String A06 = EnumC32463FLf.A0E.analyticsName;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 X.GLJ) */
    public static synchronized void A00(GLJ glj) {
        synchronized (glj) {
            C0M4 c0m4 = glj.A0C;
            ((C34999Gir) c0m4.get()).A02 = glj;
            C34999Gir c34999Gir = (C34999Gir) c0m4.get();
            GLS gls = glj.A01;
            C0Js c0Js = glj.A00;
            String str = glj.A05;
            String str2 = glj.A04;
            String str3 = glj.A03;
            String str4 = glj.A02;
            String str5 = glj.A06;
            String str6 = glj.A07;
            boolean z = glj.A08;
            c34999Gir.A01 = gls;
            c34999Gir.A00 = c0Js;
            c34999Gir.A06 = str;
            c34999Gir.A05 = str2;
            c34999Gir.A04 = str3;
            c34999Gir.A03 = str4;
            c34999Gir.A07 = str5;
            c34999Gir.A08 = str6;
            c34999Gir.A09 = z;
            glj.A0D.get();
            glj.A09 = new C44811xz((C4A8) c0m4.get(), glj.A0A);
        }
    }

    public synchronized C44811xz A01() {
        return this.A09;
    }

    public ImmutableList A02() {
        ArrayList arrayList = this.A0B;
        return arrayList.isEmpty() ? ImmutableList.m410of() : AbstractC88604Ay.A01(arrayList).A04(this.A0F).A03(this.A0E).A05();
    }

    public synchronized void A03(boolean z) {
        if (this.A09 == null) {
            A00(this);
        }
        if (z) {
            this.A09.A04(true);
            this.A09.A05(true);
        } else {
            this.A09.A04(false);
            this.A09.A05(false);
        }
    }
}

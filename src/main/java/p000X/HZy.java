package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;

/* loaded from: classes8.dex */
public final class HZy extends AbstractC89014Dc implements C4E5 {
    public static final InterfaceC89214Ea A09 = new C36631Hag();
    public static final InterfaceC89214Ea A0A = new C36630Haf();
    public static final InterfaceC89214Ea A0B = new C36632Hah();
    public static final InterfaceC89214Ea A0C = new C36629Hae();
    public int A00;
    public int A01;
    public Drawable A02;
    public Drawable A03;
    public View.OnClickListener A04;
    public C40751JQv A05;
    public boolean A06;
    public boolean A07;
    public final long A08;

    public HZy(C118825ig c118825ig, HTZ htz, long j, boolean z) throws C39712Ith {
        Drawable drawableA01;
        String string;
        super(C0RG.A01);
        this.A08 = j;
        this.A00 = -1;
        this.A06 = true;
        C49452Fw[] c49452FwArr = {new C49452Fw(A09, this), new C49452Fw(A0A, this), new C49452Fw(A0C, this), new C49452Fw(A0B, this)};
        int i = 0;
        do {
            A0I(c49452FwArr[i]);
            i++;
        } while (i < 4);
        this.A01 = 0;
        this.A05 = new C40751JQv();
        if (htz != null && c118825ig != null) {
            HTZ htzB0l = htz.B0l(35);
            boolean z2 = true;
            Drawable drawableA012 = null;
            if (htzB0l != null) {
                drawableA01 = HY0.A00().A02.A01(c118825ig, htzB0l, htz);
                if (drawableA01 != null) {
                    HY0.A00();
                }
            } else {
                drawableA01 = null;
            }
            HTZ htzB0l2 = htz.B0l(49);
            if (htzB0l2 != null && (drawableA012 = HY0.A00().A02.A01(c118825ig, htzB0l2, htz)) != null) {
                HY0.A00();
            }
            if (drawableA01 == null) {
                try {
                    boolean z3 = htz.getBoolean(43, false);
                    String string2 = htz.getString(46);
                    if (string2 != null && AbstractC22737Aql.A02(string2) != 0.0f) {
                        z2 = false;
                    }
                    if ((!z3 || z2) && (string = htz.getString(40)) != null && ((int) AbstractC22737Aql.A02(string)) != 0) {
                        drawableA01 = AbstractC36657Hb6.A01(c118825ig, htz, 0);
                    }
                } catch (C39712Ith e) {
                    AbstractC36971HgL.A03("HostWithDecoratorRenderUnit", e);
                }
            }
            this.A02 = drawableA01;
            this.A03 = drawableA012;
            A0I(new C49452Fw(new C36659Hb8(c118825ig, this), htz));
        }
        A0I(new C49452Fw(new C36636Hal(), this));
        if (z) {
            return;
        }
        A0I(new C49452Fw(new C36816Hdk(this), this));
    }

    @Override // p000X.AbstractC89014Dc
    public long A0M() {
        return this.A08;
    }

    @Override // p000X.AbstractC89014Dc
    public C4E5 A0N() {
        return this;
    }

    @Override // p000X.C4E5
    public /* synthetic */ boolean ADZ() {
        return false;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        C24750yX.A0G(context, 1);
        C36584HZu c36584HZu = new C36584HZu(context);
        c36584HZu.A00 = new C36669HbI(c36584HZu);
        return c36584HZu;
    }

    @Override // p000X.C4E5
    public /* synthetic */ Object B6a() {
        return getClass();
    }

    @Override // p000X.C4E5
    public /* synthetic */ AbstractC63052tF B6b() {
        return C49382Fo.A00;
    }

    @Override // p000X.C4E5
    public /* synthetic */ C2K3 Byd(int i) {
        return C2K4.A00(this, i);
    }

    @Override // p000X.C4E5
    public /* synthetic */ int Chd() {
        return 3;
    }
}

package p000X;

import android.os.Handler;
import android.view.View;
import com.facebook.messaging.model.messages.Message;

/* renamed from: X.S8b, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56451S8b extends C43621vt {
    public View A00;
    public View A01;
    public boolean A02;
    public final C134476Sv A05;
    public final C273418w A04 = C273518x.A00(67624);
    public final Handler A03 = new Handler();
    public final C0VJ A07 = new C58761TcE(this);
    public final Runnable A06 = new TtT(this);
    public final InterfaceC161857hn A08 = new C58770TcO(this);

    public C56451S8b(C134476Sv c134476Sv) {
        this.A05 = c134476Sv;
        ((C4FK) this).A00 = 120L;
        ((C4FK) this).A03 = 120L;
        ((C4FK) this).A02 = 250L;
        ((C4Hv) this).A00 = false;
    }

    private final void A00(C44C c44c, boolean z) {
        View view = this.A00;
        if (z) {
            if (view != null) {
                C0AH.A03(view).A09(null);
                this.A00 = null;
            }
            view = this.A01;
        }
        View view2 = c44c.A0I;
        if (view != view2) {
            if (z) {
                this.A01 = view2;
            } else {
                this.A00 = view2;
            }
            if (view != null) {
                C0AH.A03(view).A09(null);
            }
            C0AH.A03(view2).A09(this.A07);
        }
    }

    private final void A01(boolean z) {
        if (z) {
            if (!this.A02) {
                this.A02 = true;
                this.A05.A0V = true;
                InterfaceC161857hn interfaceC161857hn = this.A08;
                boolean zA0B = A0B();
                if (interfaceC161857hn != null) {
                    if (zA0B) {
                        ((C4FK) this).A05.add(interfaceC161857hn);
                    } else {
                        interfaceC161857hn.BpG();
                    }
                }
            }
            Handler handler = this.A03;
            Runnable runnable = this.A06;
            handler.removeCallbacks(runnable);
            handler.postDelayed(runnable, 1000L);
        }
    }

    @Override // p000X.C4FK
    public boolean A0F(C110505Gb c110505Gb, C110505Gb c110505Gb2, C44C c44c, C44C c44c2) {
        C24750yX.A0J(c110505Gb, c110505Gb2);
        int i = c110505Gb.A01;
        int i2 = c110505Gb2.A01;
        int i3 = c110505Gb.A02;
        int i4 = c110505Gb2.A02;
        int iA0D = AbstractC36435HSq.A0D(i3, i4);
        int i5 = c110505Gb.A00;
        int i6 = c110505Gb2.A00;
        if (iA0D < AbstractC36435HSq.A0D(i5, i6)) {
            i5 = i3;
            i6 = i4;
        }
        return A0U(c44c, c44c2, i, i5, i2, i6);
    }

    @Override // p000X.C4Hv
    public void A0I(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        View view = this.A00;
        if (view == c44c.A0I) {
            C0AH.A03(view).A09(null);
            this.A00 = null;
        }
    }

    @Override // p000X.C4Hv
    public void A0J(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        A00(c44c, false);
    }

    @Override // p000X.C4Hv
    public void A0K(C44C c44c) {
        View view = this.A01;
        if (view == c44c.A0I) {
            C0AH.A03(view).A09(null);
            this.A01 = null;
        }
    }

    @Override // p000X.C4Hv
    public void A0L(C44C c44c) {
        A00(c44c, true);
    }

    @Override // p000X.C4Hv
    public void A0M(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        View view = this.A00;
        if (view == c44c.A0I) {
            C0AH.A03(view).A09(null);
            this.A00 = null;
        }
    }

    @Override // p000X.C4Hv
    public void A0N(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        A00(c44c, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        if (r0.A09.containsKey(r1.A1q) != false) goto L16;
     */
    @Override // p000X.C43621vt, p000X.C4Hv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0R(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        int iA03 = c44c.A03();
        if (iA03 >= 0) {
            C134476Sv c134476Sv = this.A05;
            if (iA03 < c134476Sv.A0Q.size()) {
                InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) c134476Sv.A0Q.get(iA03);
                C24750yX.A0C(interfaceC22329Ajq);
                if (!(interfaceC22329Ajq instanceof C8ZL)) {
                    if (interfaceC22329Ajq instanceof C181488gO) {
                        C181488gO c181488gO = (C181488gO) interfaceC22329Ajq;
                        Message message = c181488gO.A03;
                        if (message.A1w != null || ((C8ZM) C273418w.A0D(this.A04)).A01(c181488gO)) {
                            C6T5 c6t5 = c134476Sv.A0l;
                        }
                    }
                    boolean zA0R = super.A0R(c44c);
                    A01(zA0R);
                    return zA0R;
                }
                A09(c44c);
                if (A0B()) {
                    return true;
                }
                A06();
                return true;
            }
        }
        boolean zA0R2 = super.A0R(c44c);
        A01(zA0R2);
        return zA0R2;
    }

    @Override // p000X.C43621vt, p000X.C4Hv
    public boolean A0S(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        if (!(!this.A05.A0l.A09.isEmpty())) {
            boolean zA0S = super.A0S(c44c);
            A01(zA0S);
            return zA0S;
        }
        A09(c44c);
        if (A0B()) {
            return true;
        }
        A06();
        return true;
    }

    @Override // p000X.C43621vt, p000X.C4Hv
    public boolean A0T(C44C c44c, int i, int i2, int i3, int i4) {
        if (!(!this.A05.A0l.A09.isEmpty())) {
            boolean zA0T = super.A0T(c44c, i, i2, i3, i4);
            A01(zA0T);
            return zA0T;
        }
        A09(c44c);
        if (A0B()) {
            return true;
        }
        A06();
        return true;
    }

    @Override // p000X.C43621vt, p000X.C4Hv
    public boolean A0U(C44C c44c, C44C c44c2, int i, int i2, int i3, int i4) {
        if (c44c == c44c2 && i == i3 && i2 == i4) {
            A0P(c44c);
            return false;
        }
        boolean zA0U = super.A0U(c44c, c44c2, i, i2, i3, i4);
        A01(zA0U);
        return zA0U;
    }
}

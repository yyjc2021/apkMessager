package p000X;

import android.content.Context;
import android.graphics.Rect;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.SIc */
/* loaded from: classes11.dex */
public final class C56570SIc extends Tg6 {
    public int A00;
    public int A01;
    public Context A02;
    public Rect A03;
    public Rect A04;
    public FbUserSession A05;
    public C273418w A06;
    public boolean A07;

    public static final boolean A00(C56570SIc c56570SIc) {
        C8IE c8ie = (C8IE) C273418w.A0D(c56570SIc.A06);
        return c8ie != null && c8ie.A0O;
    }

    public static final boolean A01(C56570SIc c56570SIc) {
        C8IE c8ie = (C8IE) C273418w.A0D(c56570SIc.A06);
        return c8ie != null && c8ie.A0F;
    }

    @Override // p000X.Tg6, p000X.InterfaceC22257Aid
    public int B4k() {
        int iB6D;
        if (this.A07) {
            return super.B4k();
        }
        if (!A00(this)) {
            return 0;
        }
        if (A01(this)) {
            iB6D = B6D() + (A01(this) ? this.A02.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190002) : 0);
        } else {
            iB6D = this.A04.left;
        }
        return iB6D + AbstractC58313T9a.A04;
    }

    @Override // p000X.Tg6, p000X.InterfaceC22257Aid
    public int B4l() {
        return (this.A07 || !A00(this)) ? super.B4l() : A01(this) ? AbstractC58313T9a.A04 : AbstractC58313T9a.A09 / 6;
    }

    @Override // p000X.Tg6, p000X.InterfaceC22257Aid
    public int B6B() {
        if (this.A07 || !A00(this)) {
            return super.B6B();
        }
        return 8388629;
    }

    @Override // p000X.Tg6, p000X.InterfaceC22257Aid
    public int B6C() {
        boolean z = this.A07;
        int i = this.A00;
        if (!z) {
            return i;
        }
        int iB6F = (i - B6F()) - AbstractC58313T9a.A0C;
        if (C273418w.A0D(this.A06) == null) {
            iB6F -= super.B4j();
        }
        if (this.A03 == null) {
            iB6F -= this.A04.bottom;
        }
        return iB6F - B6A();
    }
}

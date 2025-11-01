package p000X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.composer.MontageComposerFragment;

/* loaded from: classes8.dex */
public final class IZQ extends AbstractC41979JtA {
    public Context A00;
    public View A01;
    public ImageView A02;
    public TextView A03;
    public TextView A04;
    public FbUserSession A05;
    public I04 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public LithoView A0A;
    public C40902JXf A0B;
    public KDA A0C;
    public boolean A0D;
    public boolean A0E;

    public static void A00(IZQ izq) {
        int i;
        if (izq.A04() == null || izq.A03 == null) {
            return;
        }
        J3M j3mA00 = ((AbstractC41979JtA) izq).A05.A00();
        if (((AbstractC41979JtA) izq).A06 != C6HZ.A04 || !j3mA00.A01 || (i = j3mA00.A00) <= 0) {
            izq.A03.setVisibility(8);
        } else {
            izq.A03.setVisibility(0);
            izq.A03.setText(Integer.toString(i));
        }
    }

    public static boolean A01(IZQ izq) {
        C81463qK c81463qKA0v = AbstractC36435HSq.A0v(izq.A08);
        FbUserSession fbUserSession = izq.A05;
        MontageComposerFragment montageComposerFragment = ((AbstractC41979JtA) izq).A05.A01;
        return c81463qKA0v.A08(fbUserSession, montageComposerFragment.A0B.A05, montageComposerFragment.A0A);
    }

    @Override // p000X.AbstractC41979JtA
    public void A09() {
        super.A09();
        I04 i04 = this.A06;
        if (i04 != null) {
            i04.A07();
            this.A06 = null;
        }
        if (KD2.A00(super.A05).A00 == EnumC39799Iv6.A02) {
            this.A0E = false;
        }
    }

    @Override // p000X.AbstractC41979JtA
    public void A0C() {
        super.A0C();
        boolean zA05 = C6HW.A05(super.A05.A01.A0A);
        if (this.A02 == null || this.A0E || !zA05 || C868642i.A00((C868642i) C273418w.A0D(((J5C) this.A09.get()).A03)).Atr(C57782iL.A0W, 0) >= 2) {
            return;
        }
        I04 i04A01 = this.A06;
        if (i04A01 == null) {
            J5C j5c = (J5C) this.A09.get();
            Context context = this.A00;
            C24750yX.A0G(context, 1);
            String strA0t = C18N.A0t(context, 2132027282);
            i04A01 = ((JWD) C273418w.A0D(j5c.A02)).A01(context);
            i04A01.A0H(false);
            i04A01.A03 = -1;
            i04A01.A0G(C0RG.A00);
            i04A01.A0F(strA0t);
            this.A06 = i04A01;
        }
        ImageView imageView = this.A02;
        if (imageView != null) {
            i04A01.A0C(imageView);
        }
        this.A0E = true;
    }

    @Override // p000X.AbstractC41979JtA
    public void A0H(C6HZ c6hz, JZM jzm) {
        super.A0H(c6hz, jzm);
        A00(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0049 A[PHI: r3
      0x0049: PHI (r3v2 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v3 boolean) binds: [B:9:0x0014, B:11:0x001a, B:7:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    @Override // p000X.AbstractC41979JtA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0K(C6HZ c6hz, JZM jzm, boolean z) {
        boolean z2;
        boolean z3;
        super.A0K(c6hz, jzm, z);
        if (A04() != null) {
            if (!z) {
                z2 = true;
                if (!A0R(c6hz, jzm)) {
                    z2 = false;
                    z3 = z && A0R(c6hz, jzm);
                }
            }
            ImageView imageView = this.A02;
            if (imageView != null) {
                imageView.setVisibility(z2 ? 0 : 4);
            }
            View view = this.A01;
            if (view != null) {
                view.setVisibility(z3 ? 0 : 4);
            }
            LithoView lithoView = this.A0A;
            if (lithoView != null) {
                lithoView.setVisibility(z2 ? 0 : 4);
            }
            TextView textView = this.A04;
            if (textView != null) {
                textView.setVisibility(z2 ? 0 : 4);
            }
        }
    }
}

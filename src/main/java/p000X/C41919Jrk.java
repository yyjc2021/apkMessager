package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.editing.trimmer.DraweeStripView;
import com.facebook.messaging.media.editing.trimmer.VideoEditGalleryTrimmerFilmstripView;
import com.facebook.widget.text.BetterTextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jrk */
/* loaded from: classes8.dex */
public final class C41919Jrk {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public Context A07;
    public View A08;
    public View A09;
    public View A0A;
    public View A0B;
    public FbUserSession A0C;
    public C0M4 A0D;
    public DraweeStripView A0E;
    public C41801Jno A0F;
    public C41686Jln A0G;
    public C40292J8n A0H;
    public J6G A0I;
    public C40914JXr A0J;
    public J3E A0K;
    public VideoEditGalleryTrimmerFilmstripView A0L;
    public K4R A0M;
    public C40756JRb A0N;
    public InterfaceC44616Kza A0O;
    public BetterTextView A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;

    public static K0S A00(C41919Jrk c41919Jrk, Integer num) {
        C41686Jln c41686Jln = c41919Jrk.A0G;
        J6G j6g = c41919Jrk.A0I;
        C40914JXr c40914JXr = c41919Jrk.A0J;
        C40292J8n c40292J8n = c41919Jrk.A0H;
        J3E j3e = c41919Jrk.A0K;
        int i = c41919Jrk.A02;
        int i2 = c41919Jrk.A01;
        int i3 = c41919Jrk.A03;
        DraweeStripView draweeStripView = c41919Jrk.A0E;
        View view = c41919Jrk.A0B;
        View view2 = c41919Jrk.A0A;
        C40729JPy c40729JPy = new C40729JPy(c41919Jrk, num);
        K0S k0s = new K0S();
        k0s.A0D = false;
        k0s.A06 = c41686Jln;
        k0s.A08 = j6g;
        k0s.A09 = c40914JXr;
        k0s.A07 = c40292J8n;
        k0s.A0A = j3e;
        k0s.A01 = i;
        k0s.A00 = i2;
        k0s.A02 = i3;
        k0s.A05 = draweeStripView;
        k0s.A04 = view;
        k0s.A03 = view2;
        k0s.A0C = num;
        k0s.A0B = c40729JPy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return k0s;
    }

    public static void A01(C41919Jrk c41919Jrk) {
        C40292J8n c40292J8n = c41919Jrk.A0H;
        if (c40292J8n.A08 == c40292J8n.A07) {
            int i = (int) ((c41919Jrk.A06 * 3) / c41919Jrk.A0E.A08.A00);
            c40292J8n.A09 = true;
            c40292J8n.A08 = new KUX(c40292J8n, i);
        }
    }

    public static void A02(C41919Jrk c41919Jrk, int i) {
        c41919Jrk.A0H.A00();
        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = c41919Jrk.A0G.A04;
        if (videoEditGalleryTrimmerFilmstripView != null) {
            videoEditGalleryTrimmerFilmstripView.A0W(i);
        }
    }

    public int A03() {
        C40756JRb c40756JRb;
        if (!this.A0T) {
            if (!this.A0U || (c40756JRb = this.A0N) == null) {
                return -1;
            }
            return c40756JRb.A00;
        }
        int iA00 = this.A0J.A00(C41686Jln.A01(this.A0G));
        long j = iA00;
        View view = this.A0A;
        if (view == null) {
            return iA00;
        }
        view.setContentDescription(C18O.A0f(this.A07, Long.valueOf(AbstractC93734aB.A07(j)), 2132027637));
        return iA00;
    }

    public int A04() {
        C40756JRb c40756JRb;
        if (!this.A0T) {
            if (!this.A0U || (c40756JRb = this.A0N) == null) {
                return -1;
            }
            return c40756JRb.A01;
        }
        int iA00 = this.A0J.A00(C41686Jln.A00(this.A0G));
        View view = this.A0B;
        Context context = this.A07;
        Long lValueOf = Long.valueOf(AbstractC93734aB.A07(iA00));
        view.setContentDescription(C18O.A0f(context, lValueOf, 2132027636));
        View view2 = this.A0B;
        if (view2 == null) {
            return iA00;
        }
        view2.setContentDescription(C18O.A0f(this.A07, lValueOf, 2132027636));
        return iA00;
    }

    public void A05() {
        C40292J8n c40292J8n = this.A0H;
        c40292J8n.A00();
        c40292J8n.A01(C41686Jln.A00(this.A0G));
        A06();
    }

    public void A06() {
        C41801Jno c41801Jno = this.A0F;
        C41801Jno.A00(c41801Jno).ChZ(c41801Jno.A03);
        c41801Jno.A0C.A0N.setVisibility(8);
        C40292J8n c40292J8n = this.A0H;
        c40292J8n.A09 = true;
        c40292J8n.A00.post(c40292J8n.A08);
    }

    public void A07(int i) {
        this.A0H.A00();
        VideoEditGalleryTrimmerFilmstripView videoEditGalleryTrimmerFilmstripView = this.A0G.A04;
        if (videoEditGalleryTrimmerFilmstripView != null) {
            videoEditGalleryTrimmerFilmstripView.A0U(i);
        }
        this.A0F.A05(this.A0J.A00(C41686Jln.A01(this.A0G)), false);
    }
}

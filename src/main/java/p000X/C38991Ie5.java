package p000X;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.Ie5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38991Ie5 extends FbFrameLayout {
    public ObjectAnimator A00;
    public ViewGroup A01;
    public ImageButton A02;
    public ImageButton A03;
    public GlyphView A04;
    public GlyphView A05;
    public C0M4 A06;
    public C0M4 A07;
    public HandlerC37147HjR A08;
    public PlayerOrigin A09;
    public C6IX A0A;
    public C6J9 A0B;
    public C6IC A0C;
    public AbstractC1521779z A0D;
    public AbstractC1521779z A0E;
    public AbstractC1521779z A0F;
    public AbstractC1521779z A0G;
    public AbstractC1521779z A0H;
    public AnonymousClass899 A0I;

    public static C167327sI A00(C38991Ie5 c38991Ie5) {
        PlayerOrigin playerOrigin;
        C6J9 c6j9 = c38991Ie5.A0B;
        if (c6j9 == null) {
            return null;
        }
        String strA03 = c6j9.A03();
        AnonymousClass899 anonymousClass899 = c38991Ie5.A0I;
        if (anonymousClass899 == null || (playerOrigin = c38991Ie5.A09) == null) {
            return null;
        }
        return anonymousClass899.A05(playerOrigin, strA03);
    }

    public static void A01(C38991Ie5 c38991Ie5) {
        ObjectAnimator objectAnimator = c38991Ie5.A00;
        if (objectAnimator != null) {
            objectAnimator.end();
            c38991Ie5.A00 = null;
        }
        Property property = View.ALPHA;
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 1.0f;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c38991Ie5, (Property<C38991Ie5, Float>) property, fArrA1Y);
        c38991Ie5.A00 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(500L);
        C36896Hf6.A00(c38991Ie5.A00, c38991Ie5, 17);
        C0ID.A00(c38991Ie5.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C38991Ie5 c38991Ie5) {
        int i;
        AnonymousClass899 anonymousClass899;
        AnonymousClass899 anonymousClass8992 = c38991Ie5.A0I;
        PlayerOrigin playerOrigin = c38991Ie5.A09;
        C6J9 c6j9 = c38991Ie5.A0B;
        String strA03 = c6j9 == null ? null : c6j9.A03();
        C6IX c6ixA06 = (anonymousClass8992 == null || strA03 == null || playerOrigin == null) ? C6IX.A0C : anonymousClass8992.A06(playerOrigin, strA03);
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        r4 = 0;
        if (c6ixA06 == C6IX.A08 || c6ixA06 == C6IX.A03) {
            ImageButton imageButton = c38991Ie5.A02;
            C6J9 c6j92 = c38991Ie5.A0B;
            if (c6j92 != null) {
                int i2 = c6j92.A04() ? 8 : 0;
                imageButton.setVisibility(i2);
                c38991Ie5.A03.setVisibility(8);
            }
        } else {
            c38991Ie5.A02.setVisibility(8);
            c38991Ie5.A03.setVisibility(0);
        }
        GlyphView glyphView = c38991Ie5.A04;
        C6J9 c6j93 = c38991Ie5.A0B;
        if (c6j93 != null) {
            i = c6j93.A04() ? 8 : 0;
        }
        glyphView.setVisibility(i);
        GlyphView glyphView2 = c38991Ie5.A05;
        C6J9 c6j94 = c38991Ie5.A0B;
        glyphView2.setVisibility((c6j94 == null || !c6j94.A04()) ? 0 : 8);
        GlyphView glyphView3 = c38991Ie5.A05;
        C6J9 c6j95 = c38991Ie5.A0B;
        if ((c6j95 == null || !c6j95.A04()) && (anonymousClass899 = c38991Ie5.A0I) != null && c6j95 != null) {
            if (anonymousClass899.A02(c38991Ie5.A09, c6j95.A03()) + HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS < c38991Ie5.A0I.A03(c38991Ie5.A09, c38991Ie5.A0B.A03())) {
                r4 = 1;
            }
        }
        glyphView3.setEnabled(r4);
        glyphView3.setImageAlpha(r4 != 0 ? 255 : 51);
        glyphView3.setImportantForAccessibility(AbstractC165627oS.A00(r4));
    }

    public static void A03(C38991Ie5 c38991Ie5, int i) {
        C6J9 c6j9;
        int iAhp;
        boolean zIsPlaying;
        AnonymousClass899 anonymousClass899 = c38991Ie5.A0I;
        if (anonymousClass899 == null || (c6j9 = c38991Ie5.A0B) == null) {
            return;
        }
        int iA02 = anonymousClass899.A02(c38991Ie5.A09, c6j9.A03()) + i;
        if (iA02 < 0) {
            iA02 = 0;
        } else {
            AnonymousClass899 anonymousClass8992 = c38991Ie5.A0I;
            AnonymousClass066.A00(anonymousClass8992);
            if (iA02 >= anonymousClass8992.A03(c38991Ie5.A09, c38991Ie5.A0B.A03())) {
                return;
            }
        }
        if (c38991Ie5.A0B == null || c38991Ie5.A09 == null || c38991Ie5.A0C == null) {
            return;
        }
        if (A00(c38991Ie5) != null) {
            iAhp = A00(c38991Ie5).Ahp();
            zIsPlaying = A00(c38991Ie5).isPlaying();
        } else {
            iAhp = 0;
            zIsPlaying = false;
        }
        c38991Ie5.A0C.A0A(new C6JV(EnumC105054wK.A2g, iA02, -1, iAhp, zIsPlaying, zIsPlaying));
    }
}

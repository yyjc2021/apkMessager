package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.composer.ComposerBarEditorActionBarContainerView;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.FbImageView;
import java.util.Set;

/* renamed from: X.41w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C867441w {
    public C6F9 A00;
    public MigColorScheme A01;
    public C9c6 A02;
    public final C84523wL A05;
    public final FbFrameLayout A06;
    public final FbImageView A07;
    public final FbImageView A08;
    public final C0M4 A04 = new C271918d(67873);
    public final InterfaceC60151UAv A03 = new AbstractC36459HTy() { // from class: X.41x
        @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
        public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
            if (drawable instanceof C6F9) {
                C867441w c867441w = this.A00;
                C6F9 c6f9 = (C6F9) drawable;
                c867441w.A00 = c6f9;
                Rect bounds = c6f9.getBounds();
                int i2 = bounds.right;
                int i3 = bounds.left;
                int i4 = i2 - i3;
                float f = i4 * 0.1f;
                bounds.top = (int) (bounds.top - f);
                bounds.left = (int) (i3 - (f / 2.0f));
                bounds.right = (int) (i2 + ((i4 * 0.1f) / 2.0f));
                c6f9.setBounds(bounds);
                C6F9 c6f92 = c867441w.A00;
                final InterfaceC56121RwM interfaceC56121RwM = c6f9.A02;
                c6f92.A02(new AbstractC50910Ogq(interfaceC56121RwM, this) { // from class: X.4Pi
                    public final /* synthetic */ C867541x A00;

                    {
                        this.A00 = this;
                        super.A00 = interfaceC56121RwM;
                    }

                    @Override // p000X.AbstractC50910Ogq, p000X.InterfaceC55951Rt7
                    public int getLoopCount() {
                        return 1;
                    }
                });
                c867441w.A00.start();
            }
        }
    };

    public C867441w(C84523wL c84523wL, FbFrameLayout fbFrameLayout, FbImageView fbImageView, FbImageView fbImageView2) {
        this.A06 = fbFrameLayout;
        this.A08 = fbImageView;
        this.A07 = fbImageView2;
        this.A05 = c84523wL;
    }

    public static void A00(final Context context, final FbUserSession fbUserSession, C19p c19p, final C137526cQ c137526cQ, final C867441w c867441w, final int i, final boolean z) {
        final CallerContext callerContextA0B = CallerContext.A0B("ComposerBarAvatarAudioButtonViewController");
        C53V c53vA01 = z ? C53U.A01(10.0f, 30.0f, 30.0f, 10.0f) : C53V.A05;
        C53G c53gA00 = C53T.A00(C53F.A0P);
        ((HTF) c53gA00).A05 = c53vA01;
        ((HTF) c53gA00).A0A = new AbstractC36457HTv() { // from class: X.4QC
            @Override // p000X.AbstractC36457HTv, p000X.C4ZN
            public C2D2 Cix(Bitmap bitmap, C4KU c4ku) {
                int width = (int) (bitmap.getWidth() * 0.15f);
                return c4ku.A05(bitmap, 0, width, bitmap.getWidth(), bitmap.getHeight() - width);
            }
        };
        final C53F c53f = new C53F(c53gA00);
        ((C208949wR) C1C7.A04(c19p.A02(), 69369)).A01(new InterfaceC22038Aea() { // from class: X.4X2
            @Override // p000X.InterfaceC22038Aea
            public final void C3A(final C9c6 c9c6, final C9c6 c9c62) {
                final C867441w c867441w2 = c867441w;
                final boolean z2 = z;
                final FbUserSession fbUserSession2 = fbUserSession;
                final Context context2 = context;
                final int i2 = i;
                final C137526cQ c137526cQ2 = c137526cQ;
                final C53F c53f2 = c53f;
                final CallerContext callerContext = callerContextA0B;
                AnonymousClass001.A09().post(new Runnable() { // from class: X.4Y7
                    public static final String __redex_internal_original_name = "ComposerBarAvatarAudioButtonViewController$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C867441w c867441w3 = c867441w2;
                        boolean z3 = z2;
                        FbUserSession fbUserSession3 = fbUserSession2;
                        Context context3 = context2;
                        int i3 = i2;
                        C137526cQ c137526cQ3 = c137526cQ2;
                        C9c6 c9c63 = c9c62;
                        C9c6 c9c64 = c9c6;
                        C53F c53f3 = c53f2;
                        CallerContext callerContext2 = callerContext;
                        OneLineComposerView oneLineComposerView = c867441w3.A05.A00;
                        Set set = OneLineComposerView.A1Z;
                        Integer num = oneLineComposerView.A0r;
                        if (z3) {
                            if (num != C0RG.A0u) {
                                return;
                            }
                        } else if (num != C0RG.A15) {
                            return;
                        }
                        c867441w3.A01(context3, fbUserSession3, i3, z3);
                        FbFrameLayout fbFrameLayout = c867441w3.A06;
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fbFrameLayout.getLayoutParams();
                        marginLayoutParams.setMarginEnd(z3 ? 0 : context3.getResources().getDimensionPixelSize(2132344837));
                        fbFrameLayout.setLayoutParams(marginLayoutParams);
                        fbFrameLayout.setVisibility(0);
                        C137916d8 c137916d8A00 = c137526cQ3.A00();
                        if (c137916d8A00 != null) {
                            c137916d8A00.A0F = true;
                            A5f a5f = c137916d8A00.A04;
                            if (a5f != null) {
                                a5f.A06(z3);
                            }
                        }
                        C865541d c865541d = oneLineComposerView.A0Z;
                        ComposerBarEditorActionBarContainerView composerBarEditorActionBarContainerView = oneLineComposerView.A0Y;
                        c865541d.A07((((composerBarEditorActionBarContainerView.getWidth() - composerBarEditorActionBarContainerView.A02) - composerBarEditorActionBarContainerView.A01) - OneLineComposerView.A00(oneLineComposerView)) + (z3 ? OneLineComposerView.A01(oneLineComposerView) : 0));
                        c867441w3.A02 = c9c63;
                        C6F9 c6f9 = c867441w3.A00;
                        if (c6f9 != null) {
                            c6f9.stop();
                            c867441w3.A00 = null;
                        }
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(c9c64.A00);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        AbstractC1286864n.A01(uriA04, c867441w3.A08, c53f3, callerContext2);
                    }
                });
            }
        });
    }

    public void A01(Context context, FbUserSession fbUserSession, int i, boolean z) {
        this.A04.get();
        if (C18N.A1V(C1DO.A0A, C1CO.A0B(fbUserSession, 0), 36321645069092597L)) {
            if (!z) {
                C64X c64x = new C64X(i);
                c64x.CxJ(true);
                this.A06.getLayoutParams().width = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f190092);
                this.A08.setBackground(c64x);
                return;
            }
            float fA00 = C0CS.A00(context, 3.0f);
            float fA002 = C0CS.A00(context, 9.0f);
            this.A06.getLayoutParams().width = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19005b);
            FbImageView fbImageView = this.A08;
            fbImageView.setBackground(new C64X(new float[]{fA00, fA00, fA002, fA002, fA002, fA002, fA00, fA00}, i));
            fbImageView.setClipToOutline(false);
        }
    }

    public void A02(boolean z) {
        FbFrameLayout fbFrameLayout = this.A06;
        fbFrameLayout.clearAnimation();
        ViewPropertyAnimator duration = fbFrameLayout.animate().setDuration(150L);
        if (!z) {
            duration.scaleX(1.0f).scaleY(1.0f).start();
            return;
        }
        duration.scaleX(1.28f).scaleY(1.28f).start();
        C6F9 c6f9 = this.A00;
        if (c6f9 != null) {
            c6f9.start();
            return;
        }
        if (this.A02 != null) {
            CallerContext callerContextA0B = CallerContext.A0B("ComposerBarAvatarAudioButtonViewController");
            C53G c53gA00 = C53T.A00(C53F.A0P);
            ((HTF) c53gA00).A05 = C53V.A05;
            C53F c53f = new C53F(c53gA00);
            FbImageView fbImageView = this.A08;
            fbImageView.setOutlineProvider(new C37252Hlt(this));
            fbImageView.setClipToOutline(true);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(this.A02.A00);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            AbstractC1286864n.A00(uriA04, fbImageView, this.A03, c53f, callerContextA0B);
        }
    }
}

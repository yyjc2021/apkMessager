package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class EVa extends C62082rd {
    public static final int A04 = View.generateViewId();
    public static final String __redex_internal_original_name = "TlcOpenThreadMediaGalleryFragment";
    public FbUserSession A00;
    public final C273418w A01 = C273318u.A02(this, 99778);
    public final C273418w A02 = C273318u.A00(99779);
    public final C0K4 A03 = AnonymousClass016.A01(new C22605AoO(this, 47));

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int i;
        int iA02 = C0DX.A02(-178370949);
        super.onActivityCreated(bundle);
        if (bundle != null) {
            i = -1393222690;
        } else {
            B68 b68A00 = AbstractC26510Cej.A00((ThreadKey) this.A03.getValue(), true);
            C0A7 c0a7A0F = ECF.A0F(AbstractC22355AkG.A0C(this));
            c0a7A0F.A0O(b68A00, A04);
            c0a7A0F.A06();
            i = 547246696;
        }
        C0DX.A08(i, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = C18P.A0L(this);
        G5f g5f = (G5f) C273418w.A0D(this.A01);
        GwU gwUA00 = GwU.A00(this, 27);
        g5f.A00 = context;
        g5f.A06 = gwUA00;
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        G3T g3t = (G3T) C273418w.A0D(this.A02);
        String strA0x = AbstractC22354AkF.A0x(this, 2132033077);
        C24750yX.A0G(migColorSchemeA0Y, 1);
        g3t.A00 = context;
        g3t.A02 = migColorSchemeA0Y;
        g3t.A03 = strA0x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        InterfaceC36323HNy interfaceC36323HNy;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (!(fragment instanceof InterfaceC36323HNy) || (interfaceC36323HNy = (InterfaceC36323HNy) fragment) == null) {
            return;
        }
        interfaceC36323HNy.Cvx(((G5f) C273418w.A0D(this.A01)).A05);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x012e A[PHI: r16
      0x012e: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v0 java.lang.String), (r16v2 java.lang.String), (r16v2 java.lang.String) binds: [B:15:0x007f, B:17:0x008a, B:19:0x0093, B:31:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(1507691829);
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        AbstractC22355AkG.A15(linearLayout, -1);
        G5f g5f = (G5f) C273418w.A0D(this.A01);
        if (this.A00 == null) {
            str = "fbUserSession";
        } else {
            Context context = g5f.A00;
            if (context == null) {
                str = "context";
            } else {
                g5f.A04 = new LithoView(context, (AttributeSet) null);
                G5f.A00(g5f);
                View view = g5f.A04;
                if (view != null) {
                    linearLayout.addView(view);
                    FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
                    AbstractC22355AkG.A15(frameLayoutA0K, -1);
                    View viewA0K = AbstractC22358AkJ.A0K(this);
                    viewA0K.setId(A04);
                    ECG.A1A(viewA0K, -1, -2);
                    frameLayoutA0K.addView(viewA0K);
                    FrameLayout frameLayoutA0K2 = AbstractC22358AkJ.A0K(this);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    frameLayoutA0K2.setLayoutParams(layoutParams);
                    G3T g3t = (G3T) C273418w.A0D(this.A02);
                    Context context2 = g3t.A00;
                    String str2 = "context";
                    if (context2 != null) {
                        g3t.A01 = new LithoView(context2, (AttributeSet) null);
                        Context context3 = g3t.A00;
                        if (context3 != null) {
                            AbstractC93754aD.A13(context3);
                            LithoView lithoView = g3t.A01;
                            str2 = "view";
                            if (lithoView != null) {
                                C41681s6 c41681s6 = lithoView.A0A;
                                C24750yX.A0C(c41681s6);
                                C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
                                MigColorScheme migColorScheme = g3t.A02;
                                String str3 = "migColorScheme";
                                if (migColorScheme != null) {
                                    c26uA0Q.A2P(new C22721AqR(null, migColorScheme, 0));
                                    C26u c26uA0Q2 = AbstractC22353AkE.A0Q(c41681s6, 0);
                                    c26uA0Q2.A0T();
                                    MigColorScheme migColorScheme2 = g3t.A02;
                                    if (migColorScheme2 != null) {
                                        AbstractC22353AkE.A1G(c26uA0Q2, migColorScheme2);
                                        String str4 = g3t.A03;
                                        if (str4 == null) {
                                            str3 = "content";
                                        } else {
                                            C29T c29t = C29T.A02;
                                            C29V c29v = C29V.A0B;
                                            MigColorScheme migColorScheme3 = g3t.A02;
                                            if (migColorScheme3 != null) {
                                                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                                                C29Y c29y = C29X.A02;
                                                c26uA0Q2.A2P(new C2H1(alignment, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(null, C0RG.A08, 0, AbstractC22359AkK.A07()), null, EnumC49722Gy.A04, c29v, null, c29t, migColorScheme3, null, str4, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                                                c26uA0Q.A2O(c26uA0Q2);
                                                lithoView.A10(c26uA0Q.A00);
                                                LithoView lithoView2 = g3t.A01;
                                                if (lithoView2 != null) {
                                                    frameLayoutA0K2.addView(lithoView2);
                                                    frameLayoutA0K.addView(frameLayoutA0K2);
                                                    linearLayout.addView(frameLayoutA0K);
                                                    C0DX.A08(164990154, iA02);
                                                    return linearLayout;
                                                }
                                                C24750yX.A0O(str2);
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O(str3);
                            } else {
                                C24750yX.A0O(str2);
                            }
                        }
                    }
                    throw C0RU.createAndThrow();
                }
                str = "view";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

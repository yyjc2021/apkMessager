package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.6eO */
/* loaded from: classes4.dex */
public final class C138606eO extends AbstractC36482HUz {
    public GlyphView A00;
    public boolean A01;

    public C138606eO(Context context) {
        super(context);
        A0D(C01932._name_removed__res_0x7f1e04f7);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(getContext(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        A0g(new C186208pc(fbUserSessionA06, this));
        GlyphView glyphView = (GlyphView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f36);
        this.A00 = glyphView;
        glyphView.setOnClickListener(new View.OnClickListener(fbUserSessionA06, this) { // from class: X.6eP
            public final FbUserSession A00;
            public final /* synthetic */ C138606eO A01;

            {
                this.A01 = this;
                this.A00 = fbUserSessionA06;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iA05 = C0DX.A05(1907531231);
                C138606eO c138606eO = this.A01;
                L6R l6r = ((AbstractC36482HUz) c138606eO).A07;
                if (l6r != null) {
                    l6r.D1c(EnumC105054wK.A2g, !l6r.BZT());
                    C138606eO.A00(c138606eO);
                }
                C0DX.A0B(-52813463, iA05);
            }
        });
    }

    public static void A00(C138606eO c138606eO) {
        L6Q l6q;
        if (c138606eO.A01 || (l6q = ((AbstractC36482HUz) c138606eO).A08) == null || ((AbstractC36482HUz) c138606eO).A07 == null) {
            c138606eO.A00.setVisibility(8);
            return;
        }
        GlyphView glyphView = c138606eO.A00;
        glyphView.setVisibility(l6q.B6L().A00() ? 0 : 8);
        glyphView.setSelected(((AbstractC36482HUz) c138606eO).A07.BZT());
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "ThreadViewVideoMuteVolumePlugin";
    }
}

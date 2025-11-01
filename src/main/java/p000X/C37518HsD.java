package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.HsD */
/* loaded from: classes8.dex */
public final class C37518HsD extends C4K7 {
    public Context A00;
    public View.OnTouchListener A01;
    public FbUserSession A02;
    public C36518HWv A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public InterfaceC44270Ktr A07;
    public C27568Cxm A08;
    public I02 A09;
    public JWV A0A;
    public MigColorScheme A0B;
    public ImmutableList A0C;

    public static void A00(View view, FbUserSession fbUserSession, C37518HsD c37518HsD, Emoji emoji) {
        C0M4 c0m4 = c37518HsD.A04;
        if (((InterfaceC77103i2) c0m4.get()).BRp(emoji)) {
            boolean zA00 = c37518HsD.A0A.A00(fbUserSession);
            I02 i02 = new I02(c37518HsD.A00, fbUserSession, (C113465Tw) c37518HsD.A06.get(), zA00);
            c37518HsD.A09 = i02;
            i02.A0K(c37518HsD.A0B);
            c37518HsD.A09.A0A(view);
            List listAlf = ((InterfaceC77103i2) c0m4.get()).Alf(emoji);
            C201289gp c201289gp = (C201289gp) C1C7.A04(fbUserSession, 69490);
            for (int i = 0; i < listAlf.size(); i++) {
                Emoji emoji2 = (Emoji) listAlf.get(i);
                ViewOnClickListenerC42240Jzx viewOnClickListenerC42240Jzx = new ViewOnClickListenerC42240Jzx(fbUserSession, c37518HsD, emoji2, c201289gp, zA00);
                K0P k0p = new K0P(emoji2, c37518HsD, 2);
                Drawable drawableAbQ = ((InterfaceC77103i2) c0m4.get()).AbQ(emoji2);
                c37518HsD.A09.A0J(drawableAbQ, viewOnClickListenerC42240Jzx, k0p, c37518HsD.A01, emoji.A00(), i, false);
            }
            c37518HsD.A09.A08();
            if (zA00) {
                C18N.A1I(C18P.A0V(c37518HsD.A05).putBoolean(JK3.A02, true), JK3.A01, false);
            }
        }
    }

    public void A0J(MigColorScheme migColorScheme) {
        if (Objects.equal(this.A0B, migColorScheme) || migColorScheme == null) {
            return;
        }
        this.A0B = migColorScheme;
        I02 i02 = this.A09;
        if (i02 != null) {
            i02.A0K(migColorScheme);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        ((AbstractC37596HtV) c44c).A0A((Emoji) this.A0C.get(i));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        AbstractC37596HtV abstractC37596HtVByo = this.A07.Byo(viewGroup);
        View view = abstractC37596HtVByo.A0I;
        AbstractC36440HSv.A0y(view, -1, this.A03.A00);
        K0A.A02(view, abstractC37596HtVByo, this, 26);
        view.setOnLongClickListener(new K0P(abstractC37596HtVByo, this, 1));
        view.setOnTouchListener(this.A01);
        return abstractC37596HtVByo;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A0C.size();
    }
}

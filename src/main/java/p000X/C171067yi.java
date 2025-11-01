package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.HashSet;

/* renamed from: X.7yi */
/* loaded from: classes5.dex */
public final class C171067yi {
    public C171117yn A00;
    public final C273418w A02;
    public final C273418w A04;
    public final Context A05;
    public final View.OnClickListener A06;
    public final View.OnClickListener A07;
    public final FbUserSession A08;
    public final ThreadKey A09;
    public final C273418w A01 = C273518x.A00(65574);
    public final C273418w A03 = C273518x.A00(68117);

    public C171067yi(Context context, final FbUserSession fbUserSession, final ThreadKey threadKey) {
        this.A05 = context;
        this.A08 = fbUserSession;
        this.A09 = threadKey;
        this.A02 = C273318u.A01(context, 66318);
        this.A04 = C273318u.A01(context, 16689);
        final C4HN c4hn = (C4HN) this.A02.A00.get();
        this.A07 = new View.OnClickListener(fbUserSession, threadKey, c4hn) { // from class: X.7ym
            public final FbUserSession A00;
            public final ThreadKey A01;
            public final C4HN A02;

            {
                C24750yX.A0G(c4hn, 2);
                this.A00 = fbUserSession;
                this.A02 = c4hn;
                this.A01 = threadKey;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int iA05 = C0DX.A05(-158099809);
                this.A02.DGi(this.A00, null, this.A01, FL9.A06, null, null);
                C0DX.A0B(-173395209, iA05);
            }
        };
        this.A06 = new C8r4(this, 1);
    }

    public final C143816no A00() {
        MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(this.A05, 66203);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Drawable drawableA00 = AbstractC210069z9.A00(migColorScheme);
        C2N6.A07(drawableA00, "background");
        C2N6.A07(migColorScheme, "colorScheme");
        String strA05 = ((C40321pS) C273418w.A0D(this.A04)).A05(this.A08, this.A09);
        C2N6.A07(strA05, "text");
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A03;
        C0M4 c0m4 = this.A01.A00;
        String string = ((Resources) c0m4.get()).getString(2132028973);
        C2N6.A07(string, "buttonText");
        return new C143816no(null, null, new C174088Ay(drawableA00, this.A07, this.A06, null, c29v, c29t, migColorScheme, null, null, null, null, null, null, null, null, null, null, string, "", "", "", "", strA05, hashSetA0x, 10008, false), C18N.A1X(C273418w.A09(this.A03), 36315559100426089L) ? "ls://circleicon?icon=bell-cross&iconColor=staticwhite" : "ls://circleicon?icon=bell-cross&iconColor=staticwhite&circleColor=purple", null, AbstractC93744aC.A0k((Resources) c0m4.get(), 2132017937), null);
    }
}

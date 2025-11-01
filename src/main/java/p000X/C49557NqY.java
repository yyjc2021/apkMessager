package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.HashSet;

/* renamed from: X.NqY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49557NqY implements InterfaceC162327iY {
    public static final C29T A03 = C29T.A04;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162327iY
    public /* bridge */ /* synthetic */ InterfaceC161587hM AJ8(C23M c23m, boolean z) throws Resources.NotFoundException {
        Integer num;
        int i;
        View.OnClickListener onClickListener;
        HashSet hashSetA0x;
        String str;
        ColorDrawable colorDrawable;
        MigColorScheme migColorScheme;
        String string;
        C29V c29v;
        int i2;
        int iA0D = AbstractC36436HSr.A0D(c23m, 0);
        if (iA0D == 4) {
            if (!z) {
                num = C0RG.A01;
                i = 2132029133;
            }
            onClickListener = null;
            hashSetA0x = AnonymousClass001.A0x();
            str = "";
            colorDrawable = new ColorDrawable(((MigColorScheme) C273318u.A05(this.A00, 66203)).BHB());
            migColorScheme = (MigColorScheme) C273318u.A05(this.A00, 66203);
            C2N6.A07(migColorScheme, "colorScheme");
            string = AbstractC93744aC.A06(this.A02).getString(i);
            C2N6.A07(string, "text");
            c29v = C29V.A06;
            C29T c29t = A03;
            C2N6.A07(c29t, "textStyle");
            return new C143736ng(new C174088Ay(colorDrawable, onClickListener, onClickListener, onClickListener, c29v, c29t, migColorScheme, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, str, str, str, str, str, string, hashSetA0x, 10010, false), num);
        }
        if (iA0D != 3) {
            if (iA0D != 2) {
                if (iA0D == 1) {
                    return null;
                }
                if (iA0D != 0) {
                    throw C18N.A16();
                }
                num = C0RG.A0C;
                i2 = 2132020711;
                onClickListener = null;
                hashSetA0x = AnonymousClass001.A0x();
                str = "";
                colorDrawable = new ColorDrawable(((MigColorScheme) C273318u.A05(this.A00, 66203)).BHB());
                migColorScheme = (MigColorScheme) C273318u.A05(this.A00, 66203);
                C2N6.A07(migColorScheme, "colorScheme");
                string = AbstractC93744aC.A06(this.A02).getString(i2);
                C2N6.A07(string, "text");
                c29v = C29V.A0B;
                C29T c29t2 = A03;
                C2N6.A07(c29t2, "textStyle");
                return new C143736ng(new C174088Ay(colorDrawable, onClickListener, onClickListener, onClickListener, c29v, c29t2, migColorScheme, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, str, str, str, str, str, string, hashSetA0x, 10010, false), num);
            }
            num = C0RG.A0Y;
        } else if (!z) {
            num = C0RG.A0N;
        }
        i2 = 2132035391;
        onClickListener = null;
        hashSetA0x = AnonymousClass001.A0x();
        str = "";
        colorDrawable = new ColorDrawable(((MigColorScheme) C273318u.A05(this.A00, 66203)).BHB());
        migColorScheme = (MigColorScheme) C273318u.A05(this.A00, 66203);
        C2N6.A07(migColorScheme, "colorScheme");
        string = AbstractC93744aC.A06(this.A02).getString(i2);
        C2N6.A07(string, "text");
        c29v = C29V.A0B;
        C29T c29t22 = A03;
        C2N6.A07(c29t22, "textStyle");
        return new C143736ng(new C174088Ay(colorDrawable, onClickListener, onClickListener, onClickListener, c29v, c29t22, migColorScheme, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, str, str, str, str, str, string, hashSetA0x, 10010, false), num);
        num = C0RG.A0j;
        i = 2132018531;
        onClickListener = null;
        hashSetA0x = AnonymousClass001.A0x();
        str = "";
        colorDrawable = new ColorDrawable(((MigColorScheme) C273318u.A05(this.A00, 66203)).BHB());
        migColorScheme = (MigColorScheme) C273318u.A05(this.A00, 66203);
        C2N6.A07(migColorScheme, "colorScheme");
        string = AbstractC93744aC.A06(this.A02).getString(i);
        C2N6.A07(string, "text");
        c29v = C29V.A06;
        C29T c29t222 = A03;
        C2N6.A07(c29t222, "textStyle");
        return new C143736ng(new C174088Ay(colorDrawable, onClickListener, onClickListener, onClickListener, c29v, c29t222, migColorScheme, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, onClickListener, str, str, str, str, str, string, hashSetA0x, 10010, false), num);
    }
}

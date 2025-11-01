package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bcs */
/* loaded from: classes6.dex */
public final class C24257Bcs extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C29415DsG.A00, AbstractC22355AkG.A1b(c479229a));
        FbUserSession fbUserSession = this.A00;
        String strA08 = AbstractC480029j.A08(c479229a, 2132030462);
        C29V c29v = C29V.A0G;
        C29V c29v2 = C29V.A09;
        MigColorScheme migColorScheme = this.A01;
        return new C22767ArJ(drawable, DFH.A01(this, 65), fbUserSession, c29v, c29v2, EnumC44601xd.A03, C29V.A05, null, EnumC94054aj.A02, migColorScheme, strA08, null, Integer.MIN_VALUE, true);
    }
}

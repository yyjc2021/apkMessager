package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.ArJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22767ArJ extends C1H4 {
    public final int A00;
    public final Drawable A01;
    public final View.OnClickListener A02;
    public final FbUserSession A03;
    public final U9Q A04;
    public final U9Q A05;
    public final U9Q A06;
    public final U9Q A07;
    public final U9Q A08;
    public final EnumC94054aj A09;
    public final MigColorScheme A0A;
    public final CharSequence A0B;
    public final CharSequence A0C;
    public final boolean A0D;
    public static final C29T A0F = C29T.A03;
    public static final U9Q A0E = EnumC45781zm.A0J;

    public C22767ArJ(Drawable drawable, View.OnClickListener onClickListener, FbUserSession fbUserSession, U9Q u9q, U9Q u9q2, U9Q u9q3, U9Q u9q4, U9Q u9q5, EnumC94054aj enumC94054aj, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2, int i, boolean z) {
        C18O.A1N(fbUserSession, 1, migColorScheme);
        this.A03 = fbUserSession;
        this.A0C = charSequence;
        this.A07 = u9q;
        this.A08 = u9q2;
        this.A0A = migColorScheme;
        this.A0B = charSequence2;
        this.A09 = enumC94054aj;
        this.A04 = u9q3;
        this.A05 = u9q4;
        this.A0D = z;
        this.A01 = drawable;
        this.A00 = i;
        this.A06 = u9q5;
        this.A02 = onClickListener;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22768ArK c22768ArK = new C22768ArK(AbstractC22352AkD.A0N(c479229a), new C22769ArL());
        CharSequence charSequence = this.A0B;
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = this.A0C;
        }
        c22768ArK.A2L(charSequence);
        FbUserSession fbUserSession = this.A03;
        C22769ArL c22769ArL = c22768ArK.A01;
        c22769ArL.A05 = fbUserSession;
        BitSet bitSet = c22768ArK.A02;
        bitSet.set(2);
        c22769ArL.A00 = 10;
        bitSet.set(1);
        c22769ArL.A01 = 36;
        bitSet.set(3);
        C29T c29t = A0F;
        c22769ArL.A0F = AbstractC49822Hj.A03(c29t);
        bitSet.set(7);
        c22769ArL.A0G = AbstractC49822Hj.A04(c29t);
        bitSet.set(8);
        c22769ArL.A0H = this.A0C;
        bitSet.set(6);
        c22769ArL.A09 = this.A07;
        bitSet.set(4);
        c22769ArL.A0A = this.A08;
        bitSet.set(5);
        c22769ArL.A0B = A0E;
        c22769ArL.A0E = this.A0A;
        bitSet.set(0);
        c22769ArL.A0D = this.A09;
        c22769ArL.A06 = this.A04;
        c22768ArK.A2M(this.A0D);
        c22769ArL.A07 = this.A05;
        c22769ArL.A03 = this.A01;
        c22769ArL.A02 = this.A00;
        c22769ArL.A08 = this.A06;
        c22769ArL.A04 = this.A02;
        c22769ArL.A0C = EnumC22771ArO.A02;
        AbstractC88894Cm.A05(bitSet, c22768ArK.A03, 9);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c22768ArK.A0D();
        }
        return c22769ArL;
    }
}

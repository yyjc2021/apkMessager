package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6sI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C146276sI extends C1H4 {
    public final InterfaceC36401HRb A00;
    public final int A01;
    public final int A02;
    public final View.OnClickListener A03;
    public final FbUserSession A04;
    public final C1GB A05;
    public final C146206sB A06;
    public final C146186s8 A07;
    public final MigColorScheme A08;
    public final EnumC34121dP A09;
    public final CharSequence A0A;
    public final CharSequence A0B;
    public final Integer A0C;
    public final String A0D;
    public final String A0E;
    public final List A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public C146276sI(View.OnClickListener onClickListener, FbUserSession fbUserSession, C1GB c1gb, C146206sB c146206sB, C146186s8 c146186s8, MigColorScheme migColorScheme, EnumC34121dP enumC34121dP, InterfaceC36401HRb interfaceC36401HRb, CharSequence charSequence, CharSequence charSequence2, Integer num, String str, String str2, List list, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A04 = fbUserSession;
        this.A08 = migColorScheme;
        this.A0I = z;
        this.A0C = num;
        this.A0A = charSequence;
        this.A00 = interfaceC36401HRb;
        this.A0J = z2;
        this.A05 = c1gb;
        this.A07 = c146186s8;
        this.A06 = c146206sB;
        this.A0B = charSequence2;
        this.A03 = onClickListener;
        this.A0E = str;
        this.A02 = i;
        this.A09 = enumC34121dP;
        this.A0F = list;
        this.A01 = i2;
        this.A0G = z3;
        this.A0H = z4;
        this.A0D = str2;
        this.A0K = z5;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C94024ag c94024agA2N;
        C168627uX c168627uX;
        Integer num;
        CharSequence charSequence;
        C24750yX.A0G(c479229a, 0);
        if (!this.A0I || (num = this.A0C) == null || (charSequence = this.A0A) == null) {
            c94024agA2N = null;
        } else {
            C94034ah c94034ahA05 = C94024ag.A05(c479229a.A06);
            c94034ahA05.A2T(this.A08);
            c94034ahA05.A2P(48.0f);
            c94034ahA05.A2R(this.A02);
            c94034ahA05.A2Q(num.intValue());
            c94034ahA05.A2L(charSequence);
            c94034ahA05.A0L();
            c94034ahA05.A2S(new DS0(this, 0));
            c94034ahA05.A0t(EnumC45451zD.A07.A00());
            c94024agA2N = c94034ahA05.A2N();
        }
        if (this.A0J) {
            c168627uX = new C168627uX(this.A03, this.A05, this.A06, this.A07, this.A08, this.A0B, this.A0E, this.A01);
        } else {
            c168627uX = null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(c94024agA2N);
        c2h4.A00(c168627uX);
        AnonymousClass271 anonymousClass271A0g = C2H5.A0g(c41681s6, c2h4, null, null, null, null, null, null, false);
        C93994ad c93994adA05 = C93974ab.A05(c41681s6);
        c93994adA05.A2P(this.A04);
        c93994adA05.A2Q(anonymousClass271A0g);
        int i = this.A02;
        C93974ab c93974ab = c93994adA05.A01;
        c93974ab.A02 = i;
        c93994adA05.A2S(this.A09);
        c93994adA05.A2T(this.A00);
        c93994adA05.A2V(this.A0F);
        c93994adA05.A2R(this.A08);
        c93974ab.A0C = true;
        c93974ab.A00 = this.A01;
        c93994adA05.A2W(this.A0G);
        c93974ab.A0F = this.A0H;
        c93994adA05.A2E(true);
        c93994adA05.A29(this.A0D);
        c93974ab.A0H = this.A0K;
        return c93994adA05.A2N();
    }
}

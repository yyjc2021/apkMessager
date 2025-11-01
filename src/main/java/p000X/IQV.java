package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IQV extends C1H4 {
    public final int A00;
    public final int A01;
    public final long A02;
    public final Drawable A03;
    public final C29X A04;
    public final Integer A05;
    public final Integer A06;
    public final String A07;
    public final String A08;
    public final Function1 A09;
    public final boolean A0A;
    public final boolean A0B;

    public IQV(Drawable drawable, C29X c29x, Integer num, Integer num2, String str, String str2, Function1 function1, long j, boolean z, boolean z2) {
        C24750yX.A0G(str2, 2);
        this.A07 = str;
        this.A08 = str2;
        this.A03 = drawable;
        this.A05 = num;
        this.A0B = z;
        this.A0A = z2;
        this.A02 = j;
        this.A06 = num2;
        this.A04 = c29x;
        this.A01 = -1;
        this.A00 = -1;
        this.A09 = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C38588IRe c38588IRe;
        EnumC25903CJb enumC25903CJb;
        int iIntValue;
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36324604301891312L)) {
            String str = this.A07;
            String str2 = this.A08;
            boolean z = this.A0B;
            long j = this.A02;
            Integer num = this.A06;
            Function1 function1 = this.A09;
            int i = this.A01;
            int i2 = this.A00;
            Uri uri = Uri.parse(str);
            C24750yX.A0C(uri);
            C38284IEt c38284IEt = new C38284IEt();
            c38284IEt.A00 = uri;
            c38284IEt.A01 = null;
            c38284IEt.A02 = "regular";
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C43984Kob c43984KobA00 = function1 == null ? null : C43984Kob.A00(function1, 43);
            if (num == null || (iIntValue = num.intValue()) == -1) {
                enumC25903CJb = EnumC25903CJb.A03;
                IF8 if8 = new IF8(null, null, enumC25903CJb, c38284IEt, str2, null, null, null, c43984KobA00, null, (int) j, i, i2, z, true);
                C38414IKl c38414IKl = new C38414IKl();
                c38414IKl.A00 = if8;
                c38414IKl.A01 = true;
                c38588IRe = c38414IKl;
            } else {
                if (iIntValue == 0) {
                    enumC25903CJb = EnumC25903CJb.A02;
                } else if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        throw C18N.A16();
                    }
                    enumC25903CJb = EnumC25903CJb.A03;
                } else {
                    enumC25903CJb = EnumC25903CJb.A04;
                }
                IF8 if82 = new IF8(null, null, enumC25903CJb, c38284IEt, str2, null, null, null, c43984KobA00, null, (int) j, i, i2, z, true);
                C38414IKl c38414IKl2 = new C38414IKl();
                c38414IKl2.A00 = if82;
                c38414IKl2.A01 = true;
                c38588IRe = c38414IKl2;
            }
        } else {
            String str3 = this.A07;
            String str4 = this.A08;
            Drawable drawable = this.A03;
            Integer num2 = this.A05;
            boolean z2 = this.A0B;
            boolean z3 = this.A0A;
            long j2 = this.A02;
            Integer num3 = this.A06;
            C29X c29x = this.A04;
            int i3 = this.A01;
            int i4 = this.A00;
            Function1 function12 = this.A09;
            C18P.A1I(str3, str4);
            C38588IRe c38588IRe2 = new C38588IRe();
            c38588IRe2.A07 = str3;
            c38588IRe2.A08 = str4;
            c38588IRe2.A03 = drawable;
            c38588IRe2.A05 = num2;
            c38588IRe2.A0B = z2;
            c38588IRe2.A0A = z3;
            c38588IRe2.A02 = j2;
            c38588IRe2.A06 = num3;
            c38588IRe2.A04 = c29x;
            c38588IRe2.A01 = i3;
            c38588IRe2.A00 = i4;
            c38588IRe2.A09 = function12;
            c38588IRe = c38588IRe2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38588IRe;
    }
}

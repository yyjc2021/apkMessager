package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.855, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass855 extends C1H4 {
    public final int A00;
    public final int A01;
    public final FbUserSession A02;
    public final C4ZN A03;
    public final C29X A04;
    public final C168127ti A05;
    public final Integer A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final List A0C;
    public final Function1 A0D;
    public final boolean A0E;

    public AnonymousClass855(FbUserSession fbUserSession, C4ZN c4zn, C29X c29x, C168127ti c168127ti, Integer num, String str, String str2, String str3, String str4, String str5, List list, Function1 function1, int i, int i2, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(str, 2);
        C24750yX.A0G(str2, 3);
        this.A02 = fbUserSession;
        this.A08 = str;
        this.A0A = str2;
        this.A0B = str3;
        this.A04 = c29x;
        this.A07 = str4;
        this.A06 = num;
        this.A03 = c4zn;
        this.A0E = z;
        this.A01 = i;
        this.A00 = i2;
        this.A0C = list;
        this.A05 = c168127ti;
        this.A0D = function1;
        this.A09 = str5;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A02;
        String str = this.A08;
        int i = this.A01;
        List list = this.A0C;
        C168127ti c168127ti = this.A05;
        CallerContext callerContext = C85I.A0I;
        String str2 = this.A0A;
        String str3 = this.A0B;
        C29X c29x = this.A04;
        String str4 = this.A07;
        Integer num = this.A06;
        C4ZN c4zn = this.A03;
        boolean z = this.A0E;
        int i2 = this.A00;
        Function1 function1 = this.A0D;
        return new C85J(fbUserSession, new C85I(c4zn, c29x, null, null, new AnonymousClass853(), num, str2, str3, str4, this.A09, null, null, function1, null, i, i2, z, false), c168127ti, str, list);
    }
}

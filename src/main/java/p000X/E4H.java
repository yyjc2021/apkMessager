package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes6.dex */
public final class E4H extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1585$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E4H(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        super(2);
        this.f1585$t = i;
        this.A05 = obj;
        this.A02 = obj2;
        this.A04 = obj3;
        this.A03 = obj4;
        this.A01 = obj5;
        this.A00 = obj6;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002c  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean zA1b;
        FbUserSession fbUserSession;
        int i;
        MigColorScheme migColorScheme;
        Function3 function3;
        Function1 function1;
        Function2 function2;
        Function2 function22;
        Function1 function12;
        C44791xx c44791xx;
        int i2 = this.f1585$t;
        C0BU c0bu = (C0BU) obj2;
        boolean zA0Q = C24750yX.A0Q(0, obj, c0bu);
        C65012wz c65012wz = (C65012wz) c0bu.A01;
        C22614AoY c22614AoY = c65012wz.A00;
        if (i2 == 0) {
            zA1b = AbstractC165607oQ.A1b(c22614AoY.A08);
            C24821Bly c24821Bly = (C24821Bly) this.A05;
            fbUserSession = c24821Bly.A01;
            i = c0bu.A00;
            migColorScheme = c24821Bly.A07;
            function3 = (Function3) this.A02;
            function1 = (Function1) this.A04;
            function2 = (Function2) this.A03;
            function22 = (Function2) this.A01;
            function12 = (Function1) this.A00;
            c44791xx = null;
        } else if (c22614AoY.A01 != C1CQ.CAN_REQUEST || c22614AoY.A02 == C1CQ.OUTGOING_REQUEST) {
            zA1b = false;
            C24834BmB c24834BmB = (C24834BmB) this.A05;
            fbUserSession = c24834BmB.A01;
            i = c0bu.A00;
            migColorScheme = c24834BmB.A08;
            c44791xx = c24834BmB.A05;
            function3 = (Function3) this.A00;
            function1 = (Function1) this.A02;
            function2 = (Function2) this.A01;
            function22 = (Function2) this.A04;
            function12 = (Function1) this.A03;
        } else {
            zA1b = true;
            if (c22614AoY.A08.isEmpty()) {
            }
            C24834BmB c24834BmB2 = (C24834BmB) this.A05;
            fbUserSession = c24834BmB2.A01;
            i = c0bu.A00;
            migColorScheme = c24834BmB2.A08;
            c44791xx = c24834BmB2.A05;
            function3 = (Function3) this.A00;
            function1 = (Function1) this.A02;
            function2 = (Function2) this.A01;
            function22 = (Function2) this.A04;
            function12 = (Function1) this.A03;
        }
        return new Bs9(fbUserSession, c65012wz, c44791xx, migColorScheme, function1, function12, function2, function22, function3, i, zA1b, zA0Q, false);
    }
}

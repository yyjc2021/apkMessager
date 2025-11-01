package p000X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Keo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43402Keo extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2557$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final String A06;
    public final String A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43402Keo(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, String str, String str2, int i) {
        super(0);
        this.f2557$t = i;
        this.A02 = obj;
        this.A03 = obj2;
        this.A06 = str;
        this.A07 = str2;
        this.A05 = obj3;
        this.A01 = obj4;
        this.A04 = obj5;
        this.A00 = obj6;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        if (this.f2557$t != 0) {
            KP3 kp3 = (KP3) this.A05;
            KKK kkk = kp3.A00;
            String str = this.A07;
            C41781JnR c41781JnR = (C41781JnR) this.A01;
            EnumC39955Ixc enumC39955Ixc = c41781JnR.A07;
            Function0 function0 = (Function0) this.A00;
            Function1 function1 = (Function1) this.A02;
            Function1 function12 = (Function1) this.A03;
            C18P.A1K(function1, function12);
            C42777KKy c42777KKy = new C42777KKy();
            c42777KKy.A01 = str;
            c42777KKy.A00 = enumC39955Ixc;
            c42777KKy.A02 = function0;
            c42777KKy.A03 = function1;
            c42777KKy.A04 = function12;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            kkk.A03(c42777KKy, C43987Koe.A00(c41781JnR, this.A04, 35));
            C06E c06e = kp3.A03;
            String str2 = this.A06;
            C40323J9s c40323J9s = new C40323J9s();
            c40323J9s.A02 = str;
            c40323J9s.A00 = c41781JnR;
            c40323J9s.A01 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c06e.addLast(c40323J9s);
        } else {
            FragmentActivity fragmentActivity = (FragmentActivity) this.A02;
            AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A03;
            C24750yX.A0G(anonymousClass473, 0);
            Integer num = C0RG.A01;
            String str3 = this.A06;
            String str4 = this.A07;
            C24750yX.A0J(num, str3);
            C39667Isv c39667Isv = new C39667Isv(anonymousClass473, C0RG.A00, 16);
            c39667Isv.A00 = anonymousClass473;
            c39667Isv.A01 = num;
            c39667Isv.A02 = str3;
            c39667Isv.A03 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            KOM kom = new KOM(1, this.A05, fragmentActivity, anonymousClass473, this.A04, this.A01, this.A00);
            C24750yX.A0G(fragmentActivity, 0);
            AbstractC41147Jcw.A01(fragmentActivity, fragmentActivity, null, kom, c39667Isv, "DETERMINISTIC_THREAD_IMPLEMENTATION", true);
        }
        return C0Es.A00;
    }
}

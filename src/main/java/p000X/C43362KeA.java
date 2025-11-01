package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.KeA */
/* loaded from: classes8.dex */
public final class C43362KeA extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2540$t;
    public final int A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43362KeA(int i, int i2) {
        super(0);
        this.f2540$t = i2;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Uri uriA04;
        Integer num;
        switch (this.f2540$t) {
            case 0:
                return String.valueOf(this.A00);
            case 1:
                return Integer.valueOf(this.A00);
            case 2:
                C29Y c29y = C29X.A02;
                return AbstractC165637oT.A0P(C61682qx.A00(null, C0RG.A00, 0, AbstractC165617oR.A07(this.A00)), C0RG.A01, 0);
            case 3:
                return AbstractC36437HSs.A0n(this.A00);
            case 4:
                return new KLF(new C54402be(this.A00), KLF.A08, C0RG.A1G, AbstractC36436HSr.A0r("(?<=[\\s*_~'\"(]|^)(`)(\\S(?:.*?\\S)??)(`)(?=[\\s\\w*_~,.;:!?'\")]|$)"), false, true, true, true);
            case 5:
                return new KLF(new C3VW(this.A00, 1), KLF.A08, C0RG.A15, AbstractC36436HSr.A0r(""), true, true, true, true);
            default:
                int i = this.A00;
                if (i == -1) {
                    uriA04 = C0C4.A04(C82V.A00(JJS.A00).A02);
                    num = 270;
                } else {
                    uriA04 = null;
                    num = null;
                }
                C29Y c29y2 = C29X.A02;
                Integer num2 = C0RG.A00;
                return new C38589IRf(new C41760Jn5(uriA04, AbstractC165637oT.A0S(AbstractC22363AkO.A0Q(null, num2, 100.0f, 0), num2, C28u.CENTER), Integer.valueOf(i), num2, num, null));
        }
    }
}

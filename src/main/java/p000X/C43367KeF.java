package p000X;

import android.graphics.drawable.GradientDrawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.KeF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43367KeF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2541$t;
    public final int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43367KeF(int i, int i2, Object obj) {
        super(0);
        this.f2541$t = i2;
        this.A00 = i;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Function1 function1;
        switch (this.f2541$t) {
            case 0:
                ArrayList arrayListA0c = AbstractC12100Xa.A0c(((IRN) this.A01).A04, this.A00);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = arrayListA0c.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof List) {
                        arrayListA0t.add(next);
                    }
                }
                return arrayListA0t;
            case 1:
                IQZ iqz = (IQZ) this.A01;
                long j = IQZ.A0E;
                return ((C40331JAa) iqz.A04.get(this.A00)).A01;
            case 2:
                C29Y c29y = C29X.A02;
                long jA07 = AbstractC165617oR.A07(this.A00);
                Integer num = C0RG.A0j;
                C29X c29xA0a = AbstractC22362AkN.A0a(null, AbstractC165607oQ.A0s(num, 0, jA07), num, 0);
                Float f = ((C42034JuE) this.A01).A0A;
                return C61672qw.A00(c29xA0a, C0RG.A0Y, f != null ? f.floatValue() : 0.5625f, 1);
            case 3:
                function1 = ((C38549IPq) this.A01).A04;
                break;
            case 4:
                GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
                C479229a c479229a = (C479229a) this.A01;
                int i = this.A00;
                gradientDrawableA0c.setShape(0);
                gradientDrawableA0c.setCornerRadius(AbstractC165637oT.A05(c479229a, 16.0d));
                gradientDrawableA0c.setColor(i);
                return gradientDrawableA0c;
            case 5:
                C38491INk c38491INk = (C38491INk) this.A01;
                if (c38491INk.A01.A09) {
                    function1 = c38491INk.A04;
                    break;
                }
                return C0Es.A00;
            case 6:
                function1 = ((IQL) this.A01).A04;
                break;
            case 7:
                return AbstractC10760Rg.A0l("Expected ", ((C43262Kbr) this.A01).A00, " but got ", (char) this.A00);
            default:
                ((C51179Olz) this.A01).A00().unsubscribe((byte) this.A00);
                return C0Es.A00;
        }
        AbstractC22353AkE.A1V(function1, this.A00);
        return C0Es.A00;
    }
}

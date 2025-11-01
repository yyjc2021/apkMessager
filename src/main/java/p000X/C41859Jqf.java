package p000X;

import android.content.Context;
import com.meta.common.appcontext.AppContext;
import java.util.Map;

/* renamed from: X.Jqf */
/* loaded from: classes8.dex */
public final class C41859Jqf {
    public long A00;
    public EnumC39834Ivf A01;
    public final InterfaceC12030Wt A02;
    public final InterfaceC12090Wz A03;
    public final Context A04;
    public final Map A05;
    public final C4D0 A06;

    public C41859Jqf(Context context) {
        this.A04 = context;
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 1, 0);
        this.A02 = c07370AoA00;
        this.A03 = new C07380Ap(null, c07370AoA00);
        EnumC39834Ivf enumC39834Ivf = EnumC39834Ivf.A08;
        this.A01 = enumC39834Ivf;
        this.A00 = -1L;
        this.A05 = C18N.A10();
        this.A06 = AbstractC42831uN.A02(AbstractC42501to.A00);
        C36497HVq.A00(context, this, AbstractC42831uN.A02(C8RU.A01), 19);
        A00(this, enumC39834Ivf);
    }

    public static final void A00(C41859Jqf c41859Jqf, EnumC39834Ivf enumC39834Ivf) {
        synchronized (c41859Jqf) {
            Map map = c41859Jqf.A05;
            Long l = (Long) map.get(enumC39834Ivf);
            long jLongValue = l != null ? l.longValue() : -1L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            IFH ifh = new IFH(enumC39834Ivf, jLongValue, jCurrentTimeMillis);
            c41859Jqf.A01 = enumC39834Ivf;
            AnonymousClass001.A1B(enumC39834Ivf, jCurrentTimeMillis, map);
            C36497HVq.A00(ifh, c41859Jqf, c41859Jqf.A06, 18);
        }
    }

    public C41859Jqf() {
        this(AppContext.A00());
    }
}

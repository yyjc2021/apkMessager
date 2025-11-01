package p000X;

import com.facebook.litho.BaseMountingView;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1st */
/* loaded from: classes2.dex */
public final class C42101st {
    public final C42121sv A00;
    public final C42121sv A01;
    public final InterfaceC75373cw A02;

    public C42101st(InterfaceC75373cw interfaceC75373cw) {
        this.A02 = interfaceC75373cw;
        C42121sv c42121sv = AbstractC42111su.A01;
        this.A00 = new C42121sv(6);
        this.A01 = new C42121sv(6);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void A00(C42101st c42101st, C49482Fz c49482Fz, Function0 function0) {
        BaseMountingView baseMountingView = (BaseMountingView) c42101st.A02;
        AnonymousClass050 anonymousClass050A0g = baseMountingView.A0g();
        if (anonymousClass050A0g == null || !anonymousClass050A0g.A0N) {
            function0.invoke();
            return;
        }
        C2HB c2hbA0e = baseMountingView.A0e();
        C2JQ c2jqA00 = C81873r0.A03.A00(function0, new C61792r9(c49482Fz, 7), c2hbA0e != null ? c2hbA0e.A07 : -1);
        synchronized (c42101st) {
            Object[] objArr = c2jqA00.A03;
            long[] jArr = c2jqA00.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - (((i - length) ^ (-1)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                C2JH c2jh = (C2JH) objArr[(i << 3) + i3];
                                C42121sv c42121sv = c42101st.A00;
                                Object objA04 = c42121sv.A04(c2jh);
                                if (objA04 == null) {
                                    C2JQ c2jq = C2JP.A00;
                                    objA04 = new C2JQ(6);
                                    c42121sv.A0E(c2jh, objA04);
                                }
                                ((C2JQ) objA04).A0C(c49482Fz);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
    }

    public C42101st() {
    }
}

package p000X;

import androidx.compose.p002ui.layout.WindowInsetsRulers;
import com.facebook.profilo.provider.qpl.QplEventsProvider;

/* renamed from: X.JjZ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41557JjZ {
    public static final THB A00;
    public static final C56373S3s A01;
    public static final WindowInsetsRulers[] A02;

    static {
        C56373S3s c56373S3s = new C56373S3s(8);
        A0I a0i = WindowInsetsRulers.A00;
        WindowInsetsRulers windowInsetsRulers = A0I.A05;
        c56373S3s.A06(1, windowInsetsRulers);
        WindowInsetsRulers windowInsetsRulers2 = A0I.A04;
        c56373S3s.A06(2, windowInsetsRulers2);
        WindowInsetsRulers windowInsetsRulers3 = A0I.A00;
        c56373S3s.A06(4, windowInsetsRulers3);
        WindowInsetsRulers windowInsetsRulers4 = A0I.A02;
        c56373S3s.A06(8, windowInsetsRulers4);
        WindowInsetsRulers windowInsetsRulers5 = A0I.A06;
        c56373S3s.A06(16, windowInsetsRulers5);
        WindowInsetsRulers windowInsetsRulers6 = A0I.A03;
        c56373S3s.A06(32, windowInsetsRulers6);
        WindowInsetsRulers windowInsetsRulers7 = A0I.A07;
        c56373S3s.A06(64, windowInsetsRulers7);
        A00 = c56373S3s;
        A02 = new WindowInsetsRulers[]{windowInsetsRulers, windowInsetsRulers2, windowInsetsRulers3, windowInsetsRulers7, windowInsetsRulers5, windowInsetsRulers6, windowInsetsRulers4, A0I.A08, A0I.A01};
        C56373S3s c56373S3s2 = new C56373S3s(7);
        c56373S3s2.A06(1, windowInsetsRulers);
        c56373S3s2.A06(2, windowInsetsRulers2);
        c56373S3s2.A06(4, windowInsetsRulers3);
        c56373S3s2.A06(16, windowInsetsRulers5);
        c56373S3s2.A06(64, windowInsetsRulers7);
        c56373S3s2.A06(32, windowInsetsRulers6);
        c56373S3s2.A06(8, windowInsetsRulers4);
        A01 = c56373S3s2;
    }

    public static final void A00(InterfaceC44635Kzu interfaceC44635Kzu, L0F l0f, int i, int i2, long j) {
        if (j != -1) {
            float f = (int) ((j >>> 48) & QplEventsProvider.ACTION_ID_MASK);
            float f2 = (int) ((j >>> 32) & QplEventsProvider.ACTION_ID_MASK);
            float f3 = i - ((int) ((j >>> 16) & QplEventsProvider.ACTION_ID_MASK));
            float f4 = i2 - ((int) (j & QplEventsProvider.ACTION_ID_MASK));
            l0f.Cjj(interfaceC44635Kzu.Avv(), f);
            l0f.Cjj(interfaceC44635Kzu.BKH(), f2);
            l0f.Cjj(interfaceC44635Kzu.BB5(), f3);
            l0f.Cjj(interfaceC44635Kzu.AcI(), f4);
        }
    }
}

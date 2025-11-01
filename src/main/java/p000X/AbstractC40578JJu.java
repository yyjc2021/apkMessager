package p000X;

import android.graphics.Path;
import java.util.List;

/* renamed from: X.JJu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40578JJu {
    public static final Path A00;
    public static final List A01;
    public static final List A02;
    public static final Path A03;

    static {
        List<JZZ> listA1H = AbstractC16250gj.A1H(new JZZ(0.0f, 42.081f, 0.0f, 42.081f, 2.447f, 34.549f), new JZZ(4.894f, 27.018f, 4.894f, 27.018f, 9.549f, 20.611f), new JZZ(11.877f, 17.407f, 13.04f, 15.806f, 14.423f, 14.423f), new JZZ(15.806f, 13.04f, 17.407f, 11.877f, 20.611f, 9.549f), new JZZ(27.018f, 4.894f, 27.018f, 4.894f, 34.549f, 2.447f), new JZZ(42.081f, 0.0f, 42.081f, 0.0f, 50.0f, 0.0f), new JZZ(57.919f, 0.0f, 57.919f, 0.0f, 65.451f, 2.447f), new JZZ(72.982f, 4.894f, 72.982f, 4.894f, 79.389f, 9.549f), new JZZ(85.796f, 14.204f, 85.796f, 14.204f, 90.451f, 20.611f), new JZZ(95.106f, 27.018f, 95.106f, 27.018f, 97.553f, 34.549f), new JZZ(100.0f, 42.081f, 100.0f, 42.081f, 100.0f, 50.0f), new JZZ(100.0f, 57.919f, 100.0f, 57.919f, 97.553f, 65.451f), new JZZ(95.106f, 72.982f, 95.106f, 72.982f, 90.451f, 79.389f), new JZZ(85.796f, 85.796f, 85.796f, 85.796f, 79.389f, 90.451f), new JZZ(72.982f, 95.106f, 72.982f, 95.106f, 65.451f, 97.553f), new JZZ(57.919f, 100.0f, 57.919f, 100.0f, 50.0f, 100.0f), new JZZ(42.081f, 100.0f, 42.081f, 100.0f, 34.549f, 97.553f), new JZZ(27.018f, 95.106f, 27.018f, 95.106f, 20.611f, 90.451f), new JZZ(14.204f, 85.796f, 14.204f, 85.796f, 9.549f, 79.389f), new JZZ(4.894f, 72.982f, 4.894f, 72.982f, 2.447f, 65.451f), new JZZ(0.0f, 57.919f, 0.0f, 57.919f, 0.0f, 50.0f));
        A01 = listA1H;
        A02 = AbstractC16250gj.A1H(new JZZ(0.0f, 47.4f, 1.6f, 45.1f, 4.0f, 44.0f), new JZZ(12.667f, 40.333f, 21.333f, 36.667f, 30.0f, 33.0f), new JZZ(31.5f, 32.4f, 32.3f, 31.5f, 33.0f, 30.0f), new JZZ(34.833f, 25.667f, 36.667f, 21.333f, 38.5f, 17.0f), new JZZ(40.333f, 12.667f, 42.167f, 8.333f, 44.0f, 4.0f), new JZZ(45.1f, 1.6f, 47.4f, 0.0f, 50.0f, 0.0f), new JZZ(52.6f, 0.0f, 54.9f, 1.6f, 56.0f, 4.0f), new JZZ(60.0f, 12.667f, 64.0f, 21.333f, 68.0f, 30.0f), new JZZ(68.6f, 31.5f, 69.5f, 32.3f, 71.0f, 33.0f), new JZZ(79.333f, 36.667f, 87.667f, 40.333f, 96.0f, 44.0f), new JZZ(98.4f, 45.1f, 100.0f, 47.4f, 100.0f, 50.0f), new JZZ(100.0f, 52.6f, 98.4f, 54.9f, 96.0f, 56.0f), new JZZ(87.667f, 60.0f, 79.333f, 64.0f, 71.0f, 68.0f), new JZZ(69.5f, 68.6f, 68.6f, 69.5f, 68.0f, 71.0f), new JZZ(64.0f, 79.333f, 60.0f, 87.667f, 56.0f, 96.0f), new JZZ(54.9f, 98.4f, 52.6f, 100.0f, 50.0f, 100.0f), new JZZ(47.4f, 100.0f, 45.1f, 98.4f, 44.0f, 96.0f), new JZZ(40.333f, 87.667f, 36.667f, 79.333f, 33.0f, 71.0f), new JZZ(32.4f, 69.5f, 31.5f, 68.7f, 30.0f, 68.0f), new JZZ(21.333f, 64.0f, 12.667f, 60.0f, 4.0f, 56.0f), new JZZ(1.6f, 54.9f, 0.0f, 52.6f, 0.0f, 50.0f));
        Path pathA0W = AbstractC36435HSq.A0W();
        pathA0W.moveTo(0.0f, 50.0f);
        for (JZZ jzz : listA1H) {
            pathA0W.cubicTo(jzz.A00, jzz.A03, jzz.A01, jzz.A04, jzz.A02, jzz.A05);
        }
        pathA0W.close();
        A00 = pathA0W;
        Path pathA0W2 = AbstractC36435HSq.A0W();
        pathA0W2.moveTo(0.0f, 50.0f);
        for (JZZ jzz2 : A02) {
            pathA0W2.cubicTo(jzz2.A00, jzz2.A03, jzz2.A01, jzz2.A04, jzz2.A02, jzz2.A05);
        }
        pathA0W2.close();
        A03 = pathA0W2;
    }
}

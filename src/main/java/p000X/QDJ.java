package p000X;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class QDJ {
    public static final Map A00;
    public static final Map A01;
    public static final Map A02;
    public static final Map A03;

    static {
        HashMap mapA0w = AnonymousClass001.A0w();
        A02 = mapA0w;
        A03 = AnonymousClass001.A0w();
        mapA0w.put("auto", PeZ.A02);
        mapA0w.put("macro", PeZ.A06);
        mapA0w.put("edof", PeZ.A05);
        mapA0w.put("continuous-picture", PeZ.A03);
        mapA0w.put("continuous-video", PeZ.A04);
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            AbstractC50864Ofz.A1W(AnonymousClass001.A13(itA10), A03);
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        A00 = mapA0w2;
        A01 = AnonymousClass001.A0w();
        mapA0w2.put("off", PeY.A03);
        mapA0w2.put("auto", PeY.A02);
        mapA0w2.put("on", PeY.A04);
        mapA0w2.put("torch", PeY.A06);
        Iterator itA102 = AnonymousClass001.A10(mapA0w2);
        while (itA102.hasNext()) {
            AbstractC50864Ofz.A1W(AnonymousClass001.A13(itA102), A01);
        }
    }
}

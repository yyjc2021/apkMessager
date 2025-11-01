package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JIc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40535JIc {
    public static final C40309J9e A00;

    static {
        List listA1H = AbstractC16250gj.A1H(C18N.A17("JPEG", C5LL.A02("https://frescolib.org/static/sample-images/animal_a_l.jpg", null)), C18N.A17("PNG", C5LL.A02("https://frescolib.org/static/sample-images/animal_b.png", null)), C18N.A17("WebP", C5LL.A02("https://www.gstatic.com/webp/gallery/2.webp", null)), C18N.A17("Animated WebP", C5LL.A02("https://www.gstatic.com/webp/animated/1.webp", null)), C18N.A17("GIF", C5LL.A02("https://media2.giphy.com/media/3oge84qhopFbFFkwec/giphy.gif", null)), C18N.A17("non-existing", C5LL.A02("https://frescolib.org/static/sample-images/does_not_exist.jpg", null)));
        C44025KpN c44025KpN = C44025KpN.A00;
        C24750yX.A0G(c44025KpN, 3);
        C40309J9e c40309J9e = new C40309J9e();
        c40309J9e.A00 = "Image Source";
        c40309J9e.A01 = listA1H;
        c40309J9e.A02 = c44025KpN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c40309J9e;
    }
}

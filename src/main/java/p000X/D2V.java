package p000X;

import android.graphics.Color;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class D2V {
    public static final List A00;
    public static final Map A01 = C05A.A0D(C18O.A0y(A00("\u1f47e,\u1f608,\u1f47f,\u1f921,\u1f479,\u1f47a,\u1f49f,\u1f52e,\u1f49c,\u1f4a9,\u1f9f3,\u1f9f8,\u1f4bc,\u1f4e6,\u26b0\ufe0f,\u1f6aa,\u1f440,\u1f441,\u1f347,\u1f346,\u1f360"), Color.rgb(236, 229, 255)), C18O.A0y(A00("\u1f388,\u1f4af,\u1f4a5,\u1f321,\u2604\ufe0f,\u23f0,\u1f3ee,\u1f9f1,\u1f6e2,\u26fd,\u1f9ef,\u1f9f0,\u1f9f2,\u1f48a,\u26f1\ufe0f,\u1f525,\u1f9e8,\u260e\ufe0f,\u1f4cc,\u1f4cd,\u2702\ufe0f,\u1f30b,\u1f9e7,\u1f3b4,\u1f9ee,\u1f6a8,\u1f58d,\u1f4ee,\u1f4d5,\u1f9f6,\u26fa,\u1f6f7,\u1f94c,\u1f3af,\u1f3d3,\u1f94a,\u1f5fc,\u26e9\ufe0f,\u1f3b8,\u1f941,\u1f48b,\u1f498,\u1f49d,\u1f496,\u1f497,\u1f493,\u1f49e,\u1f495,\u1f48c,\u2763\ufe0f,\u1f494,\u2764\ufe0f,\u1f490"), Color.rgb(255, 227, 237)), C18O.A0y(A00("\u1f320,\u1f300,\u2614,\u2744\ufe0f,\u1f4a7,\u1f4a6,\u1f9ca,\u1f30a,\u1f30d,\u1f30e,\u1f30f,\u1f433,\u1f40b,\u1f42c,\u1f41f,\u1f420,\u1f48d,\u1f48e,\u1f499,\u1f976,\u1f98b,\u1f916,\u1f9b4,\u1f9f5,\u1f9ff,\u1f94f,\u1f4d8,\u1f5fd,\u1f4a0,\u1f6b0,\u1f52c,\u1f3ad,\u26f2,\u1f5fa,\u1f5fe,\u1f310"), Color.rgb(235, 244, 255)), C18O.A0y(A00("\u1f600,\u1f601,\u1f602,\u1f923,\u1f603,\u1f604,\u1f605,\u1f606,\u1f609,\u1f60a,\u1f60b,\u1f60e,\u1f60d,\u1f970,\u1f618,\u1f617,\u1f619,\u1f61a,\u263a\ufe0f,\u1f642,\u1f917,\u1f929,\u1f914,\u1f928,\u1f610,\u1f611,\u1f636,\u1f644,\u1f60f,\u1f623,\u1f625,\u1f62e,\u1f910,\u1f62f,\u1f62a,\u1f62b,\u1f634,\u1f60c,\u1f61b,\u1f61c,\u1f61d,\u1f924,\u1f612,\u1f613,\u1f614,\u1f615,\u1f643,\u1f632,\u2639\ufe0f,\u1f641,\u1f616,\u1f975,\u1f61e,\u1f61f,\u1f974,\u1f624,\u1f622,\u1f62d,\u1f626,\u1f627,\u1f973,\u1f628,\u1f629,\u1f92f,\u1f62c,\u1f630,\u1f631,\u1f633,\u1f92a,\u1f635,\u1f621,\u1f97a,\u1f620,\u1f92c,\u1f637,\u1f912,\u1f915,\u1f927,\u1f607,\u1f920,\u1f925,\u1f92b,\u1f92d,\u1f9d0,\u1f913,\u1fae0,\u1f9e1,\u1f49b,\u2b50,\u2728,\u1f341,\u1f342,\u1f3f5,\u1f33b,\u1f33c,\u1f4d9,\u1f9f9\u1f397,\u1f4aa,\u1f448,\u1f449,\u261d\ufe0f,\u1f446,\u1f595,\u1f447,\u270c\ufe0f,\u1f91e,\u1f596,\u1f918,\u1f919,\u1f590,\u270b,\u1f44c,\u1f44d,\u1f44e,\u270a,\u1f44a,\u1f91b,\u1f91c,\u1f91a,\u1f44b,\u1f91f,\u270d\ufe0f,\u1f44f,\u1f450,\u1f64c,\u1f932,\u1f64f,\u1f91d,\u1f31b,\u1f31c,\u2600\ufe0f,\u1f31d,\u1f31e,\u1f31f,\u1f319,\u26a1,\u1f63a,\u1f638,\u1f639,\u1f63b,\u1f63c,\u1f63d,\u1f640,\u1f63f,\u1f63e"), Color.rgb(255, 250, 220)), C18O.A0y(A00("\u1f49a,\u1f331,\u1f332,\u1f333,\u1f334,\u1f335,\u1f33e,\u1f33f,\u2618\ufe0f,\u1f340,\u1f343,\u1f922,\u1f92e,\u1f911,\u1f438,\u1f40a,\u1f422,\u1f98e,\u1f40d,\u1f432,\u1f409,\u1f41b,\u1f99a,\u1f9a0,\u1f996,\u1f99c,\u26f3,\u1f3dd,\u1f6f9,\u1f6c0,\u1f3d4,\u26f0\ufe0f,\u1f5fb,\u1f3d5,\u1f3d6,\u1f3dc,\u1f3de,\u1f3df,\u1f3d8,\u1f3da,\u1f3e0,\u1f3e1,\u1f9e9,\u1f3be,\u1f94e,\u1f4d7,\u1f4da,\u1f9fc,\u1f5bc,\u1f52b,\u1f9ea"), Color.rgb(229, 255, 215)), C18O.A0y(A00("\u1f5a4,\u1f3b1,\u1f577,\u1f4a3,\u1f3ae,\u1f579,\u265f\ufe0f,\u1f5ff,\u1f4d3,\u1f6a5,\u1f6a6,\u1f4de,\u1f4df,\u1f3a9,\u1f393,\u1f5b2,\u1f507,\u1f508,\u1f509,\u1f50a,\u1f3bc,\u1f3b5,\u1f3b6,\u1f399,\u1f4fd,\u1f3ac,\u1f4fa,\u1f4f7,\u1f4f8,\u1f4f9,\u1f4fc,\u1f3a5,\u1f3b9,\u1f463,\u1f54b,\u2712\ufe0f,\u1f58b,\u1f58a,\u1f47d"), Color.rgb(220, 211, 209)));
    public static final Set A02;

    static {
        Set setA00 = A00("\u1f525, \u1f47e, \u1f916, \u1f9e0, \u1f451, \u1f45b, \u1f452, \u1f423, \u1f98b, \u1f419, \u1f422, \u1f9a6, \u1f994, \u1f33f, \u1f47d, \u1f480, \u1f485, \u1f337, \u1f440, \u1f338, \u1f31f, \u1f349, \u1f438, \u1f31a, \u1f950, \u1f95f, \u1f370, \u1f3b1, \u1f3a8, \u1f5ff, \u1f48e, \u1f52e, \u1f380, \u1f388, \u1f48c, \u1f608, \u1f44f, \u1f50c, \u1f9e2, \u1f9b6, \u1f60e, \u1f984, \u1fa91, \u1f441");
        A02 = setA00;
        A00 = AbstractC12100Xa.A0m(setA00);
    }

    public static final Set A00(String str) {
        List listA0w = C18O.A0w(str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0w);
        Iterator it = listA0w.iterator();
        while (it.hasNext()) {
            AbstractC165637oT.A1T(arrayListA1R, it);
        }
        return AbstractC12100Xa.A0x(arrayListA1R);
    }
}

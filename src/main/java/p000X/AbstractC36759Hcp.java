package p000X;

import android.content.Context;
import com.facebook.common.dextricks.StringTreeSet;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Hcp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36759Hcp {
    public static final C03R A00(Context context, C1GB c1gb, C49352Fl c49352Fl, C45111yW c45111yW, AnonymousClass050 anonymousClass050) {
        C20H c20h;
        C24750yX.A0J(anonymousClass050, c1gb);
        C2JG c2jgA00 = C2JB.A00(c49352Fl, C43442KfX.A00);
        c2jgA00.A00();
        C2JG c2jgA002 = C2JB.A00(c49352Fl, C43440KfV.A00);
        JAW jaw = (JAW) C2JB.A00(c49352Fl, C43441KfW.A00).A00();
        C41761sE c41761sE = (C41761sE) C2J4.A00(c49352Fl, new L8D(12, context, anonymousClass050, jaw), new Object[]{anonymousClass050});
        int i = jaw.A00;
        C41681s6 c41681s6 = new C41681s6(context, c41761sE, (C20F) C2J4.A00(c49352Fl, new L8D(13, c2jgA002, jaw, c2jgA00), AnonymousClass001.A1Z(i)), c49352Fl.A06.A04, c45111yW, null, "nested-tree-root");
        C1GB c1gb2 = (C1GB) ((AtomicReference) c2jgA002.A00()).getAndSet(null);
        C2G5 c2g5A00 = jaw.A04;
        if (c1gb2 == null) {
            c1gb2 = c1gb;
        }
        synchronized (jaw) {
            c20h = new C20H(jaw.A05);
        }
        if (c2g5A00 == null || !C82753sd.A05(c1gb2, c2g5A00.A01, true) || !c20h.A04().isEmpty() || !C24750yX.areEqual(c45111yW, c2g5A00.A02.A07)) {
            c2g5A00 = C23g.A00(c1gb2, c41681s6, c2g5A00, null, c20h, "nested-resolve", -1, i);
        }
        return C18N.A17(jaw, c2g5A00);
    }

    public static final void A01(JAW jaw, C49412Fr c49412Fr, Function1 function1) {
        C24750yX.A0G(jaw, 1);
        c49412Fr.A01 = true;
        try {
            c49412Fr.A00 = C0CQ.A02("root-host-reference", StringTreeSet.OFFSET_BASE_ENCODING);
            c49412Fr.A02(new C22476AmG(9, jaw, function1), new Object[]{jaw.A02});
            c49412Fr.A00 = null;
            try {
                c49412Fr.A00 = C0CQ.A02("litho-tree", StringTreeSet.OFFSET_BASE_ENCODING);
                c49412Fr.A03(new C44048Kpk(4, function1, jaw), new Object[]{jaw});
                c49412Fr.A00 = null;
                try {
                    c49412Fr.A00 = C0CQ.A02("final-unmount", StringTreeSet.OFFSET_BASE_ENCODING);
                    c49412Fr.A02(new C22476AmG(10, jaw, function1), new Object[]{C0Es.A00});
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }
}

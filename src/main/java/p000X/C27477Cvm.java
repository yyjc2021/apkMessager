package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.VisualCanvas;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cvm */
/* loaded from: classes6.dex */
public final class C27477Cvm {
    public final /* synthetic */ C23154Ay6 A00;

    public C27477Cvm(C23154Ay6 c23154Ay6) {
        this.A00 = c23154Ay6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.J9l] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.CZ4] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.CZ4] */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.CZ5] */
    /* JADX WARN: Type inference failed for: r15v0, types: [X.CQB] */
    /* JADX WARN: Type inference failed for: r16v0, types: [X.CYz] */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.E70] */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.CK0] */
    /* JADX WARN: Type inference failed for: r20v0, types: [X.JYv] */
    /* JADX WARN: Type inference failed for: r21v0, types: [X.D5S] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r23v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r28v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r32v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r33v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r34v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r35v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r36v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r37v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r38v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r39v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r40v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r41v0, types: [boolean] */
    public void A00(String str, ArrayList arrayList, boolean z) {
        C23154Ay6 c23154Ay6;
        C0WC c0wc;
        Object value;
        VisualCanvas visualCanvas;
        int i;
        Object value2;
        Object value3;
        C40316J9l c40316J9l;
        if (arrayList == null || str == null) {
            c23154Ay6 = this.A00;
            long j = C23154Ay6.A0k;
            c0wc = c23154Ay6.A0V;
            do {
                value = c0wc.getValue();
                visualCanvas = null;
                i = 0;
            } while (!c0wc.AH4(value, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value, null, null, null, null, null, null, null, null, null, null, 0, -1, 115, false, false, false, false, false, false, false, false, false, false)));
            if (arrayList == null) {
                return;
            }
        } else {
            c23154Ay6 = this.A00;
            long j2 = C23154Ay6.A0k;
            c0wc = c23154Ay6.A0V;
            do {
                value3 = c0wc.getValue();
                c40316J9l = new C40316J9l();
                c40316J9l.A00 = str;
                c40316J9l.A01 = arrayList;
                c40316J9l.A02 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                visualCanvas = null;
                i = 0;
            } while (!c0wc.AH4(value3, C22606AoP.A00(null, null, c40316J9l, null, null, null, null, null, null, (C22606AoP) value3, null, null, null, null, null, null, null, null, null, null, 0, -1, 115, false, false, false, false, false, false, false, false, false, false)));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        AbstractC22356AkH.A1T(c23154Ay6.A06, i);
        if (C18N.A1X(C1CO.A08(), 36325665161239239L)) {
            do {
                value2 = c0wc.getValue();
            } while (!c0wc.AH4(value2, C22606AoP.A00(visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, (C22606AoP) value2, visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, visualCanvas, c23154Ay6.A00.getString(2132026694), visualCanvas, visualCanvas, i, -5, StringTreeSet.OFFSET_BASE_ENCODING, i, i, i, i, i, i, i, i, i, i)));
        }
    }
}

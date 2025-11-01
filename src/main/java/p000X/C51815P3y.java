package p000X;

import com.facebook.quicklog.QuickEventImpl;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.P3y, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51815P3y extends AbstractC882549g {
    @Override // p000X.AbstractC882549g
    public /* bridge */ /* synthetic */ Object A02() {
        return new C53440QHl();
    }

    @Override // p000X.C4J1
    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj, Object obj2) {
        C53440QHl c53440QHl = (C53440QHl) obj;
        C53440QHl c53440QHl2 = (C53440QHl) obj2;
        if (c53440QHl != null && c53440QHl2 != null) {
            quickEventImpl.B04().A03("yoga_measure_callbacks", c53440QHl2.A00 - c53440QHl.A00);
            long[] jArr = c53440QHl2.A01;
            int length = jArr.length;
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = Long.toString(jArr[i] - c53440QHl.A01[i]);
            }
            quickEventImpl.B04().A06("yoga_measure_callback_reasons_count", strArr);
        }
        quickEventImpl.B04().A02("yoga_node_count", AbstractC53345QDb.A04);
        quickEventImpl.B04().A02("yoga_node_count_litho", AbstractC53345QDb.A02);
        quickEventImpl.B04().A02("yoga_node_count_react_native_classic", AbstractC53345QDb.A03);
        return C1FJ.A01;
    }

    @Override // p000X.C4J1
    public String B84() {
        return "yoga_stats";
    }

    @Override // p000X.C4J1
    public int B85() {
        return 22;
    }

    @Override // p000X.C4J1
    public Class BEY() {
        return C53440QHl.class;
    }

    @Override // p000X.C4J1
    public boolean BWv(C31081Rc c31081Rc) {
        return c31081Rc.A0A;
    }
}

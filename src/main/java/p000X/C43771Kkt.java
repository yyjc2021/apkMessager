package p000X;

import android.animation.ValueAnimator;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43771Kkt extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2584$t;
    public final float A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43771Kkt(Object obj, float f, int i) {
        super(1);
        this.f2584$t = i;
        this.A00 = f;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f2584$t) {
            case 0:
                C194889Hd c194889Hd = (C194889Hd) obj;
                C24750yX.A0G(c194889Hd, 0);
                Map map = (Map) c194889Hd.A03;
                Object obj2 = this.A01;
                C9HR c9hr = (C9HR) map.get(obj2);
                if (c9hr == null || AbstractC165607oQ.A01(this.A00, c9hr.A00) >= 1.0f) {
                    return c194889Hd;
                }
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    if (!C24750yX.areEqual(entryA13.getKey(), obj2)) {
                        AbstractC93754aD.A1P(linkedHashMapA10, entryA13);
                    }
                }
                ImmutableList immutableList = (ImmutableList) c194889Hd.A04;
                int size = immutableList.size() - linkedHashMapA10.size();
                int i = c194889Hd.A00;
                Map map2 = (Map) c194889Hd.A02;
                C24750yX.A0G(map2, 3);
                return new C194889Hd(immutableList, linkedHashMapA10, map2, i, size);
            case 1:
                C26742Cip c26742Cip = (C26742Cip) obj;
                C24750yX.A0G(c26742Cip, 0);
                BSM bsm = c26742Cip.A00;
                long j = bsm.A00;
                float fA01 = AbstractC36439HSu.A01(j);
                float f = this.A00;
                float f2 = (fA01 - f) / 2.0f;
                IFs iFs = new IFs(AbstractC41820JoD.A00(fA01 / 2.0f, Float.intBitsToFloat(AbstractC36437HSs.A07(j)) / 2.0f), f2);
                C38473IMs c38473IMs = (C38473IMs) this.A01;
                ((List) bsm.A01).add(new C38294IFf(null, new IFo(c38473IMs.A02), iFs, null, f, 4.0f, 0.0f, 3, 0, 0));
                long j2 = bsm.A00;
                long jA00 = AbstractC41820JoD.A00(AbstractC36439HSu.A01(j2) / 2.0f, Float.intBitsToFloat(AbstractC36437HSs.A07(j2)) / 2.0f);
                float f3 = (c38473IMs.A00 * 360.0f) - 90.0f;
                IFr iFr = new IFr();
                iFr.A03 = jA00;
                iFr.A01 = f2;
                iFr.A02 = -90.0f;
                iFr.A00 = f3;
                iFr.A04 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ((List) bsm.A01).add(new C38294IFf(null, new IFo(c38473IMs.A01), iFr, null, f, 4.0f, 0.0f, 3, 1, 0));
                return C0Es.A00;
            default:
                J37 j37 = (J37) obj;
                C24750yX.A0G(j37, 0);
                float f4 = this.A00;
                Float fValueOf = Float.valueOf(f4);
                List listA0t = j37.A00;
                if (listA0t == null) {
                    listA0t = AnonymousClass001.A0t();
                    j37.A00 = listA0t;
                }
                listA0t.add(fValueOf);
                List list = j37.A01;
                Number number = (Number) (list == null ? null : list.get(AnonymousClass001.A05(listA0t)));
                if (fValueOf != null) {
                    ValueAnimator valueAnimator = (ValueAnimator) this.A01;
                    valueAnimator.cancel();
                    float[] fArrA1Y = AbstractC36435HSq.A1Y();
                    AbstractC36436HSr.A1X(fArrA1Y, number != null ? number.floatValue() : 0.0f, f4);
                    valueAnimator.setFloatValues(fArrA1Y);
                    C0ID.A00(valueAnimator);
                }
                return AbstractC51872Rq.A01(AbstractC51872Rq.A04, new String[0]);
        }
    }
}

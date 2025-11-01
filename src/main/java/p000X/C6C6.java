package p000X;

import com.facebook.stickers.model.Sticker;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.6C6 */
/* loaded from: classes4.dex */
public final class C6C6 implements HOV {
    @Override // p000X.HOV
    public /* bridge */ /* synthetic */ Object A4k(Object obj, Object obj2) {
        BTR btr = (BTR) obj;
        C24750yX.A0G(btr, 0);
        List list = (List) btr.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj3 : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C194929Hh c194929Hh = (C194929Hh) obj3;
            long j = c194929Hh.A00;
            String str = c194929Hh.A09;
            C9YZ c9yz = (C9YZ) c194929Hh.A04;
            String str2 = c194929Hh.A08;
            String str3 = c194929Hh.A07;
            String str4 = c194929Hh.A06;
            arrayListA1R.add(new C9HX((Sticker) c194929Hh.A03, (EnumC78663l7) c194929Hh.A01, c9yz, (Long) c194929Hh.A02, str, str2, str3, str4, null, c194929Hh.A05, i, j));
            i = i2;
        }
        return new C186398pv(btr.A01, arrayListA1R);
    }
}

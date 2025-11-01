package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.SHz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56568SHz extends C2S4 {
    @Override // p000X.C2S4
    public AbstractC56261RzD A04(List list) {
        SI1 si1 = new SI1();
        si1.A00 = 0;
        si1.A04 = false;
        si1.A03 = list;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("Empty binding sequence");
        }
        si1.A01 = new C58932TfG(si1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return si1;
    }
}

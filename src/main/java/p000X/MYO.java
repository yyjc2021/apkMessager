package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public abstract class MYO {
    public void A02(C118465hl c118465hl, Integer num, String str) {
        C24750yX.A0I(str, num);
        new C5KJ((C101914pP) this, num, str, C24750yX.A07(c118465hl), null).A02();
    }

    public final void A03(C79V c79v) {
        List listA07 = C24750yX.A07(c79v);
        C101914pP c101914pP = (C101914pP) this;
        if (listA07.isEmpty()) {
            throw AnonymousClass001.A0L("enqueue needs at least one WorkRequest.");
        }
        new C5KJ(c101914pP, C0RG.A01, null, listA07, null).A02();
    }
}

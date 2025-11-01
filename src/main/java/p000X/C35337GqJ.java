package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;

/* renamed from: X.GqJ */
/* loaded from: classes7.dex */
public final class C35337GqJ implements HNY {
    public ImmutableSet A00;

    public C35337GqJ() {
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
        C24750yX.A0C(regularImmutableSet);
        this.A00 = regularImmutableSet;
    }

    @Override // p000X.HNY
    public ImmutableList Bkr(ImmutableList immutableList) {
        ImmutableList.Builder builderA0i = ECI.A0i(immutableList);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        if (!c4ggA0e.hasNext()) {
            return C1C4.A01(builderA0i);
        }
        c4ggA0e.next();
        throw AnonymousClass001.A0R("contactPickerRow");
    }
}

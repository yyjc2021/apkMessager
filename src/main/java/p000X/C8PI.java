package p000X;

import com.facebook.rsys.groupexpansion.gen.GroupExpansionCompletedCallback;
import com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy;
import java.util.ArrayList;

/* renamed from: X.8PI, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8PI extends GroupExpansionProxy {
    public final GroupExpansionProxy A00;

    public C8PI(GroupExpansionProxy groupExpansionProxy) {
        this.A00 = groupExpansionProxy;
    }

    @Override // com.facebook.rsys.groupexpansion.gen.GroupExpansionProxy
    public void expand(String str, String str2, ArrayList arrayList, ArrayList arrayList2, int i, int i2, GroupExpansionCompletedCallback groupExpansionCompletedCallback) {
        C24750yX.A0I(str, str2);
        C18O.A1O(arrayList2, 3, groupExpansionCompletedCallback);
        C78343kV.A03.A07("OrcaGroupExpansionProxy", "Expand call with expansion proxy; expansionType: %d", AnonymousClass001.A1Z(i));
        this.A00.expand(str, str2, arrayList, arrayList2, i, i2, groupExpansionCompletedCallback);
    }
}

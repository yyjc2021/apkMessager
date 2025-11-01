package p000X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: X.GiF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34962GiF implements C4FC {
    public static final C34962GiF A00 = new C34962GiF();

    @Override // p000X.C4FC
    public final C44141wo AKn(final Context context, final int i, final boolean z, boolean z2) {
        return new C44141wo(new LinearLayoutManager(context, i, z) { // from class: com.facebook.messaging.search.litho.listfragment.SearchListItemFragment$linearLayoutInfoFactory$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
            public boolean A1m() {
                return false;
            }
        });
    }
}

package p000X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;

/* renamed from: X.GiE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34961GiE implements C4FC {
    public static final C34961GiE A00 = new C34961GiE();

    @Override // p000X.C4FC
    public final C44141wo AKn(final Context context, final int i, final boolean z, boolean z2) {
        return new C44141wo(new LinearLayoutManager(context, i, z) { // from class: com.facebook.messaging.search.capsection.MessagingSearchCapSectionFragment$linearLayoutInfoFactory$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
            public boolean A1m() {
                return false;
            }
        });
    }
}

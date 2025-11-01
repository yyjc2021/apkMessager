package p000X;

import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.2cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55052cz {
    public static final MontageBucketPreview A00(MontageCard montageCard, String str, List list, int i, int i2, boolean z, boolean z2, boolean z3) {
        MontageUser montageUser = montageCard.A08;
        if (montageUser == null) {
            throw AnonymousClass001.A0O();
        }
        UserKey userKey = montageUser.A01;
        C24750yX.A0C(userKey);
        return new MontageBucketPreview(new MontageBucketKey(montageCard.A03), null, montageCard, userKey, list == null ? null : ImmutableList.copyOf((Collection) list), null, str, null, null, i, i2, z, z2, montageCard.A0P, false, z3);
    }

    public final MontageBucketPreview A01(MontageCard montageCard, String str, int i, boolean z, boolean z2) {
        C24750yX.A0G(montageCard, 0);
        return A00(montageCard, str, null, i, 0, z, z2, !z2);
    }
}

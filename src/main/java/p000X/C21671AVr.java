package p000X;

import com.facebook.user.model.UserKey;
import java.util.Comparator;

/* renamed from: X.AVr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21671AVr implements Comparator {
    public final /* synthetic */ String A00;

    public C21671AVr(String str) {
        this.A00 = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        UserKey userKey = (UserKey) ((BTH) obj).A01;
        String str = userKey != null ? userKey.f3830id : null;
        String str2 = this.A00;
        Boolean boolValueOf = Boolean.valueOf(C24750yX.areEqual(str, str2));
        UserKey userKey2 = (UserKey) ((BTH) obj2).A01;
        return C06B.A00(boolValueOf, Boolean.valueOf(C24750yX.areEqual(userKey2 != null ? userKey2.f3830id : null, str2)));
    }
}

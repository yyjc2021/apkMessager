package p000X;

import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.26b */
/* loaded from: classes2.dex */
public final class C472926b {
    public final C0M4 A00 = new C271818c(16661);

    public C473126d A00(String str) {
        ((C35261ff) this.A00.get()).A01(AbstractC10760Rg.A0Z("ContactCursorsQueryFactory_", str.replace(' ', '_')));
        return (C473126d) AbstractC272018e.A05(16742);
    }

    public C473126d A01(String str, String str2) {
        C473126d c473126dA00 = A00(str);
        c473126dA00.A06 = ImmutableList.m411of((Object) new UserKey(EnumC27841Bf.FACEBOOK, str2));
        c473126dA00.A0H = true;
        return c473126dA00;
    }
}

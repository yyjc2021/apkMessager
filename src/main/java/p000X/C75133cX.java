package p000X;

import com.facebook.presence.model.PresenceItem;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C75133cX extends C0RQ implements Function1 {
    public static final C75133cX A00 = new C75133cX();

    public C75133cX() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        UserKey userKey;
        PresenceItem presenceItem = (PresenceItem) obj;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("{userid:");
        sbA0k.append((presenceItem == null || (userKey = presenceItem.A02) == null) ? null : userKey.f3830id);
        sbA0k.append(", isActive:");
        sbA0k.append(presenceItem.A07);
        return AnonymousClass001.A0f(sbA0k);
    }
}

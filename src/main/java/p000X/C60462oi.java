package p000X;

import android.content.Context;

/* renamed from: X.2oi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60462oi implements InterfaceC76073eS {
    public final C60442og A00;

    public C60462oi(C60442og c60442og) {
        this.A00 = c60442og;
    }

    @Override // p000X.InterfaceC76073eS
    public final /* synthetic */ Object DNX() {
        Context context = this.A00.A00;
        if (context != null) {
            return context;
        }
        throw AnonymousClass001.A0R("Cannot return null from a non-@Nullable @Provides method");
    }
}

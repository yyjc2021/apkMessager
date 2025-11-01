package p000X;

import android.content.Context;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.FeW */
/* loaded from: classes7.dex */
public final class C32906FeW {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    @NeverInline
    public EYC A00(InterfaceC36422HSc interfaceC36422HSc, User user, boolean z) {
        if (z) {
            Preconditions.checkNotNull(null);
            throw C0RU.createAndThrow();
        }
        this.A02.get();
        return new EYC(GJC.A00(EnumC32524FOa.SEARCH_RESULT, interfaceC36422HSc, user, C0RG.A0C));
    }
}

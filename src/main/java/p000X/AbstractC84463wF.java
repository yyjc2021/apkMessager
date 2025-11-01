package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;

/* renamed from: X.3wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC84463wF {
    public static final ImmutableList A00(EnumC84453wE enumC84453wE) {
        C24750yX.A0G(enumC84453wE, 0);
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) (-15569409), (Object) Integer.valueOf(enumC84453wE == EnumC84453wE.A02 ? -12754433 : -16774734));
        C24750yX.A0C(immutableListM412of);
        return immutableListM412of;
    }

    public static final Long A01() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72623756627543518L);
        if (jAxI == 0) {
            return null;
        }
        return Long.valueOf(jAxI);
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import kotlin.jvm.functions.Function0;

/* renamed from: X.71e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1510671e extends C0RQ implements Function0 {
    public static final C1510671e A00 = new C1510671e();

    public C1510671e() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        return false;
    }
}

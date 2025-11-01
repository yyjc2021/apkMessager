package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ALq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21410ALq implements InterfaceC163167k0 {
    public final InterfaceC163117jv A00;
    public final FbUserSession A01;

    @NeverInline
    public C21410ALq(FbUserSession fbUserSession, InterfaceC163117jv interfaceC163117jv) {
        C24750yX.A0G(interfaceC163117jv, 2);
        this.A01 = fbUserSession;
        this.A00 = interfaceC163117jv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        Integer nullableInteger;
        C6FQ c6fqA00;
        C18O.A1M(interfaceC165077nI, 1, c6d4);
        Context contextA0D = C18N.A0D();
        C6DJ c6dj2 = (C6DJ) this.A00.AWM(interfaceC165077nI, i);
        if (c6dj2 != 0) {
            ECS ecs = (ECS) c6dj2;
            if (C18N.A04(ecs) != 0 && c6dj2.AZp(0) == 7 && (nullableInteger = ecs.mResultSet.getNullableInteger(0, 38)) != null && nullableInteger.intValue() == 22 && (c6fqA00 = C133896Qo.A00(c6dj2, interfaceC165077nI, i)) != null) {
                c6fqA00.A0C = C18N.A0t(contextA0D, 2132025884);
                return c6fqA00;
            }
        }
        return null;
    }
}

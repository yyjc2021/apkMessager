package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KE7 implements InterfaceC44307KuS {
    public C45761zk A00;
    public MigColorScheme A01;

    @Override // p000X.InterfaceC44307KuS
    public /* bridge */ /* synthetic */ Drawable BJZ(Context context, FbUserSession fbUserSession, Object obj, int i, int i2, int i3) {
        C83K c83k = (C83K) obj;
        AbstractC93764aE.A13(fbUserSession, context, c83k);
        MigColorScheme migColorScheme = this.A01;
        C45761zk c45761zk = this.A00;
        AbstractC22360AkL.A1O(migColorScheme, c45761zk);
        C37061Hhu c37061Hhu = new C37061Hhu();
        c37061Hhu.A02 = fbUserSession;
        Drawable drawableA00 = C83M.A00(C18N.A0F(context), c45761zk, c83k, migColorScheme);
        if (drawableA00 == null) {
            drawableA00 = C83M.A01(migColorScheme.Aoq(), i);
        }
        c37061Hhu.A01 = drawableA00;
        drawableA00.setBounds(0, 0, i, i);
        float f = i;
        c37061Hhu.A00 = AbstractC53542a4.A00((i2 + i) / f, i3 / f, 180.0f, i);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37061Hhu;
    }
}

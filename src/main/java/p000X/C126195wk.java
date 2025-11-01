package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;

/* renamed from: X.5wk */
/* loaded from: classes4.dex */
public final class C126195wk implements InterfaceC164297lu {
    public long A00;
    public final Context A01;
    public final C0M4 A02;
    public final C0M4 A03 = new C271818c(114698);
    public final C0M4 A04;

    public C126195wk() {
        this.A01 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A04 = new C271918d(32959);
        this.A02 = new C271818c(115531);
        this.A00 = -1L;
    }

    @Override // p000X.InterfaceC164297lu
    public boolean BR9(C186418px c186418px, String str) {
        return NotificationType.A3S.A00(str);
    }

    @Override // p000X.InterfaceC164297lu
    public void CHr(Context context, C186418px c186418px, PushProperty pushProperty, PushInfraMetaData pushInfraMetaData) {
        String strA0r;
        AbstractC38141kx abstractC38141kx = (AbstractC38141kx) c186418px.A01;
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        String strA0r2 = abstractC38141kxA0G == null ? null : AbstractC93754aD.A0r(abstractC38141kxA0G, "device_id");
        AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kx.A0G("params");
        if (abstractC38141kxA0G2 == null || (strA0r = AbstractC93754aD.A0r(abstractC38141kxA0G2, "silent_push_id")) == null || strA0r2 == null) {
            return;
        }
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        String strA03 = ((C30851Pw) this.A03.get()).A03();
        if (strA0r2.isEmpty() || strA03.isEmpty() || strA03.equals(strA0r2)) {
            C41593Jk9 c41593Jk9 = (C41593Jk9) AbstractC272018e.A05(82532);
            long j = this.A00;
            if (j == -1 || SystemClock.elapsedRealtime() - j >= C18N.A0B(C41593Jk9.A00(c41593Jk9), 36594564472703289L)) {
                this.A00 = SystemClock.elapsedRealtime();
                ((C4M7) this.A04.get()).A01(fbUserSessionA0N).A00(new C42336K3p(fbUserSessionA0N, this, strA0r));
            }
        }
    }

    @Override // p000X.InterfaceC164297lu
    public /* synthetic */ boolean CjR() {
        return false;
    }
}

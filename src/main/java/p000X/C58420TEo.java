package p000X;

import android.R;
import android.view.View;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.TEo, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58420TEo {
    public final C58374TCa A01 = (C58374TCa) C272118f.A01(163895);
    public final C0M4 A00 = AbstractC93744aC.A0G();

    @NeverInline
    public C58420TEo() {
    }

    public C57336Sla A00(View view, int i) {
        C58374TCa c58374TCa = this.A01;
        C0NH c0nh = (C0NH) this.A00.get();
        Integer num = C0RG.A0C;
        C57336Sla c57336Sla = new C57336Sla();
        c57336Sla.A01 = MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS;
        c57336Sla.A00 = R.style.Animation.Toast;
        c57336Sla.A0A = new RunnableC59617Ttw(c57336Sla);
        c57336Sla.A02 = new TXy(c57336Sla, 1);
        c57336Sla.A05 = new TY1(c57336Sla, 3);
        c57336Sla.A08 = c58374TCa;
        c57336Sla.A07 = c0nh;
        c57336Sla.A09 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c57336Sla.A04 = view;
        c57336Sla.A01 = i;
        return c57336Sla;
    }
}

package p000X;

import android.content.Context;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.inject.FbInjector;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.4mZ */
/* loaded from: classes4.dex */
public final class C100454mZ implements C4H3 {
    public C4EB A00;
    public final C49Y A01;
    public final C273418w A02 = C273518x.A00(131160);
    public final ArrayList A03;
    public final Context A04;

    public C100454mZ() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = contextA00;
        this.A01 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A03 = new ArrayList();
        ((C29561Jx) C272118f.A01(67657)).A00(this);
    }

    public final void A00(String str, String str2, Object... objArr) {
        C24750yX.A0G(objArr, 2);
        int length = objArr.length;
        Arrays.copyOf(objArr, length);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%d : %s : %s", Long.valueOf(((InterfaceC17960lN) this.A02.A00.get()).now()), str, str2);
        C24750yX.A0C(strLocaleSafe);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
        synchronized (this) {
            ArrayList arrayList = this.A03;
            if (arrayList.size() >= 5000) {
                arrayList.remove(0);
            }
            arrayList.add(StringFormatUtil.formatStrLocaleSafe(strLocaleSafe, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)));
        }
    }

    @Override // p000X.C4H3
    public void AG0() {
        C4EB c4eb = this.A00;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }
}

package p000X;

import android.content.Context;
import android.view.Window;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.HaE */
/* loaded from: classes8.dex */
public final class C36603HaE implements InterfaceC44485KxR {
    public static final C41867Jqn A01 = new C41867Jqn();
    public final Window A00;

    public C36603HaE(Window window) {
        this.A00 = window;
    }

    @Override // p000X.InterfaceC44485KxR
    public C36619HaU BEX(HYP hyp) {
        return null;
    }

    @Override // p000X.InterfaceC44485KxR
    public /* bridge */ /* synthetic */ C36691Hbe D73(C36624HaZ c36624HaZ, Object obj, Map map) {
        Map mapA02;
        Map map2 = (Map) obj;
        if (map2 == null) {
            C41867Jqn c41867Jqn = A01;
            Window window = this.A00;
            Context context = window.getContext();
            C24750yX.A0C(context);
            mapA02 = c41867Jqn.A02(context, AbstractC09630Lu.A00(window.getDecorView()));
        } else {
            mapA02 = map2;
        }
        C42752KJz c42752KJz = new C42752KJz();
        c42752KJz.A00 = mapA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C36691Hbe(c42752KJz, map2);
    }
}

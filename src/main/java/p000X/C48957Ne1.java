package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Ne1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48957Ne1 implements InterfaceC44628Kzm {

    /* renamed from: $t */
    public final int f2867$t;
    public final Object A00;

    @NeverInline
    public C48957Ne1(Object obj, int i) {
        this.f2867$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        MEZ mez;
        LD7 ld7;
        View rootView;
        switch (this.f2867$t) {
            case 0:
                C24750yX.A0G(context, 0);
                Runnable runnable = (Runnable) this.A00;
                C44944LDo c44944LDoA01 = NO5.A01(context);
                if (c44944LDoA01 == null) {
                    throw AnonymousClass001.A0P("Cannot dismiss without an existing bottom sheet.");
                }
                c44944LDoA01.AOr(new MEY(null), runnable);
                return;
            case 1:
                C24750yX.A0G(context, 0);
                String strA0E = ((HTZ) this.A00).A0E();
                mez = new MEZ(null);
                if (strA0E != null) {
                    NP3.A04(context, mez, strA0E, false);
                    return;
                }
                break;
            case 2:
                C24750yX.A0G(context, 0);
                mez = new MEZ((EnumC36980HgU) this.A00);
                break;
            default:
                if (c118825ig == null || (ld7 = (LD7) c118825ig.A02) == null) {
                    return;
                }
                Fragment fragment = ld7.A01;
                View view = fragment.mView;
                if ((view == null || (rootView = view.getRootView()) == null) && (rootView = fragment.mView) == null) {
                    return;
                }
                C93834aM c93834aM = (C93834aM) C273318u.A05(((AbstractC36523HXa) ld7).A00, 67082);
                String strA0i = AbstractC44811L6q.A0i(((C44871L9k) this.A00).A00, 0);
                MigColorScheme migColorScheme = ((AbstractC36523HXa) ld7).A02.A01;
                C24750yX.A0F(strA0i);
                c93834aM.A04(rootView, migColorScheme, strA0i);
                return;
        }
        NP3.A03(context, mez);
    }
}

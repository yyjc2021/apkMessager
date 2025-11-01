package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.litho.BaseMountingView;

/* renamed from: X.2Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C49832Hk implements InterfaceC89214Ea {
    public static final C49832Hk A00 = new C49832Hk();

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        View view = (View) obj;
        C49812Hi c49812Hi = (C49812Hi) obj2;
        C24750yX.A0G(view, 1);
        C24750yX.A0G(c49812Hi, 2);
        int iA00 = c49812Hi.A03 ? ((BaseMountingView) view).A0F : AbstractC42201tE.A00(view);
        C2Hc.A0i.A03(c49812Hi.A00, c49812Hi.A01, view, c49812Hi.A02);
        return Integer.valueOf(iA00);
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C29Z.A00(getClass());
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        C24750yX.A0G((C49812Hi) obj, 0);
        C24750yX.A0G((C49812Hi) obj2, 1);
        return !C24750yX.areEqual(r3.A00, r4.A00);
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        C24750yX.A0G(interfaceC89194Dx, 1);
        DGL(obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        C49812Hi c49812Hi = (C49812Hi) obj2;
        Number number = (Number) obj4;
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(c49812Hi, 2);
        if (number == null) {
            throw AnonymousClass001.A0P("Bind data should not be null");
        }
        C2Hc.A0i.A04(c49812Hi.A00, obj, number.intValue());
    }
}

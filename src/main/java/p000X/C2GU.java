package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.2GU, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2GU {
    public static final InterfaceC89214Ea A00 = new InterfaceC89214Ea() { // from class: X.2GV
        @Override // p000X.InterfaceC89214Ea
        public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj2).intValue();
            C24750yX.A0G(obj, 1);
            if (!(obj instanceof Drawable)) {
                return null;
            }
            Drawable drawable = (Drawable) obj;
            if (!(drawable.getCallback() instanceof View)) {
                return null;
            }
            Drawable.Callback callback = drawable.getCallback();
            if (callback == null) {
                C24750yX.A0K(callback, "null cannot be cast to non-null type android.view.View");
                throw C0RU.createAndThrow();
            }
            C2K8.A00(drawable, (View) callback, iIntValue);
            return null;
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
            ((Number) obj).intValue();
            ((Number) obj2).intValue();
            return true;
        }

        @Override // p000X.C4H0
        public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
            C24750yX.A0G(interfaceC89194Dx, 1);
            DGL(obj, obj2, obj3, obj4);
        }

        @Override // p000X.InterfaceC89214Ea
        public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
            ((Number) obj2).intValue();
        }
    };
}

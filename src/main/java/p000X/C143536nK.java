package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* renamed from: X.6nK */
/* loaded from: classes4.dex */
public final class C143536nK {
    public WeakReference A00;
    public WeakReference A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C52082Sn A05 = new C52082Sn();
    public final InterfaceC118555i8 A06 = new InterfaceC118555i8() { // from class: X.6nL
        @Override // p000X.InterfaceC118555i8
        public final EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
            return this.A00.A04 ? EnumC140496hk.A04 : EnumC140496hk.A02;
        }
    };

    @NeverInline
    public void A00(boolean z) {
        if (!this.A02 || z) {
            RecyclerView recyclerViewA02 = this.A05.A02();
            if (recyclerViewA02 != null) {
                recyclerViewA02.suppressLayout(false);
            }
            this.A04 = false;
            this.A00 = null;
            this.A01 = null;
            this.A03 = false;
            this.A02 = false;
        }
    }
}

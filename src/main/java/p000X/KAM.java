package p000X;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes8.dex */
public final class KAM implements InterfaceC118555i8 {
    public final /* synthetic */ C479229a A00;
    public final /* synthetic */ C36894Hf4 A01;

    public KAM(C479229a c479229a, C36894Hf4 c36894Hf4) {
        this.A00 = c479229a;
        this.A01 = c36894Hf4;
    }

    @Override // p000X.InterfaceC118555i8
    public EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        View viewA04 = this.A00.A06.A04("CanvasPromptInput");
        if (viewA04 == null || !viewA04.hasFocus()) {
            return EnumC140496hk.A02;
        }
        this.A01.A03();
        return EnumC140496hk.A04;
    }
}

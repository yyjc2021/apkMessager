package p000X;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* renamed from: X.Heb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36866Heb implements InterfaceC11810Vv {
    public final /* synthetic */ int A00;
    public final /* synthetic */ BottomSheetBehavior A01;

    public C36866Heb(BottomSheetBehavior bottomSheetBehavior, int i) {
        this.A01 = bottomSheetBehavior;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC11810Vv
    public boolean Cgv(View view) {
        this.A01.A0B(this.A00);
        return true;
    }
}

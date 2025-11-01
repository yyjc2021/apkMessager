package p000X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.Htj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37610Htj extends RecyclerView {
    public final /* synthetic */ C37246Hlg A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37610Htj(Context context, C37246Hlg c37246Hlg) {
        super(context);
        this.A00 = c37246Hlg;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}

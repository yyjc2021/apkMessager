package p000X;

import android.graphics.Rect;
import android.view.View;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes11.dex */
public final class TXv implements View.OnLayoutChangeListener {
    public final List A00;

    public TXv() {
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) AbstractC36435HSq.A0Y());
        C24750yX.A0C(immutableListM411of);
        this.A00 = immutableListM411of;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C24750yX.A0G(view, 0);
        List<Rect> list = this.A00;
        list.get(0).set(0, 0, view.getWidth(), view.getHeight());
        view.setSystemGestureExclusionRects(list);
    }
}

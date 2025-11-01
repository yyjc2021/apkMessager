package p000X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: X.2OD, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2OD {
    public static final ViewOutlineProvider A00() {
        ViewOutlineProvider viewOutlineProvider = ViewOutlineProvider.BOUNDS;
        C24750yX.A0D(viewOutlineProvider);
        return viewOutlineProvider;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.2OE] */
    public static final C2OE A01() {
        return new ViewOutlineProvider() { // from class: X.2OE
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                C24750yX.A0G(view, 0);
                C24750yX.A0G(outline, 1);
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getWidth() / 2);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.4ao] */
    public static final C94104ao A02(final int i) {
        return new ViewOutlineProvider() { // from class: X.4ao
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                C24750yX.A0G(view, 0);
                C24750yX.A0G(outline, 1);
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), i);
            }
        };
    }
}

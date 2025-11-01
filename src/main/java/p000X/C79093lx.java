package p000X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.litho.ComponentHost;
import com.facebook.rendercore.RenderTreeNode;

/* renamed from: X.3lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79093lx extends TouchDelegate {
    public static final Rect A02 = new Rect();
    public C0AF A00;
    public final C0AF A01;

    public C79093lx(ComponentHost componentHost) {
        super(A02, componentHost);
        this.A01 = new C0AF(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    @Override // android.view.TouchDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zContains;
        C24750yX.A0G(motionEvent, 0);
        C0AF c0af = this.A01;
        for (int iA00 = c0af.A00() - 1; -1 < iA00; iA00--) {
            C79103ly c79103ly = (C79103ly) c0af.A05(iA00);
            if (c79103ly != null) {
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                RenderTreeNode renderTreeNode = c79103ly.A02.A01;
                Object obj = renderTreeNode.A08;
                Rect rect = ((obj == null || !(obj instanceof C49902Hr)) ? C49912Hs.A00(obj) : (C49902Hr) obj).A04;
                if (rect != null) {
                    Rect rect2 = renderTreeNode.A03;
                    Rect rect3 = new Rect(rect2.left - rect.left, rect2.top - rect.top, rect2.right + rect.right, rect2.bottom + rect.bottom);
                    View view = c79103ly.A01;
                    int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
                    Rect rect4 = new Rect();
                    rect4.set(rect3);
                    int i = -scaledTouchSlop;
                    rect4.inset(i, i);
                    int action = motionEvent.getAction();
                    boolean z = true;
                    if (action != 0) {
                        if (action == 1 || action == 2) {
                            zContains = c79103ly.A00;
                            if (zContains) {
                                z = rect4.contains(x, y);
                                if (motionEvent.getAction() == 1) {
                                }
                            }
                        } else if (action == 3) {
                            zContains = c79103ly.A00;
                        } else {
                            continue;
                        }
                        c79103ly.A00 = false;
                    } else {
                        zContains = rect3.contains(x, y);
                        c79103ly.A00 = zContains;
                    }
                    if (zContains) {
                        if (z) {
                            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
                        } else {
                            float f = -(scaledTouchSlop * 2);
                            motionEvent.setLocation(f, f);
                        }
                        if (view.dispatchTouchEvent(motionEvent)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }
}

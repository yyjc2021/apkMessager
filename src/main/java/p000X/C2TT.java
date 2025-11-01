package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2TT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2TT extends RecyclerView implements InterfaceC88654Bg {
    public InterfaceC118555i8 A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public List A05;

    public C2TT(Context context) {
        super(context, null, 0);
        this.A02 = true;
        this.A03 = true;
        this.A04 = true;
        this.A01 = true;
        setTag(R.id._name_removed__res_0x7f0b128f, true);
    }

    @Override // p000X.InterfaceC88654Bg
    public void Cmb(C4HW c4hw) {
        C24750yX.A0G(c4hw, 0);
        List arrayList = this.A05;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A05 = arrayList;
        }
        arrayList.add(c4hw);
    }

    @Override // p000X.InterfaceC88654Bg
    public void DH4(C4HW c4hw) {
        C24750yX.A0G(c4hw, 0);
        List list = this.A05;
        if (list != null) {
            list.remove(c4hw);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        List list = this.A05;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C4HW) it.next()).Chv(getChildCount());
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        LinearLayoutManager linearLayoutManager;
        C4K7 c4k7;
        int iA1r;
        int iMax;
        if (!AnonymousClass050.enableKeyboardNavigationForHScroll) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent == null) {
                return false;
            }
            AbstractC882949k abstractC882949k = this.A0K;
            if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null || (c4k7 = this.A0H) == null || !linearLayoutManager.A1n() || keyEvent.getAction() != 1 || linearLayoutManager.A0f() != null) {
                return false;
            }
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                iA1r = linearLayoutManager.A1r() - 1;
                iMax = Math.max(0, iA1r);
            } else {
                if (keyCode != 22) {
                    return false;
                }
                iA1r = linearLayoutManager.A1t() + 1;
                iMax = Math.min(c4k7.getItemCount() - 1, iA1r);
            }
            if (iA1r != iMax) {
                return false;
            }
            A0z(iMax);
        }
        return true;
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (this.A01) {
            return super.getBottomFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getLeftFadingEdgeStrength() {
        if (this.A02) {
            return super.getLeftFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getRightFadingEdgeStrength() {
        if (this.A03) {
            return super.getRightFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (this.A04) {
            return super.getTopFadingEdgeStrength();
        }
        return 0.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        InterfaceC118555i8 interfaceC118555i8 = this.A00;
        if (interfaceC118555i8 == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int iOrdinal = interfaceC118555i8.C9o(motionEvent, this).ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        throw C18N.A16();
    }
}

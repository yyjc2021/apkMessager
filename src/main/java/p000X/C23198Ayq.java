package p000X;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ayq */
/* loaded from: classes6.dex */
public final class C23198Ayq extends C4CK {
    public Integer A00 = null;
    public Integer A01 = null;
    public Integer A03 = null;
    public Integer A02 = null;

    public C23198Ayq() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x001f A[PHI: r9
      0x001f: PHI (r9v1 boolean) = (r9v0 boolean), (r9v3 boolean) binds: [B:89:0x0013, B:91:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C4CK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        boolean z;
        boolean zA1a = AbstractC22361AkM.A1a(rect, view, recyclerView);
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        if (!(abstractC882949k instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null) {
            return;
        }
        int i = 0;
        boolean z2 = false;
        if (linearLayoutManager.A01 == 0) {
            z2 = true;
            z = ((AbstractC882949k) linearLayoutManager).A07.getLayoutDirection() == zA1a;
        }
        boolean z3 = linearLayoutManager.A07 ^ z;
        Integer num = this.A03;
        int iIntValue = (num == null && (num = this.A00) == null) ? 0 : num.intValue();
        Integer num2 = this.A02;
        int iIntValue2 = (num2 == null && (num2 = this.A00) == null) ? 0 : num2.intValue();
        Integer num3 = this.A01;
        int iIntValue3 = (num3 == null && (num3 = this.A00) == null) ? 0 : num3.intValue();
        int iA04 = RecyclerView.A04(view);
        if (iA04 != -1) {
            boolean zA1O = AnonymousClass001.A1O(iA04);
            C4K7 c4k7 = recyclerView.A0H;
            boolean z4 = iA04 == (c4k7 != null ? c4k7.getItemCount() + (-1) : -1);
            if (zA1O) {
                if (z3) {
                    rect.right = z2 ? iIntValue : 0;
                    if (z2) {
                        iIntValue = 0;
                    }
                    rect.bottom = iIntValue;
                } else {
                    rect.left = z2 ? iIntValue : 0;
                    if (z2) {
                        iIntValue = 0;
                    }
                    rect.top = iIntValue;
                }
            }
            if (z4) {
                if (z3) {
                    rect.left = z2 ? iIntValue2 : 0;
                    if (!z2) {
                        i = iIntValue2;
                    }
                    rect.top = i;
                    return;
                }
                rect.right = z2 ? iIntValue2 : 0;
                if (!z2) {
                    i = iIntValue2;
                }
                rect.bottom = i;
            }
            if (z3) {
                rect.left = z2 ? iIntValue3 : 0;
                if (!z2) {
                    i = iIntValue3;
                }
                rect.top = i;
                return;
            }
            rect.right = z2 ? iIntValue3 : 0;
            if (!z2) {
                i = iIntValue3;
            }
            rect.bottom = i;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23198Ayq) {
                C23198Ayq c23198Ayq = (C23198Ayq) obj;
                if (!C24750yX.areEqual(this.A00, c23198Ayq.A00) || !C24750yX.areEqual(this.A01, c23198Ayq.A01) || !C24750yX.areEqual(this.A03, c23198Ayq.A03) || !C24750yX.areEqual(this.A02, c23198Ayq.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AbstractC93734aB.A02(this.A02);
    }
}

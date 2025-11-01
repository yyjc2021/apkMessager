package p000X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.1w1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43701w1 implements C47j {
    public final /* synthetic */ RecyclerView A00;

    public C43701w1(RecyclerView recyclerView) {
        this.A00 = recyclerView;
    }

    public static void A00(C51622Qh c51622Qh, C43701w1 c43701w1) {
        int i = c51622Qh.A00;
        if (i == 1) {
            RecyclerView recyclerView = c43701w1.A00;
            recyclerView.A0K.A1g(recyclerView, c51622Qh.A02, c51622Qh.A01);
            return;
        }
        if (i == 2) {
            RecyclerView recyclerView2 = c43701w1.A00;
            recyclerView2.A0K.A1i(recyclerView2, c51622Qh.A02, c51622Qh.A01);
        } else if (i == 4) {
            c43701w1.A00.A0K.A1U(c51622Qh.A02, c51622Qh.A01);
        } else if (i == 8) {
            RecyclerView recyclerView3 = c43701w1.A00;
            recyclerView3.A0K.A1h(recyclerView3, c51622Qh.A02, c51622Qh.A01);
        }
    }

    @Override // p000X.C47j
    public void BiV(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.A00;
        C1w5 c1w5 = recyclerView.A0E;
        int iA04 = c1w5.A04();
        int i5 = i + i2;
        for (int i6 = 0; i6 < iA04; i6++) {
            View viewA07 = c1w5.A07(i6);
            C44C c44cA08 = RecyclerView.A08(viewA07);
            if (c44cA08 != null && !c44cA08.A09() && (i4 = c44cA08.A04) >= i && i4 < i5) {
                int i7 = c44cA08.A00 | 2;
                c44cA08.A00 = i7;
                if (obj == null) {
                    c44cA08.A00 = 1024 | i7;
                } else if ((1024 & i7) == 0) {
                    if (c44cA08.A0E == null) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        c44cA08.A0E = arrayListA0t;
                        c44cA08.A0F = Collections.unmodifiableList(arrayListA0t);
                    }
                    c44cA08.A0E.add(obj);
                }
                ((C46R) viewA07.getLayoutParams()).A01 = true;
            }
        }
        C43591vq c43591vq = recyclerView.A10;
        ArrayList arrayList = c43591vq.A05;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                recyclerView.A0b = true;
                return;
            }
            C44C c44c = (C44C) arrayList.get(size);
            if (c44c != null && (i3 = c44c.A04) >= i && i3 < i5) {
                c44c.A00 |= 2;
                C43591vq.A03(c43591vq, size);
            }
        }
    }

    @Override // p000X.C47j
    public void Bn5(int i, int i2) {
        RecyclerView recyclerView = this.A00;
        C1w5 c1w5 = recyclerView.A0E;
        int iA04 = c1w5.A04();
        for (int i3 = 0; i3 < iA04; i3++) {
            C44C c44cA08 = RecyclerView.A08(c1w5.A07(i3));
            if (c44cA08 != null && !c44cA08.A09() && c44cA08.A04 >= i) {
                c44cA08.A06(i2, false);
                recyclerView.mState.A0C = true;
            }
        }
        ArrayList arrayList = recyclerView.A10.A05;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            C44C c44c = (C44C) arrayList.get(i4);
            if (c44c != null && c44c.A04 >= i) {
                c44c.A06(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.A0a = true;
    }

    @Override // p000X.C47j
    public void Bn6(int i, int i2) {
        int i3;
        RecyclerView recyclerView = this.A00;
        C1w5 c1w5 = recyclerView.A0E;
        int iA04 = c1w5.A04();
        int i4 = i;
        int i5 = i2;
        int i6 = 1;
        if (i < i2) {
            i6 = -1;
            i5 = i;
            i4 = i2;
        }
        for (int i7 = 0; i7 < iA04; i7++) {
            C44C c44cA08 = RecyclerView.A08(c1w5.A07(i7));
            if (c44cA08 != null && (i3 = c44cA08.A04) >= i5 && i3 <= i4) {
                if (i3 == i) {
                    c44cA08.A06(i2 - i, false);
                } else {
                    c44cA08.A06(i6, false);
                }
                recyclerView.mState.A0C = true;
            }
        }
        C43591vq c43591vq = recyclerView.A10;
        int i8 = 1;
        int i9 = i;
        int i10 = i2;
        if (i < i2) {
            i8 = -1;
            i10 = i;
            i9 = i2;
        }
        ArrayList arrayList = c43591vq.A05;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C44C c44c = (C44C) arrayList.get(i11);
            if (c44c != null && c44c.A04 >= i10 && c44c.A04 <= i9) {
                if (c44c.A04 == i) {
                    c44c.A06(i2 - i, false);
                } else {
                    c44c.A06(i8, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.A0a = true;
    }
}

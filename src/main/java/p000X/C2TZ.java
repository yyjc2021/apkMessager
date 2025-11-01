package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.2TZ, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2TZ {
    public static final C2TT A00(C45251ym c45251ym) {
        C2TT c2tt;
        RecyclerView recyclerView = c45251ym.A04;
        if (!(recyclerView instanceof C2TT) || (c2tt = (C2TT) recyclerView) == null) {
            throw AnonymousClass001.A0P("RecyclerView not found, it should not be removed from SwipeRefreshLayout");
        }
        return c2tt;
    }

    public static final void A01(C4JF c4jf, C4FK c4fk, InterfaceC881248q interfaceC881248q, C45251ym c45251ym, CharSequence charSequence, Integer num, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        C24750yX.A0G(interfaceC881248q, 0);
        C2TT c2ttA00 = A00(c45251ym);
        c2ttA00.setContentDescription(charSequence);
        c2ttA00.A0Y = z;
        c2ttA00.setClipToPadding(z2);
        c45251ym.setClipToPadding(z2);
        c2ttA00.setPaddingRelative(i, i2, i3, i4);
        c2ttA00.setClipChildren(z3);
        c45251ym.setClipChildren(z3);
        c2ttA00.setNestedScrollingEnabled(z4);
        c45251ym.setNestedScrollingEnabled(z4);
        c2ttA00.setScrollBarStyle(i5);
        c2ttA00.setHorizontalFadingEdgeEnabled(z5);
        c2ttA00.setVerticalFadingEdgeEnabled(z6);
        c2ttA00.A02 = z7;
        c2ttA00.A03 = z8;
        c2ttA00.A04 = z9;
        c2ttA00.A01 = z10;
        c2ttA00.setFadingEdgeLength(C2H6.A00(interfaceC881248q.BAl(), Double.doubleToRawLongBits(i6)));
        c2ttA00.setId(i7);
        c2ttA00.setOverScrollMode(i8);
        if (c4jf != null) {
            c2ttA00.A1B(c4jf);
        }
        if (num != null) {
            c45251ym.A0A.setBackgroundColor(num.intValue());
        }
        c45251ym.A09(i9);
        RecyclerView recyclerView = c45251ym.A04;
        c45251ym.A01 = recyclerView.A0J;
        recyclerView.A1D(c4fk);
    }

    public static final void A02(C4JF c4jf, AbstractC36968HgI abstractC36968HgI, C45251ym c45251ym, Integer num) {
        C24750yX.A0G(c45251ym, 0);
        C2TT c2ttA00 = A00(c45251ym);
        c2ttA00.setId(-1);
        if (num != null) {
            c45251ym.A0A.setBackgroundColor(-328966);
        }
        if (c4jf != null) {
            c2ttA00.A1B(c45251ym.A03);
        }
        if (abstractC36968HgI != null) {
            abstractC36968HgI.A04(null);
        }
        c45251ym.A04.A1D(c45251ym.A01);
        c45251ym.A01 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(InterfaceC88834Ce interfaceC88834Ce, AbstractC36968HgI abstractC36968HgI, InterfaceC118555i8 interfaceC118555i8, C873844v c873844v, C45251ym c45251ym, List list, final Function0 function0, boolean z) {
        boolean z2;
        C2TT c2ttA00 = A00(c45251ym);
        c45251ym.setContentDescription(null);
        if (z) {
            z2 = function0 != null;
        }
        c45251ym.setEnabled(z2);
        if (function0 != null) {
            c45251ym.A0C = new C4L9() { // from class: X.2wm
                @Override // p000X.C4L9
                public final void COd() {
                    function0.invoke();
                }
            };
        }
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                c2ttA00.A1J((AbstractC89334Eq) list.get(i));
            }
        }
        if (interfaceC118555i8 != null) {
            c2ttA00.A00 = interfaceC118555i8;
        }
        if (interfaceC88834Ce != null) {
            c2ttA00.A16.add(interfaceC88834Ce);
        }
        if (c2ttA00.A0L == null && abstractC36968HgI != null) {
            abstractC36968HgI.A04(c2ttA00);
        }
        if (c873844v != null) {
            c873844v.A01 = c45251ym;
            C28941DjH c28941DjH = c873844v.A02;
            if (c28941DjH != null) {
                c28941DjH.A00(c45251ym.A04);
            }
            c873844v.A00 = abstractC36968HgI;
        }
        if (c45251ym.A02) {
            c2ttA00.requestLayout();
            c45251ym.A02 = false;
        }
    }

    public static final void A04(InterfaceC88834Ce interfaceC88834Ce, C873844v c873844v, C45251ym c45251ym, List list) {
        C24750yX.A0G(c45251ym, 0);
        C2TT c2ttA00 = A00(c45251ym);
        if (c873844v != null) {
            c873844v.A01 = null;
            C28941DjH c28941DjH = c873844v.A02;
            if (c28941DjH != null) {
                c28941DjH.A00(null);
            }
            c873844v.A00 = null;
        }
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                c2ttA00.A1K((AbstractC89334Eq) list.get(i));
            }
        }
        if (interfaceC88834Ce != null) {
            c2ttA00.A1I(interfaceC88834Ce);
        }
        c2ttA00.A00 = null;
        c45251ym.A0C = null;
    }
}

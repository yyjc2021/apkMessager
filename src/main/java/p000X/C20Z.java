package p000X;

import android.graphics.Rect;
import com.facebook.rendercore.RenderTreeNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;

/* renamed from: X.20Z */
/* loaded from: classes2.dex */
public final class C20Z {
    public C459220a A00;
    public boolean A01;
    public boolean A02;
    public int A03;
    public final C42131sw A05;
    public final InterfaceC88734Bq A06;
    public final AnonymousClass033 A04 = new AnonymousClass033(10);
    public final List A07 = new ArrayList();
    public final Set A08 = new HashSet();

    public C20Z(C42131sw c42131sw, InterfaceC88734Bq interfaceC88734Bq) {
        this.A05 = c42131sw;
        this.A06 = interfaceC88734Bq;
    }

    public static final void A00(C20Z c20z, long j) {
        int iIntValue;
        if (c20z.A02) {
            AnonymousClass033 anonymousClass033 = c20z.A04;
            Number number = (Number) anonymousClass033.A06(j);
            if (number == null || (iIntValue = number.intValue()) == 0) {
                throw AnonymousClass001.A0P("Trying to decrement reference count for an item you don't own.");
            }
            anonymousClass033.A0D(j, Integer.valueOf(iIntValue - 1));
        }
    }

    public static final void A01(C20Z c20z, long j) {
        if (c20z.A02) {
            AnonymousClass033 anonymousClass033 = c20z.A04;
            Number number = (Number) anonymousClass033.A06(j);
            if (number == null) {
                number = 0;
            }
            anonymousClass033.A0D(j, Integer.valueOf(number.intValue() + 1));
        }
    }

    public final void A02() {
        if (this.A01) {
            int i = this.A03 - 1;
            this.A03 = i;
            if (i < 0) {
                throw AnonymousClass001.A0T("notifyVisibleBoundsChangedNestCount should not be decremented below zero!");
            }
            if (i == 0) {
                Set set = this.A08;
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C2Tf.A00(this.A06, it.next());
                }
                set.clear();
            }
        }
    }

    public final void A03() {
        if (this.A01) {
            this.A03++;
        }
    }

    public final void A04(Rect rect) {
        A03();
        List list = this.A07;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            if (obj == null) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                throw C0RU.createAndThrow();
            }
            C459220a c459220a = (C459220a) obj;
            Object obj2 = c459220a.A01;
            if (obj2 instanceof C49F) {
                ((C49F) obj2).CeV(rect, c459220a);
            }
        }
        A02();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A05(RenderTreeNode renderTreeNode, InterfaceC88734Bq interfaceC88734Bq, Object obj) {
        A03();
        List list = this.A07;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = list.get(i);
            if (obj2 == null) {
                C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.rendercore.extensions.ExtensionState<kotlin.Any>");
                throw C0RU.createAndThrow();
            }
            C459220a c459220a = (C459220a) obj2;
            C4BG c4bg = c459220a.A01;
            if (c4bg instanceof InterfaceC875745u) {
                boolean zBc3 = interfaceC88734Bq.Bc3();
                if (zBc3) {
                    C18P.A1D(c4bg, interfaceC88734Bq, "Extension:onBoundsAppliedToItem ");
                }
                ((InterfaceC875745u) c4bg).Bs8(renderTreeNode.A07, c459220a, obj);
                if (zBc3) {
                    interfaceC88734Bq.ART();
                }
            }
        }
        A02();
    }

    @Deprecated(message = "Only used for Litho's integration. Marked for removal.")
    public final void A06(C4BG c4bg) {
        C4BG c4bg2;
        List list = this.A07;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                c4bg2 = null;
                break;
            }
            c4bg2 = ((C459220a) it.next()).A01;
            if (c4bg2 == c4bg) {
                it.remove();
                break;
            }
        }
        if (c4bg2 instanceof C459320b) {
            this.A05.A00 = null;
            this.A00 = null;
        }
        if (c4bg2 == null) {
            throw AnonymousClass001.A0P(new C191228zL(c4bg, 1).toString());
        }
        if (c4bg2 instanceof C459420c) {
            this.A02 = false;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (((C459220a) list.get(i)).A01 instanceof C459420c) {
                    this.A02 = true;
                }
                if (this.A02) {
                    return;
                }
            }
        }
    }
}

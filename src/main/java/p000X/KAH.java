package p000X;

import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.media.attachment.Kaleidoscope;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class KAH implements C4A9 {
    public static final Handler A07 = AnonymousClass001.A09();
    public int A00;
    public int A01;
    public C41681s6 A02;
    public C41872Jqs A03;
    public C37495Hrq A04;
    public AbstractC40134J1y A05;
    public ViewGroup A06;

    public static void A00(KAH kah, List list) {
        if (!AbstractC42311tU.A01()) {
            A07.post(new KUL(kah, list));
            return;
        }
        AbstractC42311tU.A00();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ((ComponentTree) list.get(i)).A0J();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(KAH kah) {
        boolean z;
        synchronized (kah) {
            if (View.MeasureSpec.getMode(kah.A01) != 0) {
                z = View.MeasureSpec.getMode(kah.A00) != 0;
            }
        }
        return z;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.KAH) */
    public static synchronized boolean A02(KAH kah, int i) {
        boolean z;
        synchronized (kah) {
            try {
                C41872Jqs c41872Jqs = kah.A03;
                int iA02 = c41872Jqs.A02();
                z = AbstractC36435HSq.A0F(i + 1, 1, 0) >= iA02 && i <= Math.max(0, (c41872Jqs.A00.A00() + iA02) - 1);
            } finally {
            }
        }
        return z;
    }

    public int A03() {
        return ((C38750IXn) this).A01.size();
    }

    public int A04(int i) {
        AbstractC38751IXo abstractC38751IXo = (AbstractC38751IXo) this;
        return ((LinearLayoutManager) abstractC38751IXo.A02).A01 == 1 ? View.MeasureSpec.makeMeasureSpec(0, 0) : ((KAH) abstractC38751IXo).A00;
    }

    public C1GB A05(C41681s6 c41681s6, int i) {
        C1GB c1gbA01;
        C118825ig c118825ig;
        C38750IXn c38750IXn = (C38750IXn) this;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            AbstractC42032JuC.A06(c38750IXn.A00).ABK("NativeTemplatesBinder.createComponent");
        }
        c38750IXn.hashCode();
        try {
            try {
                L02 l02A15 = AbstractC36435HSq.A15(c38750IXn.A01, i);
                c118825ig = c38750IXn.A00;
                c1gbA01 = C36597Ha8.A01(c41681s6, l02A15, c118825ig);
            } catch (Exception unused) {
                IG4 ig4A05 = C38644ITk.A05(c41681s6);
                ig4A05.A0D();
                c1gbA01 = ig4A05.A01;
                if (zBc3) {
                    c118825ig = c38750IXn.A00;
                }
            }
            if (zBc3) {
                AbstractC42032JuC.A06(c118825ig).ART();
            }
            return c1gbA01;
        } catch (Throwable th) {
            if (zBc3) {
                L00.A00(c38750IXn.A00);
            }
            throw th;
        }
    }

    public void A06(int i, int i2, int i3) {
        long j = AbstractC42311tU.A00;
        boolean zA1N = AnonymousClass001.A1N(i3 & 1);
        boolean z = (i3 & 2) != 0;
        ArrayList arrayListA0u = AnonymousClass001.A0u(A03());
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(A03());
        int i4 = i + i2;
        for (int i5 = i; i5 < i4; i5++) {
            arrayListA0u2.add(A05(this.A02, i5));
        }
        synchronized (this) {
            C41872Jqs c41872Jqs = this.A03;
            int iA02 = c41872Jqs.A02();
            C0AF c0af = c41872Jqs.A00;
            int iA00 = c0af.A00();
            int iA0E = AbstractC36435HSq.A0E(iA02, iA00, i4);
            for (int iMax = Math.max(0, Math.min(i, iA02)); iMax < iA0E; iMax++) {
                ComponentTree componentTree = (ComponentTree) AbstractC07690Bw.A00(c0af, iMax);
                if (componentTree != null && z && (iMax < i || iMax >= i4)) {
                    arrayListA0u.add(componentTree);
                    c0af.A07(iMax);
                } else if (iMax >= i && iMax < i4) {
                    C1GB c1gb = (C1GB) arrayListA0u2.get(iMax - i);
                    if (componentTree == null) {
                        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gb, this.A02);
                        anonymousClass209A01.A01(this instanceof C38750IXn);
                        ComponentTree componentTreeA00 = anonymousClass209A01.A00();
                        componentTreeA00.A0K(AeX(iMax), A04(iMax));
                        c0af.A08(iMax, componentTreeA00);
                    } else if (zA1N) {
                        ComponentTree.A04(c1gb, componentTree, null, null, AeX(iMax), A04(iMax), 1, -1, true);
                    }
                }
            }
        }
        A00(this, arrayListA0u);
    }

    @Override // p000X.C4A9
    public void AO1() {
    }

    @Override // p000X.C4A9
    public int AeX(int i) {
        AbstractC38751IXo abstractC38751IXo = (AbstractC38751IXo) this;
        return ((LinearLayoutManager) abstractC38751IXo.A02).A01 == 1 ? ((KAH) abstractC38751IXo).A01 : View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    @Override // p000X.C4A9
    public boolean BWB() {
        return false;
    }

    @Override // p000X.C4A9
    public boolean BZ4() {
        return false;
    }

    @Override // p000X.C4A9
    public void Bjr(C89744Gn c89744Gn, C44301x5 c44301x5, int i, int i2) {
        if (!(this instanceof C38750IXn)) {
            throw AnonymousClass001.A0P("Recycler must have sizes spec set when using the old binder implementation.");
        }
        c44301x5.A01 = View.MeasureSpec.getSize(i);
        c44301x5.A00 = View.MeasureSpec.getSize(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4A9
    public final void Bka(ViewGroup viewGroup) {
        AbstractC42311tU.A00();
        if (this.A06 != null) {
            AbstractC38751IXo abstractC38751IXo = (AbstractC38751IXo) this;
            C52222Tb c52222Tb = abstractC38751IXo.A01;
            if (c52222Tb != null) {
                c52222Tb.A08();
            }
            abstractC38751IXo.A00.A1K(abstractC38751IXo.A03);
            abstractC38751IXo.A00.A1G(null);
            abstractC38751IXo.A00.A19(null);
            abstractC38751IXo.A00 = null;
        }
        this.A06 = viewGroup;
        AbstractC38751IXo abstractC38751IXo2 = (AbstractC38751IXo) this;
        RecyclerView recyclerView = (RecyclerView) viewGroup;
        abstractC38751IXo2.A00 = recyclerView;
        AbstractC882949k abstractC882949k = recyclerView.A0K;
        AbstractC882949k abstractC882949k2 = abstractC38751IXo2.A02;
        if (abstractC882949k == null) {
            recyclerView.A1G(abstractC882949k2);
        } else if (abstractC882949k != abstractC882949k2) {
            throw AnonymousClass001.A0P("The LayoutManager used in the Binder constructor must be the same one assigned to the RecyclerView associated to that Binder.");
        }
        recyclerView.A19(abstractC38751IXo2.A04);
        recyclerView.A1J(abstractC38751IXo2.A03);
        RecyclerView recyclerView2 = abstractC38751IXo2.A00;
        if (recyclerView2 == null || !(recyclerView2.getParent() instanceof C45251ym)) {
            return;
        }
        ViewParent parent = recyclerView2.getParent();
        if (parent == null) {
            C24750yX.A0K(parent, "null cannot be cast to non-null type com.facebook.litho.widget.SectionsRecyclerView");
            throw C0RU.createAndThrow();
        }
        C45251ym c45251ym = (C45251ym) parent;
        if (c45251ym == null || !(abstractC38751IXo2 instanceof C4IK)) {
            return;
        }
        C52222Tb c52222Tb2 = abstractC38751IXo2.A01;
        if (c52222Tb2 == null) {
            c52222Tb2 = new C52222Tb((C4IK) abstractC38751IXo2);
            abstractC38751IXo2.A01 = c52222Tb2;
        }
        c52222Tb2.A09(c45251ym);
    }

    @Override // p000X.C4A9
    public void D4j(int i, int i2) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING);
        synchronized (this) {
            if (this.A00 == iMakeMeasureSpec2 && this.A01 == iMakeMeasureSpec) {
                return;
            }
            this.A01 = iMakeMeasureSpec;
            this.A00 = iMakeMeasureSpec2;
            A06(0, A03(), 3);
        }
    }

    @Override // p000X.C4A9
    public final void DGg(ViewGroup viewGroup) {
        AbstractC42311tU.A00();
        if (viewGroup == this.A06) {
            AbstractC38751IXo abstractC38751IXo = (AbstractC38751IXo) this;
            C52222Tb c52222Tb = abstractC38751IXo.A01;
            if (c52222Tb != null) {
                c52222Tb.A08();
            }
            abstractC38751IXo.A00.A1K(abstractC38751IXo.A03);
            abstractC38751IXo.A00.A1G(null);
            abstractC38751IXo.A00.A19(null);
            abstractC38751IXo.A00 = null;
            this.A06 = null;
        }
    }
}

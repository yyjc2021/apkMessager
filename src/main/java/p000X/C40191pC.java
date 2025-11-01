package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1pC */
/* loaded from: classes2.dex */
public final class C40191pC {
    public View A00;
    public ViewGroup A01;
    public AnonymousClass448 A02;
    public InterfaceC76673fl A05;
    public ImmutableSet A06;
    public final C40211pE A07;
    public final C40201pD A09 = (C40201pD) AbstractC272018e.A08(null, null, 16687);
    public final C0M4 A0A = new C271818c(16424);
    public final List A08 = new ArrayList();
    public boolean A03 = true;
    public boolean A04 = true;

    public C40191pC(C45U c45u) {
        this.A05 = c45u.BBz();
        C63172tS c63172tS = new C63172tS(this, 1);
        Set setEmptySet = Collections.emptySet();
        C40211pE c40211pE = new C40211pE(Math.min((setEmptySet instanceof Collection ? Math.max(11, setEmptySet.size()) : 11) - 1, Integer.MAX_VALUE) + 1, c63172tS);
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            c40211pE.offer(it.next());
        }
        this.A07 = c40211pE;
    }

    private void A00(AnonymousClass482 anonymousClass482) {
        if (((C1CI) this.A0A.get()).A0A()) {
            return;
        }
        C18960nH.A0P("BannerNotificationController", "%s should interact with this controller only on UiThread", AnonymousClass001.A0X(anonymousClass482));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0054 A[LOOP:0: B:53:0x004e->B:55:0x0054, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(AnonymousClass482 anonymousClass482) {
        Iterator it;
        if (this.A03) {
            View viewBNq = anonymousClass482.BNq(this.A01);
            Class<?> cls = anonymousClass482.getClass();
            ViewGroup viewGroup = this.A01;
            if (viewGroup != null) {
                View viewFindViewById = this.A00;
                if (viewFindViewById != null) {
                    AbstractC79713n7.A00(viewFindViewById, viewBNq);
                    this.A00 = viewBNq;
                    boolean z = this.A04;
                    if (viewBNq != null) {
                        if (z) {
                            int i = this.A07.isEmpty() ? 8 : 0;
                            viewBNq.setVisibility(i);
                        }
                    }
                    it = this.A08.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC89984Hr) it.next()).BrB(viewBNq, cls);
                    }
                } else {
                    if (viewGroup.findViewById(R.id._name_removed__res_0x7f0b0203) != null) {
                        viewFindViewById = this.A01.findViewById(R.id._name_removed__res_0x7f0b0203);
                        if (viewFindViewById == null) {
                            Preconditions.checkNotNull(viewFindViewById);
                            throw C0RU.createAndThrow();
                        }
                        AbstractC79713n7.A00(viewFindViewById, viewBNq);
                    }
                    this.A00 = viewBNq;
                    boolean z2 = this.A04;
                    if (viewBNq != null) {
                    }
                    it = this.A08.iterator();
                    while (it.hasNext()) {
                    }
                }
            }
            this.A09.A00("view", "view", anonymousClass482.AYw());
        }
    }

    public synchronized AnonymousClass482 A02() {
        return (AnonymousClass482) this.A07.A03();
    }

    public void A03() {
        C4GG it = this.A06.iterator();
        while (it.hasNext()) {
            ((AnonymousClass482) it.next()).onPause();
        }
    }

    public void A04() {
        C4GG it = this.A06.iterator();
        while (it.hasNext()) {
            ((AnonymousClass482) it.next()).onResume();
        }
    }

    public synchronized void A05(AnonymousClass482 anonymousClass482) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(null, this.A05, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        A00(anonymousClass482);
        C40211pE c40211pE = this.A07;
        if (c40211pE.A03() == anonymousClass482) {
            c40211pE.remove(anonymousClass482);
            if (c40211pE.isEmpty()) {
                View view = this.A00;
                if (view != null) {
                    view.setVisibility(8);
                }
                Iterator it = this.A08.iterator();
                while (it.hasNext()) {
                    ((InterfaceC89984Hr) it.next()).BrA();
                }
            } else {
                A01((AnonymousClass482) c40211pE.A03());
            }
        } else {
            c40211pE.remove(anonymousClass482);
        }
    }

    public void A06(AnonymousClass448 anonymousClass448, Set set) {
        this.A02 = anonymousClass448;
        ImmutableSet immutableSetA08 = ImmutableSet.A08(set);
        this.A06 = immutableSetA08;
        C4GG it = immutableSetA08.iterator();
        while (it.hasNext()) {
            ((C4LP) ((AnonymousClass482) it.next())).A00 = this;
        }
    }

    public synchronized void A07(boolean z) {
        int i;
        this.A04 = z;
        View view = this.A00;
        if (view != null) {
            if (z) {
                i = 0;
                if (this.A07.isEmpty()) {
                }
                view.setVisibility(i);
            }
            i = 8;
            view.setVisibility(i);
        }
    }

    @NeverInline
    public boolean A08(AnonymousClass482 anonymousClass482) {
        return this.A07.A03() == anonymousClass482;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0045 A[Catch: all -> 0x0062, TryCatch #0 {, blocks: (B:34:0x0001, B:36:0x0009, B:38:0x001b, B:40:0x0023, B:42:0x003b, B:44:0x0041, B:45:0x0045, B:47:0x0049, B:49:0x004f, B:50:0x0052, B:54:0x0058, B:55:0x005f), top: B:61:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean A09(AnonymousClass482 anonymousClass482) {
        A00(anonymousClass482);
        if (this.A03) {
            boolean zContains = this.A06.contains(anonymousClass482);
            Class<?> cls = anonymousClass482.getClass();
            String name = cls.getName();
            if (!zContains) {
                Preconditions.checkState(zContains, "%s must be registered before being shown.", name);
                throw C0RU.createAndThrow();
            }
            C40211pE c40211pE = this.A07;
            if (c40211pE.A03() != null) {
                if (this.A02.AbB(cls) >= this.A02.AbB(((AnonymousClass482) c40211pE.A03()).getClass())) {
                    if (!c40211pE.contains(anonymousClass482)) {
                        c40211pE.add(anonymousClass482);
                    }
                } else if (this.A01 != null) {
                    if (!c40211pE.contains(anonymousClass482)) {
                        c40211pE.add(anonymousClass482);
                    }
                    A01(anonymousClass482);
                    return true;
                }
            }
        }
        return false;
    }
}

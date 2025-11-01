package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.orca.R;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Iterator;
import java.util.Queue;

/* renamed from: X.6Ip */
/* loaded from: classes4.dex */
public abstract class AbstractC131866Ip extends C7Lo {
    public C39149IhP A00;
    public Queue A01;

    @Override // p000X.AbstractC36482HUz
    public void A0H() {
        Queue queue = this.A01;
        Iterator it = queue.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A0s(it).A0H();
        }
        ViewGroup viewGroup = ((AbstractC36482HUz) this).A01;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        } else {
            A0f("pluginContainer", "detachPlugin");
        }
        while (!queue.isEmpty()) {
            AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) queue.poll();
            if (!(abstractC36482HUz instanceof C39149IhP)) {
                if (abstractC36482HUz instanceof C7Lo) {
                    ((C7Lo) abstractC36482HUz).A0i(null);
                }
                addView(abstractC36482HUz);
            }
        }
        ((AbstractC36482HUz) this).A01 = null;
    }

    @Override // p000X.AbstractC36482HUz
    public void A0I() {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A0s(it).A0I();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0L() {
        super.A0L();
        while (true) {
            Queue queue = this.A01;
            if (queue.isEmpty()) {
                return;
            }
            AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) queue.poll();
            if (abstractC36482HUz != null) {
                abstractC36482HUz.A0L();
            }
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0M() {
        super.A0M();
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A0s(it).A0M();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A0s(it).A0Q();
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0S(ViewGroup viewGroup) {
        ((AbstractC36482HUz) this).A01 = viewGroup;
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C24750yX.A0C(childAt);
            if (childAt instanceof C7Lo) {
                ((C7Lo) childAt).A0i(((C7Lo) this).A00);
            } else {
                if (childAt instanceof AbstractC36482HUz) {
                }
            }
            this.A01.add(childAt);
        }
        Queue queue = this.A01;
        Iterator it = queue.iterator();
        while (it.hasNext()) {
            removeView((View) it.next());
        }
        queue.add(this.A00);
        ViewParent parent = getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this);
        }
        viewGroup.addView(this);
        Iterator it2 = queue.iterator();
        while (it2.hasNext()) {
            AbstractC93734aB.A0s(it2).A0S(this);
        }
        ((HV0) this).A03 = R.id._name_removed__res_0x7f0b182a;
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b182a);
        ((HV0) this).A06 = viewFindViewById;
        if (viewFindViewById == null) {
            throw AnonymousClass001.A0L("Invalid inner view resourceId specified.");
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0U(C6I3 c6i3, PlayerOrigin playerOrigin, C6J9 c6j9, C6IC c6ic, L6Q l6q, AnonymousClass899 anonymousClass899) {
        AbstractC36482HUz abstractC36482HUz;
        C24750yX.A0G(playerOrigin, 0);
        C18Q.A0J(1, c6i3, c6j9, c6ic, anonymousClass899);
        super.A0U(c6i3, playerOrigin, c6j9, c6ic, l6q, anonymousClass899);
        Queue queue = this.A01;
        if (!queue.isEmpty()) {
            throw C18N.A0k();
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C24750yX.A0C(childAt);
            if (childAt instanceof C7Lo) {
                C7Lo c7Lo = (C7Lo) childAt;
                c7Lo.A0i(((C7Lo) this).A00);
                queue.add(childAt);
                abstractC36482HUz = c7Lo;
            } else if (childAt instanceof AbstractC36482HUz) {
                queue.add(childAt);
                abstractC36482HUz = (AbstractC36482HUz) childAt;
            }
            abstractC36482HUz.A0U(c6i3, playerOrigin, c6j9, c6ic, l6q, anonymousClass899);
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0Y(C6J9 c6j9) {
        super.A0Y(c6j9);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A0s(it).A0c(c6j9, ((AbstractC36482HUz) this).A07, ((AbstractC36482HUz) this).A08);
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C24750yX.A0G(c6j9, 0);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A0s(it).A0b(c6j9, ((AbstractC36482HUz) this).A07, ((AbstractC36482HUz) this).A08);
        }
    }

    @Override // p000X.AbstractC36482HUz
    public void A0e(C6IC c6ic) {
        super.A0e(c6ic);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            AbstractC93734aB.A0s(it).A0e(c6ic);
        }
    }
}

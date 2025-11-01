package p000X;

import android.animation.Animator;
import java.util.WeakHashMap;

/* renamed from: X.5ZH, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5ZH implements InterfaceC14580dq {
    public final WeakHashMap A00 = new WeakHashMap();
    public final WeakHashMap A01 = new WeakHashMap();

    @Override // p000X.InterfaceC14580dq
    public synchronized void A8Q(Animator animator) {
        C24750yX.A0G(animator, 0);
        this.A00.remove(animator);
        this.A01.remove(animator);
    }

    @Override // p000X.InterfaceC14580dq
    public synchronized void A8R(Animator animator) {
        C24750yX.A0G(animator, 0);
        WeakHashMap weakHashMap = this.A00;
        if (weakHashMap.get(animator) != null) {
            C140776iG c140776iG = (C140776iG) weakHashMap.get(animator);
            weakHashMap.remove(animator);
            this.A01.put(animator, c140776iG);
        }
    }

    @Override // p000X.InterfaceC14580dq
    public synchronized void A8S(Animator animator) {
        C24750yX.A0G(animator, 0);
        WeakHashMap weakHashMap = this.A01;
        if (weakHashMap.get(animator) != null) {
            C140776iG c140776iG = (C140776iG) weakHashMap.get(animator);
            weakHashMap.remove(animator);
            this.A00.put(animator, c140776iG);
        }
    }

    @Override // p000X.InterfaceC14580dq
    public synchronized void A8T(Animator animator, Throwable th) {
        WeakHashMap weakHashMap = this.A00;
        if (weakHashMap.get(animator) == null) {
            this.A01.remove(animator);
            weakHashMap.put(animator, new C140776iG(animator, th));
        }
    }
}

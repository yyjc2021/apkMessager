package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.KEm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42617KEm implements InterfaceC44590KzA {
    public InterfaceC44590KzA A00;
    public List A01;

    public static JOA A00(C42617KEm c42617KEm, JOA joa) {
        ArrayList arrayList = new ArrayList(c42617KEm.A01);
        arrayList.addAll(Arrays.asList(joa.A00));
        return JOA.A00(arrayList);
    }

    @Override // p000X.InterfaceC44590KzA
    public void A6S(C36598Ha9 c36598Ha9, InterfaceC44312KuX interfaceC44312KuX) {
        this.A00.A6S(c36598Ha9, new C42616KEl(c36598Ha9, this, this, interfaceC44312KuX));
    }

    @Override // p000X.InterfaceC44590KzA
    public boolean ASi(C36598Ha9 c36598Ha9, JOA joa) {
        return this.A00.ASi(c36598Ha9, A00(this, joa));
    }

    @Override // p000X.InterfaceC44590KzA
    public Object Asd(C36598Ha9 c36598Ha9) {
        return this.A00.BMc(c36598Ha9, JOA.A00(this.A01));
    }

    @Override // p000X.InterfaceC44590KzA
    public Object BMc(C36598Ha9 c36598Ha9, JOA joa) {
        return this.A00.BMc(c36598Ha9, A00(this, joa));
    }

    @Override // p000X.InterfaceC44590KzA
    public Object D62(C36598Ha9 c36598Ha9, JOA joa, Object obj) {
        return this.A00.D62(c36598Ha9, A00(this, joa), obj);
    }

    @Override // p000X.InterfaceC44590KzA
    public void DJ1(Object obj) {
        this.A00.DJ1(obj);
    }
}

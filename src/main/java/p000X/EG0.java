package p000X;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EG0 extends AnonymousClass794 {
    public final List A00;
    public final Function1 A01;
    public final AtomicReference[] A02;
    public final List A03;
    public final List A04 = new CopyOnWriteArrayList();
    public volatile Object A05;

    public EG0(List list, Function1 function1) {
        this.A03 = list;
        this.A01 = function1;
        int size = list.size();
        AtomicReference[] atomicReferenceArr = new AtomicReference[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            atomicReferenceArr[i2] = new AtomicReference();
        }
        this.A02 = atomicReferenceArr;
        this.A00 = AnonymousClass001.A0t();
        for (Object obj : this.A03) {
            int i3 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            if (obj instanceof C30271EFz) {
                this.A00.add(Integer.valueOf(i));
            }
            i = i3;
        }
    }

    @Override // p000X.AnonymousClass794
    public void A08(HOW how) {
        Object obj = this.A05;
        if (obj != null) {
            how.CHP(obj);
        }
    }

    @Override // p000X.AnonymousClass794
    public void A0A() {
        int i = 0;
        for (Object obj : this.A03) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            EG1 eg1 = new EG1(this, i);
            this.A04.add(eg1);
            ((HOU) obj).Aic().A6p(eg1);
            i = i2;
        }
    }

    @Override // p000X.AnonymousClass794
    public void A0B() {
        List list = this.A04;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            ((HOU) this.A03.get(i)).Aic().Cp8((HOW) obj);
            i = i2;
        }
        list.clear();
        this.A05 = null;
        for (AtomicReference atomicReference : this.A02) {
            atomicReference.set(null);
        }
    }
}

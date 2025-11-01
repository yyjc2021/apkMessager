package p000X;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.ComponentsSystrace;
import java.util.List;

@Deprecated
/* renamed from: X.IXn */
/* loaded from: classes8.dex */
public final class C38750IXn extends AbstractC38751IXo implements C4IK, InterfaceC44310KuV {
    public C118825ig A00;
    public List A01;

    @Override // p000X.AnonymousClass461
    public int AUJ() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass461
    public int AUL() {
        return ((LinearLayoutManager) ((AbstractC38751IXo) this).A02).A1r();
    }

    @Override // p000X.AnonymousClass461
    public int AUO() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AnonymousClass461
    public int AUP() {
        return ((LinearLayoutManager) ((AbstractC38751IXo) this).A02).A1t();
    }

    @Override // p000X.C4IK
    public ComponentTree AfO(int i) {
        ComponentTree componentTree;
        synchronized (this) {
            componentTree = (ComponentTree) AbstractC07690Bw.A00(((KAH) this).A03.A00, i);
        }
        return componentTree;
    }

    @Override // p000X.C4IK
    public boolean BbV(int i) {
        return false;
    }

    @Override // p000X.C4IK
    public boolean BcU(int i) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x00a0 A[Catch: all -> 0x00dc, TryCatch #3 {all -> 0x00dc, blocks: (B:145:0x008b, B:147:0x0091, B:150:0x00cd, B:149:0x00a0), top: B:202:0x008b }] */
    @Override // p000X.InterfaceC44310KuV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BkP(List list) {
        ComponentTree componentTree;
        boolean z;
        boolean zBc3 = ComponentsSystrace.A00.Bc3();
        if (zBc3) {
            AbstractC42032JuC.A06(this.A00).ABK("NativeTemplatesBinder.modelUpdates()");
        }
        try {
            List list2 = this.A01;
            this.A01 = list;
            for (int i = 0; i < this.A01.size(); i++) {
                if (i >= list2.size()) {
                    AbstractC42311tU.A00();
                    if (KAH.A01(this)) {
                        synchronized (this) {
                            try {
                                z = true;
                                if (!KAH.A02(this, i)) {
                                    C41872Jqs c41872Jqs = ((KAH) this).A03;
                                    int iA02 = c41872Jqs.A02();
                                    C0AF c0af = c41872Jqs.A00;
                                    if (i != iA02 + c0af.A00()) {
                                        if (i < c41872Jqs.A02()) {
                                            C41872Jqs.A01(c41872Jqs, c41872Jqs.A02(), c0af.A00());
                                        }
                                        z = false;
                                    }
                                }
                            } finally {
                            }
                        }
                        if (z) {
                            C1GB c1gbA05 = A05(((KAH) this).A02, i);
                            synchronized (this) {
                                try {
                                    if (!KAH.A02(this, i)) {
                                        C41872Jqs c41872Jqs2 = ((KAH) this).A03;
                                        if (i == c41872Jqs2.A02() + c41872Jqs2.A00.A00()) {
                                            AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gbA05, ((KAH) this).A02);
                                            anonymousClass209A01.A01(true);
                                            ComponentTree componentTreeA00 = anonymousClass209A01.A00();
                                            componentTreeA00.A0K(AeX(i), A04(i));
                                            C41872Jqs c41872Jqs3 = ((KAH) this).A03;
                                            int iA022 = c41872Jqs3.A02();
                                            C0AF c0af2 = c41872Jqs3.A00;
                                            C41872Jqs.A01(c41872Jqs3, i, (iA022 + c0af2.A00()) - i);
                                            c0af2.A08(i, componentTreeA00);
                                        }
                                    }
                                } finally {
                                }
                            }
                        }
                        C37495Hrq c37495Hrq = ((KAH) this).A04;
                        if (c37495Hrq != null) {
                            ((C4K7) c37495Hrq).A01.A02(i, 1);
                        }
                    } else {
                        continue;
                    }
                } else if (list2.get(i) != this.A01.get(i)) {
                    AbstractC42311tU.A00();
                    if (KAH.A01(this)) {
                        if (KAH.A02(this, i)) {
                            A06(i, 1, 1);
                        }
                        C37495Hrq c37495Hrq2 = ((KAH) this).A04;
                        if (c37495Hrq2 != null) {
                            c37495Hrq2.A08(i);
                        }
                    }
                }
            }
            for (int size = this.A01.size(); size < list2.size(); size++) {
                AbstractC42311tU.A00();
                if (KAH.A01(this)) {
                    synchronized (this) {
                        try {
                            C41872Jqs c41872Jqs4 = ((KAH) this).A03;
                            if (size < c41872Jqs4.A02()) {
                                C41872Jqs.A00(c41872Jqs4, c41872Jqs4.A02(), c41872Jqs4.A00.A00());
                            } else if (KAH.A02(this, size)) {
                                C0AF c0af3 = c41872Jqs4.A00;
                                componentTree = (ComponentTree) AbstractC07690Bw.A00(c0af3, size);
                                int i2 = size + 1;
                                if (i2 < c41872Jqs4.A02() + c0af3.A00()) {
                                    int iMax = Math.max(i2, c41872Jqs4.A02());
                                    C41872Jqs.A00(c41872Jqs4, iMax, (c41872Jqs4.A02() + c0af3.A00()) - iMax);
                                } else {
                                    int iA023 = (c41872Jqs4.A02() + c0af3.A00()) - 1;
                                    for (int i3 = size; i3 <= iA023; i3++) {
                                        c0af3.A07(i3);
                                    }
                                }
                            }
                            componentTree = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (componentTree != null) {
                        componentTree.A0J();
                    }
                    C37495Hrq c37495Hrq3 = ((KAH) this).A04;
                    if (c37495Hrq3 != null) {
                        c37495Hrq3.A09(size);
                    }
                }
            }
        } finally {
            if (zBc3) {
                L00.A00(this.A00);
            }
        }
    }

    @Override // p000X.AnonymousClass461
    public int getItemCount() {
        throw C0RU.createAndThrow();
    }
}

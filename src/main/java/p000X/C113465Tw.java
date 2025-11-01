package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.5Tw */
/* loaded from: classes4.dex */
public final class C113465Tw extends AbstractC56277RzT {
    public long A00;
    public boolean A01;
    public final C06G A02;
    public final UAL A03;
    public final ArrayList A04;
    public final ArrayList A05;

    public C113465Tw(UAL ual) {
        this.A02 = new C06G();
        this.A04 = new ArrayList();
        this.A05 = new ArrayList();
        this.A01 = false;
        this.A00 = -1L;
        this.A03 = ual;
    }

    private void A00(double d, boolean z) {
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            C113475Ty c113475Ty = (C113475Ty) it.next();
            if (z == c113475Ty.A0C()) {
                c113475Ty.A05(d / 1.0E9d);
            }
        }
    }

    public static void A01(C113465Tw c113465Tw) {
        boolean z;
        boolean zIsEmpty = c113465Tw.A02.isEmpty();
        if (zIsEmpty && c113465Tw.A01) {
            c113465Tw.A03.Cok(c113465Tw);
            c113465Tw.A00 = -1L;
            z = false;
        } else {
            if (zIsEmpty || c113465Tw.A01) {
                return;
            }
            c113465Tw.A03.Chx(c113465Tw);
            z = true;
        }
        c113465Tw.A01 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0062 A[Catch: all -> 0x006a, TRY_ENTER, TryCatch #0 {, blocks: (B:39:0x0001, B:43:0x000f, B:45:0x001b, B:47:0x0023, B:49:0x002e, B:51:0x0036, B:53:0x003c, B:56:0x0042, B:57:0x004a, B:62:0x0065, B:63:0x0069, B:58:0x004e, B:61:0x0062, B:42:0x000c), top: B:67:0x0001 }] */
    @Override // p000X.AbstractC56277RzT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A04(long j) {
        ArrayList arrayList;
        double d = this.A00 == -1 ? 0.0d : j - r3;
        this.A00 = j;
        ArrayList arrayList2 = this.A04;
        if (arrayList2.isEmpty()) {
            ArrayList arrayList3 = this.A05;
            if (arrayList3.isEmpty()) {
                this.A01 = false;
                C06G c06g = this.A02;
                for (int iA02 = c06g.A02(-1); iA02 >= 0; iA02 = c06g.A02(iA02)) {
                    C113475Ty c113475Ty = (C113475Ty) c06g.A03(iA02);
                    if (c113475Ty != null) {
                        if (c113475Ty.A0C()) {
                            arrayList = arrayList3;
                            if (!c113475Ty.A06) {
                                arrayList = arrayList2;
                            }
                        }
                        arrayList.add(c113475Ty);
                    } else {
                        Preconditions.checkNotNull(c113475Ty);
                    }
                }
                c06g.removeAll(arrayList3);
                arrayList3.clear();
                A01(this);
                A00(d, true);
                A00(d, false);
                arrayList2.clear();
            } else {
                Preconditions.checkArgument(false);
            }
        }
        throw C0RU.createAndThrow();
    }

    @NeverInline
    public synchronized void A05(C113475Ty c113475Ty) {
        if (c113475Ty.A0B != this) {
            throw AnonymousClass002.A05(c113475Ty, "Invalid Spring ", AnonymousClass001.A0k());
        }
        this.A02.add(c113475Ty);
        A01(this);
    }

    public C113465Tw() {
        this((UAL) C272118f.A01(114689));
    }
}

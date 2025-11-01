package p000X;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.605, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass605 implements InterfaceC56115RwF, InterfaceC55614Rlb, InterfaceC163447kT, InterfaceC165237nb {
    public C127665zt A00;
    public List A01;
    public final Matrix A02;
    public final String A03;
    public final List A04;
    public final Paint A05;
    public final Path A06;
    public final RectF A07;
    public final RectF A08;
    public final C5MC A09;
    public final boolean A0A;

    public AnonymousClass605(C111875Me c111875Me, C5MC c5mc, C5NK c5nk, AbstractC50929OhB abstractC50929OhB) {
        C5N9 c5n9;
        String str = c5nk.A00;
        boolean z = c5nk.A02;
        List list = c5nk.A01;
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            InterfaceC163437kS interfaceC163437kSDF3 = ((InterfaceC161927hu) list.get(i)).DF3(c111875Me, c5mc, abstractC50929OhB);
            if (interfaceC163437kSDF3 != null) {
                arrayList.add(interfaceC163437kSDF3);
            }
        }
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                c5n9 = null;
                break;
            }
            InterfaceC161927hu interfaceC161927hu = (InterfaceC161927hu) list.get(i2);
            if (interfaceC161927hu instanceof C5N9) {
                c5n9 = (C5N9) interfaceC161927hu;
                break;
            }
            i2++;
        }
        this(c5mc, c5n9, abstractC50929OhB, str, arrayList, z);
    }

    public List A00() {
        if (this.A01 == null) {
            this.A01 = AnonymousClass001.A0t();
            int i = 0;
            while (true) {
                List list = this.A04;
                if (i >= list.size()) {
                    break;
                }
                Object obj = list.get(i);
                if (obj instanceof InterfaceC56115RwF) {
                    this.A01.add(obj);
                }
                i++;
            }
        }
        return this.A01;
    }

    @Override // p000X.InterfaceC163447kT
    public void A7t(C50936OhI c50936OhI, Object obj) {
        C127665zt c127665zt = this.A00;
        if (c127665zt != null) {
            c127665zt.A04(c50936OhI, obj);
        }
    }

    @Override // p000X.InterfaceC165237nb
    public void APP(Canvas canvas, Matrix matrix, int i) {
        if (this.A0A) {
            return;
        }
        Matrix matrix2 = this.A02;
        matrix2.set(matrix);
        C127665zt c127665zt = this.A00;
        if (c127665zt != null) {
            matrix2.preConcat(c127665zt.A00());
            i = (int) (((((c127665zt.A02 == null ? 100 : ((Number) r0.A06()).intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        List list = this.A04;
        for (int size = list.size() - 1; size >= 0; size--) {
            Object obj = list.get(size);
            if (obj instanceof InterfaceC165237nb) {
                ((InterfaceC165237nb) obj).APP(canvas, matrix2, i);
            }
        }
    }

    @Override // p000X.InterfaceC165237nb
    public void AcQ(Matrix matrix, RectF rectF, boolean z) {
        Matrix matrix2 = this.A02;
        matrix2.set(matrix);
        C127665zt c127665zt = this.A00;
        if (c127665zt != null) {
            matrix2.preConcat(c127665zt.A00());
        }
        RectF rectF2 = this.A08;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        List list = this.A04;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) list.get(size);
            if (interfaceC163437kS instanceof InterfaceC165237nb) {
                ((InterfaceC165237nb) interfaceC163437kS).AcQ(matrix2, rectF2, z);
                rectF.union(rectF2);
            }
        }
    }

    @Override // p000X.InterfaceC56115RwF
    public Path B4p() {
        Matrix matrix = this.A02;
        matrix.reset();
        C127665zt c127665zt = this.A00;
        if (c127665zt != null) {
            matrix.set(c127665zt.A00());
        }
        Path path = this.A06;
        path.reset();
        if (!this.A0A) {
            List list = this.A04;
            int size = list.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) list.get(size);
                if (interfaceC163437kS instanceof InterfaceC56115RwF) {
                    path.addPath(((InterfaceC56115RwF) interfaceC163437kS).B4p(), matrix);
                }
            }
        }
        return path;
    }

    @Override // p000X.InterfaceC55614Rlb
    public void CdE() {
        this.A09.invalidateSelf();
    }

    @Override // p000X.InterfaceC163447kT
    public void CsI(C127275z8 c127275z8, C127275z8 c127275z82, List list, int i) {
        String str = this.A03;
        if (!c127275z8.A02(str, i) && !"__container".equals(str)) {
            return;
        }
        if (!"__container".equals(str)) {
            C127275z8 c127275z83 = new C127275z8(c127275z82);
            c127275z83.A01.add(str);
            c127275z82 = c127275z83;
            if (c127275z8.A01(str, i)) {
                C127275z8 c127275z84 = new C127275z8(c127275z83);
                c127275z84.A00 = this;
                list.add(c127275z84);
            }
        }
        if (!c127275z8.A03(str, i)) {
            return;
        }
        int iA00 = i + c127275z8.A00(str, i);
        int i2 = 0;
        while (true) {
            List list2 = this.A04;
            if (i2 >= list2.size()) {
                return;
            }
            InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) list2.get(i2);
            if (interfaceC163437kS instanceof InterfaceC163447kT) {
                ((InterfaceC163447kT) interfaceC163437kS).CsI(c127275z8, c127275z82, list, iA00);
            }
            i2++;
        }
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        int size = list.size();
        List list3 = this.A04;
        ArrayList arrayList = new ArrayList(size + list3.size());
        arrayList.addAll(list);
        int size2 = list3.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return;
            }
            InterfaceC163437kS interfaceC163437kS = (InterfaceC163437kS) list3.get(size2);
            interfaceC163437kS.Cxo(arrayList, list3.subList(0, size2));
            arrayList.add(interfaceC163437kS);
        }
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        return this.A03;
    }

    public AnonymousClass605(C5MC c5mc, C5N9 c5n9, AbstractC50929OhB abstractC50929OhB, String str, List list, boolean z) {
        this.A05 = new C127655zs();
        this.A07 = new RectF();
        this.A02 = new Matrix();
        this.A06 = new Path();
        this.A08 = new RectF();
        this.A03 = str;
        this.A09 = c5mc;
        this.A0A = z;
        this.A04 = list;
        if (c5n9 != null) {
            C127665zt c127665zt = new C127665zt(c5n9);
            this.A00 = c127665zt;
            c127665zt.A03(abstractC50929OhB);
            this.A00.A02(this);
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            Object obj = list.get(size);
            if (obj instanceof C60C) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return;
            } else {
                ((C60C) arrayList.get(size2)).A3c(AbstractC93744aC.A0z(list));
            }
        }
    }
}

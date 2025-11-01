package p000X;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes10.dex */
public final class R16 implements InterfaceC56115RwF, C60C {
    public Path A00;
    public Path A01;
    public Path A02;
    public R1K A03;
    public List A04;

    @Override // p000X.C60C
    public void A3c(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            if (objPrevious instanceof InterfaceC56115RwF) {
                this.A04.add(objPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // p000X.InterfaceC56115RwF
    public Path B4p() {
        Path.Op op;
        Matrix matrixA00;
        Matrix matrixA002;
        Path path = this.A01;
        path.reset();
        R1K r1k = this.A03;
        if (!r1k.A01) {
            int iIntValue = r1k.A00.intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                    op = Path.Op.UNION;
                } else if (iIntValue == 2) {
                    op = Path.Op.REVERSE_DIFFERENCE;
                } else if (iIntValue == 3) {
                    op = Path.Op.INTERSECT;
                } else if (iIntValue == 4) {
                    op = Path.Op.XOR;
                }
                Path path2 = this.A02;
                path2.reset();
                Path path3 = this.A00;
                path3.reset();
                List list = this.A04;
                for (int size = list.size() - 1; size >= 1; size--) {
                    InterfaceC56115RwF interfaceC56115RwF = (InterfaceC56115RwF) list.get(size);
                    if (interfaceC56115RwF instanceof AnonymousClass605) {
                        List listA00 = ((AnonymousClass605) interfaceC56115RwF).A00();
                        for (int iA05 = AbstractC22353AkE.A05(listA00, 1); iA05 >= 0; iA05--) {
                            Path pathB4p = ((InterfaceC56115RwF) listA00.get(iA05)).B4p();
                            AnonymousClass605 anonymousClass605 = (AnonymousClass605) interfaceC56115RwF;
                            C127665zt c127665zt = anonymousClass605.A00;
                            if (c127665zt != null) {
                                matrixA002 = c127665zt.A00();
                            } else {
                                matrixA002 = anonymousClass605.A02;
                                matrixA002.reset();
                            }
                            pathB4p.transform(matrixA002);
                            path2.addPath(pathB4p);
                        }
                    } else {
                        path2.addPath(interfaceC56115RwF.B4p());
                    }
                }
                InterfaceC56115RwF interfaceC56115RwF2 = (InterfaceC56115RwF) list.get(0);
                if (interfaceC56115RwF2 instanceof AnonymousClass605) {
                    AnonymousClass605 anonymousClass6052 = (AnonymousClass605) interfaceC56115RwF2;
                    List listA002 = anonymousClass6052.A00();
                    for (int i = 0; i < listA002.size(); i++) {
                        Path pathB4p2 = ((InterfaceC56115RwF) listA002.get(i)).B4p();
                        C127665zt c127665zt2 = anonymousClass6052.A00;
                        if (c127665zt2 != null) {
                            matrixA00 = c127665zt2.A00();
                        } else {
                            matrixA00 = anonymousClass6052.A02;
                            matrixA00.reset();
                        }
                        pathB4p2.transform(matrixA00);
                        path3.addPath(pathB4p2);
                    }
                } else {
                    path3.set(interfaceC56115RwF2.B4p());
                }
                this.A01.op(path3, path2, op);
                return path;
            }
            int i2 = 0;
            while (true) {
                List list2 = this.A04;
                if (i2 >= list2.size()) {
                    break;
                }
                this.A01.addPath(((InterfaceC56115RwF) list2.get(i2)).B4p());
                i2++;
            }
        }
        return path;
    }

    @Override // p000X.InterfaceC163437kS
    public void Cxo(List list, List list2) {
        int i = 0;
        while (true) {
            List list3 = this.A04;
            if (i >= list3.size()) {
                return;
            }
            ((InterfaceC163437kS) list3.get(i)).Cxo(list, list2);
            i++;
        }
    }

    @Override // p000X.InterfaceC163437kS
    public String getName() {
        throw C0RU.createAndThrow();
    }
}

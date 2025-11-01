package p000X;

/* renamed from: X.6Qa */
/* loaded from: classes4.dex */
public abstract class AbstractC133756Qa {
    public static InterfaceC162247iQ A00(InterfaceC162247iQ interfaceC162247iQ, InterfaceC162247iQ interfaceC162247iQ2, C7JD c7jd, float f, float f2) {
        if (interfaceC162247iQ != null) {
            if (c7jd != null) {
            }
            return interfaceC162247iQ;
        }
        if (c7jd == null) {
            return null;
        }
        float[] fArr = ((C7Pn) c7jd).A00;
        int length = fArr.length;
        int iA02 = AbstractC133766Qb.A02(fArr, f, length);
        if (iA02 >= 0) {
            return ((InterfaceC162247iQ[]) c7jd.A00)[iA02];
        }
        int i = -(iA02 + 1);
        InterfaceC162247iQ[] interfaceC162247iQArr = (InterfaceC162247iQ[]) c7jd.A00;
        if (i == 0) {
            return interfaceC162247iQArr[0];
        }
        if (i == length) {
            return interfaceC162247iQArr[length - 1];
        }
        int i2 = i - 1;
        interfaceC162247iQ = interfaceC162247iQArr[i2];
        InterfaceC162247iQ interfaceC162247iQ3 = interfaceC162247iQArr[i];
        float fA00 = AbstractC133766Qb.A00(c7jd.A01[i2], fArr[i2], fArr[i], f, f2);
        if (fA00 != 0.0f) {
            interfaceC162247iQ.BUS(interfaceC162247iQ3, interfaceC162247iQ2, fA00);
            return interfaceC162247iQ2;
        }
        return interfaceC162247iQ;
    }
}

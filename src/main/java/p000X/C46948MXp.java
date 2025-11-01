package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.pytorch.executorch.EValue;
import org.pytorch.executorch.Tensor;

/* renamed from: X.MXp */
/* loaded from: classes9.dex */
public final class C46948MXp {
    public InterfaceC50837Of7 A00;
    public MR0 A01;
    public OU4 A02;
    public List A03;
    public List A04;

    public final C46107LqW A00(C5GU c5gu, String str) {
        C46107LqW c46107LqWA0I;
        try {
            c5gu.A01("prediction_start");
            if (str.length() == 0) {
                return AbstractC44810L6p.A0P(null, "empty string input", false);
            }
            AbstractC47255Mf3.A00(this.A00, c5gu, "");
            c5gu.A01("validation_start");
            Iterator it = this.A03.iterator();
            while (true) {
                if (it.hasNext()) {
                    C46107LqW c46107LqWA00 = ((C46931MWv) it.next()).A00(str);
                    boolean z = c46107LqWA00.A02;
                    if (!z) {
                        c46107LqWA0I = AbstractC44811L6q.A0H(c46107LqWA00, null, z);
                        break;
                    }
                } else {
                    c5gu.A01("validation_end");
                    c5gu.A01("tokenization_start");
                    List listDFO = this.A02.DFO(str);
                    if (listDFO.isEmpty()) {
                        c46107LqWA0I = AbstractC44810L6p.A0P(null, "no tokens", false);
                    } else {
                        List list = this.A04;
                        C24750yX.A0G(list, 0);
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            listDFO = ((OU2) it2.next()).Ciz(listDFO);
                        }
                        c5gu.A01("tokenization_end");
                        MR0 mr0 = this.A01;
                        C22571Anq c22571Anq = new C22571Anq(listDFO, 20);
                        c5gu.A01("input_transform_start");
                        OWX owx = mr0.A00;
                        List listDFd = owx.AtN().DFd(c22571Anq);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listDFd);
                        Iterator it3 = listDFd.iterator();
                        while (it3.hasNext()) {
                            arrayListA1R.add(EValue.from((Tensor) it3.next()));
                        }
                        EValue[] eValueArr = (EValue[]) arrayListA1R.toArray(new EValue[0]);
                        c5gu.A01("input_transform_end");
                        c5gu.A01("model_forward_start");
                        EValue[] eValueArrForward = mr0.A01.forward((EValue[]) Arrays.copyOf(eValueArr, eValueArr.length));
                        c5gu.A01("model_forward_end");
                        c5gu.A01("result_reformat_start");
                        OU1 ou1B3p = owx.B3p();
                        C24750yX.A0F(eValueArrForward);
                        Object objDFY = ou1B3p.DFY(c22571Anq, eValueArrForward);
                        c5gu.A01("result_reformat_end");
                        c46107LqWA0I = AbstractC44811L6q.A0I(objDFY, null);
                    }
                }
            }
            c5gu.A01("prediction_end");
            return c46107LqWA0I;
        } catch (Exception e) {
            c5gu.A01("prediction_end");
            return AbstractC44812L6r.A0f(null, e);
        }
    }
}

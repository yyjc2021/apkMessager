package p000X;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JB1 {
    public TransformationMethod A00(TransformationMethod transformationMethod) {
        if (this instanceof C37428HqT) {
            C37428HqT c37428HqT = (C37428HqT) this;
            if (C53770Qaj.A09 != null) {
                return c37428HqT.A00.A00(transformationMethod);
            }
        } else if (((C37429HqU) this).A02) {
            if (!(transformationMethod instanceof C42156Jyb) && !(transformationMethod instanceof PasswordTransformationMethod)) {
                C42156Jyb c42156Jyb = new C42156Jyb();
                c42156Jyb.A00 = transformationMethod;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c42156Jyb;
            }
        } else if (transformationMethod instanceof C42156Jyb) {
            return ((C42156Jyb) transformationMethod).A00;
        }
        return transformationMethod;
    }

    public void A01(boolean z) {
        if (this instanceof C37428HqT) {
            C37428HqT c37428HqT = (C37428HqT) this;
            if (C53770Qaj.A09 != null) {
                c37428HqT.A00.A01(z);
                return;
            }
            return;
        }
        C37429HqU c37429HqU = (C37429HqU) this;
        if (z) {
            TextView textView = c37429HqU.A00;
            textView.setTransformationMethod(c37429HqU.A00(textView.getTransformationMethod()));
        }
    }

    public void A02(boolean z) {
        if (this instanceof C37428HqT) {
            boolean z2 = !AnonymousClass001.A1S(C53770Qaj.A09);
            C37429HqU c37429HqU = ((C37428HqT) this).A00;
            if (z2) {
                c37429HqU.A02 = z;
                return;
            } else {
                c37429HqU.A02(z);
                return;
            }
        }
        C37429HqU c37429HqU2 = (C37429HqU) this;
        c37429HqU2.A02 = z;
        TextView textView = c37429HqU2.A00;
        textView.setTransformationMethod(c37429HqU2.A00(textView.getTransformationMethod()));
        TextView textView2 = c37429HqU2.A00;
        textView2.setFilters(c37429HqU2.A03(textView2.getFilters()));
    }

    public InputFilter[] A03(InputFilter[] inputFilterArr) {
        int length;
        if (this instanceof C37428HqT) {
            C37428HqT c37428HqT = (C37428HqT) this;
            if (C53770Qaj.A09 != null) {
                return c37428HqT.A00.A03(inputFilterArr);
            }
        } else {
            C37429HqU c37429HqU = (C37429HqU) this;
            if (c37429HqU.A02) {
                int length2 = inputFilterArr.length;
                for (InputFilter inputFilter : inputFilterArr) {
                    if (inputFilter != c37429HqU.A01) {
                    }
                }
                InputFilter[] inputFilterArr2 = new InputFilter[length2 + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length2);
                inputFilterArr2[length2] = c37429HqU.A01;
                return inputFilterArr2;
            }
            SparseArray sparseArray = new SparseArray(1);
            int i = 0;
            while (true) {
                length = inputFilterArr.length;
                if (i >= length) {
                    break;
                }
                InputFilter inputFilter2 = inputFilterArr[i];
                if (inputFilter2 instanceof C42126Jy7) {
                    sparseArray.put(i, inputFilter2);
                }
                i++;
            }
            if (sparseArray.size() != 0) {
                InputFilter[] inputFilterArr3 = new InputFilter[length - sparseArray.size()];
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (sparseArray.indexOfKey(i3) < 0) {
                        inputFilterArr3[i2] = inputFilterArr[i3];
                        i2++;
                    }
                }
                return inputFilterArr3;
            }
        }
        return inputFilterArr;
    }
}

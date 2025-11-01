package p000X;

import android.text.InputFilter;
import java.util.List;

/* loaded from: classes8.dex */
public final class J80 {
    public List A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.litho.widget.InputFiltersComparator");
                List list = this.A00;
                List list2 = ((J80) obj).A00;
                if (list == null) {
                    if (list2 == null) {
                    }
                } else if (list2 != null && list.size() == list2.size()) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        InputFilter inputFilter = (InputFilter) list.get(i);
                        InputFilter inputFilter2 = (InputFilter) list2.get(i);
                        if (!(inputFilter instanceof InputFilter.AllCaps) || !(inputFilter2 instanceof InputFilter.AllCaps)) {
                            if ((inputFilter instanceof InputFilter.LengthFilter) && (inputFilter2 instanceof InputFilter.LengthFilter)) {
                                if (((InputFilter.LengthFilter) inputFilter).getMax() != ((InputFilter.LengthFilter) inputFilter2).getMax()) {
                                    return false;
                                }
                            } else if (!C0FU.A00(inputFilter, inputFilter2)) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        List list = this.A00;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }
}

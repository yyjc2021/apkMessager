package p000X;

import android.util.Pair;
import android.view.ViewGroup;
import com.google.android.material.button.MaterialButton;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* renamed from: X.HeM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36851HeM implements Comparator {

    /* renamed from: $t */
    public final int f2179$t;
    public final Object A00;

    public C36851HeM(Object obj, int i) {
        this.f2179$t = i;
        this.A00 = obj;
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f2179$t) {
            case 1:
                ((Function2) this.A00).invoke(obj, obj2);
                throw null;
            case 2:
            default:
                return ((Number) ((Function2) this.A00).invoke(obj, obj2)).intValue();
            case 3:
                Object obj3 = ((Pair) obj).first;
                Object obj4 = ((Pair) obj2).first;
                if (obj3 == null) {
                    return obj4 == null ? 0 : -1;
                }
                if (obj4 == null) {
                    return 1;
                }
                return ((Float) obj4).compareTo((Float) obj3);
            case 4:
                return ((MJG) obj2).startDate.compareTo(((MJG) obj).startDate);
            case 5:
                return ((String) obj).compareToIgnoreCase((String) obj2);
            case 6:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
                ViewGroup viewGroup = (ViewGroup) this.A00;
                return Integer.valueOf(viewGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(viewGroup.indexOfChild(materialButton2)));
        }
    }

    public C36851HeM(Function2 function2, int i) {
        this.f2179$t = i;
        this.A00 = function2;
    }
}

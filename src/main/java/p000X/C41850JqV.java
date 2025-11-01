package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.JqV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41850JqV {
    public static final String[] A02 = {"LEFT_OF", "RIGHT_OF", "ABOVE", "BELOW", "ALIGN_BASELINE", "ALIGN_LEFT", "ALIGN_TOP", "ALIGN_RIGHT", "ALIGN_BOTTOM", "ALIGN_PARENT_LEFT", "ALIGN_PARENT_TOP", "ALIGN_PARENT_RIGHT", "ALIGN_PARENT_BOTTOM", "CENTER_IN_PARENT", "CENTER_HORIZONTAL", "CENTER_VERTICAL", "START_OF", "END_OF", "ALIGN_START", "ALIGN_END", "ALIGN_PARENT_START", "ALIGN_PARENT_END"};
    public static final ImmutableMap A03;
    public final JCE A01 = (JCE) C272118f.A01(115040);
    public final Context A00 = FbInjector.A00();

    static {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put(0, "NO_GRAVITY");
        builderA0O.put(48, "TOP");
        builderA0O.put(80, "BOTTOM");
        builderA0O.put(3, "LEFT");
        builderA0O.put(5, "RIGHT");
        builderA0O.put(8388611, "START");
        builderA0O.put(8388613, "END");
        builderA0O.put(16, "CENTER_VERTICAL");
        builderA0O.put(112, "FILL_VERTICAL");
        builderA0O.put(1, "CENTER_HORIZONTAL");
        builderA0O.put(7, "FILL_HORIZONTAL");
        builderA0O.put(17, "CENTER");
        A03 = ECF.A16(builderA0O, 119, "FILL");
    }

    public static final String A00(int i) {
        if (i == -1) {
            return "NONE";
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) A03.keySet());
        while (c4ggA0e.hasNext()) {
            Number number = (Number) c4ggA0e.next();
            int iIntValue = number.intValue();
            if ((iIntValue & i) == iIntValue) {
                arrayListA0t.add(number);
            }
        }
        if (C18O.A1Z(arrayListA0t, 17)) {
            AbstractC36439HSu.A1W(arrayListA0t, 1);
            AbstractC36439HSu.A1W(arrayListA0t, 16);
        }
        if (C18O.A1Z(arrayListA0t, 7)) {
            arrayListA0t.remove(AbstractC165607oQ.A11());
            AbstractC36439HSu.A1W(arrayListA0t, 5);
        }
        if (C18O.A1Z(arrayListA0t, 112)) {
            AbstractC36439HSu.A1W(arrayListA0t, 48);
            AbstractC36439HSu.A1W(arrayListA0t, 80);
        }
        return C24750yX.A03(AnonymousClass001.A0n(new Joiner("|").join(Arrays.asList(arrayListA0t.toArray(new Integer[0])))));
    }
}

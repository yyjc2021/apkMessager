package p000X;

import android.content.Context;
import java.util.Deque;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.O5r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49954O5r implements OXK {
    public LDX A00;
    public String A01;
    public Function0 A02;

    @Override // p000X.OXK
    public void AOr(MEY mey, Runnable runnable) {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.OXK
    public boolean Chg(MEZ mez, String str, boolean z) {
        String str2;
        LDX ldx = this.A00;
        Context context = (Context) this.A02.invoke();
        EnumC36980HgU enumC36980HgU = mez.A00;
        C24750yX.A0G(context, 0);
        Deque deque = ldx.A0O;
        if (deque.isEmpty() || ldx.A02 == null) {
            str2 = "Cannot pop from an empty bottom sheet.";
        } else if (deque.size() == 1) {
            str2 = "Attempting to pop to the root screen in the CDS bottom sheet or full screen, so no pop action was performed. This is a no-op.";
        } else {
            C44937LDf c44937LDf = (C44937LDf) deque.peekFirst();
            if (c44937LDf == null || C44937LDf.A00(c44937LDf, str)) {
                str2 = "Attempting to pop to the current screen in the CDS bottom sheet, so no pop action was performed. This is a no-op.";
            } else {
                Iterator it = deque.iterator();
                C24750yX.A0C(it);
                int i = 0;
                while (it.hasNext()) {
                    if (C44937LDf.A00((C44937LDf) it.next(), str)) {
                        if (z) {
                            i++;
                        }
                        for (int i2 = 0; i2 < i; i2++) {
                            ldx.A0D(context, enumC36980HgU);
                        }
                        return true;
                    }
                    i++;
                }
                str2 = "No screen found with target ID, so no screens were popped.";
            }
        }
        AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", str2);
        return false;
    }
}

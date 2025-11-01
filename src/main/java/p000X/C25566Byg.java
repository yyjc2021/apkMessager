package p000X;

import com.facebook.litho.annotations.Comparable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Byg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25566Byg extends AbstractC64162vT {

    @Comparable(type = 5)
    public List A00;

    @Comparable(type = 5)
    public List A01;

    @Comparable(type = 13)
    public AtomicBoolean A02;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        String string;
        Object[] objArr = c52122Sr.A01;
        if (c52122Sr.A00 == 0) {
            List list = this.A00;
            C41681s6 c41681s6 = (C41681s6) objArr[0];
            C24750yX.A0G(c41681s6, 2);
            if (list == null) {
                throw AnonymousClass001.A0O();
            }
            ArrayList arrayListA0r = C18O.A0r(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CharSequence charSequenceA06 = C25508Bxk.A06(c41681s6, (C57162hE) it.next());
                if (charSequenceA06 == null || (string = charSequenceA06.toString()) == null) {
                    string = "";
                }
                arrayListA0r.add(string);
            }
            this.A00 = list;
            this.A01 = arrayListA0r;
        }
    }
}

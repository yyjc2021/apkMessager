package p000X;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "Please use MdsPasscodeInput in jcf/mds/litho/components instead")
/* loaded from: classes6.dex */
public final class DEa implements TextWatcher {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ List A02;
    public final /* synthetic */ List A03;

    public DEa(C41681s6 c41681s6, List list, List list2, int i) {
        this.A00 = i;
        this.A02 = list;
        this.A01 = c41681s6;
        this.A03 = list2;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        C89744Gn c89744Gn;
        C24750yX.A0G(editable, 0);
        int i = this.A00;
        List list = this.A02;
        boolean zA1P = AnonymousClass001.A1P(i, list.size() - 1);
        if (editable.length() > 1) {
            String strA0u = AbstractC22356AkH.A0u(editable, 1, Math.min(AbstractC22353AkE.A05(list, i), editable.length()));
            editable.delete(1, editable.length());
            if (zA1P) {
                return;
            }
            C41681s6 c41681s6 = this.A01;
            int i2 = i + 1;
            int iA06 = AbstractC22358AkJ.A06(strA0u);
            if (iA06 > AbstractC22353AkE.A05(list, i2)) {
                throw C18N.A0k();
            }
            for (int i3 = 0; i3 < iA06; i3++) {
                int i4 = i2 + i3;
                C25508Bxk.A0A(c41681s6, (C57162hE) list.get(i4), String.valueOf(strA0u.charAt(i3)));
                C25508Bxk.A09(c41681s6, (C57162hE) list.get(i4), 1, 1);
            }
            AbstractC22357AkI.A1I(c41681s6, list, i + AbstractC22358AkJ.A06(strA0u));
            return;
        }
        if (editable.length() == 1 && !zA1P) {
            AbstractC22357AkI.A1I(this.A01, list, i + 1);
        }
        List list2 = this.A03;
        list2.set(i, editable.toString());
        C1GB c1gb = this.A01.A02;
        if (c1gb == null || (c89744Gn = ((C25487BxP) c1gb).A06) == null) {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it));
        }
        String strA03 = C24750yX.A03(sbA0k);
        C27033Cnj c27033Cnj = new C27033Cnj();
        c27033Cnj.A00 = strA03;
        c89744Gn.A00(c27033Cnj);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

package p000X;

import android.text.SpannableString;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class M7B extends MX3 {
    public List A00;

    @Override // p000X.MX3
    public SpannableString A00(OVA ova) {
        SpannableString spannableStringA00 = super.A00(ova);
        C24750yX.A0K(spannableStringA00, "null cannot be cast to non-null type android.text.SpannableString");
        Iterator it = this.A00.iterator();
        if (!it.hasNext()) {
            return spannableStringA00;
        }
        it.next();
        throw AnonymousClass001.A0R("offset");
    }
}

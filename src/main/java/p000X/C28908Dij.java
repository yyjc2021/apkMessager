package p000X;

import com.facebook.user.model.User;
import java.text.Collator;
import java.util.Comparator;

/* renamed from: X.Dij */
/* loaded from: classes6.dex */
public final class C28908Dij implements Comparator {
    public final Collator A00;

    public C28908Dij() {
        Collator collator = Collator.getInstance();
        this.A00 = collator;
        collator.setStrength(0);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        User user = (User) obj2;
        String strA0z = AbstractC22353AkE.A0z((User) obj);
        if (strA0z == null) {
            strA0z = "";
        }
        String strA0z2 = AbstractC22353AkE.A0z(user);
        if (strA0z2 == null) {
            strA0z2 = "";
        }
        return this.A00.compare(strA0z, strA0z2);
    }
}

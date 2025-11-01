package p000X;

import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.User;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.H7l */
/* loaded from: classes7.dex */
public final class C35921H7l implements Predicate {

    /* renamed from: $t */
    public final int f2025$t;
    public final Object A00;
    public final Object A01;

    public C35921H7l(Object obj, Object obj2, int i) {
        this.f2025$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00a1 A[ORIG_RETURN, RETURN] */
    @Override // com.google.common.base.Predicate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        switch (this.f2025$t) {
            case 0:
                return ((MediaResource) obj).A0G == this.A01;
            case 1:
                return ((User) this.A01).A17.equals(((User) obj).A17);
            case 2:
                return !((User) obj).A0n.equals(((User) this.A01).A0n);
            case 3:
                ImmutableCollection immutableCollection = (ImmutableCollection) this.A00;
                ImmutableList immutableList = ((G46) obj).A00;
                C4GG c4ggA0e = C18N.A0e(immutableCollection);
                while (c4ggA0e.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(c4ggA0e);
                    C4GG c4ggA0e2 = C18N.A0e(immutableList);
                    while (c4ggA0e2.hasNext()) {
                        String strA0h2 = AnonymousClass001.A0h(c4ggA0e2);
                        C24750yX.A0F(strA0h2);
                        C24750yX.A0F(strA0h);
                        if (AbstractC18140lj.A0d(strA0h2, strA0h, false)) {
                            break;
                        }
                    }
                    return false;
                    break;
                }
            default:
                HT4 ht4 = (HT4) obj;
                if (ht4 == null) {
                    return false;
                }
                Iterator itA10 = AbstractC22353AkE.A10(this.A01);
                boolean z = false;
                while (itA10.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(itA10);
                    String strA0t = ht4.A0t(964289556);
                    if (strA0t != null && strA0t.equals(ht4A0V.A0t(964289556))) {
                        z = true;
                    }
                }
                if (((C42011Jtk) this.A00).A07.contains(ht4.A0t(964289556)) || z) {
                    return false;
                }
                break;
        }
    }
}

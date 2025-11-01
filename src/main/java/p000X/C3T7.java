package p000X;

import com.facebook.user.model.User;
import com.facebook.user.model.UserEmailAddress;
import com.facebook.user.model.UserIdentifier;
import com.facebook.user.model.UserPhoneNumber;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.3T7 */
/* loaded from: classes2.dex */
public final class C3T7 implements HOK {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.HOK
    public Function1 Cje() {
        ?? A1S;
        ?? A1S2;
        String id;
        C75153cZ c75153cZ = C75153cZ.A00;
        User userA0Y = C18P.A0Y();
        if (userA0Y == null) {
            return c75153cZ;
        }
        String str = userA0Y.A17;
        C03L c03l = (str == null || str.length() < 5) ? null : new C03L(AbstractC10760Rg.A0k("(^|[^0-9])", str, "($|[^0-9])"));
        UserIdentifier userIdentifier = userA0Y.A0l;
        C03L c03l2 = (userIdentifier == null || (id = userIdentifier.getId()) == null || id.length() < 5) ? null : new C03L(AbstractC10760Rg.A0k("(^|[^0-9])", id, "($|[^0-9])"));
        String str2 = userA0Y.A1S;
        C03L c03l3 = (str2 == null || str2.length() < 4) ? null : new C03L(AbstractC10760Rg.A0k("(^|[^\\w])", str2, "($|[^\\w])"));
        ImmutableList immutableList = userA0Y.A0u;
        if (!immutableList.isEmpty()) {
            A1S = AnonymousClass177.A1S(immutableList);
            Iterator it = immutableList.iterator();
            while (it.hasNext()) {
                A1S.add(((UserEmailAddress) it.next()).A01);
            }
        } else {
            A1S = C17700kr.A00;
        }
        C24750yX.A0G(A1S, 0);
        C03L c03l4 = !A1S.isEmpty() ? new C03L(AbstractC10760Rg.A0k("(^|[^\\w])(", C18O.A0j("|", A1S, null), ")($|[^\\w])")) : null;
        userA0Y.A05();
        if (userA0Y.A05().isEmpty()) {
            A1S2 = C17700kr.A00;
        } else {
            ImmutableList immutableListA05 = userA0Y.A05();
            A1S2 = AnonymousClass177.A1S(immutableListA05);
            Iterator it2 = immutableListA05.iterator();
            while (it2.hasNext()) {
                A1S2.add(((UserPhoneNumber) it2.next()).A04);
            }
        }
        return new C22419AlJ(37, c03l3, c03l, c03l4, c03l2, (Object) A1S2);
    }
}

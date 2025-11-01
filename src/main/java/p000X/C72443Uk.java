package p000X;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.3Uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72443Uk implements InterfaceC55881Rrc {
    public int A00;
    public AbstractC38111ku A01;

    @Override // p000X.InterfaceC55881Rrc
    public Object AIO(Object obj) {
        if (obj == null) {
            return null;
        }
        switch (this.A00) {
            case 1:
                Set set = (Set) obj;
                int size = set.size();
                if (size == 1) {
                    return Collections.singleton(set.iterator().next());
                }
                throw AbstractC10760Rg.A05("Can not deserialize Singleton container from ", " entries", size);
            case 2:
                List list = (List) obj;
                int size2 = list.size();
                if (size2 == 1) {
                    return Collections.singletonList(C18N.A0p(list));
                }
                throw AbstractC10760Rg.A05("Can not deserialize Singleton container from ", " entries", size2);
            case 3:
                Map map = (Map) obj;
                int size3 = map.size();
                if (size3 != 1) {
                    throw AbstractC10760Rg.A05("Can not deserialize Singleton container from ", " entries", size3);
                }
                Map.Entry entryA13 = AnonymousClass001.A13(AnonymousClass001.A12(map));
                return Collections.singletonMap(entryA13.getKey(), entryA13.getValue());
            case 4:
                return Collections.unmodifiableSet((Set) obj);
            case 5:
                return Collections.unmodifiableList((List) obj);
            case 6:
                return Collections.unmodifiableMap((Map) obj);
            case 7:
                return Collections.synchronizedSet((Set) obj);
            case 8:
                return Collections.synchronizedCollection((Collection) obj);
            case 9:
                return Collections.synchronizedList((List) obj);
            case 10:
                return Collections.synchronizedMap((Map) obj);
            default:
                return obj;
        }
    }

    @Override // p000X.InterfaceC55881Rrc
    public AbstractC38111ku AtO(C38101kt c38101kt) {
        return this.A01;
    }

    @Override // p000X.InterfaceC55881Rrc
    public AbstractC38111ku B3r(C38101kt c38101kt) {
        return this.A01;
    }
}

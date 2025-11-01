package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Ceo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26515Ceo {
    public static final Integer A00(List list) {
        if (!list.isEmpty()) {
            EnumC25958CLe enumC25958CLe = EnumC25958CLe.A04;
            EnumC25958CLe enumC25958CLe2 = EnumC25958CLe.A02;
            EnumC25958CLe enumC25958CLe3 = EnumC25958CLe.A03;
            Set setA07 = AbstractC23750vr.A07(enumC25958CLe, enumC25958CLe2, enumC25958CLe3);
            if (!(setA07 instanceof Collection) || !setA07.isEmpty()) {
                Iterator it = setA07.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (!list.contains(it.next())) {
                        EnumC25958CLe enumC25958CLe4 = EnumC25958CLe.A07;
                        EnumC25958CLe enumC25958CLe5 = EnumC25958CLe.A05;
                        EnumC25958CLe enumC25958CLe6 = EnumC25958CLe.A06;
                        Set setA072 = AbstractC23750vr.A07(enumC25958CLe4, enumC25958CLe5, enumC25958CLe6);
                        if (!(setA072 instanceof Collection) || !setA072.isEmpty()) {
                            Iterator it2 = setA072.iterator();
                            while (it2.hasNext()) {
                                if (!list.contains(it2.next())) {
                                    Set setA073 = AbstractC23750vr.A07(enumC25958CLe, enumC25958CLe2);
                                    if (!(setA073 instanceof Collection) || !setA073.isEmpty()) {
                                        Iterator it3 = setA073.iterator();
                                        while (true) {
                                            if (!it3.hasNext()) {
                                                break;
                                            }
                                            if (!list.contains(it3.next())) {
                                                Set setA074 = AbstractC23750vr.A07(enumC25958CLe4, enumC25958CLe5);
                                                if (!(setA074 instanceof Collection) || !setA074.isEmpty()) {
                                                    Iterator it4 = setA074.iterator();
                                                    while (it4.hasNext()) {
                                                        if (!list.contains(it4.next())) {
                                                            Set setA075 = AbstractC23750vr.A07(enumC25958CLe, enumC25958CLe3);
                                                            if (!(setA075 instanceof Collection) || !setA075.isEmpty()) {
                                                                Iterator it5 = setA075.iterator();
                                                                while (true) {
                                                                    if (!it5.hasNext()) {
                                                                        break;
                                                                    }
                                                                    if (!list.contains(it5.next())) {
                                                                        Set setA076 = AbstractC23750vr.A07(enumC25958CLe4, enumC25958CLe6);
                                                                        if (!(setA076 instanceof Collection) || !setA076.isEmpty()) {
                                                                            Iterator it6 = setA076.iterator();
                                                                            while (it6.hasNext()) {
                                                                                if (!list.contains(it6.next())) {
                                                                                    if (list.contains(enumC25958CLe) || list.contains(enumC25958CLe4)) {
                                                                                        return C0RG.A0Y;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            return C0RG.A0C;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return C0RG.A01;
                                }
                            }
                        }
                    }
                }
            }
            return C0RG.A0N;
        }
        return C0RG.A00;
    }
}

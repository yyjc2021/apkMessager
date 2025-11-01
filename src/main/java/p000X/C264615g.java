package p000X;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* renamed from: X.15g */
/* loaded from: classes.dex */
public final class C264615g implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f23$t;
    public final Object A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iA08;
        Object next;
        switch (this.f23$t) {
            case 0:
                return AbstractC11020Sm.A0C((UA6) this.A00, obj2);
            case 1:
                char[] cArr = (char[]) this.A00;
                CharSequence charSequence = (CharSequence) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(charSequence, 2);
                C24750yX.A0G(cArr, 1);
                if (cArr.length == 1 && (charSequence instanceof String)) {
                    iA01 = ((String) charSequence).indexOf(cArr[0], iA01);
                } else {
                    if (iA01 < 0) {
                        iA01 = 0;
                    }
                    int length = charSequence.length() - 1;
                    if (iA01 > length) {
                        return null;
                    }
                    while (true) {
                        char cCharAt = charSequence.charAt(iA01);
                        for (char c : cArr) {
                            if (c != cCharAt) {
                            }
                        }
                        if (iA01 == length) {
                            return null;
                        }
                        iA01++;
                    }
                }
                if (iA01 >= 0) {
                    return new C03R(Integer.valueOf(iA01), 1);
                }
                return null;
            default:
                List list = (List) this.A00;
                CharSequence charSequence2 = (CharSequence) obj;
                int iA012 = AnonymousClass001.A01(obj2);
                C24750yX.A0G(charSequence2, 2);
                if (list.size() == 1) {
                    next = (String) AbstractC12100Xa.A0Y(list);
                    iA08 = AbstractC18130li.A08(charSequence2, next, iA012, false);
                    if (iA08 < 0) {
                        return null;
                    }
                } else {
                    if (iA012 < 0) {
                        iA012 = 0;
                    }
                    C066307b c066307b = new C066307b(iA012, charSequence2.length());
                    boolean z = charSequence2 instanceof String;
                    iA08 = c066307b.A00;
                    int i = c066307b.A01;
                    int i2 = c066307b.A02;
                    if (z) {
                        if (i2 > 0) {
                            if (iA08 > i) {
                                return null;
                            }
                        } else if (i2 >= 0 || i > iA08) {
                            return null;
                        }
                        while (true) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    String str = (String) next;
                                    String str2 = (String) charSequence2;
                                    int length2 = str.length();
                                    C24750yX.A0G(str2, 2);
                                    if (str.regionMatches(0, str2, iA08, length2)) {
                                        if (next != 0) {
                                        }
                                    }
                                }
                            }
                            if (iA08 == i) {
                                return null;
                            }
                            iA08 += i2;
                        }
                    } else {
                        if (i2 > 0) {
                            if (iA08 > i) {
                                return null;
                            }
                        } else if (i2 >= 0 || i > iA08) {
                            return null;
                        }
                        while (true) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    String str3 = (String) next;
                                    if (AbstractC18130li.A0U(str3, charSequence2, 0, iA08, str3.length(), false)) {
                                        if (next != 0) {
                                        }
                                    }
                                }
                            }
                            if (iA08 == i) {
                                return null;
                            }
                            iA08 += i2;
                        }
                    }
                }
                C03R c03r = new C03R(Integer.valueOf(iA08), next);
                return new C03R(c03r.first, Integer.valueOf(((String) c03r.second).length()));
        }
    }

    public C264615g(Object obj, int i) {
        this.f23$t = i;
        this.A00 = obj;
    }
}

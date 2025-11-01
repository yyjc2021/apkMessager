package com.google.common.base;

import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18O;

/* loaded from: classes2.dex */
public abstract class Preconditions {
    public static String badPositionIndex(int index, int size, String desc) {
        Object[] objArrA1a;
        int i;
        if (index < 0) {
            objArrA1a = AnonymousClass001.A1a(desc, index);
            i = 31;
        } else {
            if (size < 0) {
                throw AbstractC10760Rg.A03(AbstractC44809L6o.A00(59), size);
            }
            objArrA1a = C18O.A1a(desc, Integer.valueOf(index), size);
            i = 167;
        }
        return Strings.lenientFormat(AbstractC44809L6o.A00(i), objArrA1a);
    }

    public static int checkElementIndex(int index, int size) {
        if (index >= 0 && index < size) {
            return index;
        }
        checkElementIndex(index, size, "index");
        return index;
    }

    public static Object checkNotNull(Object reference) {
        if (reference != null) {
            return reference;
        }
        throw new NullPointerException();
    }

    public static int checkPositionIndex(int index, int size) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException(badPositionIndex(index, size, "index"));
        }
        return index;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void checkPositionIndexes(int start, int end, int size) {
        String strBadPositionIndex;
        if (start < 0) {
            strBadPositionIndex = badPositionIndex(start, size, "start index");
        } else {
            if (end >= start && end <= size) {
                return;
            }
            if (start <= size) {
                if (end < 0 || end > size) {
                    strBadPositionIndex = badPositionIndex(end, size, "end index");
                } else {
                    strBadPositionIndex = Strings.lenientFormat(AbstractC44809L6o.A00(398), AnonymousClass001.A1a(Integer.valueOf(end), start));
                }
            }
        }
        throw new IndexOutOfBoundsException(strBadPositionIndex);
    }

    public static void checkState(boolean expression) {
        if (!expression) {
            throw new IllegalStateException();
        }
    }

    public static void checkArgument(boolean expression) {
        if (!expression) {
            throw new IllegalArgumentException();
        }
    }

    public static void checkArgument(boolean expression, String errorMessageTemplate, int p1) {
        if (!expression) {
            throw C18O.A0U(errorMessageTemplate, AnonymousClass001.A1Z(p1));
        }
    }

    public static void checkArgument(boolean expression, Object errorMessage) {
        if (!expression) {
            throw AnonymousClass001.A0L(String.valueOf(errorMessage));
        }
    }

    public static void checkArgument(boolean expression, String errorMessageTemplate, Object p1) {
        if (!expression) {
            throw C18O.A0U(errorMessageTemplate, new Object[]{p1});
        }
    }

    public static void checkArgument(boolean expression, String errorMessageTemplate, long p1) {
        if (!expression) {
            throw C18O.A0U(errorMessageTemplate, C18N.A1a(p1));
        }
    }

    public static void checkArgument(boolean expression, String errorMessageTemplate, Object p1, Object p2, Object p3) {
        if (!expression) {
            throw C18O.A0U(errorMessageTemplate, new Object[]{p1, p2, p3});
        }
    }

    public static void checkArgument(boolean expression, String errorMessageTemplate, int p1, int p2) {
        if (!expression) {
            throw new IllegalArgumentException(Strings.lenientFormat(errorMessageTemplate, Integer.valueOf(p1), Integer.valueOf(p2)));
        }
    }

    public static void checkArgument(boolean expression, String errorMessageTemplate, Object p1, Object p2) {
        if (!expression) {
            throw C18O.A0U(errorMessageTemplate, new Object[]{p1, p2});
        }
    }

    public static void checkArgument(boolean expression, String errorMessageTemplate, Object... errorMessageArgs) {
        if (!expression) {
            throw C18O.A0U(errorMessageTemplate, errorMessageArgs);
        }
    }

    public static int checkElementIndex(int index, int size, String desc) {
        Object[] objArrA1a;
        int i;
        if (index >= 0) {
            if (index < size) {
                return index;
            }
            if (size >= 0) {
                objArrA1a = C18O.A1a(desc, Integer.valueOf(index), size);
                i = 76;
            } else {
                throw AbstractC10760Rg.A03(AbstractC44809L6o.A00(59), size);
            }
        } else {
            objArrA1a = AnonymousClass001.A1a(desc, index);
            i = 31;
        }
        throw new IndexOutOfBoundsException(Strings.lenientFormat(AbstractC44809L6o.A00(i), objArrA1a));
    }

    public static Object checkNotNull(Object reference, Object errorMessage) {
        if (reference != null) {
            return reference;
        }
        throw AnonymousClass001.A0R(String.valueOf(errorMessage));
    }

    public static void checkState(boolean expression, Object errorMessage) {
        if (expression) {
        } else {
            throw AnonymousClass001.A0P(String.valueOf(errorMessage));
        }
    }

    public static Object checkNotNull(Object reference, String errorMessageTemplate, Object p1) {
        if (reference != null) {
            return reference;
        }
        throw AnonymousClass001.A0R(Strings.lenientFormat(errorMessageTemplate, p1));
    }

    public static void checkState(boolean expression, String errorMessageTemplate, int p1) {
        if (expression) {
        } else {
            throw AnonymousClass001.A0P(Strings.lenientFormat(errorMessageTemplate, AnonymousClass001.A1Z(p1)));
        }
    }

    public static Object checkNotNull(Object reference, String errorMessageTemplate, Object p1, Object p2) {
        if (reference != null) {
            return reference;
        }
        throw AnonymousClass001.A0R(Strings.lenientFormat(errorMessageTemplate, p1, p2));
    }

    public static void checkState(boolean expression, String errorMessageTemplate, long p1) {
        if (expression) {
        } else {
            throw AnonymousClass001.A0P(Strings.lenientFormat(errorMessageTemplate, C18N.A1a(p1)));
        }
    }

    @NeverInline
    public static void checkState(boolean expression, String errorMessageTemplate, Object... errorMessageArgs) {
        if (expression) {
        } else {
            throw AnonymousClass001.A0P(Strings.lenientFormat(errorMessageTemplate, errorMessageArgs));
        }
    }

    public static void checkState(boolean expression, String errorMessageTemplate, Object p1, Object p2) {
        if (!expression) {
            throw AnonymousClass001.A0P(Strings.lenientFormat(errorMessageTemplate, p1, p2));
        }
    }

    public static void checkState(boolean expression, String errorMessageTemplate, Object p1) {
        if (!expression) {
            throw AnonymousClass001.A0P(Strings.lenientFormat(errorMessageTemplate, p1));
        }
    }
}

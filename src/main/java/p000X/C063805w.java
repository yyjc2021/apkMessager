package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.05w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C063805w {
    public static volatile Integer A00;

    /* JADX WARN: Removed duplicated region for block: B:93:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Context context) {
        int iA02;
        int i;
        int i2;
        int i3;
        if (A00 == null) {
            synchronized (C063805w.class) {
                if (A00 == null) {
                    long jA03 = AbstractC064005y.A03(context);
                    if (jA03 == -1) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        int iA01 = AbstractC064005y.A01();
                        if (iA01 >= 1) {
                            if (iA01 == 1) {
                                i3 = 2008;
                            } else {
                                i3 = 2012;
                                if (iA01 <= 3) {
                                    i3 = 2011;
                                }
                            }
                            AnonymousClass001.A1J(arrayListA0t, i3);
                        }
                        long jA00 = AbstractC064005y.A00();
                        if (jA00 != -1) {
                            if (jA00 <= 528000) {
                                i2 = 2008;
                            } else if (jA00 <= 620000) {
                                i2 = 2009;
                            } else if (jA00 <= 1020000) {
                                i2 = 2010;
                            } else if (jA00 <= 1220000) {
                                i2 = 2011;
                            } else if (jA00 <= 1520000) {
                                i2 = 2012;
                            } else {
                                i2 = 2014;
                                if (jA00 <= 2020000) {
                                    i2 = 2013;
                                }
                            }
                            AnonymousClass001.A1J(arrayListA0t, i2);
                        }
                        long jA032 = AbstractC064005y.A03(context);
                        if (jA032 > 0) {
                            if (jA032 <= 201326592) {
                                i = 2008;
                            } else if (jA032 <= 304087040) {
                                i = 2009;
                            } else if (jA032 <= 536870912) {
                                i = 2010;
                            } else if (jA032 <= 1073741824) {
                                i = 2011;
                            } else if (jA032 <= 1610612736) {
                                i = 2012;
                            } else {
                                i = 2014;
                                if (jA032 <= 2147483648L) {
                                    i = 2013;
                                }
                            }
                            AnonymousClass001.A1J(arrayListA0t, i);
                        }
                        if (arrayListA0t.isEmpty()) {
                            iA02 = -1;
                        } else {
                            Collections.sort(arrayListA0t);
                            int size = arrayListA0t.size() & 1;
                            int size2 = arrayListA0t.size() / 2;
                            if (size == 1) {
                                iA02 = AnonymousClass001.A02(arrayListA0t.get(size2));
                            } else {
                                int i4 = size2 - 1;
                                iA02 = AnonymousClass001.A02(arrayListA0t.get(i4)) + ((AnonymousClass001.A02(arrayListA0t.get(i4 + 1)) - AnonymousClass001.A02(arrayListA0t.get(i4))) / 2);
                            }
                        }
                    } else if (jA03 <= 805306368) {
                        iA02 = 2010;
                        if (AbstractC064005y.A01() <= 1) {
                            iA02 = 2009;
                        }
                    } else {
                        iA02 = 2012;
                        if (jA03 <= 1073741824) {
                            if (AbstractC064005y.A00() < 1300000) {
                                iA02 = 2011;
                            }
                        } else if (jA03 <= 1610612736) {
                            if (AbstractC064005y.A00() >= 1800000) {
                                iA02 = 2013;
                            }
                        } else if (jA03 > 2147483648L) {
                            if (jA03 <= 3221225472L) {
                                iA02 = 2014;
                            } else {
                                iA02 = 2016;
                                if (jA03 <= 5368709120L) {
                                    iA02 = 2015;
                                }
                            }
                        }
                    }
                    A00 = Integer.valueOf(iA02);
                }
            }
        }
        return A00.intValue();
    }
}

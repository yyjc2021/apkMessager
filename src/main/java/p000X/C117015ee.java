package p000X;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.5ee */
/* loaded from: classes4.dex */
public final class C117015ee {
    public static C117005ed A00;
    public static ArrayList A01;

    /* JADX WARN: Removed duplicated region for block: B:50:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(String str, String str2, Throwable th) {
        boolean z;
        synchronized (C117015ee.class) {
            if (A00 == null) {
                ArrayList arrayListA0t = A01;
                if (arrayListA0t == null) {
                    arrayListA0t = AnonymousClass001.A0t();
                    A01 = arrayListA0t;
                }
                C7QT c7qt = new C7QT();
                c7qt.A00 = str;
                c7qt.A01 = str2;
                c7qt.A02 = th;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c7qt);
                return;
            }
            if (str2 == null) {
                z = th != null;
            }
            Preconditions.checkArgument(z);
            C0NH c0nhA0D = C18O.A0D();
            if (str2 == null) {
                c0nhA0D.softReport(str, th);
            } else if (th == null) {
                c0nhA0D.DBI(str, str2);
            } else {
                c0nhA0D.softReport(str, str2, th);
            }
        }
    }
}

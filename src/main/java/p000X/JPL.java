package p000X;

import android.os.Looper;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JPL {
    public static JPL A01;
    public C40229J5s A00;

    static {
        Looper mainLooper = Looper.getMainLooper();
        C24750yX.A0C(mainLooper);
        JPL jpl = new JPL();
        C40229J5s c40229J5s = new C40229J5s();
        c40229J5s.A05 = AnonymousClass001.A0w();
        c40229J5s.A03 = AnonymousClass001.A0w();
        c40229J5s.A04 = AnonymousClass001.A0w();
        c40229J5s.A02 = AnonymousClass001.A0t();
        c40229J5s.A00 = new HandlerC36827Hdw(mainLooper, c40229J5s, 3);
        c40229J5s.A01 = new C40870JVw();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jpl.A00 = c40229J5s;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = jpl;
    }
}

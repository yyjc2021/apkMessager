package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.RDb, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54594RDb implements InterfaceC55831RqW {
    public static final C54594RDb A00 = new C54594RDb();

    @Override // p000X.InterfaceC55831RqW
    public final InterfaceC55563RkW DNi(Class cls) {
        char cCharAt;
        if (!PMK.class.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0L("Unsupported message type: ".concat(String.valueOf(cls.getName())));
        }
        try {
            Class clsAsSubclass = cls.asSubclass(PMK.class);
            Map map = PMK.zzb;
            if (((PMK) map.get(clsAsSubclass)) == null) {
                try {
                    AbstractC50865Og0.A1S(clsAsSubclass);
                    if (((PMK) map.get(clsAsSubclass)) == null) {
                        C54092Qoa.A04(clsAsSubclass);
                        PMJ pmj = PMJ.zzb;
                        if (pmj == null) {
                            throw AbstractC50863Ofy.A0g();
                        }
                        map.put(clsAsSubclass, pmj);
                    }
                } catch (ClassNotFoundException e) {
                    throw AbstractC50863Ofy.A0h("Class initialization cannot fail.", e);
                }
            }
            PMJ pmj2 = PMJ.zzb;
            RDY rdy = new RDY();
            rdy.A01 = pmj2;
            rdy.A02 = new Object[]{"zzd"};
            int iCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(0);
            if (iCharAt >= 55296) {
                int iA06 = iCharAt & 8191;
                int i = 1;
                int i2 = 13;
                while (true) {
                    int i3 = i + 1;
                    cCharAt = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a".charAt(i);
                    if (cCharAt < '\ud800') {
                        break;
                    }
                    iA06 = AbstractC50863Ofy.A06(cCharAt, i2, iA06);
                    i2 += 13;
                    i = i3;
                }
                iCharAt = (cCharAt << i2) | iA06;
            }
            rdy.A00 = iCharAt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return rdy;
        } catch (Exception e2) {
            throw C18N.A0r("Unable to get message info for ".concat(String.valueOf(cls.getName())), e2);
        }
    }

    @Override // p000X.InterfaceC55831RqW
    public final boolean DNx(Class cls) {
        return PMK.class.isAssignableFrom(cls);
    }
}

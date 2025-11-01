package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class T8F {
    public static SSS A00;

    public static synchronized TSo A00(String str) {
        SS8 ss8;
        SSS sss;
        ss8 = new SS8();
        ss8.A01 = str;
        ss8.A02 = true;
        ss8.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sss = A00;
        if (sss == null) {
            sss = new SSS();
            A00 = sss;
        }
        return (TSo) sss.A01(ss8);
    }
}

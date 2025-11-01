package org.greenrobot.eventbus.android;

import p000X.AbstractC36434HSp;
import p000X.AbstractC50864Ofz;
import p000X.C55137Ras;
import p000X.C55138Rat;
import p000X.InterfaceC55846Rqt;
import p000X.Rl5;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class AndroidComponentsImpl {
    public static final AndroidComponentsImpl A02;
    public final InterfaceC55846Rqt A00;
    public final Rl5 A01;

    static {
        AndroidComponentsImpl androidComponentsImpl;
        if (Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", null).invoke(null, null) != null) {
            try {
                androidComponentsImpl = (AndroidComponentsImpl) AbstractC50864Ofz.A0u(Class.forName("org.greenrobot.eventbus.android.AndroidComponentsImpl"));
            } catch (Throwable unused) {
                androidComponentsImpl = null;
            }
        } else {
            androidComponentsImpl = null;
        }
        A02 = androidComponentsImpl;
    }

    public AndroidComponentsImpl(InterfaceC55846Rqt interfaceC55846Rqt, Rl5 rl5) {
        this.A00 = interfaceC55846Rqt;
        this.A01 = rl5;
    }

    public AndroidComponentsImpl() {
        String strA00 = AbstractC36434HSp.A00(72);
        C55137Ras c55137Ras = new C55137Ras();
        c55137Ras.A00 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this(c55137Ras, new C55138Rat());
    }
}

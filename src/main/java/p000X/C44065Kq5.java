package p000X;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: X.Kq5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C44065Kq5 extends AbstractC1083456u {
    public static final C44065Kq5 A00 = new C44065Kq5();

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(Context context, C118825ig c118825ig, AnonymousClass473 anonymousClass473, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, AbstractC63382tr abstractC63382tr, C1082256e c1082256e, C44065Kq5 c44065Kq5) {
        C43303Kcl c43303Kcl;
        if (C43303Kcl.A00(3, interfaceC09350Kg)) {
            c43303Kcl = (C43303Kcl) interfaceC09350Kg;
            int i = c43303Kcl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43303Kcl.A00 = i - Integer.MIN_VALUE;
            } else {
                c43303Kcl = new C43303Kcl(c44065Kq5, interfaceC09350Kg, 3);
            }
        }
        Object obj = c43303Kcl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43303Kcl.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj2 = c43303Kcl.A01;
            C0AX.A01(obj);
            return obj2;
        }
        C0AX.A01(obj);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C29042Dm4 c29042Dm4 = new C29042Dm4(context, anonymousClass473, c118825ig, c1082256e, arrayListA0t, str, str2, null, 4);
        c43303Kcl.A01 = arrayListA0t;
        c43303Kcl.A00 = 1;
        return AbstractC42681u7.A00(c43303Kcl, abstractC63382tr, c29042Dm4) == c0ay ? c0ay : arrayListA0t;
    }
}

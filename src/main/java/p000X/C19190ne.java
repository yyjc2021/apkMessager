package p000X;

import android.content.Context;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Set;

/* renamed from: X.0ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19190ne {
    public static Set A00;

    public static final synchronized Set A00(Context context) {
        Set setA0x;
        setA0x = A00;
        if (setA0x == null) {
            File fileStreamPath = context.getFileStreamPath("dg_coldstart_experiments");
            C24750yX.A0C(fileStreamPath);
            if (fileStreamPath.exists()) {
                Charset charset = AnonymousClass062.A05;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C0KJ.A02(fileStreamPath, charset, new C24940yw(arrayListA0t, 3));
                setA0x = AbstractC12100Xa.A0x(arrayListA0t);
            } else {
                setA0x = C18170lm.A00;
            }
            A00 = setA0x;
        }
        return setA0x;
    }
}

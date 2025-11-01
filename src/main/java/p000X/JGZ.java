package p000X;

import android.content.Context;
import android.media.AudioManager;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JGZ {
    public static final C41768JnD A00(Context context) {
        C24750yX.A0G(context, 0);
        C41768JnD c41768JnD = C41768JnD.A06;
        if (c41768JnD != null) {
            return c41768JnD;
        }
        C41768JnD c41768JnD2 = new C41768JnD();
        c41768JnD2.A01 = context;
        Object systemService = context.getSystemService("audio");
        C24750yX.A0K(systemService, AbstractC93724aA.A00(45));
        c41768JnD2.A03 = (AudioManager) systemService;
        c41768JnD2.A00 = -1;
        c41768JnD2.A05 = AnonymousClass016.A00(C0RG.A01, C43757Kkf.A01(c41768JnD2, 44));
        List listSynchronizedList = Collections.synchronizedList(AnonymousClass001.A0t());
        C24750yX.A0C(listSynchronizedList);
        c41768JnD2.A04 = listSynchronizedList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41768JnD.A06 = c41768JnD2;
        return c41768JnD2;
    }
}

package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.QbY, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53802QbY {
    public static final C53763Qaa A00(Context context, C51764P1g c51764P1g, File file, List list, List list2) {
        C24750yX.A0G(context, 1);
        C53763Qaa c53763Qaa = new C53763Qaa();
        PfR pfR = PfR.A05;
        C53897QiD c53897QiD = new C53897QiD(file);
        c53897QiD.A03 = c51764P1g;
        C52891PvD c52891PvDA00 = c53897QiD.A00();
        C53936QjG c53936QjG = new C53936QjG(pfR, 0L);
        c53936QjG.A03(c52891PvDA00);
        C53778Qax c53778Qax = new C53778Qax(c53936QjG);
        C53778Qax c53778QaxA01 = A01(context, c51764P1g, file);
        c53763Qaa.A04(c53778Qax);
        A02(pfR, c53763Qaa, list);
        if (c53778QaxA01 != null) {
            c53763Qaa.A04(c53778QaxA01);
            A02(PfR.A02, c53763Qaa, list2);
        }
        return c53763Qaa;
    }

    public static final C53778Qax A01(Context context, C51764P1g c51764P1g, File file) {
        C54552RAn c54552RAn = new C54552RAn(context, false, false);
        Uri uriFromFile = Uri.fromFile(file);
        C24750yX.A0C(uriFromFile);
        if (!c54552RAn.AT2(uriFromFile).A0M) {
            return null;
        }
        PfR pfR = PfR.A02;
        C53897QiD c53897QiD = new C53897QiD(file);
        c53897QiD.A03 = c51764P1g;
        C52891PvD c52891PvDA00 = c53897QiD.A00();
        C53936QjG c53936QjG = new C53936QjG(pfR, 0L);
        c53936QjG.A03(c52891PvDA00);
        return new C53778Qax(c53936QjG);
    }

    public static final void A02(PfR pfR, C53763Qaa c53763Qaa, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C53906QiN c53906QiN = (C53906QiN) it.next();
            c53763Qaa.A01(c53906QiN.A00, pfR, c53906QiN.A01);
        }
    }
}

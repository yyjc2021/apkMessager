package p000X;

import android.media.MediaFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qji, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53951Qji {
    public static final C52552PpL A00(InterfaceC56002Ru5 interfaceC56002Ru5) throws P6E {
        Object next;
        ArrayList arrayListA03 = A03(interfaceC56002Ru5, "audio/");
        if (arrayListA03.isEmpty()) {
            return null;
        }
        Iterator it = arrayListA03.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C52552PpL c52552PpL = (C52552PpL) next;
            String str = c52552PpL.A02;
            boolean zA0V = C24750yX.A0V(str, c52552PpL.A01);
            if (C24750yX.A0W(Pfp.A03.value, zA0V ? 1 : 0, str) || C24750yX.A0W(Pfp.A06.value, zA0V ? 1 : 0, str)) {
                break;
            }
        }
        C52552PpL c52552PpL2 = (C52552PpL) next;
        if (c52552PpL2 == null) {
            throw new P6E(AbstractC50864Ofz.A16("Unsupported audio codec. Contained ", A02(arrayListA03)));
        }
        if (arrayListA03.size() <= 1) {
            return c52552PpL2;
        }
        A02(arrayListA03);
        return c52552PpL2;
    }

    public static final C52552PpL A01(InterfaceC56002Ru5 interfaceC56002Ru5) throws P6I, P6E {
        Object next;
        ArrayList arrayListA03 = A03(interfaceC56002Ru5, "video/");
        if (arrayListA03.isEmpty()) {
            throw new P6I(AbstractC50864Ofz.A16("No video track exception. Track Info List: ", A02(A03(interfaceC56002Ru5, ""))));
        }
        Iterator it = arrayListA03.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C54048Qn3.A05(((C52552PpL) next).A02)) {
                break;
            }
        }
        C52552PpL c52552PpL = (C52552PpL) next;
        if (c52552PpL == null) {
            throw new P6E(AbstractC50864Ofz.A16("Unsupported video codec. Contained ", A02(arrayListA03)));
        }
        if (arrayListA03.size() > 1) {
            A02(arrayListA03);
        }
        return c52552PpL;
    }

    public static final String A02(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((C52552PpL) it.next()).A02);
        }
        int size = list.size();
        Iterator it2 = arrayListA0t.iterator();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (it2.hasNext()) {
            while (true) {
                sbA0k.append(it2.next());
                if (!it2.hasNext()) {
                    break;
                }
                sbA0k.append(", ");
            }
        } else {
            sbA0k.append("null, input is empty");
        }
        return AbstractC10760Rg.A0E(size, " tracks: ", C24750yX.A03(sbA0k));
    }

    public static final ArrayList A03(InterfaceC56002Ru5 interfaceC56002Ru5, String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int iBKb = interfaceC56002Ru5.BKb();
        for (int i = 0; i < iBKb; i++) {
            MediaFormat mediaFormatBKc = interfaceC56002Ru5.BKc(i);
            if (mediaFormatBKc == null) {
                throw AnonymousClass001.A0O();
            }
            String strA0q = AbstractC50863Ofy.A0q(mediaFormatBKc);
            if (strA0q != null && strA0q.startsWith(str)) {
                C52552PpL c52552PpL = new C52552PpL();
                c52552PpL.A02 = strA0q;
                c52552PpL.A01 = mediaFormatBKc;
                c52552PpL.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c52552PpL);
            }
        }
        return arrayListA0t;
    }
}

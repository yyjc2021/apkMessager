package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes6.dex */
public abstract class D2W {
    public static final List A00;
    public static final InterfaceC30072E7j A01;
    public static final InterfaceC30072E7j A02;
    public static final List A03;

    static {
        C28137DNm c28137DNm = C28137DNm.A00;
        A02 = c28137DNm;
        C28136DNl c28136DNl = C28136DNl.A00;
        A01 = c28136DNl;
        A00 = AbstractC16250gj.A1H(CLM.A05, CLM.A09, CLM.A02, CLM.A03);
        A03 = AbstractC16250gj.A1H(c28136DNl, c28137DNm);
    }

    public static final InterfaceC164647mX A00(HighlightsFeedContent highlightsFeedContent) {
        C24750yX.A0G(highlightsFeedContent, 0);
        Iterator it = A03.iterator();
        while (it.hasNext()) {
            InterfaceC164647mX interfaceC164647mXA4i = ((InterfaceC30072E7j) it.next()).A4i(highlightsFeedContent);
            if (interfaceC164647mXA4i != null) {
                return interfaceC164647mXA4i;
            }
        }
        throw new NoSuchElementException(AbstractC93724aA.A00(803));
    }
}

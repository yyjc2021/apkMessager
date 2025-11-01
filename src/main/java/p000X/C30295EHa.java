package p000X;

import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.facebook.messaging.montage.viewer.reaction.MontageMessageReactionViewModel;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableCollection;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.EHa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30295EHa {
    public final LinkedList A00;
    public final C33171Fl8 A01;
    public final EHZ A02;

    public C30295EHa(C33171Fl8 c33171Fl8, EHZ ehz) {
        C24750yX.A0G(c33171Fl8, 2);
        this.A01 = c33171Fl8;
        this.A00 = C18N.A11();
        this.A02 = ehz;
    }

    public final void A00(long j, long j2) {
        ImmutableCollection immutableCollectionAWR;
        float f = j / (j2 * 1.0f);
        Iterator itA0z = C18N.A0z(this.A00);
        while (itA0z.hasNext()) {
            Object next = itA0z.next();
            C24750yX.A0C(next);
            C30352EJk c30352EJk = (C30352EJk) next;
            if (f >= c30352EJk.A00) {
                itA0z.remove();
                EHZ ehz = this.A02;
                UserKey userKey = c30352EJk.A02;
                MontageMessageReaction montageMessageReaction = c30352EJk.A01;
                EGJ egj = ehz.A00;
                if (egj.A0T != null && !egj.A1j() && (immutableCollectionAWR = ((EIJ) ECG.A0t(egj.A0N)).A00(egj.A0T).AWR(userKey)) != null && immutableCollectionAWR.contains(montageMessageReaction)) {
                    egj.A0o.A04();
                    String str = montageMessageReaction.A02;
                    ((MontageViewerReactionsOverlayView) egj.A0o.A01()).A0U(new MontageMessageReactionViewModel(null, userKey, str, ((C22620Aog) egj.A1k.get()).A00(str), 0));
                }
            }
        }
    }
}

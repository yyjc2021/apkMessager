package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.cards.MontageFeedbackOverlay;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.EJm */
/* loaded from: classes7.dex */
public abstract class AbstractC30354EJm {
    public static MontageCard A00(MontageCard montageCard, ImmutableList immutableList, Boolean bool) {
        if (montageCard == null) {
            Preconditions.checkNotNull(montageCard);
            throw C0RU.createAndThrow();
        }
        C56582g3 c56582g3 = new C56582g3(montageCard);
        c56582g3.A08 = montageCard.A08;
        c56582g3.A02 = montageCard.A03;
        c56582g3.A0I = montageCard.A0G;
        c56582g3.A04 = montageCard.A05;
        c56582g3.A0G = montageCard.A04();
        c56582g3.A0L = montageCard.A0J;
        c56582g3.A0K = montageCard.A0I;
        c56582g3.A0D = A02(immutableList, montageCard.A03());
        c56582g3.A09 = montageCard.A09;
        c56582g3.A0A = montageCard.A0A;
        ImmutableList immutableListA01 = montageCard.A0B;
        if (immutableListA01 == null) {
            immutableListA01 = montageCard.A01();
        }
        c56582g3.A0B = immutableListA01;
        ImmutableList immutableListA02 = montageCard.A0C;
        if (immutableListA02 == null) {
            immutableListA02 = montageCard.A02();
        }
        c56582g3.A0C = immutableListA02;
        c56582g3.A0Q = bool.booleanValue();
        c56582g3.A0M = montageCard.A0K;
        c56582g3.A0J = montageCard.A0H;
        c56582g3.A01 = montageCard.A02;
        c56582g3.A0H = montageCard.A0F;
        c56582g3.A0N = montageCard.A0L;
        c56582g3.A05 = montageCard.A00;
        String str = montageCard.A0M;
        if (str != null) {
            c56582g3.A0O = str;
        }
        ImmutableMap immutableMap = montageCard.A0E;
        if (immutableMap != null) {
            c56582g3.A0F = immutableMap;
        }
        Message message = montageCard.A06;
        if (message != null) {
            C5QF c5qfA0k = ECF.A0k(message);
            c5qfA0k.A15 = A02(immutableList, montageCard.A03());
            c56582g3.A06 = AbstractC93734aB.A0g(c5qfA0k);
        }
        return c56582g3.A00();
    }

    @NeverInline
    public static ImmutableList A01(ImmutableList immutableList) {
        Message message;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            MontageCard montageCard = (MontageCard) it.next();
            if (!montageCard.A0O && (message = montageCard.A06) != null) {
                builderA0x.add((Object) message);
            }
        }
        return builderA0x.build();
    }

    public static ImmutableList A02(ImmutableList immutableList, ImmutableList immutableList2) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.addAll(immutableList);
        if (immutableList2 != null) {
            C4GG it = immutableList2.iterator();
            while (it.hasNext()) {
                MontageFeedbackOverlay montageFeedbackOverlay = (MontageFeedbackOverlay) it.next();
                if (montageFeedbackOverlay.A0D != null || montageFeedbackOverlay.A01 != null || montageFeedbackOverlay.A02 != null || montageFeedbackOverlay.A03 != null || montageFeedbackOverlay.A0B != null) {
                    builderA0x.add((Object) montageFeedbackOverlay);
                }
            }
        }
        return builderA0x.build();
    }

    public static boolean A03(MontageCard montageCard) {
        ImmutableList immutableListA01;
        if (montageCard != null && ((immutableListA01 = montageCard.A0B) != null || montageCard.A01() != null)) {
            if ((immutableListA01 != null ? immutableListA01 : montageCard.A01()).size() == 1) {
                if (immutableListA01 == null) {
                    immutableListA01 = montageCard.A01();
                }
                if (ECF.A0j(immutableListA01, 0).A08 != null) {
                    return true;
                }
            }
        }
        return false;
    }
}

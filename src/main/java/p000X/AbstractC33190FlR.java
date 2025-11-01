package p000X;

import com.facebook.messaging.montage.forked.viewer.model.LightWeightReactionModel;
import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.FlR, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33190FlR {
    public static final ImmutableList A00(Collection collection) {
        if (collection == null) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            MontageMessageReaction montageMessageReaction = (MontageMessageReaction) it.next();
            int i = (int) montageMessageReaction.A00;
            String str = montageMessageReaction.A02;
            C2N6.A07(str, "reaction");
            long j = montageMessageReaction.A01;
            LightWeightReactionModel lightWeightReactionModel = new LightWeightReactionModel();
            lightWeightReactionModel.A00 = i;
            C2N6.A07(str, "reaction");
            lightWeightReactionModel.A02 = str;
            lightWeightReactionModel.A01 = j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) lightWeightReactionModel);
        }
        return builder.build();
    }
}

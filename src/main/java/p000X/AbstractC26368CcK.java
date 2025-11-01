package p000X;

import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.CcK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26368CcK {
    public static final ArrayList A00(CL1 cl1, ReactionsSet reactionsSet, List list) {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(list, 0);
        if (reactionsSet != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Emoji emoji = (Emoji) it.next();
                boolean zA01 = reactionsSet.A01(emoji.A00());
                CTJ ctj = new CTJ();
                ctj.A01 = emoji;
                ctj.A02 = zA01;
                ctj.A00 = cl1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0v.add(ctj);
            }
        }
        return arrayListA0v;
    }
}

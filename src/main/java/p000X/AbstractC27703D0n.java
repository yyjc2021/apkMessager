package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.getinfo.AiBotGetInfoEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.D0n, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27703D0n {
    public static final int A00(InlineEntityMetadata inlineEntityMetadata) {
        AiBotGetInfoEntity aiBotGetInfoEntity;
        if (inlineEntityMetadata == null) {
            return 2132026588;
        }
        Collection<List> collectionValues = inlineEntityMetadata.A00.values();
        if (collectionValues != null && collectionValues.isEmpty()) {
            return 2132026588;
        }
        for (List<InlineEntity> list : collectionValues) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (InlineEntity inlineEntity : list) {
                    PhD phD = null;
                    if ((inlineEntity instanceof AiBotGetInfoEntity) && (aiBotGetInfoEntity = (AiBotGetInfoEntity) inlineEntity) != null) {
                        phD = aiBotGetInfoEntity.A01;
                    }
                    if (phD == PhD.RESTAURANT) {
                        return 2132026589;
                    }
                }
            }
        }
        return 2132026588;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    public static final void A01(ThreadKey threadKey, C113225St c113225St, InlineEntityMetadata inlineEntityMetadata) {
        ?? next;
        C24750yX.A0G(c113225St, 2);
        if (threadKey == null || inlineEntityMetadata == null) {
            return;
        }
        AiBotGetInfoEntity aiBotGetInfoEntity = null;
        Collection collectionValues = inlineEntityMetadata.A00.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : collectionValues) {
            Iterator itA10 = AbstractC22353AkE.A10(obj);
            while (true) {
                if (itA10.hasNext()) {
                    next = itA10.next();
                    if (next instanceof AiBotGetInfoEntity) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            aiBotGetInfoEntity = next instanceof AiBotGetInfoEntity ? next : null;
            if (aiBotGetInfoEntity != null) {
                break;
            } else {
                arrayListA0t.add(obj);
            }
        }
        AiBotGetInfoEntity aiBotGetInfoEntity2 = aiBotGetInfoEntity;
        if (aiBotGetInfoEntity2 != null) {
            Pio pioA02 = AbstractC53952Qjk.A02(aiBotGetInfoEntity2.A01);
            C1BN.A09();
            C113225St.A00(null, pioA02, null, EnumC40070Izk.A01, EnumC26019CNt.THREADVIEW, null, threadKey, c113225St, null);
        }
    }
}

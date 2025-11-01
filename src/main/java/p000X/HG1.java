package p000X;

import com.facebook.messaging.montage.model.cards.MontageMessageReaction;
import java.util.Comparator;

/* loaded from: classes7.dex */
public final class HG1 implements Comparator {
    public static final HG1 A00 = new HG1();

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return C24750yX.A01(((MontageMessageReaction) obj).A01, ((MontageMessageReaction) obj2).A01);
    }
}

package p000X;

import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Reaction;
import com.facebook.presence.note.models.MentionData;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ane, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22559Ane implements Comparator {

    /* renamed from: $t */
    public final int f968$t;

    public C22559Ane(int i) {
        this.f968$t = i;
    }

    @NeverInline
    public static List A00(Iterable iterable, int i) {
        return AbstractC12100Xa.A0s(iterable, new C22559Ane(i));
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparableValueOf;
        int iA04;
        Comparable comparableValueOf2;
        long j;
        switch (this.f968$t) {
            case 0:
                C40208J4w c40208J4w = ((C22641Ap3) obj).A04.A00;
                iA04 = Integer.MIN_VALUE;
                comparableValueOf = Integer.valueOf(c40208J4w != null ? c40208J4w.A01 : Integer.MIN_VALUE);
                C40208J4w c40208J4w2 = ((C22641Ap3) obj2).A04.A00;
                if (c40208J4w2 != null) {
                    iA04 = c40208J4w2.A01;
                }
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 1:
                HashMap map = D47.A01;
                Number number = (Number) map.get(obj2);
                Integer numValueOf = number != null ? Integer.valueOf(-number.intValue()) : null;
                Number number2 = (Number) map.get(obj);
                return C06B.A00(numValueOf, number2 != null ? Integer.valueOf(-number2.intValue()) : null);
            case 2:
                comparableValueOf = Integer.valueOf(-((BTF) obj).A00);
                iA04 = -((BTF) obj2).A00;
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 3:
                comparableValueOf = Integer.valueOf(((BTF) obj).A00);
                iA04 = ((BTF) obj2).A00;
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 4:
                comparableValueOf = Long.valueOf(((MagicWord) obj).A01);
                j = ((MagicWord) obj2).A01;
                comparableValueOf2 = Long.valueOf(j);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 5:
                comparableValueOf = ((CZH) obj2).A02;
                comparableValueOf2 = ((CZH) obj).A02;
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 6:
                comparableValueOf = ((BQZ) obj).A06;
                comparableValueOf2 = ((BQZ) obj2).A06;
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 7:
                Object obj3 = ((Map) obj).get("event_timestamp");
                comparableValueOf = obj3 instanceof Long ? (Long) obj3 : null;
                j = Long.MAX_VALUE;
                if (comparableValueOf == null) {
                    comparableValueOf = Long.MAX_VALUE;
                }
                Object obj4 = ((Map) obj2).get("event_timestamp");
                if (!(obj4 instanceof Long) || (comparableValueOf2 = (Long) obj4) == null) {
                    comparableValueOf2 = Long.valueOf(j);
                }
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 8:
            case 9:
                comparableValueOf = Long.valueOf(((C5qI) obj2).A06);
                j = ((C5qI) obj).A06;
                comparableValueOf2 = Long.valueOf(j);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 10:
            case 11:
            case 12:
                comparableValueOf = Long.valueOf(((MsgrQuicksnapArchive) obj2).A00);
                j = ((MsgrQuicksnapArchive) obj).A00;
                comparableValueOf2 = Long.valueOf(j);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 13:
                comparableValueOf = Integer.valueOf(AbstractC22356AkH.A04((C03R) obj));
                iA04 = AbstractC22356AkH.A04((C03R) obj2);
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 14:
                return ((CYM) obj).A02.compareTo(((CYM) obj2).A02);
            case 15:
                comparableValueOf = (String) obj;
                comparableValueOf2 = (String) obj2;
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 16:
            case 17:
                comparableValueOf = Integer.valueOf(((Reaction) obj2).A00);
                iA04 = ((Reaction) obj).A00;
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 18:
                Reaction reaction = (Reaction) AbstractC12100Xa.A0V(((LightweightInteractions) obj2).A01);
                iA04 = 0;
                comparableValueOf = Integer.valueOf(reaction != null ? reaction.A00 : 0);
                Reaction reaction2 = (Reaction) AbstractC12100Xa.A0V(((LightweightInteractions) obj).A01);
                if (reaction2 != null) {
                    iA04 = reaction2.A00;
                }
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 19:
                comparableValueOf = Integer.valueOf(((MentionData) ((C03R) obj2).first).A00);
                iA04 = ((MentionData) ((C03R) obj).first).A00;
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 20:
                comparableValueOf = (Float) ((Map.Entry) obj2).getValue();
                comparableValueOf2 = (Float) ((Map.Entry) obj).getValue();
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 21:
            case 22:
                comparableValueOf = Integer.valueOf(((C39274Il3) obj).A00);
                iA04 = ((C39274Il3) obj2).A00;
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 23:
            case 24:
                comparableValueOf = Integer.valueOf(((MessageReactionCount) obj2).A00);
                iA04 = ((MessageReactionCount) obj).A00;
                comparableValueOf2 = Integer.valueOf(iA04);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            default:
                return 0;
        }
    }
}

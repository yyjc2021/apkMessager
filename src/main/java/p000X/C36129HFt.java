package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.art.ArtAsset;
import com.facebook.messaging.montage.model.art.LazyArtAsset;
import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;
import com.facebook.rtc.tab.viewdata.calllogs.api.CallLog;
import com.google.common.base.Preconditions;
import java.util.Comparator;

/* renamed from: X.HFt */
/* loaded from: classes7.dex */
public final class C36129HFt implements Comparator {

    /* renamed from: $t */
    public final int f2057$t;

    public C36129HFt(int i) {
        this.f2057$t = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:106:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0005 A[ORIG_RETURN, RETURN] */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C30890Edf c30890EdfA0w;
        C30890Edf c30890EdfA0w2;
        long j;
        long j2;
        switch (this.f2057$t) {
            case 0:
                C31639Eq2 c31639Eq2 = (C31639Eq2) obj;
                C31639Eq2 c31639Eq22 = (C31639Eq2) obj2;
                Preconditions.checkNotNull(c31639Eq2.A0w());
                Preconditions.checkNotNull(c31639Eq22.A0w());
                c30890EdfA0w = c31639Eq2.A0w().A0w();
                Preconditions.checkNotNull(c30890EdfA0w);
                c30890EdfA0w2 = c31639Eq22.A0w().A0w();
                Preconditions.checkNotNull(c30890EdfA0w2);
                return Double.compare(c30890EdfA0w2.getDoubleValue(1581128895), c30890EdfA0w.getDoubleValue(1581128895));
            case 1:
                ThreadParticipant threadParticipant = (ThreadParticipant) obj;
                ThreadParticipant threadParticipant2 = (ThreadParticipant) obj2;
                C24750yX.A0I(threadParticipant, threadParticipant2);
                String str = threadParticipant.A05.A0A.A00;
                String str2 = threadParticipant2.A05.A0A.A00;
                if (str == null) {
                    return str2 == null ? 0 : -1;
                }
                if (str2 != null) {
                    return str.compareTo(str2);
                }
                return 1;
            case 2:
                FKP fkp = ((LazyArtAsset) ((ArtAsset) obj)).A00;
                FKP fkp2 = FKP.TEXT;
                FKP fkp3 = ((LazyArtAsset) ((ArtAsset) obj2)).A00;
                return fkp == fkp2 ? fkp3 == fkp2 ? 0 : 1 : fkp3 == fkp2 ? -1 : 0;
            case 3:
                SavedReplyItem savedReplyItem = (SavedReplyItem) obj;
                SavedReplyItem savedReplyItem2 = (SavedReplyItem) obj2;
                C24750yX.A0I(savedReplyItem, savedReplyItem2);
                Long l = savedReplyItem.A01;
                boolean z = false;
                if (l != null) {
                    if (AnonymousClass001.A06() - l.longValue() <= 86400) {
                        z = true;
                    }
                }
                Long l2 = savedReplyItem2.A01;
                boolean z2 = false;
                if (l2 != null) {
                    if (AnonymousClass001.A06() - l2.longValue() <= 86400) {
                        z2 = true;
                    }
                }
                if (z2 ^ z) {
                    return z ? -1 : 1;
                }
                long jA0A = AbstractC93754aD.A0A(savedReplyItem2.A05);
                Long l3 = savedReplyItem.A05;
                return (int) (jA0A - (l3 != null ? l3.longValue() : 0L));
            case 4:
                return C06B.A00((Double) ((C03R) obj2).second, (Double) ((C03R) obj).second);
            case 5:
                return ((ThreadSummary) obj).A0N < ((ThreadSummary) obj2).A0N ? 1 : -1;
            case 6:
                j = ((ThreadSummary) obj).A0N;
                j2 = ((ThreadSummary) obj2).A0N;
                if (j <= j2) {
                    return -1;
                }
                if (j < j2) {
                    return 1;
                }
                break;
            case 7:
                j = ((CallLog) obj).A00;
                j2 = ((CallLog) obj2).A00;
                if (j <= j2) {
                }
                break;
            case 8:
                C31639Eq2 c31639Eq23 = (C31639Eq2) obj;
                C31639Eq2 c31639Eq24 = (C31639Eq2) obj2;
                AnonymousClass066.A00(c31639Eq23.A0w());
                AnonymousClass066.A00(c31639Eq24.A0w());
                c30890EdfA0w = c31639Eq23.A0w().A0w();
                AnonymousClass066.A00(c30890EdfA0w);
                c30890EdfA0w2 = c31639Eq24.A0w().A0w();
                AnonymousClass066.A00(c30890EdfA0w2);
                return Double.compare(c30890EdfA0w2.getDoubleValue(1581128895), c30890EdfA0w.getDoubleValue(1581128895));
        }
    }
}

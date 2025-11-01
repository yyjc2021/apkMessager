package p000X;

import android.util.Pair;
import com.facebook.messaging.deliveryreceipt.RowReceiptParticipant;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.rsys.audio.gen.AudioStream;
import com.facebook.rsys.video.gen.VideoStream;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/* renamed from: X.8ri */
/* loaded from: classes5.dex */
public final class C187398ri implements Comparator {

    /* renamed from: $t */
    public final int f497$t;

    public C187398ri(int i) {
        this.f497$t = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparableValueOf;
        long j;
        int i;
        int i2;
        int i3;
        Comparable comparableValueOf2;
        int i4;
        int i5;
        switch (this.f497$t) {
            case 0:
                i = ((C111305Js) obj).A01;
                i2 = ((C111305Js) obj2).A01;
                return i - i2;
            case 1:
                return Float.compare(((C111305Js) obj).A00, ((C111305Js) obj2).A00);
            case 2:
                return ((String) ((Pair) obj).first).compareTo((String) ((Pair) obj2).first);
            case 3:
                return Long.signum(AnonymousClass001.A07(((Map.Entry) obj).getValue()) - AnonymousClass001.A07(((Map.Entry) obj2).getValue()));
            case 4:
            default:
                return 0;
            case 5:
                RowReceiptParticipant rowReceiptParticipant = (RowReceiptParticipant) obj;
                RowReceiptParticipant rowReceiptParticipant2 = (RowReceiptParticipant) obj2;
                long j2 = rowReceiptParticipant.A00;
                long j3 = rowReceiptParticipant2.A00;
                if (j2 < j3) {
                    return 1;
                }
                if (j2 <= j3) {
                    return ParticipantInfo.A0S.compare(rowReceiptParticipant.A01, rowReceiptParticipant2.A01);
                }
                return -1;
            case 6:
                C114895am c114895am = (C114895am) obj2;
                comparableValueOf = Long.valueOf(c114895am.A03 + c114895am.A02);
                C114895am c114895am2 = (C114895am) obj;
                j = c114895am2.A03 + c114895am2.A02;
                comparableValueOf2 = Long.valueOf(j);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 7:
            case 8:
                comparableValueOf = Integer.valueOf(((AudioStream) obj).type);
                i3 = ((AudioStream) obj2).type;
                comparableValueOf2 = Integer.valueOf(i3);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 9:
            case 10:
                comparableValueOf = Integer.valueOf(((VideoStream) obj).streamInfo.streamType);
                i3 = ((VideoStream) obj2).streamInfo.streamType;
                comparableValueOf2 = Integer.valueOf(i3);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 11:
                C52A c52a = (C52A) obj;
                C52A c52a2 = (C52A) obj2;
                int i6 = c52a.A01;
                int i7 = c52a2.A01;
                if (i6 < i7) {
                    return -1;
                }
                if (i6 > i7 || (i4 = c52a.A00) < (i5 = c52a2.A00)) {
                    return 1;
                }
                return i4 > i5 ? -1 : 0;
            case 12:
                List list = C6SJ.A00;
                i = ((C6SI) obj).A01;
                i2 = ((C6SI) obj2).A01;
                return i - i2;
            case 13:
                comparableValueOf = Long.valueOf(((AbstractC187088rA) ((InterfaceC164647mX) obj)).A01);
                j = ((AbstractC187088rA) ((InterfaceC164647mX) obj2)).A01;
                comparableValueOf2 = Long.valueOf(j);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 14:
                return ((Comparable) obj).compareTo(obj2);
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (11 - this.f497$t != 0) {
            return super.equals(obj);
        }
        return false;
    }
}

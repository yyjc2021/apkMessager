package p000X;

import android.util.Pair;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Comparator;
import java.util.Map;

/* renamed from: X.2se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C62702se implements Comparator {

    /* renamed from: $t */
    public final int f190$t;

    public C62702se(int i) {
        this.f190$t = i;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparableValueOf;
        Comparable comparableValueOf2;
        int length;
        int length2;
        long j;
        long j2;
        switch (this.f190$t) {
            case 0:
                length = ((C2QI) obj).A01;
                length2 = ((C2QI) obj2).A01;
                return length - length2;
            case 1:
                C461220v c461220v = (C461220v) obj;
                C461220v c461220v2 = (C461220v) obj2;
                synchronized (c461220v) {
                    j = c461220v.A00;
                }
                synchronized (c461220v2) {
                    j2 = c461220v2.A00;
                }
                return (j > j2 ? 1 : (j == j2 ? 0 : -1));
            case 2:
                length = ((String) ((Pair) obj2).first).length();
                length2 = ((String) ((Pair) obj).first).length();
                return length - length2;
            case 3:
                comparableValueOf = (Integer) ((Map.Entry) obj).getKey();
                comparableValueOf2 = (Integer) ((Map.Entry) obj2).getKey();
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 4:
                comparableValueOf = (Float) ((Map.Entry) obj2).getValue();
                comparableValueOf2 = (Float) ((Map.Entry) obj).getValue();
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 5:
                j = ((ThreadParticipant) obj).A03;
                j2 = ((ThreadParticipant) obj2).A03;
                return (j > j2 ? 1 : (j == j2 ? 0 : -1));
            case 6:
                HeterogeneousMap heterogeneousMapA00 = ((C56462fd) obj2).A00();
                AnonymousClass289 anonymousClass289 = TrayListItemNotesMetadata.A01;
                TrayListItemNotesMetadata trayListItemNotesMetadata = (TrayListItemNotesMetadata) heterogeneousMapA00.A00(anonymousClass289);
                comparableValueOf = Boolean.valueOf(AnonymousClass001.A1S(trayListItemNotesMetadata != null ? trayListItemNotesMetadata.A00 : null));
                TrayListItemNotesMetadata trayListItemNotesMetadata2 = (TrayListItemNotesMetadata) ((C56462fd) obj).A00().A00(anonymousClass289);
                comparableValueOf2 = Boolean.valueOf((trayListItemNotesMetadata2 == null || trayListItemNotesMetadata2.A00 == null) ? false : true);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 7:
                C1q6 c1q6 = (C1q6) obj;
                C1q6 c1q62 = (C1q6) obj2;
                C24750yX.A0G(c1q6, 0);
                C24750yX.A0G(c1q62, 1);
                int iOrdinal = c1q6.ordinal();
                length = 4;
                if (iOrdinal != 9) {
                    if (iOrdinal == 8) {
                        length = 3;
                    } else if (iOrdinal != 7) {
                        length = 1;
                        if (iOrdinal != 6) {
                            length = 0;
                        }
                    } else {
                        length = 2;
                    }
                }
                int iOrdinal2 = c1q62.ordinal();
                length2 = 4;
                if (iOrdinal2 != 9) {
                    if (iOrdinal2 == 8) {
                        length2 = 3;
                    } else if (iOrdinal2 != 7) {
                        length2 = 1;
                        if (iOrdinal2 != 6) {
                            length2 = 0;
                        }
                    } else {
                        length2 = 2;
                    }
                }
                return length - length2;
            case 8:
                length = ((PicSquareUrlWithSize) obj).size;
                length2 = ((PicSquareUrlWithSize) obj2).size;
                return length - length2;
            case 9:
                comparableValueOf = Integer.valueOf(((C30551Oj) obj).A00);
                comparableValueOf2 = Integer.valueOf(((C30551Oj) obj2).A00);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            default:
                return 0;
        }
    }
}

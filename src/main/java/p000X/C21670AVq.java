package p000X;

import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import java.io.File;
import java.util.Comparator;

/* renamed from: X.AVq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21670AVq implements Comparator {

    /* renamed from: $t */
    public final int f834$t;

    public C21670AVq(int i) {
        this.f834$t = i;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Integer numValueOf;
        int iOrdinal;
        switch (this.f834$t) {
            case 0:
                long jLastModified = ((File) obj).lastModified();
                long jLastModified2 = ((File) obj2).lastModified();
                if (jLastModified != jLastModified2) {
                    return jLastModified < jLastModified2 ? 1 : -1;
                }
                return 0;
            case 1:
                numValueOf = Integer.valueOf(((EnumC113145Sj) obj).ordinal());
                iOrdinal = ((EnumC113145Sj) obj2).ordinal();
                break;
            case 2:
                numValueOf = Integer.valueOf(((MessageReactionCount) obj2).A00);
                iOrdinal = ((MessageReactionCount) obj).A00;
                break;
            default:
                return 0;
        }
        return C06B.A00(numValueOf, Integer.valueOf(iOrdinal));
    }
}

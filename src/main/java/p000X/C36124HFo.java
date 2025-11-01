package p000X;

import com.facebook.messaging.media.folder.Folder;
import java.util.Comparator;

/* renamed from: X.HFo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36124HFo implements Comparator {
    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Folder folder = (Folder) obj;
        Folder folder2 = (Folder) obj2;
        boolean zA0V = C24750yX.A0V(folder, folder2);
        long j = folder.A01;
        long j2 = folder2.A01;
        if (j == j2) {
            return folder.A03.compareTo(folder2.A03);
        }
        if (j > j2) {
            return -1;
        }
        return zA0V ? 1 : 0;
    }
}

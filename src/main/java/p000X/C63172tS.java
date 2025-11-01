package p000X;

import android.util.Pair;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.tray.model.metadata.montage.TrayListItemMontageMetadata;
import com.facebook.messaging.tray.model.metadata.notes.TrayListItemNotesMetadata;
import com.facebook.messaging.tray.plugins.processor.vmrank.LoaderResultValueModelRankingProcessor;
import com.facebook.msys.mci.FileManager;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Comparator;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.2tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63172tS implements Comparator {

    /* renamed from: $t */
    public final int f222$t;
    public final Object A00;

    public C63172tS(Function2 function2) {
        this.f222$t = 0;
        C24750yX.A0G(function2, 1);
        this.A00 = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        boolean z;
        Comparable comparableValueOf;
        TrayListItemMontageMetadata trayListItemMontageMetadata;
        Comparable comparableValueOf2;
        TrayListItemMontageMetadata trayListItemMontageMetadata2;
        switch (this.f222$t) {
            case 0:
                return ((Number) ((Function2) this.A00).invoke(obj, obj2)).intValue();
            case 1:
                C40191pC c40191pC = (C40191pC) this.A00;
                return c40191pC.A02.AbB(obj2.getClass()) - c40191pC.A02.AbB(obj.getClass());
            case 2:
                return ((Long) ((Pair) obj).second).compareTo((Long) ((Pair) obj2).second);
            case 3:
                int iCompare = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                HeterogeneousMap heterogeneousMapA00 = ((C56462fd) obj2).A00();
                AnonymousClass289 anonymousClass289 = TrayListItemNotesMetadata.A01;
                TrayListItemNotesMetadata trayListItemNotesMetadata = (TrayListItemNotesMetadata) heterogeneousMapA00.A00(anonymousClass289);
                if ((trayListItemNotesMetadata != null ? trayListItemNotesMetadata.A00 : null) != null || (trayListItemMontageMetadata2 = (TrayListItemMontageMetadata) heterogeneousMapA00.A00(TrayListItemMontageMetadata.A01)) == null) {
                    z = false;
                    comparableValueOf = Boolean.valueOf(z);
                    HeterogeneousMap heterogeneousMapA002 = ((C56462fd) obj).A00();
                    TrayListItemNotesMetadata trayListItemNotesMetadata2 = (TrayListItemNotesMetadata) heterogeneousMapA002.A00(anonymousClass289);
                    comparableValueOf2 = Boolean.valueOf(((trayListItemNotesMetadata2 == null && trayListItemNotesMetadata2.A00 != null) || (trayListItemMontageMetadata = (TrayListItemMontageMetadata) heterogeneousMapA002.A00(TrayListItemMontageMetadata.A01)) == null || trayListItemMontageMetadata.A00 == null) ? false : true);
                    break;
                } else {
                    MontageBucketPreview montageBucketPreview = trayListItemMontageMetadata2.A00;
                    z = true;
                    if (montageBucketPreview == null) {
                    }
                    comparableValueOf = Boolean.valueOf(z);
                    HeterogeneousMap heterogeneousMapA0022 = ((C56462fd) obj).A00();
                    TrayListItemNotesMetadata trayListItemNotesMetadata22 = (TrayListItemNotesMetadata) heterogeneousMapA0022.A00(anonymousClass289);
                    if (trayListItemNotesMetadata22 == null) {
                        comparableValueOf2 = Boolean.valueOf(((trayListItemNotesMetadata22 == null && trayListItemNotesMetadata22.A00 != null) || (trayListItemMontageMetadata = (TrayListItemMontageMetadata) heterogeneousMapA0022.A00(TrayListItemMontageMetadata.A01)) == null || trayListItemMontageMetadata.A00 == null) ? false : true);
                    } else {
                        comparableValueOf2 = Boolean.valueOf(((trayListItemNotesMetadata22 == null && trayListItemNotesMetadata22.A00 != null) || (trayListItemMontageMetadata = (TrayListItemMontageMetadata) heterogeneousMapA0022.A00(TrayListItemMontageMetadata.A01)) == null || trayListItemMontageMetadata.A00 == null) ? false : true);
                    }
                }
                break;
            case 4:
                C0M4 c0m4 = ((LoaderResultValueModelRankingProcessor) this.A00).A03.A00;
                C56682gM c56682gM = (C56682gM) c0m4.get();
                String str = ((C56462fd) obj2).A00.A17;
                C24750yX.A0C(str);
                C56692gN c56692gNA04 = c56682gM.A04(str);
                comparableValueOf = Double.valueOf(c56692gNA04 == null ? 0.0d : c56692gNA04.A00);
                C56682gM c56682gM2 = (C56682gM) c0m4.get();
                String str2 = ((C56462fd) obj).A00.A17;
                C24750yX.A0C(str2);
                C56692gN c56692gNA042 = c56682gM2.A04(str2);
                comparableValueOf2 = Double.valueOf(c56692gNA042 == null ? 0.0d : c56692gNA042.A00);
                break;
            default:
                Map map = (Map) this.A00;
                boolean z2 = FileManager.sInitialized;
                Object obj3 = map.get(obj2);
                C06D.A02(obj3);
                long jA07 = AnonymousClass001.A07(obj3);
                Object obj4 = map.get(obj);
                C06D.A02(obj4);
                return (jA07 > AnonymousClass001.A07(obj4) ? 1 : (jA07 == AnonymousClass001.A07(obj4) ? 0 : -1));
        }
        return C06B.A00(comparableValueOf, comparableValueOf2);
    }

    public C63172tS(Object obj, int i) {
        this.f222$t = i;
        this.A00 = obj;
    }
}

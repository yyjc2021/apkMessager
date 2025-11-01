package p000X;

import android.net.Uri;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;

/* loaded from: classes7.dex */
public abstract class GGQ {
    public static Integer A00(Uri uri) {
        Integer numA01 = A01(uri);
        if (numA01 != null) {
            return numA01;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Scheme not recognized: ", uri.getScheme(), " URI : ", uri.toString()));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static Integer A01(Uri uri) {
        if (uri.getScheme() != null) {
            String scheme = uri.getScheme();
            switch (scheme.hashCode()) {
                case 3143036:
                    if (scheme.equals("file")) {
                        return C0RG.A01;
                    }
                    break;
                case 3213448:
                    if (scheme.equals("http")) {
                        return C0RG.A0C;
                    }
                    break;
                case 3361600:
                    if (scheme.equals(DGWRegionHintManager.SERVICE_KEY_MSYS)) {
                        return C0RG.A0N;
                    }
                    break;
                case 99617003:
                    if (scheme.equals("https")) {
                        return C0RG.A0Y;
                    }
                    break;
                case 951530617:
                    if (scheme.equals("content")) {
                        return C0RG.A00;
                    }
                    break;
            }
        }
        return null;
    }
}

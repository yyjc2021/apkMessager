package p000X;

import android.R;
import android.content.Context;
import com.facebook.orca.R$color.C01872;

/* renamed from: X.Fq4, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33465Fq4 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static int A00(Context context, String str) {
        int i;
        if (str != null) {
            switch (str.hashCode()) {
                case -1680910220:
                    if (str.equals("YELLOW")) {
                        i = C01872._name_removed__res_0x7f180206;
                        return context.getColor(i);
                    }
                    break;
                case -177779033:
                    if (str.equals("ROBOTEXT_GREY")) {
                        i = C01872._name_removed__res_0x7f1800df;
                        return context.getColor(i);
                    }
                    break;
                case 81009:
                    if (str.equals("RED")) {
                        i = C01872._name_removed__res_0x7f1801f0;
                        return context.getColor(i);
                    }
                    break;
                case 2041946:
                    if (str.equals("BLUE")) {
                        return C41962JsX.A00(context);
                    }
                    break;
                case 2656927:
                    if (str.equals("WASH")) {
                        i = C01872._name_removed__res_0x7f180140;
                        return context.getColor(i);
                    }
                    break;
                case 68081379:
                    if (str.equals("GREEN")) {
                        i = C01872._name_removed__res_0x7f1801dd;
                        return context.getColor(i);
                    }
                    break;
                case 82564105:
                    if (str.equals("WHITE")) {
                        i = R.color.white;
                        return context.getColor(i);
                    }
                    break;
                case 305703048:
                    if (str.equals("LIGHT_GREY")) {
                        i = C01872._name_removed__res_0x7f18004c;
                        return context.getColor(i);
                    }
                    break;
                case 963677704:
                    if (str.equals("DARK_GREY")) {
                        i = C01872._name_removed__res_0x7f18004d;
                        return context.getColor(i);
                    }
                    break;
            }
        }
        return C41601rw.A02.A02(context);
    }
}

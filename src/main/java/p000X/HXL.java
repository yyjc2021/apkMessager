package p000X;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.messaging.montage.forked.viewer.model.StoryBackgroundInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public abstract class HXL {
    public static final int[] A00;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = -13947596;
        iArrA1Z[1] = -15527149;
        A00 = iArrA1Z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Drawable A00(StoryBackgroundInfo storyBackgroundInfo) {
        GradientDrawable.Orientation orientation;
        if (storyBackgroundInfo == null) {
            return new GradientDrawable(GradientDrawable.Orientation.TL_BR, A00);
        }
        ImmutableList immutableList = storyBackgroundInfo.A00;
        int size = immutableList.size();
        boolean zA1T = C18O.A1T(size);
        if (!zA1T) {
            Preconditions.checkArgument(zA1T, "There should be one or more colors %d", size);
            throw C0RU.createAndThrow();
        }
        if (size == 1) {
            return AbstractC22352AkD.A06(Color.parseColor(AbstractC10760Rg.A0N(C18N.A0w(immutableList, 0), '#')));
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(Integer.valueOf(Color.parseColor(AbstractC10760Rg.A0N((String) it.next(), '#'))));
        }
        int[] iArrA18 = AbstractC12100Xa.A18(arrayListA1R);
        String strA00 = storyBackgroundInfo.A00();
        C24750yX.A0C(strA00);
        switch (strA00.hashCode()) {
            case -1196165855:
                if (!strA00.equals("BOTTOM_TOP")) {
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                    break;
                } else {
                    orientation = GradientDrawable.Orientation.BOTTOM_TOP;
                    break;
                }
            case -873241494:
                if (strA00.equals("RIGHT_LEFT")) {
                    orientation = GradientDrawable.Orientation.RIGHT_LEFT;
                    break;
                }
                break;
            case -434150460:
                if (strA00.equals("LEFT_RIGHT")) {
                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                    break;
                }
                break;
            case 63310483:
                if (strA00.equals("BL_TR")) {
                    orientation = GradientDrawable.Orientation.BL_TR;
                    break;
                }
                break;
            case 63489223:
                if (strA00.equals("BR_TL")) {
                    orientation = GradientDrawable.Orientation.BR_TL;
                    break;
                }
                break;
            case 79933303:
                if (strA00.equals("TL_BR")) {
                    orientation = GradientDrawable.Orientation.TL_BR;
                    break;
                }
                break;
            case 80112043:
                if (strA00.equals("TR_BL")) {
                    orientation = GradientDrawable.Orientation.TR_BL;
                    break;
                }
                break;
        }
        return new GradientDrawable(orientation, iArrA18);
    }
}

package p000X;

import com.facebook.p104rp.omnigrid.builder.GridLayoutOutputBuilder;
import com.facebook.p104rp.omnigrid.marlogrid.MarloGridNative;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;

/* renamed from: X.8xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC190028xH {
    public static final C8H8 A00(GridLayoutInput gridLayoutInput) {
        C203659lA c203659lA = MarloGridNative.Companion;
        GridLayoutOutputBuilder gridLayoutOutputBuilder = new GridLayoutOutputBuilder(gridLayoutInput);
        MarloGridNative.jni_computeMarloGridLayout(gridLayoutInput, gridLayoutOutputBuilder);
        return gridLayoutOutputBuilder.build();
    }
}

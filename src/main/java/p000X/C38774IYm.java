package p000X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.IYm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38774IYm extends AbstractC37605Hte {
    public static final String __redex_internal_original_name = "ListFolderItemViewHolder";
    public Context A00;
    public View A01;
    public TextView A02;
    public TextView A03;
    public CallerContext A04;
    public ImageViewWithAspectRatio A05;
    public C78303kQ A06;
    public MigColorScheme A07;
    public Integer A08;

    public static void A00(C38774IYm c38774IYm) {
        c38774IYm.A05.A00(1.0f);
        View view = c38774IYm.A01;
        Integer num = c38774IYm.A08;
        AbstractC165617oR.A11(view, num != null ? num.intValue() : c38774IYm.A07.BHB());
        AbstractC22355AkG.A16(c38774IYm.A02, c38774IYm.A07);
        ECG.A1B(c38774IYm.A03, c38774IYm.A07);
    }
}

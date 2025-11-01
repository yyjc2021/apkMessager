package p000X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.lang.ref.SoftReference;
import java.util.Queue;

/* loaded from: classes8.dex */
public final class K4Y implements CallerContextable {
    public static final CallerContext A0Q = CallerContext.A06(K4Y.class);
    public static final String __redex_internal_original_name = "ThumbnailViewController";
    public int A00;
    public Context A01;
    public View A02;
    public ImageView A03;
    public FbUserSession A04;
    public C78543ks A05;
    public InterfaceC84623wX A06;
    public ImageViewWithAspectRatio A07;
    public C4KU A08;
    public C78303kQ A09;
    public JQ1 A0A;
    public IEH A0B;
    public C37863HzA A0C;
    public C81463qK A0D;
    public C33170Fl7 A0E;
    public MediaResource A0F;
    public C43961wV A0G;
    public Integer A0H;
    public SoftReference A0I;
    public Queue A0J;
    public InterfaceC12750aj A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public int[] A0P;

    public static C40821JTx A00(K4Y k4y) {
        SoftReference softReference = k4y.A0I;
        if (softReference == null) {
            return null;
        }
        int[] iArr = k4y.A0P;
        int i = k4y.A00;
        ImageView.ScaleType scaleType = k4y.A06 == InterfaceC84623wX.A01 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER;
        C40821JTx c40821JTx = new C40821JTx();
        c40821JTx.A05 = softReference;
        c40821JTx.A02 = null;
        c40821JTx.A04 = null;
        c40821JTx.A06 = iArr;
        c40821JTx.A00 = 0.0f;
        c40821JTx.A03 = scaleType;
        c40821JTx.A01 = i;
        return c40821JTx;
    }
}

package p000X;

import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.media.viewer.photo.ZoomablePhotoMessageVitoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.orca.R;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;

/* renamed from: X.IkF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39242IkF extends HTS implements CallerContextable {
    public static final CallerContext A0L = CallerContext.A08(C39242IkF.class, "photo_message_view");
    public static final String __redex_internal_original_name = "PhotoMessageView";
    public ImageView A00;
    public FbUserSession A01;
    public C53G A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public JQ7 A09;
    public C38775IYn A0A;
    public JMN A0B;
    public ZoomablePhotoMessageVitoView A0C;
    public ThreadKey A0D;
    public QuickPerformanceLogger A0E;
    public boolean A0F;
    public boolean A0G;
    public MediaMessageItem A0H;
    public Map A0I;
    public boolean A0J;
    public boolean A0K;

    public static final void A00(C39242IkF c39242IkF, boolean z) {
        c39242IkF.A0G = z;
        c39242IkF.A00.setVisibility(AbstractC36437HSs.A04(z ? 1 : 0));
        MediaMessageItem mediaMessageItem = c39242IkF.A0H;
        if (mediaMessageItem != null) {
            c39242IkF.A01(mediaMessageItem, c39242IkF.A0I, c39242IkF.A0K, c39242IkF.A0J);
        }
    }

    public final void A01(MediaMessageItem mediaMessageItem, Map map, boolean z, boolean z2) {
        C24750yX.A0G(mediaMessageItem, 0);
        this.A0H = mediaMessageItem;
        this.A0J = z2;
        this.A0K = z;
        this.A0I = map;
        String strAyR = mediaMessageItem.AyR();
        CallerContext callerContextA00 = strAyR == null ? A0L : AbstractC40434JEd.A00(A0L, strAyR);
        C273418w.A0G(this.A03);
        setTag(R.id._name_removed__res_0x7f0b0104, callerContextA00);
        C273418w.A0E(this.A06).execute(new KZQ(callerContextA00, this, mediaMessageItem, map, z, z2));
    }
}

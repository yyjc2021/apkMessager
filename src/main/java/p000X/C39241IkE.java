package p000X;

import android.text.Spannable;
import android.view.GestureDetector;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.business.inboxads.common.InboxAdsMediaInfo;
import com.facebook.messaging.business.inboxads.mediaviewer.GalleryItemView;
import com.facebook.widget.text.BetterTextView;

/* renamed from: X.IkE, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39241IkE extends HTS implements CallerContextable {
    public static final CallerContext A08 = CallerContext.A06(C39241IkE.class);
    public static final String __redex_internal_original_name = "InboxAdsMediaViewerGalleryItemView";
    public Spannable A00;
    public GestureDetector A01;
    public C37855Hyu A02;
    public InboxAdsMediaInfo A03;
    public GalleryItemView A04;
    public C40719JPm A05;
    public BetterTextView A06;
    public Integer A07;

    public static void A00(Spannable spannable, C39241IkE c39241IkE, BetterTextView betterTextView, String str) {
        Integer num = c39241IkE.A07;
        Integer num2 = C0RG.A01;
        if (num == num2) {
            betterTextView.setText(str);
            c39241IkE.A04.setAlpha(0.6f);
            c39241IkE.A07 = C0RG.A0C;
        } else if (num == C0RG.A0C) {
            betterTextView.setScrollY(0);
            betterTextView.setText(spannable);
            c39241IkE.A04.setAlpha(1.0f);
            c39241IkE.A07 = num2;
        }
    }
}

package p000X;

import android.os.Bundle;
import com.facebook.messaging.publicchats.messageaspage.components.JoinAsPageForUnjoinedChannelBottomsheet;

/* loaded from: classes5.dex */
public final class AV9 implements Runnable {
    public static final String __redex_internal_original_name = "MessageAsPageBottomSheetForUnjoinedChannelEventHandler$maybeLaunchMessageAsPageBottomSheetForUnjoinedChannel$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ AnonymousClass967 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public AV9(AnonymousClass967 anonymousClass967, String str, String str2, String str3, long j) {
        this.A00 = j;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = str3;
        this.A01 = anonymousClass967;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C202879jp c202879jp = JoinAsPageForUnjoinedChannelBottomsheet.A06;
        long j = this.A00;
        String str = this.A03;
        String str2 = this.A02;
        String str3 = this.A04;
        C0X0 c0x0BH4 = this.A01.A03.BH4();
        C18P.A1I(str, str2);
        JoinAsPageForUnjoinedChannelBottomsheet joinAsPageForUnjoinedChannelBottomsheet = new JoinAsPageForUnjoinedChannelBottomsheet();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putLong("thread_id", j);
        AbstractC165637oT.A13(bundleA0G, joinAsPageForUnjoinedChannelBottomsheet, str, str2, str3);
        joinAsPageForUnjoinedChannelBottomsheet.A0x(c0x0BH4, "JoinAsPageBottomsheet");
    }
}

package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.messaging.business.inboxads.common.InboxAdsImage;
import com.facebook.messaging.business.inboxads.common.InboxAdsVideo;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.5oG */
/* loaded from: classes4.dex */
public final class C121735oG {
    public final C36831iR A00 = (C36831iR) C272118f.A01(65892);
    public final C121745oH A01 = (C121745oH) AbstractC272018e.A05(49470);

    @NeverInline
    public C121735oG() {
    }

    public static Uri A00(ImmutableList.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            builder.add((Object) str2);
            return null;
        }
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }

    public static InboxAdsVideo A01(C127015yg c127015yg, C127025yh c127025yh, ImmutableList.Builder builder) {
        boolean z;
        String strA0n;
        if (c127015yg != null) {
            Uri uri = null;
            Uri uri2 = null;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            String str = "";
            String strA0m = c127015yg.A0m();
            if (strA0m == null) {
                builder.add("displayInfo.video.id");
                z = true;
            } else {
                str = strA0m;
                z = false;
            }
            Uri uriA00 = A00(builder, c127015yg.A0t(752641086), "displayInfo.video.playableUrl");
            if (uriA00 == null) {
                z = true;
            } else {
                uri2 = uriA00;
                hashSetA0x = AbstractC93764aE.A0e(TraceFieldType.Uri, hashSetA0x, hashSetA0x);
            }
            String strA0t = c127015yg.A0t(1799469729);
            if (strA0t != null) {
                try {
                    Uri uriA04 = C0C4.A04(strA0t);
                    if (uriA04 != null) {
                        uri = uriA04;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
            }
            String strA0t2 = c127015yg.A0t(1128191036);
            HT4 ht4 = (HT4) c127015yg.A0R(C127035yi.class, -600674921);
            InboxAdsImage inboxAdsImage = null;
            if (ht4 != null && (strA0n = ht4.A0n()) != null) {
                try {
                    Uri uriA042 = C0C4.A04(strA0n);
                    if (uriA042 != null) {
                        int intValue = ht4.getIntValue(-1221029593);
                        int intValue2 = ht4.getIntValue(113126854);
                        C7ZP c7zp = new C7ZP();
                        c7zp.A00 = intValue;
                        c7zp.A00(uriA042);
                        c7zp.A01 = intValue2;
                        inboxAdsImage = new InboxAdsImage(c7zp);
                    }
                } catch (SecurityException | UnsupportedOperationException unused2) {
                }
            }
            int intValue3 = c127015yg.getIntValue(115581542);
            int intValue4 = c127015yg.getIntValue(-281351633);
            int intValue5 = c127015yg.getIntValue(-102270099);
            int intValue6 = c127015yg.getIntValue(753054417);
            boolean booleanValue = c127015yg.getBooleanValue(1850247337);
            int intValue7 = c127015yg.getIntValue(801632180);
            if (c127025yh == null) {
                builder.add("displayInfo.videoAutoplayStyleInfo");
            } else {
                boolean booleanValue2 = c127025yh.getBooleanValue(1555928294);
                boolean booleanValue3 = c127025yh.getBooleanValue(1556527769);
                String strA0t3 = c127025yh.A0t(-1262285389) != null ? c127025yh.A0t(-1262285389) : "";
                C2N6.A07(strA0t3, "autoplayCellGatingResult");
                String strA0t4 = c127025yh.A0t(-70074842) != null ? c127025yh.A0t(-70074842) : "";
                C2N6.A07(strA0t4, "autoplayWifiGatingResult");
                if (!z) {
                    InboxAdsVideo inboxAdsVideo = new InboxAdsVideo();
                    inboxAdsVideo.A00 = intValue4;
                    C2N6.A07(strA0t3, "autoplayCellGatingResult");
                    inboxAdsVideo.A08 = strA0t3;
                    C2N6.A07(strA0t4, "autoplayWifiGatingResult");
                    inboxAdsVideo.A09 = strA0t4;
                    inboxAdsVideo.A01 = intValue5;
                    inboxAdsVideo.A0D = booleanValue2;
                    inboxAdsVideo.A0E = booleanValue3;
                    inboxAdsVideo.A07 = inboxAdsImage;
                    inboxAdsVideo.A0A = strA0t2;
                    inboxAdsVideo.A02 = intValue3;
                    inboxAdsVideo.A03 = intValue6;
                    inboxAdsVideo.A05 = uri;
                    inboxAdsVideo.A0B = str;
                    inboxAdsVideo.A0F = booleanValue;
                    inboxAdsVideo.A04 = intValue7;
                    inboxAdsVideo.A06 = uri2;
                    inboxAdsVideo.A0C = Collections.unmodifiableSet(hashSetA0x);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return inboxAdsVideo;
                }
            }
        }
        builder.add("displayInfo.video");
        return null;
    }
}

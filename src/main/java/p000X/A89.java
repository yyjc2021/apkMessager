package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.plugins.adscontextprovider.adminmessage.AdDetailsAdminMessageCta;
import com.facebook.messaging.publicchats.broadcastchats.threaddetails.biimredirectbottomsheet.ChannelHeaderBiimRedirectBottomSheet;
import com.facebook.messaging.wellbeing.facialrecognition.messagerestriction.plugins.composer.facerechintcard.FaceRecFeatureLimitHintCardImplementation;

/* loaded from: classes5.dex */
public final class A89 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f737$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public A89(C0X0 c0x0, ThreadKey threadKey, String str, int i) {
        this.f737$t = i;
        if (1 - i != 0) {
            this.A02 = str;
            this.A01 = threadKey;
            this.A00 = c0x0;
        } else {
            this.A00 = c0x0;
            this.A01 = threadKey;
            this.A02 = str;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f737$t) {
            case 0:
                iA05 = C0DX.A05(1059674091);
                AdDetailsAdminMessageCta adDetailsAdminMessageCta = (AdDetailsAdminMessageCta) this.A01;
                String str = this.A02;
                ((C2S9) AbstractC29061Hl.A06(adDetailsAdminMessageCta.A01, 65705)).A00(new C21270AEz(str, adDetailsAdminMessageCta, 2), AnonymousClass001.A01(this.A00));
                i = 1978061133;
                break;
            case 1:
                iA05 = C0DX.A05(880661193);
                AbstractC272018e.A05(68575);
                C0X0 c0x0 = (C0X0) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A01;
                String str2 = this.A02;
                if (str2 == null) {
                    str2 = "";
                }
                C157627aL.A00(c0x0, threadKey, str2);
                i = -521333565;
                break;
            case 2:
                iA05 = C0DX.A05(1883136278);
                C202849jm c202849jm = ChannelHeaderBiimRedirectBottomSheet.A06;
                String str3 = this.A02;
                long j = ((ThreadKey) this.A01).A04;
                C0X0 c0x02 = (C0X0) this.A00;
                C24750yX.A0G(str3, 0);
                ChannelHeaderBiimRedirectBottomSheet channelHeaderBiimRedirectBottomSheet = new ChannelHeaderBiimRedirectBottomSheet();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("page_name", str3);
                bundleA0G.putLong("thread_id", j);
                channelHeaderBiimRedirectBottomSheet.setArguments(bundleA0G);
                channelHeaderBiimRedirectBottomSheet.A0x(c0x02, "ChannelHeaderBiimRedirectBottomSheet");
                i = -1928842671;
                break;
            default:
                iA05 = C0DX.A05(52086270);
                AbstractC165627oS.A0c().A02(((FaceRecFeatureLimitHintCardImplementation) this.A01).A00, AbstractC93734aB.A0G(this.A02), (FbUserSession) this.A00);
                i = 882427090;
                break;
        }
        C0DX.A0B(i, iA05);
    }

    public A89(Object obj, Object obj2, String str, int i) {
        this.f737$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
    }
}

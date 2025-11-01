package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.montageattribution.MontageAttributionData;

/* renamed from: X.EIv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC30339EIv implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1665$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;
    public final String A07;
    public final String A08;

    public ViewOnClickListenerC30339EIv(Context context, FbUserSession fbUserSession, MessengerStoryViewerLoggerData messengerStoryViewerLoggerData, MontageMusicSticker montageMusicSticker, MontageAttributionData montageAttributionData, C27501CwE c27501CwE, C30341EIy c30341EIy, String str, String str2, int i) {
        this.f1665$t = i;
        this.A06 = c30341EIy;
        this.A03 = fbUserSession;
        this.A07 = str;
        this.A08 = str2;
        this.A02 = context;
        this.A04 = messengerStoryViewerLoggerData;
        this.A01 = montageAttributionData;
        this.A05 = montageMusicSticker;
        this.A00 = c27501CwE;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        if (this.f1665$t != 0) {
            iA05 = C0DX.A05(-237924863);
            C30341EIy c30341EIy = (C30341EIy) this.A06;
            FbUserSession fbUserSession = (FbUserSession) this.A03;
            String str = this.A07;
            String str2 = this.A08;
            if (str2 == null) {
                str2 = "";
            }
            C30341EIy.A01((Context) this.A02, fbUserSession, (MessengerStoryViewerLoggerData) this.A04, (MontageMusicSticker) this.A05, (MontageAttributionData) this.A01, (C27501CwE) this.A00, c30341EIy, str, str2);
            i = -1842089475;
        } else {
            iA05 = C0DX.A05(-1000682902);
            C30341EIy c30341EIy2 = (C30341EIy) this.A06;
            FbUserSession fbUserSession2 = (FbUserSession) this.A03;
            String str3 = this.A07;
            String str4 = this.A08;
            if (str4 == null) {
                str4 = "";
            }
            C30341EIy.A01((Context) this.A02, fbUserSession2, (MessengerStoryViewerLoggerData) this.A04, (MontageMusicSticker) this.A05, (MontageAttributionData) this.A01, (C27501CwE) this.A00, c30341EIy2, str3, str4);
            i = -600705642;
        }
        C0DX.A0B(i, iA05);
    }
}

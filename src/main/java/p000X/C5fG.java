package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;

/* renamed from: X.5fG */
/* loaded from: classes4.dex */
public final class C5fG {
    public final C0M4 A00 = new C271818c(132625);
    public final C0M4 A09 = new C271818c(99625);
    public final C0M4 A01 = new C271818c(114690);
    public final C0M4 A03 = new C271918d(164265);
    public final C0M4 A06 = new C271918d(132670);
    public final C0M4 A08 = new C271918d(132613);
    public final C0M4 A04 = new C271918d(132614);
    public final C0M4 A02 = new C271818c(132671);
    public final C0M4 A07 = new C271918d(132612);
    public final C0M4 A0A = new C271918d(132665);
    public final C0M4 A05 = new C271818c(132668);

    public static String A00(MediaResource mediaResource) {
        switch (mediaResource.A0R.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 13:
                return mediaResource.A03() ? "messenger_gif/" : "messenger_image/";
            case 1:
                return (ThreadKey.A0p(mediaResource.A0K) && mediaResource.A19) ? "messenger_entvideo/" : "messenger_video/";
            case 2:
                return "messenger_audio/";
            case 3:
            case 9:
            default:
                return "up/";
            case 4:
            case 11:
            case 12:
                return "messenger_file/";
        }
    }

    public AbstractC50878OgF A01(FbUserSession fbUserSession, MediaResource mediaResource) {
        C0M4 c0m4;
        AbstractC50878OgF abstractC50878OgF = (AbstractC50878OgF) this.A06.get();
        if (!AbstractC29281Ij.A09(mediaResource.A0l)) {
            c0m4 = this.A02;
        } else {
            MediaResourceSendSource mediaResourceSendSource = mediaResource.A0Z;
            if (mediaResourceSendSource != null && mediaResourceSendSource.A00 == C5VY.A0g) {
                c0m4 = this.A07;
            } else if (mediaResource.A0P == C5VT.A0U) {
                c0m4 = this.A08;
            } else {
                if (mediaResource.A0R != C5VO.A0C) {
                    if (A02(fbUserSession, mediaResource)) {
                        return ((C48259MyB) this.A0A.get()).A00();
                    }
                    if (!((MobileConfigUnsafeContext) AbstractC93744aC.A0L(((C117465fb) this.A05.get()).A00)).Ac5(36310701495223559L, false)) {
                        return abstractC50878OgF;
                    }
                    this.A03.get();
                    return new C46242Lua(fbUserSession, mediaResource);
                }
                c0m4 = this.A04;
            }
        }
        return (AbstractC50878OgF) c0m4.get();
    }

    public boolean A02(FbUserSession fbUserSession, MediaResource mediaResource) {
        return ((C868442g) this.A09.get()).A02(fbUserSession, mediaResource.A0K);
    }
}

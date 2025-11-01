package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* renamed from: X.2AD */
/* loaded from: classes2.dex */
public final class C2AD {
    public final FbUserSession A00;
    public final List A01;
    public final Set A02;

    public C2AD(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        Set setA0A = AbstractC272018e.A0A(101);
        C24750yX.A0C(setA0A);
        this.A02 = setA0A;
        ArrayList arrayList = new ArrayList();
        C2AF[] c2afArr = (C2AF[]) setA0A.toArray(new C2AF[0]);
        Arrays.sort(c2afArr, new C2AI());
        for (C2AF c2af : c2afArr) {
            if (c2af.A04) {
                arrayList.add(c2af);
            }
        }
        this.A01 = arrayList;
        this.A00 = fbUserSession;
    }

    public static final boolean A00(C2AD c2ad, Integer num, Integer num2) {
        String str;
        for (C2AF c2af : c2ad.A01) {
            C24750yX.A0G(num, 1);
            C24750yX.A0G(c2af, 3);
            switch (num.intValue()) {
                case 0:
                    str = "free_messenger_video_placeholder";
                    break;
                case 1:
                    str = "play_audio_interstitial";
                    break;
                case 2:
                    str = "free_messenger_gif_placeholder";
                    break;
                case 3:
                    str = "semi_free_messenger_placeholder";
                    break;
                default:
                    str = "zero_messaging_stickers_placeholder";
                    break;
            }
            int iIntValue = num2.intValue();
            if ((((iIntValue == 6 || iIntValue == 3) && ((C40691qE) C273418w.A0D(c2af.A02)).A06(str) && C18N.A1X((InterfaceC90164Io) C273418w.A0D(c2af.A01), 36323311516536966L)) ? C0RG.A01 : C0RG.A0C) == C0RG.A01) {
                return false;
            }
        }
        return true;
    }
}

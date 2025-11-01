package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Chronometer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.composer.audio.event.RequestPauseRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestPreviewRecording;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.8tQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tQ extends CustomLinearLayout {
    public Drawable A00;
    public View A01;
    public Chronometer A02;
    public C89744Gn A03;
    public LithoView A04;
    public C5NW A05;
    public VoiceVisualizer A06;
    public C9YV A07;
    public C147186tn A08;
    public ArrayList A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(FbUserSession fbUserSession, C8tQ c8tQ) {
        RequestPauseRecording requestPauseRecording;
        A01(fbUserSession, c8tQ);
        int iOrdinal = c8tQ.A07.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1 && iOrdinal != 2) {
            if (iOrdinal == 3) {
                requestPauseRecording = RequestPauseRecording.A03;
            } else {
                if (iOrdinal != 4) {
                    throw C18N.A16();
                }
                EnumC139026fD enumC139026fD = EnumC139026fD.A02;
                RequestPreviewRecording requestPreviewRecording = new RequestPreviewRecording();
                requestPreviewRecording.A00 = enumC139026fD;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                requestPauseRecording = requestPreviewRecording;
            }
            RequestPauseRecording requestPauseRecording2 = requestPauseRecording;
            C89744Gn c89744Gn = c8tQ.A03;
            if (c89744Gn != null) {
                C170877yM.A00(c89744Gn, requestPauseRecording2);
            }
        }
        A02(c8tQ);
    }

    public static final void A01(FbUserSession fbUserSession, C8tQ c8tQ) {
        int iCsH;
        String str;
        C9YV c9yv = c8tQ.A07;
        LithoView lithoView = c8tQ.A04;
        C41681s6 c41681s6 = lithoView.A0A;
        C24750yX.A0C(c41681s6);
        MigColorScheme migColorSchemeA00 = AbstractC78693lA.A00(c41681s6);
        if (c8tQ.A0B) {
            C5NW c5nw = c8tQ.A05;
            if (c5nw == null) {
                str = "mdsBoltTheme";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            iCsH = c5nw.CsH(C0RG.A0V);
            A7l a7l = new A7l(c8tQ, fbUserSession, 18);
            C18Q.A0W(fbUserSession, c9yv, migColorSchemeA00);
            C9LT c9lt = new C9LT();
            c9lt.A02 = fbUserSession;
            c9lt.A04 = c9yv;
            c9lt.A03 = migColorSchemeA00;
            c9lt.A00 = iCsH;
            c9lt.A01 = a7l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c9lt);
        }
        C147186tn c147186tn = c8tQ.A08;
        if (c147186tn == null) {
            str = "colorSchemeLayout";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        iCsH = c147186tn.A00;
        A7l a7l2 = new A7l(c8tQ, fbUserSession, 18);
        C18Q.A0W(fbUserSession, c9yv, migColorSchemeA00);
        C9LT c9lt2 = new C9LT();
        c9lt2.A02 = fbUserSession;
        c9lt2.A04 = c9yv;
        c9lt2.A03 = migColorSchemeA00;
        c9lt2.A00 = iCsH;
        c9lt2.A01 = a7l2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c9lt2);
    }

    public static final void A02(C8tQ c8tQ) {
        Integer num;
        C9YV c9yv = c8tQ.A07;
        C9YV c9yv2 = C9YV.A05;
        VoiceVisualizer voiceVisualizer = c8tQ.A06;
        C5NW c5nw = c8tQ.A05;
        if (c9yv == c9yv2) {
            if (c5nw != null) {
                num = C0RG.A0e;
                voiceVisualizer.A03(c5nw.CsH(num));
                return;
            }
            C24750yX.A0O("mdsBoltTheme");
            throw C0RU.createAndThrow();
        }
        if (c5nw != null) {
            num = C0RG.A0l;
            voiceVisualizer.A03(c5nw.CsH(num));
            return;
        }
        C24750yX.A0O("mdsBoltTheme");
        throw C0RU.createAndThrow();
    }

    public static final void A03(C8tQ c8tQ) {
        boolean z = c8tQ.A0A;
        View view = c8tQ.A01;
        if (!z) {
            view.setClipToOutline(true);
            view.setOutlineProvider(new HU7(7));
        } else {
            c8tQ.A00 = view.getContext().getDrawable(C01903.avatar_audio_clips_recording_icon);
            view.setClipToOutline(false);
            view.setOutlineProvider(null);
            view.setBackground(c8tQ.A00);
        }
    }

    public static final void A04(C8tQ c8tQ) {
        if (c8tQ.A05 == null || c8tQ.A08 == null) {
            return;
        }
        AbstractC165627oS.A0N().A06(new AR1(c8tQ));
    }

    public final void A0F() {
        this.A0C = false;
        this.A02.setKeepScreenOn(false);
        AbstractC165627oS.A0I(this.A06).setDuration(150L).setListener(new C99K(this, this.A09, 1)).start();
        EnumC139026fD enumC139026fD = EnumC139026fD.A02;
        RequestPreviewRecording requestPreviewRecording = new RequestPreviewRecording();
        requestPreviewRecording.A00 = enumC139026fD;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C89744Gn c89744Gn = this.A03;
        if (c89744Gn != null) {
            C170877yM.A00(c89744Gn, requestPreviewRecording);
        }
    }

    public final void A0G(long j) {
        long jA01 = C09670Ly.A01(j / 1000.0f);
        long j2 = jA01 / 60;
        long j3 = jA01 % 60;
        Long lValueOf = Long.valueOf(j2);
        Long lValueOf2 = Long.valueOf(j3);
        this.A02.setText(StringFormatUtil.formatStrLocaleSafe("%d:%02d", lValueOf, lValueOf2));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (j2 > 0) {
            sbA0k.append(getResources().getString(2132018786));
            sbA0k.append(" ");
        }
        sbA0k.append(getResources().getQuantityString(R.plurals._name_removed__res_0x7f120012, (int) j3, lValueOf2));
        this.A06.setContentDescription(sbA0k.toString());
    }
}

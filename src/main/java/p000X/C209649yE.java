package p000X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.dialog.RtcAudioSelectorDialog;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.hdvideo.gen.HdVideoApi;
import kotlin.jvm.functions.Function0;

/* renamed from: X.9yE */
/* loaded from: classes5.dex */
public final class C209649yE {
    public boolean A00;
    public boolean A01;
    public Function0 A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final String A0A;
    public final Function0 A0B;
    public final Context A0C;
    public final FbUserSession A0D;
    public final InterfaceC22017AeF A0E;

    public C209649yE(Context context, FbUserSession fbUserSession, String str, Function0 function0) {
        C18Q.A0W(fbUserSession, context, str);
        this.A0D = fbUserSession;
        this.A0C = context;
        this.A0A = str;
        this.A0B = function0;
        this.A05 = C18N.A0L();
        this.A09 = C273518x.A00(66853);
        this.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        this.A06 = C273518x.A00(66855);
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 100573);
        this.A08 = AbstractC29061Hl.A00(context, fbUserSession, 65971);
        this.A07 = C273318u.A01(context, 68156);
        this.A0E = new C21293AFy(this, 0);
        this.A00 = C273418w.A0B(this.A05).Ac7(AbstractC103204s7.A09, C18N.A1X(C273418w.A09(this.A06), 2342167411651860006L));
    }

    public final BS0 A00() {
        C8C9 c8c9AhZ;
        int i;
        if (C174148Bf.A00(this.A09)) {
            C9U0 c9u0 = (C9U0) C273318u.A05(this.A0C, 66759);
            if (c9u0 == null || (c8c9AhZ = InterfaceC186898qn.A00(c9u0)) == null) {
                c8c9AhZ = C8C9.A03;
            }
        } else {
            c8c9AhZ = AbstractC165637oT.A0l(this.A03).AhZ();
        }
        int iOrdinal = c8c9AhZ.ordinal();
        if (iOrdinal == 0) {
            i = 2132035370;
        } else if (iOrdinal == 1) {
            i = 2132035372;
        } else if (iOrdinal == 2) {
            i = 2132035369;
        } else {
            if (iOrdinal != 3) {
                throw C18N.A16();
            }
            i = 2132035371;
        }
        Context context = this.A0C;
        String strA0t = C18N.A0t(context, 2132032130);
        return new BS0(EnumC34141dR.A0N, EnumC34131dQ.A0p, (Boolean) null, C0RG.A0C, (Integer) null, strA0t, context.getString(i), 96);
    }

    public final BS0 A01() {
        if (!C18N.A1X(C273418w.A09(this.A06), 36324402438100517L)) {
            return null;
        }
        Context context = this.A0C;
        String strA0t = C18N.A0t(context, 2132032139);
        String string = context.getString(2132032138);
        return new BS0((EnumC34141dR) null, EnumC34131dQ.A4G, Boolean.valueOf(this.A00), C0RG.A09, (Integer) null, strA0t, string, 80);
    }

    public final BS0 A02() {
        if (!C18N.A1X(C273418w.A09(this.A06), 36321640774584051L)) {
            return null;
        }
        String string = ((Ff3) C273418w.A0D(this.A04)).A00() ? this.A0C.getString(2132032142) : null;
        return new BS0((EnumC34141dR) null, EnumC34131dQ.A5K, Boolean.valueOf(this.A01), C0RG.A08, (Integer) null, C18N.A0t(this.A0C, 2132032143), string, 80);
    }

    public final void A03() {
        InterfaceC186898qn interfaceC186898qnA0l;
        this.A02 = AbstractC79973nY.A02(this.A0A).A01(new C22819AsD(this, 12), true);
        if (C174148Bf.A00(this.A09)) {
            C9U0 c9u0 = (C9U0) C273318u.A05(this.A0C, 66759);
            if (c9u0 == null || (interfaceC186898qnA0l = c9u0.A02.A00) == null) {
                return;
            }
        } else {
            interfaceC186898qnA0l = AbstractC165637oT.A0l(this.A03);
        }
        interfaceC186898qnA0l.A5L(this.A0E);
    }

    public final void A04() {
        InterfaceC186898qn interfaceC186898qnA0l;
        Function0 function0 = this.A02;
        if (function0 != null) {
            function0.invoke();
        }
        this.A02 = null;
        if (C174148Bf.A00(this.A09)) {
            C9U0 c9u0 = (C9U0) C273318u.A05(this.A0C, 66759);
            if (c9u0 == null || (interfaceC186898qnA0l = c9u0.A02.A00) == null) {
                return;
            }
        } else {
            interfaceC186898qnA0l = AbstractC165637oT.A0l(this.A03);
        }
        interfaceC186898qnA0l.CoK(this.A0E);
    }

    public final boolean A05(Context context, Integer num) {
        HdVideoApi hdVideoApi;
        C24750yX.A0G(context, 1);
        int iIntValue = num.intValue();
        if (iIntValue == 2) {
            AbstractC165627oS.A0m(this.A08).BfP("AUDIO_OUTPUT");
            C206049pz c206049pz = (C206049pz) C273418w.A0D(this.A07);
            Activity activityA00 = AbstractC460220k.A00(context);
            C24750yX.A0K(activityA00, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            RtcAudioSelectorDialog rtcAudioSelectorDialog = new RtcAudioSelectorDialog();
            rtcAudioSelectorDialog.A0x(((FragmentActivity) activityA00).BH4(), null);
            c206049pz.A00 = rtcAudioSelectorDialog;
            return true;
        }
        if (iIntValue == 16) {
            boolean z = !this.A01;
            AbstractC165607oQ.A1T(C78343kV.A03, "CallSettingsItems", AbstractC10760Rg.A1D("Noise suppression toggled to: ", z));
            AbstractC165627oS.A0m(this.A08).BfP("NOISE_SUPPRESSION");
            AudioApi audioApi = (AudioApi) AbstractC272018e.A07(context, 66761);
            if (audioApi != null) {
                audioApi.enableNoiseSuppression(z);
            }
            C18N.A1I(C273418w.A0A(this.A05), AbstractC103204s7.A0A, z);
            return true;
        }
        if (iIntValue != 17) {
            return false;
        }
        boolean z2 = !this.A00;
        AbstractC165607oQ.A1T(C78343kV.A03, "CallSettingsItems", AbstractC10760Rg.A1D("HD video toggled to: ", z2));
        AbstractC165627oS.A0m(this.A08).BfP("HD_VIDEO");
        if (this.A00 != z2) {
            InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(this.A0A);
            if (interfaceC186928qq != null && (hdVideoApi = (HdVideoApi) InterfaceC186928qq.A00(HdVideoApi.CONVERTER, interfaceC186928qq)) != null) {
                hdVideoApi.setHdVideoUserPreference(z2);
            }
            C18N.A1I(C273418w.A0A(this.A05), AbstractC103204s7.A09, z2);
            this.A00 = z2;
            this.A0B.invoke();
        }
        return true;
    }
}

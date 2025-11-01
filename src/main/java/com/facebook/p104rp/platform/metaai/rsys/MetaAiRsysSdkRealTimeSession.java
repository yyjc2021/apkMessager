package com.facebook.p104rp.platform.metaai.rsys;

import android.content.Context;
import android.os.Build;
import com.facebook.p104rp.platform.metaai.rsys.voicestate.MetaAiVoiceStateProxyImpl;
import com.facebook.rsys.audio.gen.EnableAudioParameters;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC184828mf;
import p000X.AbstractC22351AkC;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.AnonymousClass924;
import p000X.BRT;
import p000X.C06E;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C185608o7;
import p000X.C21807Aai;
import p000X.C22416AlG;
import p000X.C22438Alc;
import p000X.C22587Ao6;
import p000X.C22689App;
import p000X.C23894BPw;
import p000X.C24750yX;
import p000X.C26162CUt;
import p000X.C26171CVt;
import p000X.C27333Csr;
import p000X.C27372Ctf;
import p000X.C27600CyN;
import p000X.C28995Dkl;
import p000X.C4D0;
import p000X.C75173cb;
import p000X.C78333kU;
import p000X.C8t9;
import p000X.CUs;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC186928qq;
import p000X.InterfaceC880948m;
import p000X.TFD;

/* loaded from: classes2.dex */
public final class MetaAiRsysSdkRealTimeSession {
    public TFD A00;
    public CUs A01;
    public BRT A02;
    public C26171CVt A03;
    public C27600CyN A04;
    public MetaAiVoiceStateProxyImpl A05;
    public C26162CUt A06;
    public AnonymousClass924 A07;
    public C185608o7 A08;
    public String A09;
    public String A0A;
    public AtomicInteger A0B;
    public C0K4 A0C;
    public C0K4 A0D;
    public C0K4 A0E;
    public C0K4 A0F;
    public C0K4 A0G;
    public C0K4 A0H;
    public C06E A0I;
    public InterfaceC09530Lf A0J;
    public C4D0 A0K;
    public boolean A0L;

    /* JADX WARN: Removed duplicated region for block: B:60:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A00(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession;
        if (C28995Dkl.A00(45, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 45);
            }
        }
        Object obj = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C27600CyN c27600CyN = this.A04;
            if (str == null) {
                str = "unknown_subreason";
            }
            c27600CyN.A02(str);
            String str2 = c27600CyN.A04;
            C21807Aai c21807Aai = C21807Aai.A00;
            C75173cb c75173cb = C75173cb.A00;
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            if (AbstractC184828mf.A00(str2, c28995Dkl, c21807Aai, c75173cb, 10000L) == c0ay) {
                return c0ay;
            }
            metaAiRsysSdkRealTimeSession = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) c28995Dkl.A01;
            C0AX.A01(obj);
        }
        final TFD tfd = metaAiRsysSdkRealTimeSession.A00;
        if (tfd != null) {
            final String str3 = metaAiRsysSdkRealTimeSession.A09;
            C24750yX.A0G(str3, 0);
            tfd.A05.execute(new Runnable() { // from class: X.3YW
                public static final String __redex_internal_original_name = "AndroidAudioStateManager$teardownAudioStateForRtc$1";

                @Override // java.lang.Runnable
                public final void run() {
                    tfd.A00(str3);
                }
            });
        }
        metaAiRsysSdkRealTimeSession.A0L = false;
        AbstractC42831uN.A04(null, metaAiRsysSdkRealTimeSession.A0K);
        C26162CUt c26162CUt = metaAiRsysSdkRealTimeSession.A06;
        if (c26162CUt != null) {
            AbstractC42831uN.A04(null, (C4D0) c26162CUt.A02.getValue());
        }
        AnonymousClass924 anonymousClass924 = metaAiRsysSdkRealTimeSession.A07;
        if (anonymousClass924 != null) {
            anonymousClass924.A02((Function1) metaAiRsysSdkRealTimeSession.A0C.getValue());
        }
        return C0Es.A00;
    }

    public String A01() {
        String str;
        C23894BPw c23894BPw = (C23894BPw) ((C27333Csr) this.A0H.getValue()).A03.getValue();
        if (c23894BPw != null && (str = c23894BPw.A00) != null) {
            return str;
        }
        C23894BPw c23894BPw2 = (C23894BPw) ((C27333Csr) this.A0H.getValue()).A02.getValue();
        if (c23894BPw2 != null) {
            return c23894BPw2.A00;
        }
        return null;
    }

    public void A02(int i) {
        AbstractC42681u7.A02(null, null, new C22587Ao6(this, null, i, 10), this.A0K, 3);
    }

    public final void A03(Context context) {
        C24750yX.A0G(context, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC42681u7.A02(null, null, new C22416AlG(context, this, null, 17), this.A0K, 3);
        }
    }

    public void A04(boolean z) {
        C27372Ctf c27372Ctf = (C27372Ctf) this.A0G.getValue();
        Boolean boolValueOf = Boolean.valueOf(z);
        c27372Ctf.A01 = boolValueOf;
        if (boolValueOf != null) {
            c27372Ctf.A05.D60(boolValueOf);
        }
        C78333kU.A00.A04(AbstractC22351AkC.A00(404), AbstractC10760Rg.A1D("Optimistic update for bot audio state: ", z), null);
        if (!c27372Ctf.A03) {
            InterfaceC880948m interfaceC880948m = c27372Ctf.A02;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            c27372Ctf.A02 = AbstractC42681u7.A02(null, null, new C22689App(c27372Ctf, null, 28), c27372Ctf.A04, 3);
        }
        AbstractC42681u7.A02(null, null, new C22438Alc(this, null, 20, z), this.A0K, 3);
    }

    public void A05(boolean z) {
        C27600CyN c27600CyN = this.A04;
        C8t9 c8t9 = new C8t9(z, 6);
        InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
        if (interfaceC186928qq != null) {
            c8t9.invoke(interfaceC186928qq);
        } else {
            C78333kU.A00.A03("MetaAiRsysSdkCall", "ToggleMicEnabled called before call object is available. Caching the action to execute later");
            c27600CyN.A00.A01.add(c8t9);
        }
        c27600CyN.A01(new EnableAudioParameters(null, 1, z));
    }
}

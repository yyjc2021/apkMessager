package com.facebook.messaging.audio.plugins.voiceclip.composerentrypoint;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC29061Hl;
import p000X.C0RG;
import p000X.C114775aW;
import p000X.C136726b0;
import p000X.C136756b3;
import p000X.C137896d5;
import p000X.C180058dK;
import p000X.C180148dZ;
import p000X.C180188dd;
import p000X.C180198de;
import p000X.C18M;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2AO;
import p000X.EBB;
import p000X.EnumC179928d3;
import p000X.EnumC34131dQ;
import p000X.EnumC84673wg;

/* loaded from: classes5.dex */
public final class VoiceClipComposerEntryPointImplementation {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C136756b3 A05;
    public final EBB A06;
    public final EnumC179928d3 A07;
    public final ThreadKey A08;
    public final ThreadSummary A09;
    public final Capabilities A0A;

    public VoiceClipComposerEntryPointImplementation(Context context, FbUserSession fbUserSession, C136756b3 c136756b3, EBB ebb, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(enumC179928d3, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(capabilities, 5);
        C24750yX.A0G(c136756b3, 6);
        C24750yX.A0G(ebb, 7);
        C24750yX.A0G(context, 8);
        this.A04 = fbUserSession;
        this.A07 = enumC179928d3;
        this.A08 = threadKey;
        this.A09 = threadSummary;
        this.A0A = capabilities;
        this.A05 = c136756b3;
        this.A06 = ebb;
        this.A03 = context;
        this.A00 = C273318u.A00(67370);
        this.A01 = C273518x.A00(68226);
        this.A02 = C273518x.A00(66068);
    }

    public final C180058dK A00() {
        C180188dd c180188dd;
        C180198de c180198de;
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A55;
        EnumC179928d3 enumC179928d3 = this.A07;
        Context context = this.A03;
        EnumC179928d3 enumC179928d32 = EnumC179928d3.A04;
        String string = context.getString(enumC179928d3 == enumC179928d32 ? 2132030447 : 2132020555);
        C24750yX.A0C(string);
        EnumC84673wg enumC84673wg = EnumC84673wg.A02;
        C136756b3 c136756b3 = this.A05;
        EBB ebb = this.A06;
        if (enumC179928d3 == enumC179928d32) {
            c180188dd = null;
            c180198de = null;
        } else {
            c180188dd = new C180188dd(c136756b3, ebb);
            c180198de = new C180198de(c136756b3);
        }
        return new C180058dK(null, enumC34131dQ, enumC84673wg, c180188dd, c180198de, string, "voice_clip", false, false, false);
    }

    public final void A01() {
        if (this.A07 == EnumC179928d3.A04) {
            EBB ebb = this.A06;
            ((C136726b0) ebb).A00.A0A.A08("voice_clip", C18M.A00(252));
            ((C114775aW) C273418w.A0D(this.A01)).A0C("composer_tab_selected");
            return;
        }
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A05.A00.A0B;
        oneLineComposerView.A0z = false;
        oneLineComposerView.A0q = null;
        OneLineComposerView.A0A(oneLineComposerView.A1P, oneLineComposerView);
    }

    public final boolean A02() {
        if (!this.A0A.A00(14)) {
            return false;
        }
        if (this.A07 == EnumC179928d3.A04) {
            boolean z = ((C180148dZ) AbstractC29061Hl.A06(this.A04, 66586)).A00(this.A08, this.A09) != C0RG.A00;
            if (!((C137896d5) this.A00.A00.get()).A01() && !z) {
                return false;
            }
        } else {
            C2AO c2ao = (C2AO) this.A02.A00.get();
            if ((c2ao.A06() || (C2AO.A04(c2ao) && !c2ao.A0C() && !C2AO.A01() && !c2ao.A05() && !C2AO.A02())) && ((C137896d5) C273418w.A0D(this.A00)).A01()) {
                return false;
            }
        }
        return true;
    }
}

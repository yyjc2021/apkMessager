package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JZz */
/* loaded from: classes8.dex */
public final class C40970JZz {
    public boolean A03 = true;
    public boolean A04 = true;
    public boolean A05 = true;
    public boolean A0A = true;
    public boolean A0C = false;
    public boolean A0B = false;
    public boolean A0H = true;
    public boolean A0I = false;
    public boolean A0D = false;
    public boolean A0F = false;
    public long A00 = 350;
    public boolean A08 = false;
    public boolean A0E = false;
    public boolean A02 = false;
    public boolean A09 = false;
    public String A01 = null;
    public boolean A0G = false;
    public boolean A06 = false;
    public boolean A07 = false;

    public C40970JZz() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40970JZz) {
                C40970JZz c40970JZz = (C40970JZz) obj;
                if (this.A03 != c40970JZz.A03 || this.A04 != c40970JZz.A04 || this.A05 != c40970JZz.A05 || this.A0A != c40970JZz.A0A || this.A0C != c40970JZz.A0C || this.A0B != c40970JZz.A0B || this.A0H != c40970JZz.A0H || this.A0I != c40970JZz.A0I || this.A0D != c40970JZz.A0D || this.A0F != c40970JZz.A0F || this.A00 != c40970JZz.A00 || this.A08 != c40970JZz.A08 || this.A0E != c40970JZz.A0E || this.A02 != c40970JZz.A02 || this.A09 != c40970JZz.A09 || !C24750yX.areEqual(this.A01, c40970JZz.A01) || this.A0G != c40970JZz.A0G || this.A06 != c40970JZz.A06 || this.A07 != c40970JZz.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A04), this.A05), this.A0A), this.A0C), this.A0B), this.A0H), this.A0I), this.A0D), this.A0F) + ((int) this.A00)) * 31, this.A08), this.A0E), this.A02), this.A09) + C18P.A05(this.A01)) * 31, this.A0G), this.A06), this.A07);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VoiceCardFeatureEnabledParams(isBotInstructionEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", isBotTranscriptionEnabled=");
        sbA0k.append(this.A04);
        sbA0k.append(", isBottomRowButtonsEnabled=");
        sbA0k.append(this.A05);
        sbA0k.append(", isListeningIndicatorEnabled=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isMetaAiEmbodimentEnabled=");
        sbA0k.append(this.A0C);
        sbA0k.append(", isLlama4VoiceEnabled=");
        sbA0k.append(this.A0B);
        sbA0k.append(", isUserTranscriptionEnabled=");
        sbA0k.append(this.A0H);
        sbA0k.append(", isVoiceTextHintsEnabled=");
        sbA0k.append(this.A0I);
        sbA0k.append(", isNewTranscriptsDesignEnabled=");
        sbA0k.append(this.A0D);
        sbA0k.append(", isOutputTranscriptionAnimationEnabled=");
        sbA0k.append(this.A0F);
        sbA0k.append(", transcriptionAnimationWordIntervalMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", isConversationStartersEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", isNewVoiceModeDesignEnabled=");
        sbA0k.append(this.A0E);
        sbA0k.append(", isAutoScrollBotTranscriptionEnabled=");
        sbA0k.append(this.A02);
        sbA0k.append(", isHybridModeEnabled=");
        sbA0k.append(this.A09);
        sbA0k.append(", profilePictureUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", isPsiPerQueryOptInEnabled=");
        sbA0k.append(this.A0G);
        sbA0k.append(", isCallControlsEnabled=");
        sbA0k.append(this.A06);
        sbA0k.append(", isConversationStarterRedesignEnabled=");
        return AbstractC36440HSv.A0i(sbA0k, this.A07);
    }
}

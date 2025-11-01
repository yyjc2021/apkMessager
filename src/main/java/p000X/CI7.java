package p000X;

/* loaded from: classes6.dex */
public final class CI7 extends CIC {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof CI7) && this.A00 == ((CI7) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("VoiceCardMicrophoneButtonClicked(isUserInputAudioCurrentlyMuted=", ')', this.A00);
    }
}

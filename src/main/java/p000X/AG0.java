package p000X;

/* loaded from: classes5.dex */
public final class AG0 implements InterfaceC186898qn {
    public InterfaceC22218Ahv A00;

    private final void A00(String str) {
        this.A00.AMZ("NoopAudioOutputManagerImpl", AbstractC10760Rg.A0Z("Method call on legacy audio proxy path: ", str), C18N.A1Z());
    }

    @Override // p000X.InterfaceC186898qn
    public void A5L(InterfaceC22017AeF interfaceC22017AeF) {
        A00("addAudioOutputChangedListener");
    }

    @Override // p000X.InterfaceC186898qn
    public boolean ADn() {
        A00("canToggleFromSpeakerphoneToEarpiece");
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean AES(C8C9 c8c9) {
        A00("changeAudio");
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public void AEo(boolean z) {
        A00("checkAudioRouteAndFixIfWrong");
    }

    @Override // p000X.InterfaceC186898qn
    public void AF7(boolean z, boolean z2) {
        A00("cleanAudioStates");
    }

    @Override // p000X.InterfaceC186898qn
    public C23951BSo Afw() {
        A00("getConnectedBluetoothHeadsetInfo");
        return null;
    }

    @Override // p000X.InterfaceC186898qn
    public C8C9 AhZ() {
        A00("getCurrentAudioOutput");
        return C8C9.A03;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BVh() {
        A00("isBluetoothAvailableAndAllowed");
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWC() {
        A00("isCurrentAudioOutputBluetooth");
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWD() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWE() {
        A00("isCurrentAudioOutputSpeakerPhone");
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BWb() {
        A00("isEarpieceModeEnabled");
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public boolean BY6() {
        A00("isHeadsetAttached");
        return false;
    }

    @Override // p000X.InterfaceC186898qn
    public void BsZ() {
        A00("onCallEnded");
    }

    @Override // p000X.InterfaceC186898qn
    public void C9E(boolean z) {
        A00("onInitCall");
    }

    @Override // p000X.InterfaceC186898qn
    public void CoK(InterfaceC22017AeF interfaceC22017AeF) {
        A00("removeAudioOutputChangedListener");
    }

    @Override // p000X.InterfaceC186898qn
    public void D0P(boolean z) {
        A00("setIsVideoCall");
    }

    @Override // p000X.InterfaceC186898qn
    public void D4q(boolean z) {
        A00("setSpeakerphone");
    }

    @Override // p000X.InterfaceC186898qn
    public void D75() {
        A00("setupAudioOutputForAudioOnlyCall");
    }

    @Override // p000X.InterfaceC186898qn
    public void DFL() {
        A00("toggleSpeakerphone");
    }

    @Override // p000X.InterfaceC186898qn
    public void DGC() {
        A00("turnOnVideoSpeakerphone");
    }

    @Override // p000X.InterfaceC186898qn
    public void DHc(C8CA c8ca) {
        A00("updateAudioModeForState");
    }

    @Override // p000X.InterfaceC186898qn
    public void reset() {
        A00("reset");
    }

    @Override // p000X.InterfaceC186898qn
    public void setMicrophoneMute(boolean z) {
    }
}

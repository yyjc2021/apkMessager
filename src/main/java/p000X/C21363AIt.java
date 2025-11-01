package p000X;

/* renamed from: X.AIt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21363AIt implements InterfaceC22236AiG {
    public final /* synthetic */ C21077A1o A00;

    public C21363AIt(C21077A1o c21077A1o) {
        this.A00 = c21077A1o;
    }

    @Override // p000X.InterfaceC22236AiG
    public void Bqc() {
    }

    @Override // p000X.InterfaceC22236AiG
    public void Bzj() {
        C78343kV.A03.A05("VoicemailRecordingControlsController", "onDeleteClick", C18N.A1Z());
        A5t.A00("AUDIO_RECORDING_UI_CANCELED");
        C21077A1o c21077A1o = this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        c21077A1o.A07 = null;
        A62 a62 = c21077A1o.A04;
        if (a62 == null) {
            C24750yX.A0O("audioRecordingAPI");
            throw C0RU.createAndThrow();
        }
        A62.A03(a62, true);
        c21077A1o.A0C.invoke();
        c21077A1o.A01();
    }

    @Override // p000X.InterfaceC22236AiG
    public void CJP() {
        C78343kV.A03.A05("VoicemailRecordingControlsController", "onPausePreviewClick", C18N.A1Z());
        C21077A1o c21077A1o = this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        if (a62 == null) {
            C24750yX.A0O("audioRecordingAPI");
            throw C0RU.createAndThrow();
        }
        a62.A05();
    }

    @Override // p000X.InterfaceC22236AiG
    public void CJR() {
        C21077A1o c21077A1o = this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        if (a62 == null) {
            C24750yX.A0O("audioRecordingAPI");
            throw C0RU.createAndThrow();
        }
        a62.A06 = C0RG.A0C;
        A62.A01(a62);
    }

    @Override // p000X.InterfaceC22236AiG
    public void CKK() {
        C78343kV.A03.A05("VoicemailRecordingControlsController", "onPlayPreviewClick", C18N.A1Z());
        C21077A1o c21077A1o = this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        String str = "audioRecordingAPI";
        if (a62 != null) {
            a62.A06();
            A2I a2i = (A2I) c21077A1o.A0B.getValue();
            A62 a622 = c21077A1o.A04;
            if (a622 != null) {
                C207869ti c207869ti = a622.A00;
                if (c207869ti != null) {
                    C54003QlR c54003QlR = c207869ti.A03;
                    if (c54003QlR != null) {
                        a2i.A01 = c54003QlR;
                        return;
                    }
                    return;
                }
                str = "audioComposerPreviewer";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22236AiG
    public void CQ8() {
        C78343kV.A03.A05("VoicemailRecordingControlsController", "onRestartClick", new Object[0]);
        C21077A1o c21077A1o = this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        if (a62 == null) {
            C24750yX.A0O("audioRecordingAPI");
            throw C0RU.createAndThrow();
        }
        ((C133736Py) C273418w.A0D(a62.A09)).Bgv();
        A62.A03(a62, false);
        a62.A08();
    }

    @Override // p000X.InterfaceC22236AiG
    public void CQg() {
        C78343kV.A03.A05("VoicemailRecordingControlsController", "onResumeRecordingClick", C18N.A1Z());
        C21077A1o c21077A1o = this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        if (a62 != null) {
            a62.A05();
            A62 a622 = c21077A1o.A04;
            if (a622 != null) {
                a622.A07();
                return;
            }
        }
        C24750yX.A0O("audioRecordingAPI");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC22236AiG
    public void CTJ() {
        C78343kV.A03.A05("VoicemailRecordingControlsController", "onSendClick", C18N.A1Z());
        A5t.A00("VOICEMAIL_SEND_BUTTON_CLICKED");
        C21077A1o c21077A1o = this.A00;
        InterfaceC89594Fw interfaceC89594Fw = C21077A1o.A0F;
        A62 a62 = c21077A1o.A04;
        if (a62 == null) {
            C24750yX.A0O("audioRecordingAPI");
            throw C0RU.createAndThrow();
        }
        a62.A0A(null);
    }
}

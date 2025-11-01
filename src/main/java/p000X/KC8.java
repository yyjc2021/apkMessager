package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.picker.MediaPickerTitleView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.resources.p103ui.FbImageButton;

/* loaded from: classes8.dex */
public final class KC8 implements InterfaceC44606KzQ {
    public final FbUserSession A00;
    public final /* synthetic */ JXS A01;

    public KC8(FbUserSession fbUserSession, JXS jxs) {
        this.A01 = jxs;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44606KzQ
    public void BnC() {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JQ0 jq0 = this.A01.A0D;
        if (jq0 == null || (interfaceC44615KzZ = jq0.A01.A0R) == null) {
            return;
        }
        interfaceC44615KzZ.BnC();
    }

    @Override // p000X.InterfaceC44606KzQ
    public void Bss() {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JQ0 jq0 = this.A01.A0D;
        if (jq0 == null || (interfaceC44615KzZ = jq0.A01.A0R) == null) {
            return;
        }
        interfaceC44615KzZ.Bss();
    }

    @Override // p000X.InterfaceC44606KzQ
    public void Byq() {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JQ0 jq0 = this.A01.A0D;
        if (jq0 == null || (interfaceC44615KzZ = jq0.A01.A0R) == null) {
            return;
        }
        interfaceC44615KzZ.Byr();
    }

    @Override // p000X.InterfaceC44606KzQ
    public void C5f() {
        JQC jqc = this.A01.A0H;
        if (jqc.A00) {
            return;
        }
        jqc.A00 = true;
        C273418w.A0C(jqc.A01).markerEnd(5505178, (short) 2);
    }

    @Override // p000X.InterfaceC44606KzQ
    public void C6Z() {
        JQ0 jq0 = this.A01.A0D;
        if (jq0 != null) {
            jq0.A01.A06();
        }
    }

    @Override // p000X.InterfaceC44606KzQ
    public void CAa(MediaResource mediaResource, boolean z, boolean z2) {
        C40260J7a c40260J7a;
        MediaPickerTitleView mediaPickerTitleView;
        boolean z3;
        JXS jxs = this.A01;
        C40296J8r c40296J8rA00 = JXS.A00(jxs.A0A, true, z);
        C37520HsF c37520HsF = jxs.A0G;
        if (c37520HsF != null) {
            c37520HsF.A0J(c40296J8rA00);
        }
        JQ0 jq0 = jxs.A0D;
        if (jq0 != null) {
            C41999JtV c41999JtV = jq0.A01;
            InterfaceC44615KzZ interfaceC44615KzZ = c41999JtV.A0R;
            if (interfaceC44615KzZ != null) {
                interfaceC44615KzZ.CAZ(mediaResource);
            }
            boolean z4 = !z2;
            Boolean boolValueOf = Boolean.valueOf(z4);
            FbImageButton fbImageButton = c41999JtV.A0W;
            if (fbImageButton != null) {
                fbImageButton.setVisibility(AbstractC165627oS.A01(z4 ? 1 : 0));
                JXS jxs2 = c41999JtV.A0S;
                if (jxs2 != null) {
                    C147906v1 c147906v1 = new C147906v1(jxs2.A0A);
                    c147906v1.A0B = z4;
                    MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
                    jxs2.A0A = mediaPickerEnvironment;
                    C40296J8r c40296J8rA002 = JXS.A00(mediaPickerEnvironment, !mediaPickerEnvironment.A0E, false);
                    C37520HsF c37520HsF2 = jxs2.A0G;
                    if (c37520HsF2 != null) {
                        c37520HsF2.A0J(c40296J8rA002);
                    }
                }
                InterfaceC44615KzZ interfaceC44615KzZ2 = c41999JtV.A0R;
                if (interfaceC44615KzZ2 != null) {
                    interfaceC44615KzZ2.CEP(boolValueOf);
                }
            }
            JXR jxr = c41999JtV.A0P;
            if (jxr != null && (c40260J7a = jxr.A0C) != null) {
                if (z) {
                    mediaPickerTitleView = c40260J7a.A03;
                } else {
                    boolean zIsEmpty = jxr.A0I.isEmpty();
                    mediaPickerTitleView = jxr.A0C.A03;
                    z3 = true;
                    if (zIsEmpty) {
                    }
                    mediaPickerTitleView.A04(z3);
                    mediaPickerTitleView.setClickable(z3);
                }
                z3 = false;
                mediaPickerTitleView.A04(z3);
                mediaPickerTitleView.setClickable(z3);
            }
        }
        C40287J8i c40287J8i = jxs.A0B;
        if (c40287J8i != null) {
            c40287J8i.A01(this.A00);
        }
    }

    @Override // p000X.InterfaceC44606KzQ
    public void CO8(MediaResource mediaResource, String str) {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JQ0 jq0 = this.A01.A0D;
        if (jq0 == null || (interfaceC44615KzZ = jq0.A01.A0R) == null) {
            return;
        }
        interfaceC44615KzZ.CO8(mediaResource, str);
    }

    @Override // p000X.InterfaceC44606KzQ
    public void CUe(C40821JTx c40821JTx, MediaResource mediaResource) {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JXS jxs = this.A01;
        C40287J8i c40287J8i = jxs.A0B;
        if (c40287J8i != null) {
            c40287J8i.A00();
        }
        JQ0 jq0 = jxs.A0D;
        if (jq0 == null || (interfaceC44615KzZ = jq0.A01.A0R) == null) {
            return;
        }
        interfaceC44615KzZ.CUe(c40821JTx, mediaResource);
    }

    @Override // p000X.InterfaceC44606KzQ
    public void CZQ() {
        InterfaceC44615KzZ interfaceC44615KzZ;
        JQ0 jq0 = this.A01.A0D;
        if (jq0 == null || (interfaceC44615KzZ = jq0.A01.A0R) == null) {
            return;
        }
        interfaceC44615KzZ.CZQ();
    }
}

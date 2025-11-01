package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RCL implements InterfaceC56004Ru8 {
    public FbUserSession A00;
    public MediaResource A01;
    public C53509QKu A02;
    public C52716Ps8 A03;
    public String A04;

    @Override // p000X.InterfaceC56004Ru8
    public void Bt0(Exception exc) {
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CMr(float f) {
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CVl(QQI qqi) {
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CW4(C52402Pmi c52402Pmi) {
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CY3(QPc qPc) {
    }

    @Override // p000X.InterfaceC56004Ru8
    public void Cb9(C52313PkT c52313PkT) {
        C0M4 c0m4 = ((C53383QEu) AbstractC272018e.A05(100971)).A00.A00;
        C18N.A0W(c0m4).markerPoint(5505223, "music_story_music_transcode_failed");
        C18N.A0W(c0m4).markerEnd(5505223, (short) 3);
        ((GDM) C272118f.A01(100972)).A02(c52313PkT.getMessage(), this.A01.A10);
        String str = this.A04;
        if (str != null) {
            ((C105094wT) AbstractC272018e.A05(66038)).A06(str, null, 4, 1108);
        }
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CbA() {
        ((GDM) C272118f.A01(100972)).A01(this.A01.A10);
        String str = this.A04;
        if (str != null) {
            ((C105094wT) AbstractC272018e.A05(66038)).A06(str, null, 4, 1106);
        }
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CbB(C54044Qmv c54044Qmv, QQI qqi, List list) {
        List list2;
        boolean z = false;
        C53774Qan c53774Qan = (C53774Qan) list.get(0);
        C0M4 c0m4 = ((C53383QEu) AbstractC272018e.A05(100971)).A00.A00;
        C18N.A0W(c0m4).markerPoint(5505223, "music_story_music_transcode_success");
        C18N.A0W(c0m4).markerEnd(5505223, (short) 2);
        ((GDM) C272118f.A01(100972)).A00(this.A01.A10);
        if (c53774Qan != null) {
            C53509QKu c53509QKu = this.A02;
            int i = c53774Qan.A0B;
            c53509QKu.A01 = i;
            int i2 = c53774Qan.A0D;
            c53509QKu.A02 = i2;
            int i3 = (int) c53774Qan.A0I;
            c53509QKu.A03 = i3;
            C52716Ps8 c52716Ps8 = this.A03;
            if (c52716Ps8 != null) {
                c53509QKu.A00 = new QZ8().A02(c52716Ps8, new QXG(c53774Qan.A07, c53774Qan.A06, (int) c53774Qan.A0H, c53774Qan.A05, i2, i, i3, c53774Qan.A0A, false)).A00 * 100.0d;
            }
        }
        C53734QZx c53734QZx = qqi.A0S;
        if (qqi.A00() || qqi.A0j || (c53734QZx != null && (list2 = c53734QZx.A0J) != null && !list2.isEmpty())) {
            z = true;
        }
        C53509QKu c53509QKu2 = this.A02;
        c53509QKu2.A08 = z;
        if (this.A04 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            MediaResource mediaResource = this.A01;
            arrayListA0t.add(String.valueOf(mediaResource.A04));
            arrayListA0t.add(String.valueOf(mediaResource.A00));
            arrayListA0t.add(String.valueOf(c53509QKu2.A02));
            arrayListA0t.add(String.valueOf(c53509QKu2.A01));
            arrayListA0t.add(String.valueOf(mediaResource.A08));
            arrayListA0t.add(String.valueOf(mediaResource.A07));
            AbstractC272018e.A05(66038);
        }
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CbF(Exception exc, Map map, int i) {
        ((GDN) C272118f.A01(100973)).A01(this.A01.A10);
        String str = this.A04;
        if (str != null) {
            ((C105094wT) AbstractC272018e.A05(66038)).A06(str, null, 4, 1111);
        }
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CbK() {
        GDN gdn = (GDN) C272118f.A01(100973);
        FbUserSession fbUserSession = this.A00;
        MediaResource mediaResource = this.A01;
        gdn.A00(fbUserSession, mediaResource);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        MediaResource mediaResource2 = mediaResource.A0S;
        C18N.A1R(arrayListA0t, mediaResource2 != null ? mediaResource2.A07 : 0L);
        C53509QKu c53509QKu = this.A02;
        C18N.A1R(arrayListA0t, 0L);
        C18N.A1R(arrayListA0t, c53509QKu.A01);
        C18N.A1R(arrayListA0t, c53509QKu.A02);
        C18N.A1R(arrayListA0t, c53509QKu.A03);
        C18N.A1R(arrayListA0t, mediaResource.A08);
        String str = this.A04;
        if (str != null) {
            ((C105094wT) AbstractC272018e.A05(66038)).A06(str, arrayListA0t, 4, 1109);
        }
    }

    @Override // p000X.InterfaceC56004Ru8
    public void CbN(Map map) {
        ((GDN) C272118f.A01(100973)).A02(this.A01.A10);
        String str = this.A04;
        if (str != null) {
            ((C105094wT) AbstractC272018e.A05(66038)).A06(str, null, 4, 1110);
        }
    }

    @Override // p000X.InterfaceC56004Ru8
    public void onFailure(Exception exc) {
    }
}

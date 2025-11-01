package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import org.apache.http.message.BasicHeader;

/* loaded from: classes9.dex */
public final class MYH {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public G84 A06;
    public C46906MVt A07;
    public C54492bp A08;
    public InterfaceC50553OYf A09;

    public void A00(C863740i c863740i, MediaResource mediaResource) {
        C5VO c5vo = mediaResource.A0R;
        if (c5vo == C5VO.A0G || c5vo == C5VO.A03) {
            String strA01 = this.A08.A01(this.A02);
            if (AbstractC29281Ij.A09(strA01)) {
                return;
            }
            c863740i.A00(ImmutableList.m411of((Object) new BasicHeader(ECE.A00(132), strA01)));
        }
    }
}

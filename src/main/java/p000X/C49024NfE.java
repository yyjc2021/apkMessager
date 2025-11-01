package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.authenticity.idv.upload.AuthenticityUploadsMethod$Params;
import com.facebook.authenticity.idv.upload.GraphApiUploadWithRetriesMethod$upload$1;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import redex.C$StoreFenceHelper;

/* renamed from: X.NfE */
/* loaded from: classes9.dex */
public final class C49024NfE implements OT4 {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public AbstractC63382tr A06;
    public AbstractC63382tr A07;
    public C4D0 A08;

    @Override // p000X.OT4
    public void DJj(BSX bsx) {
        String str = bsx.A03;
        String str2 = bsx.A05;
        String strA0e = C18O.A0e();
        String str3 = bsx.A07;
        String str4 = bsx.A04;
        Long l = (Long) bsx.A02;
        AuthenticityUploadsMethod$Params authenticityUploadsMethod$Params = new AuthenticityUploadsMethod$Params();
        authenticityUploadsMethod$Params.A02 = str;
        authenticityUploadsMethod$Params.A00 = 0L;
        authenticityUploadsMethod$Params.A03 = str2;
        authenticityUploadsMethod$Params.A05 = strA0e;
        authenticityUploadsMethod$Params.A09 = true;
        authenticityUploadsMethod$Params.A0A = false;
        authenticityUploadsMethod$Params.A08 = str3;
        authenticityUploadsMethod$Params.A06 = str4;
        authenticityUploadsMethod$Params.A07 = null;
        authenticityUploadsMethod$Params.A04 = null;
        authenticityUploadsMethod$Params.A01 = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((SmartCaptureQpl) C273418w.A0D(this.A03)).scpUploadStart("graph_api", str2, "bloks", str4, str3);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(this.A05);
        AbstractC42681u7.A02(null, null, new GraphApiUploadWithRetriesMethod$upload$1(fbUserSessionA04, authenticityUploadsMethod$Params, this, bsx, null), this.A08, 3);
    }
}

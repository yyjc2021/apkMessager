package p000X;

import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.model.ImageAttachmentDataList;

/* loaded from: classes5.dex */
public final class AE4 implements InterfaceC22170Agy {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41681s6 A02;
    public final /* synthetic */ ImageAttachmentData A03;
    public final /* synthetic */ ImageAttachmentDataList A04;
    public final /* synthetic */ InterfaceC187048r6 A05;
    public final /* synthetic */ InterfaceC22326Ajn A06;
    public final /* synthetic */ InterfaceC22117Afz A07;
    public final /* synthetic */ C181488gO A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;

    public AE4(FbUserSession fbUserSession, C41681s6 c41681s6, ImageAttachmentData imageAttachmentData, ImageAttachmentDataList imageAttachmentDataList, InterfaceC187048r6 interfaceC187048r6, InterfaceC22326Ajn interfaceC22326Ajn, InterfaceC22117Afz interfaceC22117Afz, C181488gO c181488gO, int i, boolean z, boolean z2, boolean z3) {
        this.A02 = c41681s6;
        this.A01 = fbUserSession;
        this.A08 = c181488gO;
        this.A03 = imageAttachmentData;
        this.A05 = interfaceC187048r6;
        this.A09 = z;
        this.A0B = z2;
        this.A00 = i;
        this.A0A = z3;
        this.A04 = imageAttachmentDataList;
        this.A06 = interfaceC22326Ajn;
        this.A07 = interfaceC22117Afz;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACX() {
        return null;
    }

    @Override // p000X.InterfaceC22170Agy
    public C1GB ACi() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // p000X.InterfaceC22170Agy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB ACn(C8W2 c8w2, C8W1 c8w1, C8W3[] c8w3Arr, boolean[] zArr, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (c8w1 != C8W1.PREVIEW) {
            z3 = c8w1 == C8W1.HIDDEN;
        }
        C41681s6 c41681s6 = this.A02;
        FbUserSession fbUserSession = this.A01;
        C181488gO c181488gO = this.A08;
        ImageAttachmentData imageAttachmentData = this.A03;
        InterfaceC187048r6 interfaceC187048r6 = this.A05;
        if (this.A09) {
            Integer num = imageAttachmentData.A00;
            if (num != null) {
                z4 = true;
                if (!A0D.A01.contains(num)) {
                    z4 = false;
                }
            }
        } else {
            z4 = this.A0B;
        }
        C8W6 c8w6A2N = C94x.A05(fbUserSession, null, null, null, c41681s6, imageAttachmentData, interfaceC187048r6, c8w2, c8w1, c181488gO, this.A00, z4).A2N();
        if (!this.A0A) {
            return c8w6A2N;
        }
        Parcelable parcelable = this.A04;
        InterfaceC22326Ajn interfaceC22326Ajn = this.A06;
        InterfaceC22117Afz interfaceC22117Afz = this.A07;
        if (!C18N.A1X(C1CO.A08(), 36320811845501797L)) {
            parcelable = imageAttachmentData;
        }
        C178498aH c178498aHA06 = C178498aH.A06(fbUserSession, c8w6A2N, c41681s6, c181488gO);
        C178488aG c178488aG = c178498aHA06.A01;
        c178488aG.A00 = parcelable;
        c178498aHA06.A2R(interfaceC22326Ajn);
        c178488aG.A04 = new AEA(imageAttachmentData, interfaceC22117Afz, 0);
        c178488aG.A06 = z3;
        return c178498aHA06.A2N();
    }
}

package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.p116ui.media.attachments.source.MediaResourceCameraPosition;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;

/* renamed from: X.JUc */
/* loaded from: classes8.dex */
public final class C40825JUc {
    public final int A00;
    public final int A01;
    public final C22891AtO A02;
    public final C5VV A03;
    public final C5VT A04;
    public final EnumC113715Vc A05;
    public final MediaResourceCameraPosition A06;
    public final MediaResourceSendSource A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;

    /* JADX WARN: Removed duplicated region for block: B:28:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40825JUc(C22891AtO c22891AtO, C5VV c5vv, C5VT c5vt, EnumC113715Vc enumC113715Vc, MediaResourceCameraPosition mediaResourceCameraPosition, MediaResourceSendSource mediaResourceSendSource, String str, String str2, String str3, String str4, int i, int i2) {
        String strA00;
        this.A01 = i2;
        this.A04 = c5vt;
        this.A00 = i;
        this.A0B = str4;
        this.A0A = str3;
        this.A09 = str2;
        this.A07 = mediaResourceSendSource;
        this.A06 = mediaResourceCameraPosition;
        this.A03 = c5vv;
        this.A08 = str;
        if (i2 == 0) {
            strA00 = "portrait";
        } else if (i2 == 1) {
            strA00 = AbstractC22351AkC.A00(160);
        } else if (i2 != 2) {
            if (i2 != 3) {
                strA00 = XplatRemoteAsset.UNKNOWN;
            }
        }
        this.A0C = strA00;
        this.A05 = enumC113715Vc;
        this.A02 = c22891AtO;
    }
}

package p000X;

import com.facebook.avatarartifacto.mca.MailboxAvatarArtifactoJNI;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.simplejni.NativeHolder;

/* renamed from: X.Aoj, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22623Aoj implements MailboxCallback {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C22622Aoi A01;
    public final /* synthetic */ LAD A02;
    public final /* synthetic */ MailboxFutureImpl A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;

    public C22623Aoj(C22622Aoi c22622Aoi, LAD lad, MailboxFutureImpl mailboxFutureImpl, String str, String str2, String str3, int i) {
        this.A02 = lad;
        this.A00 = i;
        this.A04 = str;
        this.A05 = str2;
        this.A06 = str3;
        this.A01 = c22622Aoi;
        this.A03 = mailboxFutureImpl;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        NativeHolder nativeHolder = (NativeHolder) MailboxAvatarArtifactoJNI.dispatchOIIOOOOO(0, this.A00, 0, obj, this.A04, this.A05, this.A06, C22388Ako.A00(this, 14));
        MailboxFutureImpl mailboxFutureImpl = this.A03;
        C22622Aoi c22622Aoi = this.A01;
        c22622Aoi.A01(nativeHolder);
        mailboxFutureImpl.setResult(c22622Aoi);
    }
}

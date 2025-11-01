package p000X;

import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.XplatRemoteModelVersionFetchCompletionCallback;

/* renamed from: X.Nmy */
/* loaded from: classes9.dex */
public final class C49374Nmy implements InterfaceC50456OTm {

    /* renamed from: $t */
    public final int f2886$t;
    public final Object A00;

    public C49374Nmy(C4LW c4lw, int i) {
        this.f2886$t = i;
        switch (i) {
            case 9:
            case 14:
                this.A00 = c4lw;
                break;
            default:
                this.A00 = c4lw;
                break;
        }
    }

    @Override // p000X.InterfaceC50456OTm
    public final /* synthetic */ void BUl(Throwable th) {
        XplatRemoteModelVersionFetchCompletionCallback xplatRemoteModelVersionFetchCompletionCallback;
        String message;
        switch (this.f2886$t) {
            case 2:
                OW5 ow5 = (OW5) this.A00;
                C24750yX.A0F(th);
                ow5.onFailure(th);
                return;
            case 3:
                NCB ncb = (NCB) this.A00;
                String message2 = th.getMessage();
                if (message2 == null) {
                    message2 = "missing error message";
                }
                ncb.A00.onFail(message2);
                return;
            case 4:
                th.getMessage();
                return;
            case 5:
            case 8:
            default:
                AbstractC22352AkD.A1V(this.A00, th);
                return;
            case 6:
                xplatRemoteModelVersionFetchCompletionCallback = (XplatRemoteModelVersionFetchCompletionCallback) this.A00;
                message = th.getMessage();
                if (message == null) {
                    message = "";
                    break;
                }
                break;
            case 7:
                xplatRemoteModelVersionFetchCompletionCallback = (XplatRemoteModelVersionFetchCompletionCallback) this.A00;
                message = th.getMessage();
                if (message == null) {
                    message = "Failed to receive model version from nmlml";
                    break;
                }
                break;
            case 9:
                ((C4LW) this.A00).onFailure(new C0UM("Unable to retrieve remote keys", th));
                return;
            case 10:
                ((C0VE) this.A00).onFailure(new C0UM("Unable to retrieve list of keys from server", th));
                return;
            case 11:
            case 14:
            case 18:
                ((C4LW) this.A00).onFailure(th);
                return;
            case 12:
                ((C45I) this.A00).onFailure(th);
                return;
            case 13:
                ((OVF) this.A00).CcJ(N6Z.A01(th));
                return;
            case 15:
                ((InterfaceC09350Kg) this.A00).resumeWith(null);
                return;
            case 16:
                OU6 ou6 = (OU6) this.A00;
                C24750yX.A0F(th);
                C24750yX.A0G(th, 0);
                ((C44874L9o) ou6).A00.onFailure(th);
                return;
            case 17:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A00).setException(th);
                return;
        }
        xplatRemoteModelVersionFetchCompletionCallback.onFailure(message);
    }

    public C49374Nmy(Object obj, int i) {
        this.f2886$t = i;
        this.A00 = obj;
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.fury.context.ReqContext;
import com.facebook.messaging.media.photoquality.PhotoQualityCacheItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class EG5 implements InterfaceC09450Kv {

    /* renamed from: $t */
    public final int f1645$t;
    public final Object A00;
    public final Object A01;

    public EG5(Object obj, Object obj2, int i) {
        this.f1645$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00b2 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:92:0x006f, B:94:0x0079, B:96:0x007f, B:98:0x008d, B:100:0x0097, B:102:0x00a3, B:104:0x00a7, B:106:0x00ab, B:109:0x00b2, B:111:0x00bd, B:112:0x00c9), top: B:144:0x006f }] */
    @Override // p000X.InterfaceC09450Kv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00;
        int i;
        boolean zA1S;
        switch (this.f1645$t) {
            case 0:
                iA00 = C0D8.A00(556376819);
                SAD.A01((SAD) this.A00);
                i = 292918460;
                break;
            case 1:
                iA00 = C0D8.A00(-609836498);
                if (ECI.A0q(intent).intValue() == 1) {
                    GSF gsf = (GSF) this.A00;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    C34380GKu c34380GKu = (C34380GKu) C1C7.A03(gsf.A07, anonymousClass473, 100863);
                    synchronized (c34380GKu) {
                        zA1S = AnonymousClass001.A1S(c34380GKu.A00);
                    }
                    if (zA1S) {
                        gsf.A03.DDr(AbstractC10760Rg.A0V("DefaultSendDeliveryReceiptManager-", System.identityHashCode(c34380GKu)), new EDO(gsf, anonymousClass473, 3));
                    }
                }
                i = -136395677;
                break;
            case 2:
                iA00 = C0D8.A00(751488370);
                EWI ewi = (EWI) this.A00;
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("multiple_thread_keys");
                if (parcelableArrayListExtra != null && parcelableArrayListExtra.contains(ewi.A0B)) {
                    ((C5Rw) ewi.A0S.get()).A02(ewi.A0B).A03(new C35073Gk5(ewi, 1));
                }
                i = 825400106;
                break;
            case 3:
                iA00 = C18P.A04(intent, -2076453062);
                ((C2JG) this.A00).A03(Integer.valueOf(intent.getIntExtra("EXTRA_BADGE_COUNT", 0)));
                ((C2JG) this.A01).A03(Integer.valueOf(intent.getIntExtra("EXTRA_BADGE_COUNT_GROUP", 0)));
                i = -853699102;
                break;
            case 4:
                iA00 = C18P.A04(intent, -1483995792);
                ReqContext reqContextA04 = C03H.A04("PhotoQualityServiceHandler", 0);
                N10 n10 = (N10) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                try {
                    ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("thread_key");
                    if (threadKey != null && !ThreadKey.A0u(threadKey) && !((C868442g) C273418w.A0D(n10.A05)).A02(fbUserSession, threadKey)) {
                        PhotoQualityCacheItem photoQualityCacheItem = (PhotoQualityCacheItem) n10.A08.AsH(threadKey);
                        if (photoQualityCacheItem != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (photoQualityCacheItem.threadKey.length() <= 0 || photoQualityCacheItem.resolution == 0 || photoQualityCacheItem.thumbnailResolution == 0 || jCurrentTimeMillis > photoQualityCacheItem.expirationTimeMs) {
                                C863740i c863740i = new C863740i();
                                if (C18P.A1O()) {
                                    c863740i.A07 = ((ViewerContext) C273418w.A0D(n10.A06)).mAuthToken;
                                }
                                ListenableFuture listenableFutureSubmit = ECH.A0p(n10.A03).submit(new OHB(2, threadKey, n10, c863740i));
                                C273418w.A0J(n10.A02, new L9u(n10, threadKey, 23), listenableFutureSubmit);
                            }
                        }
                    }
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i = -1572645203;
                    break;
                } finally {
                }
                break;
            case 5:
                iA00 = C0D8.A00(-412233751);
                C34680GdY c34680GdY = (C34680GdY) this.A00;
                if (((C4F2) c34680GdY.A05.get()).isConnected()) {
                    C18N.A14(c34680GdY.A01).execute(new HBD(this));
                }
                i = 1321602452;
                break;
            default:
                iA00 = C18P.A04(intent, -606424664);
                Parcelable parcelableExtra = intent.getParcelableExtra(C18M.A00(2207));
                if (parcelableExtra != null && parcelableExtra.equals(this.A00)) {
                    ((InterfaceC36308HNj) this.A01).DJE();
                }
                i = -1267038997;
                break;
        }
        C0D8.A01(i, iA00);
    }
}

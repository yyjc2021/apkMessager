package p000X;

import android.net.Uri;
import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AVY implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$urlRefreshStart$retryJob$1";
    public final /* synthetic */ C167327sI A00;
    public final /* synthetic */ QXJ A01;
    public final /* synthetic */ C53860QhX A02;
    public final /* synthetic */ C6JQ A03;
    public final /* synthetic */ C6JP A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public AVY(C167327sI c167327sI, QXJ qxj, C53860QhX c53860QhX, C6JQ c6jq, C6JP c6jp, String str, boolean z) {
        this.A00 = c167327sI;
        this.A02 = c53860QhX;
        this.A06 = z;
        this.A05 = str;
        this.A04 = c6jp;
        this.A03 = c6jq;
        this.A01 = qxj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc A[PHI: r15
      0x00cc: PHI (r15v1 X.QhX) = (r15v0 X.QhX), (r15v2 X.QhX) binds: [B:34:0x00ca, B:30:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        String str2;
        Object obj;
        String str3;
        VideoPlayerParams videoPlayerParams;
        Uri uri;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        String str4;
        C167327sI c167327sI = this.A00;
        String str5 = c167327sI.A0P;
        if (str5 == null) {
            str5 = StrictModeDI.empty;
        }
        C52385PmR c52385PmR = c167327sI.A0I;
        boolean z = true;
        if (c52385PmR != null && !c52385PmR.A00.isDone()) {
            C18960nH.A0O("FbGrootPlayer", "urlRefreshStart: found ongoing graphQL query %s:%d", AnonymousClass001.A1a(AbstractC18990nK.A00(c167327sI.A0I), c167327sI.A02));
            return;
        }
        c167327sI.A02++;
        C50977Ohx c50977OhxA0Z = AbstractC165617oR.A0Z(c167327sI);
        if (c50977OhxA0Z != null) {
            c50977OhxA0Z.A1C = str5;
            long jAhp = c167327sI.Ahp();
            String strA0C = C167327sI.A0C(c167327sI);
            C53860QhX c53860QhX = this.A02;
            long jA12 = c167327sI.A12();
            long jA11 = c167327sI.A11();
            C132016Je c132016Je = c167327sI.A0F;
            if (c132016Je == null || (str4 = c132016Je.A0Z) == null) {
                str4 = "";
            }
            str = null;
            c50977OhxA0Z.Bfg(c53860QhX, strA0C, str5, str4, jAhp, jA12, jA11);
            c167327sI.A21.set(new Pair(c53860QhX.A02, str5));
        } else {
            str = null;
        }
        C6J9 c6j9BB3 = c167327sI.BB3();
        if (c6j9BB3 != null) {
            VideoPlayerParams videoPlayerParams2 = c6j9BB3.A03;
            str2 = videoPlayerParams2;
            if (videoPlayerParams2 != 0) {
                VideoDataSource videoDataSource = videoPlayerParams2.A0a;
                str2 = videoPlayerParams2;
                if (videoDataSource != null) {
                    Object obj2 = videoDataSource.A07;
                    uri = obj2;
                    videoPlayerParams = videoPlayerParams2;
                    obj = obj2;
                    str3 = videoPlayerParams2;
                    if (obj2 == null) {
                    }
                }
                z = false;
                uri = obj;
                videoPlayerParams = str3;
            }
            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
            String strBGD = mobileConfigUnsafeContext.BGD(36877242045236008L);
            C24750yX.A0C(strBGD);
            Set set = c167327sI.A1O.errorCodesForRetriesOnPlaybackErrorMsgr;
            if (!mobileConfigUnsafeContext.Ac4(36314292091494719L)) {
                C53860QhX c53860QhX2 = this.A02;
                if (!AbstractC18130li.A0V(strBGD, String.valueOf(c53860QhX2.A00.errorCode), false)) {
                    if (this.A06) {
                        c53860QhX2 = this.A02;
                        if (set.contains(String.valueOf(c53860QhX2.A00.errorCode))) {
                            if (z) {
                                C18960nH.A0F("FbGrootPlayer", "urlRefreshStart: preventing graphql refresh");
                                String str6 = this.A05;
                                VideoDataSource videoDataSource2 = videoPlayerParams.A0a;
                                if (videoDataSource2 != null) {
                                    str = videoDataSource2.A0B;
                                }
                                boolean zA1T = c167327sI.A1T();
                                boolean z2 = videoPlayerParams.A1M;
                                VideoPlayerParams videoPlayerParams3 = c6j9BB3.A03;
                                C6J2 c6j2 = videoPlayerParams3 == null ? null : videoPlayerParams3.A0Y;
                                boolean z3 = c167327sI.A0b;
                                C24750yX.A0G(uri, 2);
                                C200639fN c200639fN = new C200639fN();
                                c200639fN.A03 = str6;
                                c200639fN.A00 = uri;
                                c200639fN.A02 = str;
                                c200639fN.A05 = zA1T;
                                c200639fN.A04 = z2;
                                c200639fN.A01 = c6j2;
                                c200639fN.A06 = z3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                new AOX(4, this.A04, c53860QhX2, this.A01, c167327sI, this.A03).onSuccess(c200639fN);
                                return;
                            }
                        }
                    }
                }
            }
            C18960nH.A0F("FbGrootPlayer", "urlRefreshStart: graphql refresh");
            FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c167327sI.A0o);
            C188968vN c188968vN = c167327sI.A1P;
            C24750yX.A0G(fbUserSessionA0M, 1);
            String str7 = this.A05;
            C85303yD c85303yDA01 = c188968vN.A01(fbUserSessionA0M, C188968vN.A00(str7), new AOI(str7, new AOX(4, this.A04, this.A02, this.A01, c167327sI, this.A03), 4), mobileConfigUnsafeContext.Ac4(2342156004248590692L));
            C52385PmR c52385PmR2 = new C52385PmR();
            c52385PmR2.A00 = c85303yDA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c167327sI.A0I = c52385PmR2;
        }
        str2 = str;
        obj = str;
        str3 = str2;
        z = false;
        uri = obj;
        videoPlayerParams = str3;
        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c167327sI.A13;
        String strBGD2 = mobileConfigUnsafeContext.BGD(36877242045236008L);
        C24750yX.A0C(strBGD2);
        Set set2 = c167327sI.A1O.errorCodesForRetriesOnPlaybackErrorMsgr;
        if (!mobileConfigUnsafeContext.Ac4(36314292091494719L)) {
        }
        C18960nH.A0F("FbGrootPlayer", "urlRefreshStart: graphql refresh");
        FbUserSession fbUserSessionA0M2 = AbstractC93754aD.A0M(c167327sI.A0o);
        C188968vN c188968vN2 = c167327sI.A1P;
        C24750yX.A0G(fbUserSessionA0M2, 1);
        String str72 = this.A05;
        C85303yD c85303yDA012 = c188968vN2.A01(fbUserSessionA0M2, C188968vN.A00(str72), new AOI(str72, new AOX(4, this.A04, this.A02, this.A01, c167327sI, this.A03), 4), mobileConfigUnsafeContext.Ac4(2342156004248590692L));
        C52385PmR c52385PmR22 = new C52385PmR();
        c52385PmR22.A00 = c85303yDA012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c167327sI.A0I = c52385PmR22;
    }
}

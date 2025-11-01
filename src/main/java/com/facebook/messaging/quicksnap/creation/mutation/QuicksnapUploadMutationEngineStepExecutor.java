package com.facebook.messaging.quicksnap.creation.mutation;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18O;
import p000X.C29004Dku;
import p000X.C30333EIp;
import p000X.C5L7;
import p000X.C5VO;
import p000X.C5VS;
import p000X.C5VV;
import p000X.C5VY;
import p000X.C5VZ;
import p000X.EnumC25944CKq;
import p000X.HRG;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC163667kp;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class QuicksnapUploadMutationEngineStepExecutor implements InterfaceC163667kp {
    public FbUserSession A00;
    public EnumC25944CKq A01;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    @Override // p000X.InterfaceC163667kp
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ASf(MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        MediaUploadResult mediaUploadResult;
        String str;
        if (C29004Dku.A02(30, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 30);
            }
        }
        Object objA00 = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            Uri uri = msgrQuicksnapCreationInfo.A00;
            if (uri == null) {
                throw AnonymousClass001.A0L("localFileUrl is null");
            }
            FbUserSession fbUserSession = this.A00;
            c29004DkuA00.A01 = msgrQuicksnapCreationInfo;
            c29004DkuA00.A00 = 1;
            C5VS c5vs = new C5VS();
            c5vs.A0G = uri;
            c5vs.A07(C5VO.A08);
            c5vs.A05(C5VV.A03);
            c5vs.A0Z = new MediaResourceSendSource(C5VY.A0j, C5VZ.A02);
            objA00 = C5L7.A00(((HRG) AbstractC29061Hl.A06(fbUserSession, 132652)).DCs(AbstractC93734aB.A0p(c5vs), false), c29004DkuA00);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            msgrQuicksnapCreationInfo = (MsgrQuicksnapCreationInfo) c29004DkuA00.A01;
            C0AX.A01(objA00);
        }
        C30333EIp c30333EIp = (C30333EIp) objA00;
        if (c30333EIp == null || (mediaUploadResult = c30333EIp.A00) == null || (str = mediaUploadResult.A08) == null) {
            throw AnonymousClass001.A0L("mediaFbId is null");
        }
        String str2 = msgrQuicksnapCreationInfo.A03;
        String str3 = msgrQuicksnapCreationInfo.A02;
        Uri uri2 = msgrQuicksnapCreationInfo.A00;
        MsgrQuicksnapArchive msgrQuicksnapArchive = msgrQuicksnapCreationInfo.A01;
        C18O.A1L(str2, 1, str3);
        MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo2 = new MsgrQuicksnapCreationInfo();
        msgrQuicksnapCreationInfo2.A04 = str;
        msgrQuicksnapCreationInfo2.A03 = str2;
        msgrQuicksnapCreationInfo2.A05 = str;
        msgrQuicksnapCreationInfo2.A02 = str3;
        msgrQuicksnapCreationInfo2.A00 = uri2;
        msgrQuicksnapCreationInfo2.A01 = msgrQuicksnapArchive;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return msgrQuicksnapCreationInfo2;
    }

    @Override // p000X.InterfaceC163667kp
    public EnumC25944CKq BFc() {
        return this.A01;
    }
}

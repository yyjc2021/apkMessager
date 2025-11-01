package com.facebook.messaging.quicksnap.creation.mutation;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapCreationRepositoryImpl;
import p000X.AbstractC26039CPi;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C273418w;
import p000X.C29006Dkw;
import p000X.C4U;
import p000X.EnumC25944CKq;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC163667kp;

/* loaded from: classes6.dex */
public final class QuicksnapGraphQLMutationEngineStepExecutor implements InterfaceC163667kp {
    public FbUserSession A00;
    public C273418w A01;
    public EnumC25944CKq A02;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // p000X.InterfaceC163667kp
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object ASf(MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo, InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(47, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 47);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            MsgrQuicksnapCreationRepositoryImpl msgrQuicksnapCreationRepositoryImpl = (MsgrQuicksnapCreationRepositoryImpl) C273418w.A0D(this.A01);
            c29006DkwA00.A00 = 1;
            objA00 = msgrQuicksnapCreationRepositoryImpl.A00(msgrQuicksnapCreationInfo, c29006DkwA00);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) objA00;
        if (abstractC26039CPi instanceof C4U) {
            return ((C4U) abstractC26039CPi).A00;
        }
        throw AnonymousClass001.A0P(AnonymousClass001.A0Z(abstractC26039CPi, "Failed to create quicksnap: ", AnonymousClass001.A0k()));
    }

    @Override // p000X.InterfaceC163667kp
    public EnumC25944CKq BFc() {
        return this.A02;
    }
}

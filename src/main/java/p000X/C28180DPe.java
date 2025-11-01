package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;

/* renamed from: X.DPe */
/* loaded from: classes6.dex */
public final class C28180DPe implements EAG {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C23374B5v A01;

    public C28180DPe(Context context, C23374B5v c23374B5v) {
        this.A01 = c23374B5v;
        this.A00 = context;
    }

    @Override // p000X.EAG
    public void CNB(long j, String str, int i, Boolean bool) {
        C24750yX.A0G(str, 2);
        C23374B5v c23374B5v = this.A01;
        ThreadViewParams threadViewParamsA02 = C23374B5v.A02(c23374B5v, bool, "peoples_tab_recommended_public_channels", str, j);
        C23374B5v.A05(c23374B5v, i, j);
        C118315hS c118315hS = (C118315hS) C273418w.A0D(c23374B5v.A08);
        FbUserSession fbUserSession = c23374B5v.A00;
        if (fbUserSession != null) {
            EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1z;
            String str2 = C23374B5v.A01(c23374B5v).mValue;
            C24750yX.A0C(str2);
            c118315hS.A0F(fbUserSession, enumC28021Bz, str2, j);
            C25U c25u = (C25U) C273418w.A0D(c23374B5v.A0A);
            FbUserSession fbUserSession2 = c23374B5v.A00;
            if (fbUserSession2 != null) {
                ThreadKey threadKey = threadViewParamsA02.A08;
                Boolean boolA0g = C18N.A0g();
                c25u.A00(fbUserSession2, threadKey, boolA0g, boolA0g);
                C23374B5v.A03(this.A00, threadViewParamsA02);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAG
    public void CNC(long j, String str, int i, Boolean bool) {
        Pj8 pj8;
        String str2;
        C24750yX.A0G(str, 1);
        String strA00 = AbstractC93724aA.A00(48);
        C23374B5v c23374B5v = this.A01;
        ThreadViewParams threadViewParamsA02 = C23374B5v.A02(c23374B5v, bool, strA00, str, j);
        ThreadPreviewParams threadPreviewParams = threadViewParamsA02.A0F;
        if (threadPreviewParams == null || (pj8 = threadPreviewParams.A01) == null || (str2 = pj8.mValue) == null) {
            throw AnonymousClass001.A0O();
        }
        EnumC28021Bz enumC28021Bz = c23374B5v.A04;
        if (enumC28021Bz == null) {
            C24750yX.A0O("entryPoint");
            throw C0RU.createAndThrow();
        }
        int iOrdinal = enumC28021Bz.ordinal();
        CO7 co7 = iOrdinal != 47 ? (iOrdinal == 83 || iOrdinal == 33) ? CO7.A0P : (iOrdinal == 87 || iOrdinal == 88) ? CO7.A04 : CO7.A0a : CO7.A0H;
        C23374B5v.A05(c23374B5v, i, j);
        SJ0 sj0 = c23374B5v.A05;
        if (sj0 != null) {
            sj0.A01(new DTI(this.A00, co7, c23374B5v, threadViewParamsA02, str2, 1, j), null, str2, j);
        }
    }

    @Override // p000X.EAG
    public void CSd() {
    }
}

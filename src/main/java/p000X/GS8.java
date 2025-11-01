package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GS8 {
    public C155767Pb A00;
    public final Context A01;
    public final C273418w A04;
    public final Context A02 = C18N.A0D();
    public final C273418w A03 = C273518x.A00(82052);
    public final C273418w A05 = C273318u.A00(147482);

    public GS8() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A04 = ECG.A0O(contextA0D);
    }

    public static final C51332Ox A00(FbUserSession fbUserSession) {
        C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        if (str.length() != 0) {
            builderA0x.add((Object) C18N.A0a(str));
        }
        return c36571hz.A0O(builderA0x.build(), true);
    }

    public static final ImmutableList A01(FbUserSession fbUserSession) {
        ImmutableList immutableListBuild;
        C24750yX.A0G(fbUserSession, 0);
        VideoChatLink videoChatLink = ((C40611px) C1C7.A05(fbUserSession, 66479)).A01;
        if (videoChatLink == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            ImmutableList immutableList = videoChatLink.A07;
            C24750yX.A0C(immutableList);
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                User userA0Z = C18N.A0Z(c4ggA0e);
                if (userA0Z.A02() != C2MA.NOT_BLOCKED) {
                    builder.add((Object) userA0Z);
                }
            }
            immutableListBuild = builder.build();
        }
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A02(FbUserSession fbUserSession) {
        boolean z;
        C40561pr c40561pr = (C40561pr) C1C7.A05(fbUserSession, 68177);
        CallModel callModelA01 = AbstractC186988qx.A01(c40561pr.A01());
        if (!C8R2.A0J(callModelA01)) {
            z = C8R2.A0I(callModelA01);
        }
        return C8R2.A0D(AbstractC186988qx.A01(c40561pr.A01())) || !z;
    }

    public static final boolean A03(FbUserSession fbUserSession, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 66479);
        if (!str.equals(((FbUserSessionImpl) fbUserSession).A02) && ((C40611px) c29931LmA0L.get()).A0I()) {
            return true;
        }
        if (((C40531pn) ((C49W) C1C7.A05(fbUserSession, 65713))).A06 != null) {
            return !C5T5.A04(r0, str);
        }
        return false;
    }

    public final String A04(String str) {
        String strA00 = AbstractC33265Fmf.A00(str);
        Context context = this.A02;
        Resources resources = context.getResources();
        C273418w.A0G(this.A05);
        String strA0t = AbstractC165617oR.A0t(resources, ECK.A1B(context), strA00, 2132031430);
        C24750yX.A0C(strA0t);
        return strA0t;
    }

    public final boolean A05(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        CallModel callModelA01 = AbstractC186988qx.A01(((C40561pr) C1C7.A05(fbUserSession, 68177)).A01());
        C1C7.A02(null, fbUserSession, 66479);
        C40611px c40611px = (C40611px) C1C7.A05(fbUserSession, 66479);
        return c40611px.A0I() && c40611px.A0F() && C8R2.A08(callModelA01).size() < 2;
    }
}

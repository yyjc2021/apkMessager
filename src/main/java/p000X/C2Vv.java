package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.Map;

/* renamed from: X.2Vv */
/* loaded from: classes2.dex */
public final class C2Vv {
    public static final Map A06 = C05A.A0D(new C03R(0, XplatRemoteAsset.UNKNOWN), new C03R(1, "initializing"), new C03R(2, "complete"), new C03R(3, "resnapshotting"), new C03R(4, "paging"));
    public C2Vx A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;

    public C2Vv(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(67424);
        this.A04 = C273518x.A00(67341);
        this.A03 = C273518x.A00(67806);
        this.A05 = C273518x.A00(67812);
    }
}

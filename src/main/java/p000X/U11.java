package p000X;

import com.facebook.rsys.screenshare.gen.PeerScreenShareStates;
import com.facebook.rsys.screenshare.gen.ScreenShareModel;
import java.util.HashSet;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public final /* synthetic */ class U11 extends C0L1 implements Function1 {
    public static final U11 A00 = new U11();

    public U11() {
        super(1, SZS.class, "screenSharingPeers", "screenSharingPeers(Lcom/facebook/rsys/screenshare/gen/ScreenShareModel;)Ljava/util/HashSet;", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        HashSet hashSet;
        ScreenShareModel screenShareModel = (ScreenShareModel) obj;
        C24750yX.A0G(screenShareModel, 0);
        PeerScreenShareStates peerScreenShareStates = screenShareModel.peerStates;
        return (peerScreenShareStates == null || (hashSet = peerScreenShareStates.screenSharingPeers) == null) ? AnonymousClass001.A0x() : hashSet;
    }
}

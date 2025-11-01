package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.takedown.threadsummary.model.CommunityTakeDownMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.ACf, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21201ACf implements InterfaceC163657ko {
    public static final C21201ACf A00 = new C21201ACf();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    @Override // p000X.InterfaceC163657ko
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC161477hB A4o(FbUserSession fbUserSession, InterfaceC21890AcA interfaceC21890AcA, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities) {
        boolean z;
        C24750yX.A0G(interfaceC162797jO, 2);
        if (!C157917aq.A00.A00(interfaceC162797jO, false)) {
            return null;
        }
        ECS ecs = (ECS) interfaceC162797jO;
        EnumC50842Md enumC50842Md = (EnumC50842Md) ((Map) EnumC50842Md.A00.getValue()).get(ecs.mResultSet.getNullableInteger(0, 72));
        CommunityTakeDownMetadata communityTakeDownMetadata = enumC50842Md != null ? new CommunityTakeDownMetadata(enumC50842Md) : null;
        AnonymousClass289 anonymousClass289 = C146056rl.A05;
        long j = ecs.mResultSet.getLong(0, 7);
        Long nullableLong = ecs.mResultSet.getNullableLong(0, 66);
        C146056rl c146056rl = new C146056rl();
        c146056rl.A00 = j;
        c146056rl.A02 = nullableLong;
        c146056rl.A01 = communityTakeDownMetadata;
        if (communityTakeDownMetadata != null) {
            z = communityTakeDownMetadata.A01;
        }
        c146056rl.A04 = z;
        c146056rl.A03 = communityTakeDownMetadata != null && communityTakeDownMetadata.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c146056rl;
    }

    @Override // p000X.InterfaceC163657ko
    public AnonymousClass289 Auy() {
        return C146056rl.A05;
    }
}

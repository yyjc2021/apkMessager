package p000X;

import com.facebook.fbavatar.artifacto.datasource.AvatarArtifactMsys;
import com.facebook.messaging.muteng.engine.logger.MutationEngineLoggerImpl;
import com.facebook.presence.note.p096ui.creation.inspiration.NoteCreationInspirationFetcher;
import com.meta.wearable.acdc.sdk.socket.bluetooth.BluetoothSocketWrapper;
import com.oculus.auth.libraries.accountauth.AccountAuthProviderImpl;

/* renamed from: X.Dkm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28996Dkm extends C0M7 {

    /* renamed from: $t */
    public final int f1416$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28996Dkm(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1416$t = i;
        this.A04 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C28996Dkm) && ((C28996Dkm) obj).f1416$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1416$t;
        this.A03 = obj;
        this.A01 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return ((AvatarArtifactMsys) this.A04).A01(null, null, null, this, 0);
            case 1:
                return MutationEngineLoggerImpl.A01((MutationEngineLoggerImpl) this.A04, this, 0);
            case 2:
                return ((NoteCreationInspirationFetcher) this.A04).A00(this);
            case 3:
                return ((BluetoothSocketWrapper) this.A04).AHi(this);
            default:
                return AccountAuthProviderImpl.A00(this);
        }
    }
}

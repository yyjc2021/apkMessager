package p000X;

import androidx.room.coroutines.PooledConnectionImpl;
import com.facebook.messaging.avatar.stickersuggestions.datasource.TheOneStickerFetcher;
import com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.eventhandler.ThirdPartyChatsUsernameRevocationEventHandlerUtils;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsRepository;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreLoadThreadFromNetworkUtil;

/* renamed from: X.Dko */
/* loaded from: classes6.dex */
public final class C28998Dko extends C0M7 {

    /* renamed from: $t */
    public final int f1418$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public boolean A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28998Dko(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1418$t = i;
        this.A05 = obj;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C28998Dko) && ((C28998Dko) obj).f1418$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1418$t;
        this.A03 = obj;
        this.A00 |= Integer.MIN_VALUE;
        switch (i) {
            case 0:
                return PooledConnectionImpl.A02((PooledConnectionImpl) this.A05, this, false);
            case 1:
                return TheOneStickerFetcher.A00((TheOneStickerFetcher) this.A05, null, this, false);
            case 2:
                return ((ThirdPartyChatsUsernameRevocationEventHandlerUtils) this.A05).A01(null, null, this);
            case 3:
                return ((GoogleDriveViewData) this.A05).A0A(null, this, false);
            case 4:
                return ((ReactionsRepository) this.A05).A06(null, this, false);
            case 5:
                return ((ReactionsRepository) this.A05).A05(null, this, false);
            case 6:
                return NOC.A01(null, null, (NOC) this.A05, this, false);
            case 7:
                return ((MDCoreLoadThreadFromNetworkUtil) this.A05).A01(this, null);
            default:
                return ((MDCoreLoadThreadFromNetworkUtil) this.A05).A02(this, null);
        }
    }
}

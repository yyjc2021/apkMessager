package p000X;

import androidx.room.coroutines.PooledConnectionImpl;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapAudienceRepositoryImpl;
import com.facebook.messaging.sharedalbum.repository.RepositoryHelperKt;
import com.facebook.messaging.wellbeing.ondevicenudity.modelloader.NudityModelDownloadManager;
import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import com.instagram.direct.modularsync.orchestrator.MDCoreDataFetcher;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;
import com.meta.metaai.coreux.richresponse.inlineentity.RichResponseCitationInlineEntitySpanHandler;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler;

/* renamed from: X.Dkv */
/* loaded from: classes6.dex */
public final class C29005Dkv extends C0M7 {

    /* renamed from: $t */
    public final int f1425$t;
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29005Dkv(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f1425$t = 3;
    }

    public static void A00(Object obj, C29005Dkv c29005Dkv) {
        c29005Dkv.A04 = obj;
        c29005Dkv.A01 |= Integer.MIN_VALUE;
    }

    public static boolean A01(int i, Object obj) {
        return (obj instanceof C29005Dkv) && ((C29005Dkv) obj).f1425$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f1425$t) {
            case 0:
                A00(obj, this);
                return PooledConnectionImpl.A01(null, (PooledConnectionImpl) this.A05, this, null);
            case 1:
                A00(obj, this);
                return ((InteropAppRepository) this.A05).A00(null, this, 0);
            case 2:
                A00(obj, this);
                return ((MsgrQuicksnapAudienceRepositoryImpl) this.A05).A02(null, null, this);
            case 3:
                this.A05 = obj;
                this.A01 |= Integer.MIN_VALUE;
                return RepositoryHelperKt.A02(null, null, null, null, this, 0);
            case 4:
                A00(obj, this);
                return NudityModelDownloadManager.A00((NudityModelDownloadManager) this.A05, null, this);
            case 5:
                A00(obj, this);
                return ((RawVideoMixer) this.A05).A00(0, this);
            case 6:
                A00(obj, this);
                return ((MDCoreDataFetcher) this.A05).A02(null, this);
            case 7:
                A00(obj, this);
                return ((MDCoreResnapshotHandler) this.A05).A02(null, null, this, 0);
            case 8:
                A00(obj, this);
                return RichResponseCitationInlineEntitySpanHandler.A00((RichResponseCitationInlineEntitySpanHandler) this.A05, null, this);
            case 9:
                A00(obj, this);
                return ((ImagineEditRepository) this.A05).A06(null, null, null, this, 0);
            case 10:
                A00(obj, this);
                return ((GattHandler) this.A05).A02(null, this);
            default:
                A00(obj, this);
                return C42036JuI.A06(null, this, null, (C42036JuI) this.A05, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29005Dkv(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1425$t = i;
        this.A05 = obj;
    }
}

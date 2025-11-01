package p000X;

import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Map;

/* renamed from: X.8sz */
/* loaded from: classes5.dex */
public final class C188038sz implements InterfaceC162707jE {

    /* renamed from: $t */
    public final int f551$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C188038sz(int i, Object obj, Object obj2, Object obj3) {
        this.f551$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00d3  */
    @Override // p000X.InterfaceC162707jE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get() {
        Object c53z;
        InterfaceC165267ne interfaceC165267ne;
        String host;
        Uri.Builder builderAppendQueryParameter;
        int i;
        Uri uri;
        if (this.f551$t != 0) {
            VideoPlayerParams videoPlayerParams = (VideoPlayerParams) this.A02;
            C6BA c6ba = (C6BA) this.A01;
            C44301x5 c44301x5 = (C44301x5) this.A00;
            VideoDataSource videoDataSource = videoPlayerParams.A0a;
            C78303kQ c78303kQ = null;
            try {
                Uri uriA04 = C0C4.A04(c6ba.AMf((videoDataSource == null || (uri = videoDataSource.A07) == null) ? "" : String.valueOf(uri)));
                if (uriA04 != null) {
                    C2F8 c2f8A01 = C2F8.A01(uriA04);
                    c2f8A01.A0I = true;
                    c2f8A01.A0J = true;
                    C2CA c2ca = new C2CA();
                    c2ca.A0A = false;
                    c2ca.A07 = false;
                    c2f8A01.A04 = new C2C8(c2ca);
                    int i2 = c44301x5.A01;
                    if (i2 > 0 && (i = c44301x5.A00) > 0) {
                        c78303kQ = new C78303kQ(i2, i, 2048.0f, 0.6666667f);
                    }
                    c2f8A01.A06 = c78303kQ;
                    return c2f8A01.A04();
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            throw AnonymousClass001.A0O();
        }
        C1729985y c1729985y = (C1729985y) this.A02;
        C6BA c6ba2 = c1729985y.A06;
        String strAMf = c6ba2.AMf(c1729985y.A09);
        if (strAMf.length() == 0) {
            strAMf = c6ba2.AMf(c1729985y.A08);
        }
        C24750yX.A0E(strAMf);
        C2JG c2jg = (C2JG) this.A01;
        Uri uriA042 = null;
        try {
            uriA042 = C0C4.A04(strAMf);
        } catch (SecurityException | UnsupportedOperationException unused2) {
        }
        if (!c1729985y.A0C) {
            c53z = C5LL.A01(uriA042, c1729985y.A0A);
        } else if (uriA042 == null || (host = uriA042.getHost()) == null) {
            if (c2jg.A00() == TriState.UNSET) {
                String str = c1729985y.A07;
                if (str != null && str.length() != 0) {
                    AnonymousClass861.A00(str, "check_image_exists_in_cache");
                }
                ((C2DT) C272118f.A01(32785)).A0D(uriA042).DDv(new C37844Hyj(c2jg, 6), AbstractC93734aB.A1F(16437));
            } else if (c2jg.A00() != TriState.NO) {
                C54V c54v = C54U.A03;
                InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uriA042, c1729985y.A0A);
                Map mapAnh = null;
                if ((interfaceC162197iLA01 instanceof InterfaceC165267ne) && (interfaceC165267ne = (InterfaceC165267ne) interfaceC162197iLA01) != null) {
                    mapAnh = interfaceC165267ne.Anh();
                }
                C2F8 c2f8A012 = C2F8.A01(c54v.A00(interfaceC162197iLA01));
                c2f8A012.A0B = EnumC49242Fa.DISK_CACHE;
                c53z = new C53Z(EnumC49242Fa.FULL_FETCH, c2f8A012.A04(), mapAnh);
            }
            c53z = C5LL.A02;
        } else {
            Uri uriBuild = null;
            if (host.endsWith("tam-attachment") && !C24750yX.areEqual(uriA042.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
                c2jg.A03(TriState.YES);
                Uri.Builder builderBuildUpon = uriA042.buildUpon();
                if (builderBuildUpon != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("rl", ConstantsKt.CAMERA_ID_BACK)) != null) {
                    uriBuild = builderAppendQueryParameter.build();
                }
                c53z = C5LL.A01(uriBuild, c1729985y.A0A);
            }
        }
        C24750yX.A0C(c53z);
        return c53z;
    }
}

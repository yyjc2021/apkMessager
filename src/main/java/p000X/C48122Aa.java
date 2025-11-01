package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.fbservice.results.DataFetchDisposition;

/* renamed from: X.2Aa */
/* loaded from: classes2.dex */
public final class C48122Aa {
    public C37091iv A00;
    public final C273418w A03 = C273518x.A00(65723);
    public final C273418w A01 = C273518x.A00(16721);
    public final C273418w A02 = C273518x.A00(16756);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, C35581gE c35581gE) {
        int i;
        String strAYw;
        C37091iv c37091iv = (C37091iv) c35581gE.A00.A02(null, C37091iv.class);
        if (this.A00 == c37091iv || c37091iv == null) {
            return;
        }
        this.A00 = c37091iv;
        DataFetchDisposition dataFetchDisposition = c37091iv.A01;
        String string = c37091iv.A03.toString();
        String strA00 = ((C24S) this.A01.A00.get()).A00(context);
        if (strA00 != null) {
            if (dataFetchDisposition.A08) {
                EnumC37111iy enumC37111iy = dataFetchDisposition.A07;
                if (enumC37111iy == EnumC37111iy.IN_MEMORY_CACHE || enumC37111iy == EnumC37111iy.LOCAL_DISK_CACHE) {
                    i = 2;
                } else {
                    i = 3;
                    if (enumC37111iy == EnumC37111iy.LOCAL_UNSPECIFIED_CACHE) {
                    }
                }
            } else {
                i = 1;
            }
            if (context instanceof InterfaceC83863v3) {
                strAYw = ((InterfaceC83863v3) context).AYw();
                if (strAYw == null) {
                    strAYw = XplatRemoteAsset.UNKNOWN;
                }
            } else {
                strAYw = "";
            }
            this.A02.A00.get();
            C2R7 c2r7 = new C2R7("content");
            c2r7.A0C("flags", i);
            c2r7.A01 = -1L;
            c2r7.A0E("pigeon_reserved_keyword_module", strAYw);
            c2r7.A0E("pigeon_reserved_keyword_uuid", strA00);
            c2r7.A0E("load_type", string);
            C35291fi c35291fi = (C35291fi) this.A03.A00.get();
            if (C2RA.A00 == null) {
                synchronized (C2RA.class) {
                    if (C2RA.A00 == null) {
                        C2RA.A00 = new C2RA(c35291fi);
                    }
                }
            }
            C2RA.A00.A03(c2r7);
        }
    }
}

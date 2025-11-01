package p000X;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.Org */
/* loaded from: classes10.dex */
public final class HandlerC51360Org extends Handler {
    public boolean A00;
    public final /* synthetic */ RHD A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51360Org(Looper looper, RHD rhd) {
        super(looper);
        this.A01 = rhd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.QYy] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.QYy] */
    /* JADX WARN: Type inference failed for: r0v9, types: [byte[]] */
    public static byte[] A00(InterfaceC56105Rw5 interfaceC56105Rw5, String str, Map map, byte[] bArr) throws IOException {
        Map map2;
        List listA0y;
        RHB rhb = new RHB(interfaceC56105Rw5);
        Uri uri = Uri.parse(str);
        AbstractC116205dI.A04(uri, "The uri must be set.");
        C53717QYy c53717QYy = c53717QYy;
        C53717QYy c53717QYy2 = new C53717QYy(uri, null, null, map, bArr, 2, 1, 0L, 0L, -1L);
        int i = 0;
        while (true) {
            try {
                PdA pdA = new PdA();
                pdA.A03 = false;
                pdA.A02 = false;
                pdA.A00 = rhb;
                pdA.A01 = c53717QYy;
                pdA.A04 = new byte[1];
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                try {
                    c53717QYy = AbstractC112445Ot.A01(pdA);
                    return c53717QYy;
                } catch (Pbt e) {
                    try {
                        int i2 = e.responseCode;
                        String strA0w = null;
                        if ((i2 == 307 || i2 == 308) && i < 5 && (map2 = e.headerFields) != null && (listA0y = AbstractC44810L6p.A0y("Location", map2)) != null && !listA0y.isEmpty()) {
                            strA0w = C18N.A0w(listA0y, 0);
                        }
                        if (strA0w == null) {
                            throw e;
                        }
                        i++;
                        long j = c53717QYy.A04;
                        int i3 = c53717QYy.A01;
                        byte[] bArr2 = c53717QYy.A09;
                        Map map3 = c53717QYy.A08;
                        long j2 = c53717QYy.A03;
                        long j3 = c53717QYy.A02;
                        String str2 = c53717QYy.A07;
                        int i4 = c53717QYy.A00;
                        Object obj = c53717QYy.A06;
                        Uri uri2 = Uri.parse(strA0w);
                        AbstractC116205dI.A04(uri2, "The uri must be set.");
                        c53717QYy = new C53717QYy(uri2, obj, str2, map3, bArr2, i3, i4, j, j2, j3);
                        try {
                            pdA.close();
                        } catch (IOException unused) {
                        }
                    } finally {
                        try {
                            pdA.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            } catch (Exception e2) {
                Uri uri3 = rhb.A01;
                Map mapBAo = rhb.A03.BAo();
                long j4 = rhb.A00;
                C52137Pcl c52137Pcl = new C52137Pcl(e2);
                c52137Pcl.dataSpec = c53717QYy2;
                c52137Pcl.uriAfterRedirects = uri3;
                c52137Pcl.responseHeaders = mapBAo;
                c52137Pcl.bytesLoaded = j4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw c52137Pcl;
            }
        }
    }

    public void A01(int i, Object obj, boolean z) {
        QJN.A03.getAndIncrement();
        SystemClock.elapsedRealtime();
        C52561PpU c52561PpU = new C52561PpU();
        c52561PpU.A02 = z;
        c52561PpU.A01 = obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC93734aB.A1I(this, c52561PpU, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler
    public void handleMessage(Message message) throws C52137Pcl {
        Exception excA00;
        C52561PpU c52561PpU = (C52561PpU) message.obj;
        try {
            int i = message.what;
            if (i == 1) {
                C52618PqP c52618PqP = this.A01.A0C;
                C52497PoP c52497PoP = (C52497PoP) c52561PpU.A01;
                excA00 = A00(c52618PqP.A00.AJy(), AbstractC10760Rg.A0k(c52497PoP.A00, "&signedRequest=", new String(c52497PoP.A01, StandardCharsets.UTF_8)), Collections.emptyMap(), null);
            } else {
                if (i != 2) {
                    throw new RuntimeException();
                }
                RHD rhd = this.A01;
                C52618PqP c52618PqP2 = rhd.A0C;
                UUID uuid = rhd.A0G;
                C52496PoO c52496PoO = (C52496PoO) c52561PpU.A01;
                String str = c52496PoO.A00;
                if (c52618PqP2.A03 || TextUtils.isEmpty(str)) {
                    str = c52618PqP2.A01;
                }
                if (TextUtils.isEmpty(str)) {
                    Map mapEmptyMap = Collections.emptyMap();
                    Uri uri = Uri.EMPTY;
                    AbstractC116205dI.A04(uri, "The uri must be set.");
                    C53717QYy c53717QYy = new C53717QYy(uri, null, null, mapEmptyMap, null, 1, 0, 0L, 0L, -1L);
                    ImmutableMap immutableMap = RegularImmutableMap.A03;
                    C52137Pcl c52137Pcl = new C52137Pcl(AnonymousClass001.A0P("No license URL"));
                    c52137Pcl.dataSpec = c53717QYy;
                    c52137Pcl.uriAfterRedirects = uri;
                    c52137Pcl.responseHeaders = immutableMap;
                    c52137Pcl.bytesLoaded = 0L;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw c52137Pcl;
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                UUID uuid2 = AbstractC51151Ol2.A02;
                mapA0w.put("Content-Type", uuid2.equals(uuid) ? "text/xml" : AbstractC51151Ol2.A00.equals(uuid) ? "application/json" : "application/octet-stream");
                if (uuid2.equals(uuid)) {
                    mapA0w.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
                }
                Map map = c52618PqP2.A02;
                synchronized (map) {
                    try {
                        mapA0w.putAll(map);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                excA00 = A00(c52618PqP2.A00.AJy(), str, mapA0w, c52496PoO.A01);
            }
        } catch (C52137Pcl e) {
            C52561PpU c52561PpU2 = (C52561PpU) message.obj;
            excA00 = e;
            if (c52561PpU2.A02) {
                int i2 = c52561PpU2.A00 + 1;
                c52561PpU2.A00 = i2;
                excA00 = e;
                if (i2 <= 3) {
                    AtomicLong atomicLong = QJN.A03;
                    SystemClock.elapsedRealtime();
                    SystemClock.elapsedRealtime();
                    boolean z = e.getCause() instanceof IOException;
                    Throwable cause = e.getCause();
                    IOException c52130Pce = z ? (IOException) cause : new C52130Pce(cause);
                    int i3 = c52561PpU2.A00;
                    excA00 = e;
                    if (!(c52130Pce instanceof C152217Ae)) {
                        excA00 = e;
                        if (!(c52130Pce instanceof FileNotFoundException)) {
                            excA00 = e;
                            if (!(c52130Pce instanceof Pbs)) {
                                excA00 = e;
                                if (!(c52130Pce instanceof C52143Pcr)) {
                                    excA00 = e;
                                    if (!Pd1.A01(c52130Pce)) {
                                        long jA0F = AbstractC50866Og1.A0F(i3);
                                        excA00 = e;
                                        if (jA0F != -9223372036854775807L) {
                                            synchronized (this) {
                                                if (!this.A00) {
                                                    sendMessageDelayed(Message.obtain(message), jA0F);
                                                    return;
                                                }
                                                excA00 = e;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            AbstractC116545dq.A06("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
            excA00 = e2;
        }
        RHD rhd2 = this.A01;
        synchronized (this) {
            if (!this.A00) {
                AbstractC93734aB.A1I(rhd2.A05, Pair.create(c52561PpU.A01, excA00), message.what);
            }
        }
    }
}

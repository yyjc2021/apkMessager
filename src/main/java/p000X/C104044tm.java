package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.google.common.base.Platform;
import com.google.common.base.Preconditions;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.4tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104044tm {
    public final C1UK A00;
    public final AnonymousClass469 A01;
    public final boolean A02;

    public C104044tm(C1UK c1uk, AnonymousClass469 anonymousClass469, boolean z) {
        this.A01 = anonymousClass469;
        this.A00 = c1uk;
        this.A02 = z;
    }

    public C7EB A00(MZe mZe, EnumC52156Pdg enumC52156Pdg, PnM pnM, URI uri, Map map) {
        CallableC44924LCr callableC44924LCr;
        File file;
        InputStream inputStream;
        int i;
        int i2;
        String strA0e;
        String strA0c;
        boolean zContains = uri.toString().contains("graph-video");
        boolean zContains2 = uri.toString().contains("rupload");
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        String strA00 = AbstractC156047Tq.A00(uri);
        String string = uri.toString();
        String strA0d = string.indexOf(AbstractC10760Rg.A0Z("facebook.com", "/")) >= 0 ? AnonymousClass001.A0d(string, (r1 + r0.length()) - 1) : "";
        if (Platform.stringIsNullOrEmpty(strA00)) {
            String strA0k = AbstractC10760Rg.A0k("Invalid or non-Facebook URI: ", uri.toString(), " (Non-Retriable)");
            C24750yX.A0G(strA0k, 1);
            mZe.A02(new C52312PkR(null, null, strA0k, Collections.emptyMap(), 0, 0L, false, false), RegularImmutableMap.A03, 0, false);
            return null;
        }
        C65532xw c65532xw = new C65532xw();
        if (enumC52156Pdg.ordinal() != 0) {
            C49484Np5 c49484Np5 = new C49484Np5(fbUserSessionA06);
            if (pnM != null) {
                C44926LCt c44926LCt = pnM.A01;
                file = c44926LCt.A01;
                inputStream = c44926LCt.A02;
                long j = pnM.A00;
                i = (int) j;
                i2 = (int) (c44926LCt.A00 - j);
            } else {
                file = null;
                inputStream = null;
                i = 0;
                i2 = 0;
            }
            if (zContains) {
                strA0c = AnonymousClass001.A0c("composer_session_id", map);
                Object obj = map.get("Authorization");
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(obj != null ? "upload-video-chunk-user-auth-" : "upload-video-chunk-");
                strA0e = AnonymousClass001.A0e(AnonymousClass001.A0c("upload_phase", map), sbA0k);
            } else {
                strA0e = "Resumable-Upload-Post";
                strA0c = null;
            }
            N13 n13 = new N13(file, inputStream, strA00, strA0d, strA0c, strA0e, map, i, i2, zContains, zContains);
            C863740i c863740i = new C863740i();
            c863740i.A03 = c65532xw;
            String strA0c2 = AnonymousClass001.A0c(C18M.A00(313), map);
            boolean zIsEmpty = TextUtils.isEmpty(strA0c2);
            if (zContains2 && !zIsEmpty) {
                map.put("X-FB-sonar-prober-upload-trigger", "vod");
                map.put("X-FB-sonar-prober-upload-id", strA0c2);
                if (this.A02) {
                    String string2 = UUID.randomUUID().toString();
                    Preconditions.checkNotNull(strA0c2);
                    C4M1 c4m1 = new C4M1("video_upload_android", string2, strA0c2);
                    c4m1.A00 = true;
                    c4m1.A01 = true;
                    c863740i.A04 = c4m1;
                }
            }
            if (pnM != null) {
                c863740i.A02 = new C44929LCw(mZe);
            }
            callableC44924LCr = new CallableC44924LCr(1, c49484Np5, c863740i, n13, this);
        } else {
            C44930LCy c44930LCy = new C44930LCy(fbUserSessionA06);
            LCx lCx = new LCx(strA00, strA0d, map);
            C863740i c863740i2 = new C863740i();
            c863740i2.A03 = c65532xw;
            callableC44924LCr = new CallableC44924LCr(0, c44930LCy, c863740i2, lCx, this);
        }
        AnonymousClass469 anonymousClass469 = this.A01;
        ListenableFuture listenableFutureSubmit = anonymousClass469.submit(callableC44924LCr);
        C7EB c7eb = new C7EB(c65532xw, listenableFutureSubmit);
        C1E6.A0E(new C49919O4e(mZe, this, listenableFutureSubmit), listenableFutureSubmit, anonymousClass469);
        return c7eb;
    }
}

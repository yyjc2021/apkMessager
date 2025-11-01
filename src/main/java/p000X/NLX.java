package p000X;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.fbpay.ptt.impl.javacpp.PttImpl;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class NLX {
    public InterfaceC50570OZf A00;
    public OXC A01;
    public OVD A02;
    public NGW A03;
    public C47993Mrj A04;
    public String A05;
    public Executor A06;
    public long A07;
    public boolean A08;
    public boolean A09;

    public static void A00(C82663sU c82663sU, OVC ovc, NLX nlx, String str, String str2, Set set, Executor executor) {
        byte[] bytes;
        if (str != null) {
            try {
                bytes = str.getBytes(Charset.defaultCharset());
            } catch (IllegalArgumentException e) {
                A02(ovc, nlx, null, e, executor);
                return;
            }
        } else {
            bytes = null;
        }
        byte[] bArr = (byte[]) c82663sU.A00;
        byte[] bArr2 = (byte[]) c82663sU.A01;
        C24750yX.A0G(set, 3);
        PttImpl pttImpl = new PttImpl();
        pttImpl.mAtFingerprints = set;
        pttImpl.mHybridData = PttImpl.initHybrid(bytes, bArr, bArr2, AbstractC44811L6q.A1b(set, 0), str2);
        String encryptionError = pttImpl.getEncryptionError();
        if (!TextUtils.isEmpty(encryptionError)) {
            A02(ovc, nlx, null, OKM.A00(encryptionError), executor);
            return;
        }
        if (set.isEmpty()) {
            A01(ovc, nlx, pttImpl, Collections.emptyMap(), executor);
            return;
        }
        C47993Mrj c47993Mrj = nlx.A04;
        C06D.A02(c47993Mrj);
        Map signingPayloads = pttImpl.getSigningPayloads();
        NHT.A02(new C47862MpX(c47993Mrj), new C48116Mu1(ovc, nlx, pttImpl, executor), C18O.A0v(c47993Mrj.A01), signingPayloads, AnonymousClass001.A0w());
    }

    public static void A01(OVC ovc, NLX nlx, PttImpl pttImpl, Map map, Executor executor) {
        try {
            String strCreatePtt = pttImpl.createPtt(AbstractC44811L6q.A0j(map));
            OVD ovd = nlx.A02;
            C06D.A02(strCreatePtt);
            ovd.ASd(new C48117Mu2(ovc, nlx, pttImpl, executor), strCreatePtt);
        } catch (IllegalArgumentException e) {
            A02(ovc, nlx, null, e, executor);
        }
    }

    public static void A02(OVC ovc, NLX nlx, Object obj, Throwable th, Executor executor) {
        HashMap map;
        boolean z = nlx.A09;
        boolean z2 = nlx.A08;
        long jNow = AwakeTimeSinceBootClock.INSTANCE.now() - nlx.A07;
        InterfaceC50570OZf interfaceC50570OZf = nlx.A00;
        Map map2 = nlx.A03.A05;
        String str = nlx.A05;
        AbstractC93754aD.A1L(interfaceC50570OZf, str);
        String str2 = obj != null ? "client_create_platformtrusttoken_success" : "client_create_platformtrusttoken_fail";
        if (map2 == null) {
            map = null;
        } else {
            map = new HashMap(map2);
            map.put("ptt_operation", str);
            if (th != null) {
                map.put("error_message", AbstractC22810u3.A00(th));
            }
            String strValueOf = String.valueOf(z);
            map.put("is_encryption_required", strValueOf);
            map.put("has_encryption_section", strValueOf);
            map.put("has_secret", String.valueOf(z2));
            map.put(C18M.A00(249), String.valueOf(jNow));
        }
        interfaceC50570OZf.Beu(str2, map);
        executor.execute(new OFE(ovc, nlx, obj, th));
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x006e: INVOKE 
      (r9v0 ?? I:X.OVC)
      (r8v0 ?? I:X.NLX)
      (r0v0 ?? I:java.lang.Object)
      (r1v0 ?? I:java.lang.Throwable)
      (r4 I:java.util.concurrent.Executor)
     STATIC call: X.NLX.A02(X.OVC, X.NLX, java.lang.Object, java.lang.Throwable, java.util.concurrent.Executor):void A[MD:(X.OVC, X.NLX, java.lang.Object, java.lang.Throwable, java.util.concurrent.Executor):void (m)], block:B:35:0x006d */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x006e: INVOKE (r9 I:X.OVC), (r8 I:X.NLX), (r0 I:java.lang.Object), (r1 I:java.lang.Throwable), (r4 I:java.util.concurrent.Executor) STATIC call: X.NLX.A02(X.OVC, X.NLX, java.lang.Object, java.lang.Throwable, java.util.concurrent.Executor):void A[MD:(X.OVC, X.NLX, java.lang.Object, java.lang.Throwable, java.util.concurrent.Executor):void (m)], block:B:35:0x006d */
    public void A03(OVC ovc, Object obj, String str, Set set, Executor executor) {
        OVC ovcA02;
        Executor executorA02;
        HashMap map;
        C06D.A02(set);
        C06D.A02(str);
        this.A05 = str;
        try {
            InterfaceC50570OZf interfaceC50570OZf = this.A00;
            NGW ngw = this.A03;
            Map map2 = ngw.A05;
            AbstractC93754aD.A1K(interfaceC50570OZf, str);
            if (map2 == null) {
                map = null;
            } else {
                map = new HashMap(map2);
                map.put("ptt_operation", str);
            }
            interfaceC50570OZf.Beu("client_create_platformtrusttoken_init", map);
            this.A07 = AwakeTimeSinceBootClock.INSTANCE.now();
            C82663sU c82663sUCreatePayloads = NMj.createPayloads(obj);
            boolean zA1S = AnonymousClass001.A1S(c82663sUCreatePayloads.A01);
            this.A08 = zA1S;
            if (!zA1S) {
                this.A09 = false;
                this.A06.execute(new RunnableC50181OFp(c82663sUCreatePayloads, ovc, this, str, set, executor));
            } else {
                this.A09 = true;
                LiveData liveDataBDB = this.A01.BDB(ngw);
                liveDataBDB.observeForever(new C48893Ncp(executor, liveDataBDB, set, c82663sUCreatePayloads, this, ovc, str, 1));
            }
        } catch (IllegalAccessException | IllegalArgumentException e) {
            A02(ovcA02, this, null, e, executorA02);
        }
    }
}

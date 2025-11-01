package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.common.util.TriState;
import com.facebook.zero.common.ZeroIndicatorData;
import com.google.common.base.Objects;
import java.io.IOException;

/* loaded from: classes8.dex */
public final class KIK implements InterfaceC44360KvO {
    public InterfaceC12750aj A00;
    public final JU4 A01;

    public KIK() {
        JU4 ju4 = (JU4) C272118f.A01(115655);
        C43226KbD c43226KbD = new C43226KbD(this, 28);
        this.A01 = ju4;
        this.A00 = c43226KbD;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059 A[Catch: all -> 0x005b, DONT_GENERATE, TryCatch #1 {, blocks: (B:9:0x0019, B:11:0x001d, B:13:0x003d, B:16:0x0059, B:15:0x004a), top: B:31:0x0019, inners: #0 }] */
    @Override // p000X.InterfaceC44360KvO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TriState BYZ(Intent intent) {
        Uri data;
        String strBGI;
        if (AnonymousClass001.A1U(this.A00.get()) && (data = intent.getData()) != null) {
            JU4 ju4 = this.A01;
            if (ju4.A06 == null) {
                synchronized (ju4) {
                    if (ju4.A06 == null) {
                        try {
                            strBGI = C18N.A0Q(ju4.A01).BGI(C18N.A0T(((C28991He) ju4.A03.get()).A0P), "");
                        } catch (IOException e) {
                            C18960nH.A0B(JU4.class, "Error deserializing indicator data %s: ", e.getMessage(), e);
                        }
                        if (!AbstractC29281Ij.A0A(strBGI)) {
                            ju4.A02.get();
                            ju4.A06 = C4IV.A00(strBGI);
                        }
                    }
                }
            }
            ZeroIndicatorData zeroIndicatorData = ju4.A06;
            if (zeroIndicatorData != null && Objects.equal(data.toString(), zeroIndicatorData.A01)) {
                return TriState.YES;
            }
        }
        return TriState.UNSET;
    }
}

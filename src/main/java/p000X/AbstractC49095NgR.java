package p000X;

import android.content.Intent;
import java.util.Set;

/* renamed from: X.NgR, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49095NgR implements OZ6 {
    public final long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;
    public final boolean A06;

    public AbstractC49095NgR(Intent intent) {
        String stringExtra;
        boolean z = this instanceof LU4;
        this.A02 = intent.getBooleanExtra("BWI_IS_TEST_USER", false) ? z ? ".uat.shopee.vn" : this instanceof LU3 ? ".uat.shopee.tw" : this instanceof LU2 ? ".uat.shopee.co.th" : this instanceof LU1 ? ".uat.shopee.sg" : this instanceof LU0 ? ".uat.shopee.ph" : ".uat.shopee.com.my" : z ? ".shopee.vn" : this instanceof LU3 ? ".shopee.tw" : this instanceof LU2 ? ".shopee.co.th" : this instanceof LU1 ? ".shopee.sg" : this instanceof LU0 ? ".shopee.ph" : ".shopee.com.my";
        this.A01 = (intent.getStringExtra("BWI_ACCESS_TOKEN_COOKIE_NAME") == null || (stringExtra = intent.getStringExtra("BWI_ACCESS_TOKEN_COOKIE_NAME")) == null || stringExtra.length() == 0) ? "SPC_ST" : stringExtra;
        this.A06 = intent.getBooleanExtra("BWI_SHOULD_SET_RISK_SCORE_COOKIE", false);
        this.A05 = true;
        this.A03 = AbstractC44814L6t.A0i(intent, "BWI_SCORE_COOKIE_NAME");
        this.A00 = 600L;
        this.A04 = AbstractC44814L6t.A0i(intent, "BWI_PUBLIC_KEY");
    }

    @Override // p000X.OZ6
    public String AWx() {
        return this.A01;
    }

    @Override // p000X.OZ6
    public Set AYh() {
        return AbstractC23750vr.A07("AUTHENTICATE", "REFRESH_TOKEN", "CLOSE_VIEW", "OPEN_EXTERNAL_LINK");
    }

    @Override // p000X.OZ6
    public /* synthetic */ String AZI() {
        return "";
    }

    @Override // p000X.OZ6
    public /* synthetic */ long AZJ() {
        return 0L;
    }

    @Override // p000X.OZ6
    public String Agf() {
        return this.A02;
    }

    @Override // p000X.OZ6
    public String AzP() {
        return C18M.A00(845);
    }

    @Override // p000X.OZ6
    public String BC4() {
        return this.A03;
    }

    @Override // p000X.OZ6
    public String BC5() {
        return this.A04;
    }

    @Override // p000X.OZ6
    public long BC6() {
        return this.A00;
    }

    @Override // p000X.OZ6
    public boolean BDz() {
        return this.A06;
    }

    @Override // p000X.OZ6
    public /* synthetic */ String BGq() {
        return "";
    }

    @Override // p000X.OZ6
    public boolean BUx() {
        return this.A05;
    }

    @Override // p000X.OZ6
    public /* synthetic */ boolean BVj() {
        return false;
    }
}

package p000X;

import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.util.TriState;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.7Br */
/* loaded from: classes4.dex */
public final class C152567Br {
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public ViewerContext A04;
    public C53582a8 A05;
    public TriState A06 = TriState.UNSET;
    public EnumC84823wx A07;
    public Integer A08;
    public String A09;
    public boolean A0A;
    public boolean A0B;
    public final C84783ws A0C;
    public final InterfaceC50457OTn A0D;

    public C152567Br(C84783ws c84783ws, InterfaceC50457OTn interfaceC50457OTn) {
        this.A0D = interfaceC50457OTn;
        if (C18N.A1X(C1CO.A03(), 72342264470577694L)) {
            this.A0B = false;
        } else {
            this.A0B = true;
        }
        this.A01 = 604800L;
        this.A00 = 0L;
        this.A03 = 604800L;
        this.A02 = 0L;
        this.A08 = C0RG.A00;
        if (interfaceC50457OTn != null && c84783ws == null) {
            c84783ws = ((AbstractC91064Mx) interfaceC50457OTn.ACR()).A0N;
        }
        this.A0C = c84783ws;
    }

    public String A00() {
        C84783ws c84783ws = this.A0C;
        if (c84783ws == null) {
            InterfaceC50457OTn interfaceC50457OTn = this.A0D;
            if (interfaceC50457OTn == null) {
                return "";
            }
            c84783ws = ((AbstractC91064Mx) interfaceC50457OTn.ACR()).A0N;
        }
        return c84783ws.A08;
    }

    public void A01(long j) {
        this.A01 = j;
        this.A03 = j;
    }

    @NeverInline
    public boolean A02() {
        return this.A0D == null && this.A0C == null;
    }
}

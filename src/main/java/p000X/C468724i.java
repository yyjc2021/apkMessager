package p000X;

import com.facebook.fury.context.ReqContext;
import java.util.EnumSet;

/* renamed from: X.24i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C468724i {
    public C468524g A00;
    public ReqContext A01;
    public Integer A02;
    public Runnable A03;
    public String A04;
    public String A05;
    public EnumSet A06;
    public boolean A07;

    public C468724i(int i) {
        this.A07 = true;
    }

    public C469424q A00() {
        if (this.A03 == null) {
            throw AnonymousClass001.A0L("No callable or runnable was supplied to JobOrchestrator");
        }
        String str = this.A04;
        if (str == null || str.length() == 0) {
            throw AnonymousClass001.A0L("No description was supplied to JobOrchestrator");
        }
        return new C469424q(this);
    }

    public void A01(AnonymousClass244... anonymousClass244Arr) {
        if (anonymousClass244Arr != null) {
            if (this.A06 == null) {
                this.A06 = EnumSet.noneOf(AnonymousClass244.class);
            }
            for (AnonymousClass244 anonymousClass244 : anonymousClass244Arr) {
                if (anonymousClass244 != null) {
                    this.A06.add(anonymousClass244);
                }
            }
        }
    }

    public C468724i() {
        this(0);
    }
}

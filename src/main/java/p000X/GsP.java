package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GsP implements InterfaceC36425HSf {
    public float A00;
    public FOT A01;
    public ThreadKey A02;
    public DataSourceIdentifier A03;
    public C51b A04;
    public InterfaceC36423HSd A05;
    public User A06;
    public String A07;
    public String A08;
    public String A09;

    public GsP(FOT fot, ThreadKey threadKey, User user, String str) {
        EL0 el0 = EL0.A11;
        C51b c51b = C51b.A0T;
        this.A06 = user;
        this.A02 = threadKey;
        this.A01 = fot;
        this.A07 = null;
        this.A08 = null;
        this.A09 = str;
        this.A00 = 0.0f;
        this.A05 = el0;
        this.A04 = c51b;
        this.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.HPQ
    public String BLd() {
        return this.A09;
    }

    @Override // p000X.HPQ
    public String getId() {
        return this.A06.A17;
    }
}

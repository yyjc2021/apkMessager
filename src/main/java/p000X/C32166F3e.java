package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.F3e, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32166F3e extends FhD {
    public FbUserSession A00;
    public C41331rM A01;
    public C33896Fxl A02;
    public FhD A03;
    public C33900Fxp A04;
    public ImmutableList A05;
    public Long A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    public static final void A00(C32166F3e c32166F3e, ImmutableList immutableList) {
        c32166F3e.A08 = C18O.A1U(c32166F3e.A05.size(), 10);
        c32166F3e.A05 = immutableList;
        if (immutableList.isEmpty()) {
            return;
        }
        c32166F3e.A06 = ((MessageSearchThreadModel) AbstractC12100Xa.A0W(c32166F3e.A05)).A07;
    }

    @Override // p000X.FhD
    public void A04(ImmutableList immutableList) {
        C24750yX.A0G(immutableList, 0);
        super.A04(immutableList);
        this.A05 = ImmutableList.m410of();
        C33900Fxp c33900Fxp = this.A04;
        ImmutableList immutableListA01 = C1C4.A01(super.A02);
        EWF ewf = c33900Fxp.A00;
        List list = ewf.A0I;
        list.clear();
        list.addAll(immutableListA01);
        ewf.A0F.A06(new HB0(ewf));
    }
}

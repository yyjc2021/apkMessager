package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes7.dex */
public final class GJ4 {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C34028G0v A03;
    public InterfaceC36393HQs A04;
    public ImmutableList A05;
    public ListenableFuture A06;
    public boolean A07;

    public static final void A00(GJ4 gj4, EMV emv) {
        A01(gj4, C18O.A1W(emv.A02, C0RG.A00));
        gj4.A05 = emv.A01;
        C34028G0v c34028G0v = gj4.A03;
        if (c34028G0v != null) {
            InterfaceC36393HQs interfaceC36393HQs = gj4.A04;
            if (interfaceC36393HQs instanceof C35319Gq1) {
                C24750yX.A0K(interfaceC36393HQs, "null cannot be cast to non-null type com.facebook.messaging.search.listcreator.common.datasource.DataSourceListTransformerWrapper<*, *, *>");
                interfaceC36393HQs = ((C35319Gq1) interfaceC36393HQs).A00;
            }
            C24750yX.A0C(interfaceC36393HQs.getFriendlyName());
            AbstractC35280GpN abstractC35280GpN = c34028G0v.A00;
            GJ4 gj42 = c34028G0v.A01;
            C24750yX.A0F(gj42);
            abstractC35280GpN.A07.put(gj42, C18N.A0g());
            AbstractC35280GpN.A00(abstractC35280GpN);
            abstractC35280GpN.ClA();
        }
    }

    public static final void A01(GJ4 gj4, boolean z) {
        if (gj4.A07 != z) {
            gj4.A07 = z;
            C34028G0v c34028G0v = gj4.A03;
            if (c34028G0v != null) {
                AbstractC35280GpN abstractC35280GpN = c34028G0v.A00;
                GJ4 gj42 = c34028G0v.A01;
                C24750yX.A0F(gj42);
                abstractC35280GpN.A07.put(gj42, Boolean.valueOf(gj42.A07));
                AbstractC35280GpN.A00(abstractC35280GpN);
            }
        }
    }
}

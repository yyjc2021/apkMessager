package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.payments.plugins.invoicecreation.banner.InvoiceCreationBanner;
import com.google.common.base.Preconditions;

/* renamed from: X.NbK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48807NbK implements View.OnClickListener {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ InvoiceCreationBanner A03;
    public final /* synthetic */ C45633LhT A04;
    public final /* synthetic */ LC1 A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;

    public ViewOnClickListenerC48807NbK(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InvoiceCreationBanner invoiceCreationBanner, C45633LhT c45633LhT, LC1 lc1, String str, String str2) {
        this.A03 = invoiceCreationBanner;
        this.A04 = c45633LhT;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = threadKey;
        this.A07 = str;
        this.A05 = lc1;
        this.A06 = str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(278101343);
        C45633LhT c45633LhT = this.A04;
        if (c45633LhT.hasFieldValue(-1177166808) && c45633LhT.getBooleanValue(-1177166808)) {
            InvoiceCreationBanner.A00(this.A01, this.A02, this.A03, this.A07, c45633LhT.A0s(), c45633LhT.A0t(-1499968707));
            this.A05.A00();
        } else {
            InvoiceCreationBanner invoiceCreationBanner = this.A03;
            FbUserSession fbUserSession = this.A01;
            Context context = this.A00;
            InvoiceCreationBanner.A00(fbUserSession, this.A02, invoiceCreationBanner, this.A07, c45633LhT.A0s(), c45633LhT.A0t(-1499968707));
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(this.A06);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            Preconditions.checkNotNull(uriA04);
            AbstractC10200Or.A01(context, AbstractC93734aB.A0C().setData(uriA04));
        }
        C0DX.A0B(-1763178770, iA05);
    }
}

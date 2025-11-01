package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.lifecycle.LiveData;
import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dcs */
/* loaded from: classes6.dex */
public final class C28564Dcs implements AutoCloseable {
    public static final EAN A0A = new C28305DTz();
    public final EAN A00;
    public final C26161CUr A01;
    public final Integer A02;
    public final InterfaceC17500kW A03;
    public final LiveData A04;
    public final AbstractC26202CYj A05;
    public final InterfaceC30141EAb A06;
    public final C26122CSt A07;
    public final C68663Cj A08;
    public final InterfaceC17500kW A09;

    public C28564Dcs(Context context, final AbstractC26202CYj abstractC26202CYj, InterfaceC30141EAb interfaceC30141EAb, final EAN ean) throws PackageManager.NameNotFoundException {
        C26161CUr c26161CUr;
        D4v d4vA00;
        CVB cvb;
        C24750yX.A0G(context, 1);
        this.A05 = abstractC26202CYj;
        this.A00 = ean;
        this.A06 = interfaceC30141EAb;
        final C26122CSt c26122CSt = new C26122CSt();
        c26122CSt.A00 = context;
        c26122CSt.A01 = interfaceC30141EAb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c26122CSt;
        new C27586Cy7(ean).A01(new Runnable() { // from class: X.DhW
            public static final String __redex_internal_original_name = "OxInstallSDK$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C26122CSt c26122CSt2 = c26122CSt;
                EAN ean2 = ean;
                AbstractC26202CYj abstractC26202CYj2 = abstractC26202CYj;
                try {
                    DU3.A00(c26122CSt2.A00.getContentResolver(), ean2).A03(abstractC26202CYj2.A00());
                } catch (OxInstallSdkException e) {
                    ean2.softReport("OxygenInstallSDK_MARK_EXPOSURE_FAILED", e);
                }
            }
        });
        Context context2 = c26122CSt.A00;
        InterfaceC30141EAb interfaceC30141EAb2 = c26122CSt.A01;
        PackageManager packageManager = context2.getPackageManager();
        C60002nv c60002nv = packageManager == null ? null : new C60002nv(context2, packageManager);
        C28921Diw c28921Diw = new C28921Diw(context2, 7);
        C68663Cj c68663Cj = new C68663Cj();
        c68663Cj.A00 = context2;
        c68663Cj.A01 = abstractC26202CYj;
        c68663Cj.A04 = c60002nv;
        c68663Cj.A05 = c28921Diw;
        c68663Cj.A03 = ean;
        c68663Cj.A02 = interfaceC30141EAb2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c68663Cj;
        Integer numA00 = c68663Cj.A00();
        C24750yX.A0C(numA00);
        this.A02 = numA00;
        Integer numA002 = c68663Cj.A00();
        Integer num = C0RG.A01;
        if (numA002 == num) {
            Context context3 = c68663Cj.A00;
            AbstractC26202CYj abstractC26202CYj2 = c68663Cj.A01;
            EAN ean2 = c68663Cj.A03;
            InterfaceC30141EAb interfaceC30141EAb3 = c68663Cj.A02;
            C60002nv c60002nv2 = c68663Cj.A04;
            int i = (c60002nv2 == null || c60002nv2.A00.A00() == null) ? -1 : c60002nv2.A00.A00().A01;
            c26161CUr = new C26161CUr();
            C27586Cy7 c27586Cy7 = new C27586Cy7(ean2);
            c26161CUr.A00 = context3;
            CUK cuk = new CUK();
            cuk.A02 = abstractC26202CYj2;
            cuk.A00 = i;
            cuk.A01 = null;
            cuk.A03 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26161CUr.A02 = cuk;
            c26161CUr.A01 = interfaceC30141EAb3;
            c26161CUr.A03 = interfaceC30141EAb3.BYQ() ? new D9l(interfaceC30141EAb3, ean2, c26161CUr, new C27586Cy7(ean2)) : new D9l(interfaceC30141EAb3, ean2, c26161CUr, c27586Cy7);
            if (interfaceC30141EAb3.BYQ()) {
                C27586Cy7 c27586Cy72 = new C27586Cy7(ean2);
                c27586Cy7 = new C27586Cy7(ean2);
                ContentResolver contentResolver = c26161CUr.A00.getContentResolver();
                ean2.getClass();
                d4vA00 = DU3.A00(contentResolver, ean2);
                cvb = new CVB();
                cvb.A01 = interfaceC30141EAb3;
                cvb.A04 = c27586Cy72;
            } else {
                ContentResolver contentResolver2 = c26161CUr.A00.getContentResolver();
                ean2.getClass();
                d4vA00 = DU3.A00(contentResolver2, ean2);
                cvb = new CVB();
                cvb.A01 = interfaceC30141EAb3;
                cvb.A04 = c27586Cy7;
            }
            cvb.A05 = c27586Cy7;
            cvb.A03 = c26161CUr;
            cvb.A00 = d4vA00;
            cvb.A02 = ean2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26161CUr.A04 = cvb;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c26161CUr = null;
        }
        this.A01 = c26161CUr;
        C18B c18b = new C18B(new C29057DmO((InterfaceC09350Kg) null, this, 13), C0G6.A00(new C22556Anb(this, null, 48)));
        this.A03 = c18b;
        InterfaceC17500kW anonymousClass187 = numA00 != num ? new AnonymousClass187(false, 0) : new C18A((InterfaceC17500kW) new C22479AmJ(c18b, 22), 3);
        this.A09 = anonymousClass187;
        this.A04 = AbstractC22359AkK.A0F(anonymousClass187);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        C26161CUr c26161CUr;
        if (!this.A06.BVt() || (c26161CUr = this.A01) == null) {
            return;
        }
        D9l d9l = c26161CUr.A03;
        d9l.A02.A01.clear();
        d9l.A04.A01(false);
        if (d9l.A00.BVt()) {
            d9l.A03.A00();
        }
        if (c26161CUr.A01.BVt()) {
            c26161CUr.A04.A04.A00();
        }
    }
}

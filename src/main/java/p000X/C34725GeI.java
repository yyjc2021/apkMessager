package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.plugins.qrcodefolder.folderitem.QrCodeFolderItem;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.GeI */
/* loaded from: classes7.dex */
public final class C34725GeI implements InterfaceC36368HPt {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CKX A04;
    public HNK A05;
    public C1YE A06;
    public QrCodeFolderItem A07;
    public Object A08;

    private boolean A00() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.navigation.qrcodefolder.folderitem.QrCodeFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.qrcodefolder.NavigationQrcodefolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33600FsI.A00 != i || (bool = AbstractC33600FsI.A01) == null) ? AbstractC33600FsI.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = this.A01;
                        CKX ckx = this.A04;
                        C24750yX.A0H(context, 1, ckx);
                        QrCodeFolderItem qrCodeFolderItem = new QrCodeFolderItem();
                        qrCodeFolderItem.A00 = context;
                        qrCodeFolderItem.A01 = ckx;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A07 = qrCodeFolderItem;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A08 = obj;
                } catch (Exception e) {
                    this.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A08 != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    @Override // p000X.InterfaceC36368HPt
    public ArrayList ApF(C0Kf c0Kf) {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "getFolder");
        try {
            int i = this.A00;
            int i2 = i;
            if (i == -1) {
                ?? A1N = AnonymousClass001.A1N(A00() ? 1 : 0);
                this.A00 = A1N;
                i2 = A1N;
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(i2);
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.qrcodefolder.folderitem.QrCodeFolderItem", "getFolder");
                try {
                    try {
                        QrCodeFolderItem qrCodeFolderItem = this.A07;
                        FolderNameDrawerFolderKey folderNameDrawerFolderKey = new FolderNameDrawerFolderKey(EnumC28011By.A0X);
                        C52 c52A0Y = ECG.A0Y(EnumC34131dQ.A6X);
                        Context context = qrCodeFolderItem.A00;
                        ECI.A1E(c0Kf, new BRJ(context, qrCodeFolderItem.A01, c52A0Y, folderNameDrawerFolderKey, ECF.A12(), null, C18N.A0t(context, 2132031248), null), arrayListA0u);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36368HPt
    public void DDt() {
        C18N.A19();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "subscribe");
        c1ye.A00();
    }

    @Override // p000X.InterfaceC36368HPt
    public void DHE() {
        C18N.A19();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "unsubscribe");
        c1ye.A00();
    }
}

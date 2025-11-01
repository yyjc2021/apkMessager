package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.SettingsFolderKey;
import com.facebook.messaging.navigation.plugins.settingsfolder.folderitem.SettingsFolderItem;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.ELz */
/* loaded from: classes7.dex */
public final class C30412ELz implements InterfaceC36368HPt {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public CKX A04;
    public HNK A05;
    public C1YE A06;
    public SettingsFolderItem A07;
    public Object A08;

    private boolean A00() {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A06;
            c1ye.A02("messaging.navigation.settingsfolder.folderitem.SettingsFolderItem");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.navigation.plugins.settingsfolder.NavigationSettingsfolderKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC32608FRg.A00;
                        if (i2 != i || (bool = AbstractC32608FRg.A01) == null) {
                            if (AbstractC32608FRg.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.navigation.settingsfolder.NavigationSettingsfolderKillSwitch");
                                try {
                                    try {
                                        AbstractC32608FRg.A01 = true;
                                        AbstractC32608FRg.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC32608FRg.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue && AbstractC22358AkJ.A1Y()) {
                        this.A07 = new SettingsFolderItem(this.A01, this.A02, this.A04, this.A05);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    this.A08 = obj;
                } catch (Exception e2) {
                    this.A08 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A08 != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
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
                c1ye.A04("messaging.navigation.settingsfolder.folderitem.SettingsFolderItem", "getFolder");
                try {
                    try {
                        SettingsFolderItem settingsFolderItem = this.A07;
                        SettingsFolderKey settingsFolderKey = SettingsFolderKey.A00;
                        C52 c52A0Y = ECG.A0Y(EnumC34131dQ.A6h);
                        Context context = settingsFolderItem.A00;
                        String strA0t = C18N.A0t(context, 2132025690);
                        CKX ckx = settingsFolderItem.A02;
                        FbUserSession fbUserSession = settingsFolderItem.A01;
                        int iA01 = settingsFolderItem.A04.A01("settings");
                        C33901cz c33901cz = C33901cz.A01;
                        C24750yX.A0D(c33901cz);
                        ECI.A1E(c0Kf, new BRJ(context, ckx, c52A0Y, settingsFolderKey, AbstractC26466Ce0.A00(context, fbUserSession, c33901cz, iA01), null, strA0t, null), arrayListA0u);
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
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "subscribe");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.settingsfolder.folderitem.SettingsFolderItem", "subscribe");
                try {
                    try {
                        this.A07.A04.A03("settings");
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.InterfaceC36368HPt
    public void DHE() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A06;
        c1ye.A05("messaging.navigation.drawer.folder.folderitem.HomeDrawerFolderItemInterfaceSpec", "unsubscribe");
        try {
            if (A00()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.navigation.settingsfolder.folderitem.SettingsFolderItem", "unsubscribe");
                try {
                    try {
                        this.A07.A04.A04("settings");
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}

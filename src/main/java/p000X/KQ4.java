package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.meta.wearable.warp.core.utils.logging.WarpLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class KQ4 implements InterfaceC44501Kxj {
    public final Context A00;
    public final IFD A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, new HZH(this, 25));

    public KQ4(Context context, IFD ifd) {
        this.A00 = context;
        this.A01 = ifd;
    }

    public static final String A00(PackageManager packageManager, String str) {
        ArrayList arrayListA1R;
        List listA0N;
        try {
            String str2 = (Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(str, 128)).versionName;
            if (str2 == null || (listA0N = AbstractC18130li.A0N(str2, new String[]{"."}, 0)) == null) {
                arrayListA1R = null;
            } else {
                arrayListA1R = AnonymousClass177.A1R(listA0N);
                Iterator it = listA0N.iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    AnonymousClass001.A1J(arrayListA1R, strA0h.length() == 0 ? 0 : Integer.parseInt(strA0h));
                }
            }
            WarpLog.Companion.m478d("VersionEnforcingBase", AbstractC10760Rg.A0k(str, " App version: ", arrayListA1R != null ? C18O.A0j(".", arrayListA1R, null) : null));
            String strA0j = arrayListA1R != null ? C18O.A0j(".", arrayListA1R, null) : null;
            return strA0j == null ? "" : strA0j;
        } catch (PackageManager.NameNotFoundException unused) {
            WarpLog.Companion.m486w("VersionEnforcingBase", AbstractC10760Rg.A0k("Failed to get ", str, " app version"), (Throwable) null);
            return null;
        }
    }

    @Override // p000X.InterfaceC44501Kxj
    public void AEr(BTR btr) throws J0B {
        String str;
        Long lA0g;
        String str2 = btr.A01;
        Long lA0g2 = str2 != null ? AbstractC18180ln.A0g(str2) : null;
        if (lA0g2 == null) {
            WarpLog.Companion.m483i("VersionEnforcingBase", AbstractC10760Rg.A0Z("Missing device firmware version for ", ((EnumC39954Ixb) btr.A00).deviceName));
            throw new J0B(EnumC39790Iux.A03);
        }
        EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) btr.A00;
        JI4 ji4 = JI4.$redex_init_class;
        int iOrdinal = enumC39954Ixb.ordinal();
        if (iOrdinal == 4) {
            str = this.A01.A04;
        } else {
            if (iOrdinal != 2) {
                if (iOrdinal == 1) {
                    str = this.A01.A01;
                }
                WarpLog.Companion.m483i("VersionEnforcingBase", AnonymousClass001.A0Z(enumC39954Ixb, "No minimum firmware version required for ", AnonymousClass001.A0k()));
                throw new J0B(EnumC39790Iux.A03);
            }
            str = this.A01.A06;
        }
        if (str != null && (lA0g = AbstractC18180ln.A0g(str)) != null) {
            if (lA0g2.longValue() >= lA0g.longValue()) {
                return;
            }
            WarpLog.Companion companion = WarpLog.Companion;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Device firmware version too low for Wifi Direct. (Expected min: ");
            sbA0k.append(lA0g);
            sbA0k.append(", Actual: ");
            companion.m483i("VersionEnforcingBase", AnonymousClass001.A0a(lA0g2, sbA0k));
            throw new J0B(EnumC39790Iux.A03);
        }
        WarpLog.Companion.m483i("VersionEnforcingBase", AnonymousClass001.A0Z(enumC39954Ixb, "No minimum firmware version required for ", AnonymousClass001.A0k()));
        throw new J0B(EnumC39790Iux.A03);
    }

    @Override // p000X.InterfaceC44501Kxj
    public void AEs(BTR btr) throws J0B {
        IFD ifd = this.A01;
        String str = ifd.A00;
        WarpLog.Companion companion = WarpLog.Companion;
        companion.m478d("VersionEnforcingBase", AbstractC10760Rg.A0Z("min App version required: ", str));
        C0K4 c0k4 = this.A02;
        if (((String) c0k4.getValue()).length() > 0 && str != null && str.length() != 0 && C41650Jl9.A00.A00((String) c0k4.getValue(), str)) {
            companion.m486w("VersionEnforcingBase", AbstractC10760Rg.A0Z("Version outdated. Current version: ", (String) c0k4.getValue()), (Throwable) null);
            throw new J0B(EnumC39790Iux.A02);
        }
        String str2 = ifd.A02;
        Context context = this.A00;
        PackageManager packageManager = context.getPackageManager();
        C24750yX.A0C(packageManager);
        String strA00 = A00(packageManager, "com.facebook.stella");
        if (strA00 == null) {
            PackageManager packageManager2 = context.getPackageManager();
            C24750yX.A0C(packageManager2);
            strA00 = A00(packageManager2, "com.facebook.stella_debug");
            if (strA00 == null) {
                strA00 = "";
            }
        }
        int length = strA00.length();
        if (length == 0) {
            companion.m481e("VersionEnforcingBase", "Failed to get MWA app version", new String[0]);
        }
        companion.m478d("VersionEnforcingBase", AbstractC10760Rg.A0Z("min MWA App version required: ", str2));
        if (length > 0 && str2 != null && str2.length() != 0 && C41650Jl9.A00.A00(strA00, str2)) {
            companion.m486w("VersionEnforcingBase", AbstractC10760Rg.A0Z("Version outdated. Current version: ", strA00), (Throwable) null);
            throw new J0B(EnumC39790Iux.A04);
        }
        EnumC39954Ixb enumC39954Ixb = (EnumC39954Ixb) btr.A00;
        JI4 ji4 = JI4.$redex_init_class;
        int iOrdinal = enumC39954Ixb.ordinal();
        String str3 = iOrdinal != 4 ? iOrdinal != 2 ? null : ifd.A05 : ifd.A03;
        String str4 = btr.A01;
        companion.m478d("VersionEnforcingBase", AbstractC10760Rg.A0Z("min firmware required: ", str3));
        if (str4 == null || str4.length() == 0 || str3 == null || str3.length() == 0 || !C41650Jl9.A00.A00(str4, str3)) {
            return;
        }
        companion.m486w("VersionEnforcingBase", AbstractC10760Rg.A0Z("Version outdated. Current version: ", str4), (Throwable) null);
        throw new J0B(EnumC39790Iux.A03);
    }
}

package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NGZ {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public EnumC46599MHh A04;
    public EnumC46600MHi A05;
    public Integer A06;
    public String A07;
    public String A08;
    public List A09;
    public Set A0A;

    public static NGZ A00(Bundle bundle) {
        EnumC46600MHi enumC46600MHi;
        EnumC46599MHh enumC46599MHh;
        String str;
        Integer num;
        long jA07;
        long jA072;
        ArrayList arrayListA0u;
        int iA01 = AnonymousClass001.A01(A01(bundle, Integer.class, "protocol_version"));
        long jA073 = AnonymousClass001.A07(A01(bundle, Long.class, "session_id"));
        String str2 = (String) A01(bundle, String.class, "package_name");
        String[] strArr = (String[]) A01(bundle, String[].class, "modules");
        Integer num2 = (Integer) A01(bundle, Integer.class, "status");
        int iIntValue = num2.intValue();
        EnumC46600MHi[] enumC46600MHiArrValues = EnumC46600MHi.values();
        int length = enumC46600MHiArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                C18960nH.A0B(EnumC46600MHi.class, "Invalid State: %d", num2);
                enumC46600MHi = EnumC46600MHi.UNKNOWN;
                break;
            }
            enumC46600MHi = enumC46600MHiArrValues[i];
            if (enumC46600MHi.mInstallStateId == iIntValue) {
                break;
            }
            i++;
        }
        Integer num3 = (Integer) A01(bundle, Integer.class, TraceFieldType.ErrorCode);
        int iIntValue2 = num3.intValue();
        EnumC46599MHh[] enumC46599MHhArrValues = EnumC46599MHh.values();
        int length2 = enumC46599MHhArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                C18960nH.A0B(EnumC46599MHh.class, "Invalid Reason: %d", num3);
                enumC46599MHh = EnumC46599MHh.UNKNOWN;
                break;
            }
            enumC46599MHh = enumC46599MHhArrValues[i2];
            if (enumC46599MHh.mReasonId == iIntValue2) {
                break;
            }
            i2++;
        }
        if (strArr.length == 0) {
            throw AnonymousClass001.A0P("Module names not found.");
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(strArr);
        if (iA01 > 1 && enumC46600MHi == EnumC46600MHi.PENDING_USER_ACTION) {
            str = (String) A01(bundle, String.class, "installer_pending_user_action_intent_uri");
            Integer num4 = (Integer) A01(bundle, Integer.class, C18M.A00(1989));
            int iIntValue3 = num4.intValue();
            Integer[] numArrA00 = C0RG.A00(4);
            int length3 = numArrA00.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length3) {
                    C18960nH.A0N("PendingUserActionHandlingType", "Update Ownership handling type: %d", num4);
                    num = C0RG.A00;
                    break;
                }
                num = numArrA00[i3];
                if (AbstractC47267MfG.A00(num) == iIntValue3) {
                    break;
                }
                i3++;
            }
        } else {
            str = null;
            num = null;
        }
        EnumC46600MHi enumC46600MHi2 = EnumC46600MHi.DOWNLOADING;
        if (enumC46600MHi == enumC46600MHi2 || enumC46600MHi == EnumC46600MHi.DOWNLOADED) {
            jA07 = AnonymousClass001.A07(A01(bundle, Long.class, C18M.A00(73)));
            jA072 = AnonymousClass001.A07(A01(bundle, Long.class, C18M.A00(2179)));
        } else {
            jA07 = 0;
            jA072 = 0;
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("module_file_infos");
        EnumC46600MHi enumC46600MHi3 = EnumC46600MHi.DOWNLOADED;
        if (enumC46600MHi == enumC46600MHi3) {
            if (parcelableArrayList == null || parcelableArrayList.isEmpty()) {
                throw AnonymousClass001.A0P("Module files not provided.");
            }
            arrayListA0u = AnonymousClass001.A0u(parcelableArrayList.size());
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                Bundle bundle2 = (Bundle) it.next();
                int iA012 = AnonymousClass001.A01(N3D.A00(bundle2, Integer.class, "protocol_version"));
                String str3 = (String) N3D.A00(bundle2, String.class, "package_name");
                String str4 = (String) N3D.A00(bundle2, String.class, AnonymousClass000.A00(251));
                int iA013 = AnonymousClass001.A01(N3D.A00(bundle2, Integer.class, AbstractC22351AkC.A00(776)));
                Uri uri = (Uri) N3D.A00(bundle2, Uri.class, "file_uri");
                N3D n3d = new N3D();
                n3d.A00 = iA012;
                n3d.A04 = str3;
                n3d.A03 = str4;
                n3d.A01 = iA013;
                n3d.A02 = uri;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0u.add(n3d);
            }
        } else {
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                throw AnonymousClass001.A0P("Module files provided on wrong state.");
            }
            arrayListA0u = null;
        }
        NGZ ngz = new NGZ();
        if (enumC46600MHi != enumC46600MHi3) {
            if (arrayListA0u != null && !arrayListA0u.isEmpty()) {
                throw AnonymousClass001.A0L("Module files provided on wrong state.");
            }
            if (enumC46600MHi != enumC46600MHi2) {
                jA07 = 0;
                jA072 = 0;
            }
        }
        if (enumC46600MHi != EnumC46600MHi.PENDING_USER_ACTION) {
            str = null;
            num = null;
        }
        ngz.A00 = iA01;
        ngz.A02 = jA073;
        ngz.A07 = str2;
        ngz.A0A = hashSetA0y;
        ngz.A05 = enumC46600MHi;
        ngz.A04 = enumC46599MHh;
        ngz.A01 = jA07;
        ngz.A03 = jA072;
        ngz.A09 = arrayListA0u;
        ngz.A08 = str;
        ngz.A06 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ngz;
    }

    public static Object A01(Bundle bundle, Class cls, String str) {
        if (!bundle.containsKey(str)) {
            throw AbstractC44815L6u.A0e("key %s is missing but required", new Object[]{str});
        }
        Object objCast = cls.cast(bundle.get(str));
        if (objCast != null) {
            return objCast;
        }
        throw AbstractC44815L6u.A0e("value for required key %s is null", new Object[]{str});
    }

    public boolean equals(Object obj) {
        List list;
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                NGZ ngz = (NGZ) obj;
                if (this.A00 != ngz.A00 || this.A02 != ngz.A02 || !this.A07.equals(ngz.A07) || !this.A0A.equals(ngz.A0A) || this.A05 != ngz.A05 || this.A04 != ngz.A04 || this.A01 != ngz.A01 || this.A03 != ngz.A03 || ((((list = this.A09) == null || !list.equals(ngz.A09)) && list != ngz.A09) || this.A08 != ngz.A08 || this.A06 != ngz.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), Long.valueOf(this.A02), this.A07, this.A0A, this.A05, this.A04, Long.valueOf(this.A01), Long.valueOf(this.A03), this.A09});
    }

    public String toString() {
        String str;
        Integer num = this.A06;
        String strA0F = (num == null || (str = this.A08) == null) ? "" : AbstractC10760Rg.A0F(AbstractC47267MfG.A00(num), "pendingUserActionHandlingType= ", " ,pendingUserActionIntent=", str);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ModuleInstallSessionState={protocol=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC93724aA.A00(54));
        sbA0k.append(this.A02);
        sbA0k.append(", packageName=");
        sbA0k.append(this.A07);
        sbA0k.append(", modules=");
        sbA0k.append(this.A0A);
        sbA0k.append(", status=");
        sbA0k.append(this.A05.name());
        sbA0k.append(C18M.A00(261));
        sbA0k.append(this.A04.name());
        sbA0k.append(C18M.A00(641));
        sbA0k.append(this.A01);
        sbA0k.append(C18M.A00(652));
        sbA0k.append(this.A03);
        sbA0k.append(", moduleFilesCount=");
        List list = this.A09;
        sbA0k.append(list == null ? 0 : list.size());
        return AbstractC165647oU.A0b(strA0F, sbA0k);
    }
}

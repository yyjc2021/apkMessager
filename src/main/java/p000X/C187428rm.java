package p000X;

import android.view.View;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import com.facebook.messaging.model.messages.Message;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.rtc.views.omnigrid.OmniGridLayoutManager;
import dalvik.annotation.optimization.NeverInline;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.8rm */
/* loaded from: classes5.dex */
public final class C187428rm implements Comparator {

    /* renamed from: $t */
    public final int f500$t;
    public final Object A00;

    @NeverInline
    public C187428rm(Object obj, int i) {
        this.f500$t = i;
        this.A00 = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) throws NumberFormatException {
        Comparable comparable;
        Comparable comparable2;
        Integer numValueOf;
        int iA00;
        switch (this.f500$t) {
            case 0:
                InterfaceC21922Acg interfaceC21922Acg = (InterfaceC21922Acg) this.A00;
                return interfaceC21922Acg.BC3(obj2) - interfaceC21922Acg.BC3(obj);
            case 1:
                float fA00 = C18N.A00(((C82663sU) obj).A01);
                float fA002 = C18N.A00(((C82663sU) obj2).A01);
                if (fA002 <= fA00) {
                    return fA00 > fA002 ? -1 : 0;
                }
                return 1;
            case 2:
                DBLFacebookCredentials dBLFacebookCredentials = (DBLFacebookCredentials) obj;
                DBLFacebookCredentials dBLFacebookCredentials2 = (DBLFacebookCredentials) obj2;
                String str = dBLFacebookCredentials.mUserId;
                if (str == null) {
                    return 1;
                }
                if (dBLFacebookCredentials2.mUserId == null) {
                    return -1;
                }
                C0M4 c0m4 = ((C103814tK) this.A00).A00;
                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                C28051Cd c28051Cd = AbstractC103834tM.A0Y;
                String strBGI = fbSharedPreferences.BGI(MaN.A00(str), null);
                long j = 0;
                if (strBGI != null) {
                    try {
                        j = Long.parseLong(strBGI);
                    } catch (NumberFormatException unused) {
                    }
                }
                String strBGI2 = ((FbSharedPreferences) c0m4.get()).BGI(MaN.A00(dBLFacebookCredentials2.mUserId), null);
                long j2 = 0;
                if (strBGI2 != null) {
                    try {
                        j2 = Long.parseLong(strBGI2);
                    } catch (NumberFormatException unused2) {
                    }
                }
                long j3 = j2 - j;
                return j3 == 0 ? dBLFacebookCredentials2.mUserId.compareTo(dBLFacebookCredentials.mUserId) : j3 > 0 ? 1 : -1;
            case 3:
                long timestamp = ((InterfaceC164427m9) obj).getTimestamp();
                long timestamp2 = ((InterfaceC164427m9) obj2).getTimestamp();
                if (timestamp >= timestamp2) {
                    return timestamp2 == timestamp ? 0 : 1;
                }
                return -1;
            case 4:
                return ((InterfaceC22252AiY) obj).BNO().order - ((InterfaceC22252AiY) obj2).BNO().order;
            case 5:
                Message message = (Message) obj;
                Message message2 = (Message) obj2;
                long j4 = message.A05;
                long j5 = message2.A05;
                if (j4 > j5) {
                    return -1;
                }
                if (j4 < j5) {
                    return 1;
                }
                String str2 = message.A1f;
                if (str2 == null && message2.A1f == null) {
                    return 0;
                }
                if (str2 == null) {
                    return 1;
                }
                String str3 = message2.A1f;
                if (str3 != null) {
                    return -str2.compareTo(str3);
                }
                return -1;
            case 6:
            case 12:
                return AnonymousClass001.A01(((Function2) this.A00).invoke(obj, obj2));
            case 7:
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(((C8JB) this.A00).A0V);
                numValueOf = Integer.valueOf(C207989u2.A00((C8I3) obj));
                c0m4A0I.get();
                iA00 = C207989u2.A00((C8I3) obj2);
                return C06B.A00(numValueOf, Integer.valueOf(iA00));
            case 8:
                C80113nm c80113nm = ((AbstractC191338zW) this.A00).A00;
                numValueOf = Integer.valueOf(!C8JG.A02(AbstractC165607oQ.A0u(c80113nm), (String) obj) ? 1 : 0);
                iA00 = !C8JG.A02(AbstractC165607oQ.A0u(c80113nm), (String) obj2) ? 1 : 0;
                return C06B.A00(numValueOf, Integer.valueOf(iA00));
            case 9:
                C201569hP c201569hP = (C201569hP) obj2;
                Date date = ((C201569hP) obj).A05;
                if (date == null && c201569hP.A05 == null) {
                    return 0;
                }
                if (date == null) {
                    return -1;
                }
                Date date2 = c201569hP.A05;
                if (date2 != null) {
                    return date2.compareTo(date);
                }
                return 1;
            case 10:
                Function1 function1 = (Function1) this.A00;
                comparable = (Comparable) function1.invoke(obj2);
                comparable2 = (Comparable) function1.invoke(obj);
                break;
            case 11:
                int iCompare = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                comparable = ((C114895am) obj).A04;
                comparable2 = ((C114895am) obj2).A04;
                break;
            case 13:
                OmniGridLayoutManager omniGridLayoutManager = (OmniGridLayoutManager) this.A00;
                numValueOf = Integer.valueOf(((C189998xD) omniGridLayoutManager.A07.A09.get(AbstractC882949k.A04((View) obj))).A00);
                iA00 = ((C189998xD) omniGridLayoutManager.A07.A09.get(AbstractC882949k.A04((View) obj2))).A00;
                return C06B.A00(numValueOf, Integer.valueOf(iA00));
            case 14:
            case 15:
            default:
                List list = (List) this.A00;
                numValueOf = Integer.valueOf(list.indexOf(obj));
                iA00 = list.indexOf(obj2);
                return C06B.A00(numValueOf, Integer.valueOf(iA00));
            case 16:
                int iCompare2 = ((Comparator) this.A00).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                comparable = ((AbstractC187088rA) ((InterfaceC164647mX) obj)).A08;
                comparable2 = ((AbstractC187088rA) ((InterfaceC164647mX) obj2)).A08;
                break;
        }
        return C06B.A00(comparable, comparable2);
    }

    public C187428rm(Function2 function2, int i) {
        this.f500$t = i;
        this.A00 = function2;
    }
}

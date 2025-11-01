package p000X;

import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.19D */
/* loaded from: classes2.dex */
public final class C19D implements MobileConfigContextTracker {
    public static C19D A04;
    public String A00;
    public String A01;
    public final FbSharedPreferences A02;
    public final HashMap A03;

    public C19D(FbSharedPreferences fbSharedPreferences) {
        this();
        this.A02 = fbSharedPreferences;
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public boolean checkExitForSubkeyInNamespace(String str, String str2) {
        FbSharedPreferences fbSharedPreferences = this.A02;
        C28051Cd c28051Cd = AbstractC28041Cc.A05;
        return fbSharedPreferences.AmS(C18N.A0S(c28051Cd, str)).containsKey(c28051Cd.A06(str).A06(str2));
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void clearSessionStartTime(String str) {
        this.A03.remove(str);
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void clearUserSessionTime(String str) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap map = this.A03;
        Iterator itA0t = C18O.A0t(map);
        while (itA0t.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0t);
            if (!strA0h.equals("sessionless") && (str.isEmpty() || !strA0h.contains(str))) {
                arrayListA0t.add(strA0h);
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public boolean getBoolForKey(String str) {
        return C18N.A1W(this.A02, C18N.A0S(AbstractC28041Cc.A05, str));
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public String getCurrentVersion() {
        return this.A00;
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public int getIntForKey(String str) {
        return this.A02.Atr((C28051Cd) AbstractC28041Cc.A05.A06(str), 0);
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public String getLastSavedVersion() {
        return this.A01;
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public long getLongForKey(String str) {
        return C18O.A06(this.A02, C18N.A0S(AbstractC28041Cc.A05, str));
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public String getSessionStartTimesStrInternal(String str) {
        AbstractMap abstractMap = (AbstractMap) this.A03.get(str);
        if (abstractMap == null) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator itA0t = C18O.A0t(abstractMap);
        boolean z = true;
        while (itA0t.hasNext()) {
            Number number = (Number) itA0t.next();
            int iIntValue = number.intValue();
            if (!z) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(iIntValue);
            sbA0k.append(":");
            sbA0k.append(abstractMap.get(number));
            z = false;
        }
        return sbA0k.toString();
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public String getStringForKey(String str) {
        return C19F.A03(C18N.A0S(AbstractC28041Cc.A05, str), this.A02);
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public String getStringForSubkeyInNamespace(String str, String str2) {
        FbSharedPreferences fbSharedPreferences = this.A02;
        C28051Cd c28051Cd = AbstractC28041Cc.A05;
        Object obj = fbSharedPreferences.AmS(C18N.A0S(c28051Cd, str)).get(c28051Cd.A06(str).A06(str2));
        return obj == null ? "" : obj.toString();
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void removeForKey(String str) {
        C48c c48cEdit = this.A02.edit();
        c48cEdit.Co4(C18N.A0S(AbstractC28041Cc.A05, str));
        c48cEdit.commit();
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void removeForNamespace(String str) {
        C48c c48cEdit = this.A02.edit();
        c48cEdit.Cph(C18N.A0S(AbstractC28041Cc.A05, str));
        c48cEdit.commit();
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setBoolForKey(String str, boolean z) {
        C18N.A1I(this.A02.edit(), C18N.A0S(AbstractC28041Cc.A05, str), z);
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setCurrentVersion(String str) {
        this.A00 = str;
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setIntForKey(String str, int i) {
        C48c c48cEdit = this.A02.edit();
        c48cEdit.Ck8(C18N.A0S(AbstractC28041Cc.A05, str), i);
        c48cEdit.commit();
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setLastSavedVersion(String str) {
        this.A01 = str;
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setLongForKey(String str, long j) {
        C48c c48cEdit = this.A02.edit();
        c48cEdit.CkB(C18N.A0S(AbstractC28041Cc.A05, str), j);
        c48cEdit.commit();
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setSessionStartTime(String str, int i, long j) {
        HashMap map = this.A03;
        if (!map.containsKey(str)) {
            map.put(str, new HashMap());
        }
        AbstractMap abstractMap = (AbstractMap) map.get(str);
        if (abstractMap != null) {
            abstractMap.put(Integer.valueOf(i), Long.valueOf(j));
        }
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setStringForKey(String str, String str2) {
        C48c c48cEdit = this.A02.edit();
        C18O.A11(AbstractC28041Cc.A05, c48cEdit, str, str2);
        c48cEdit.commit();
    }

    @Override // com.facebook.mobileconfig.common.MobileConfigContextTracker
    public void setStringForKeysInNamespace(String str, Map map, String str2) {
        if (str2 == null || str2.length() <= 0 || !checkExitForSubkeyInNamespace(str, str2)) {
            C48c c48cEdit = this.A02.edit();
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c48cEdit.CkF(C18N.A0S(AbstractC28041Cc.A05.A06(str), AnonymousClass001.A0j(entryA13)), AnonymousClass001.A0i(entryA13));
            }
            c48cEdit.commit();
        }
    }

    public C19D() {
        this.A01 = "";
        this.A00 = "";
        this.A03 = new HashMap();
    }
}

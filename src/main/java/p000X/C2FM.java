package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.HashSet;
import java.util.Map;

/* renamed from: X.2FM */
/* loaded from: classes2.dex */
public final class C2FM {
    public final C273418w A00 = C273518x.A00(16658);
    public final HashSet A03 = AbstractC23750vr.A05("InboxActivity:mib_inbox_INBOX", "ThreadListFragment:mib_inbox_INBOX", "MibMainFragment:mib_thread_view_inbox", "mib_thread_view_inbox");
    public final HashSet A01 = AbstractC23750vr.A05("MsysThreadViewFragment thread_act", "unknown:thread_act", "BroadcastFlowBottomSheetController fb_broadcast_flow");
    public final HashSet A04 = AbstractC23750vr.A05("ThreadListFragment:mib_inbox_INBOX", "MibMainFragment:mib_thread_view_inbox");
    public final HashSet A02 = AbstractC23750vr.A05("BroadcastFlowBottomSheetController fb_broadcast_flow");

    public String A00(Uri uri) {
        StringBuilder sbA0k;
        String authority;
        if (uri == null) {
            return null;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342164267736319410L) || C0CU.A07(uri)) {
            return C5M8.A00(C0CU.A00(uri).toString());
        }
        if (C0CU.A03(uri)) {
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(uri.getScheme());
            sbA0k.append("://");
            sbA0k.append(uri.getAuthority());
            authority = uri.getPath();
        } else {
            if (!C0CU.A05(uri)) {
                return uri.getScheme();
            }
            sbA0k = AnonymousClass001.A0k();
            sbA0k.append(uri.getScheme());
            sbA0k.append("://");
            authority = uri.getAuthority();
        }
        return AnonymousClass001.A0e(authority, sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(Map map) {
        boolean zAc4;
        boolean zAc42;
        boolean zAc43;
        boolean zAc44;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc45 = mobileConfigUnsafeContext.Ac4(36321258522035626L);
        boolean zAc46 = mobileConfigUnsafeContext.Ac4(36321258522101163L);
        boolean zAc47 = mobileConfigUnsafeContext.Ac4(36321258522166700L);
        boolean zAc48 = mobileConfigUnsafeContext.Ac4(36321258522232237L);
        if (zAc45 || zAc46 || zAc47 || zAc48) {
            C48442Bl c48442BlA00 = ((C48432Bk) ((C35221fa) C273418w.A0D(this.A00)).A00.get()).A02.A00();
            String strA00 = AbstractC56232fB.A00(c48442BlA00.A03, c48442BlA00.A02);
            if ((zAc45 && (strA00 == null || StrictModeDI.empty.equals(strA00))) || (zAc46 && strA00 != null && AbstractC18130li.A0V(strA00, "mib", false))) {
                return false;
            }
            if (zAc47 && AbstractC12100Xa.A15(this.A04, strA00)) {
                return false;
            }
            if (zAc48 && AbstractC12100Xa.A15(this.A02, strA00)) {
                return false;
            }
            zAc4 = mobileConfigUnsafeContext.Ac4(36321258522297774L);
            zAc42 = mobileConfigUnsafeContext.Ac4(36321258522363311L);
            zAc43 = mobileConfigUnsafeContext.Ac4(36321258522428848L);
            zAc44 = mobileConfigUnsafeContext.Ac4(36321258522494385L);
            if (zAc4 && !zAc42 && !zAc43 && !zAc44) {
                if (map != null) {
                }
                return true;
            }
            String strA01 = C19510oB.A01();
            if (!zAc4 && (strA01.equals("") || StrictModeDI.empty.equals(strA01))) {
                return false;
            }
            if (!zAc42 && AbstractC18130li.A0V(strA01, "mib", false)) {
                return false;
            }
            if (!zAc43 && this.A03.contains(strA01)) {
                return false;
            }
            if (zAc44 && this.A01.contains(strA01)) {
                return false;
            }
            if (map != null) {
                Boolean bool = true;
                if (!bool.equals(map.get("privacy_sensitive"))) {
                }
            }
            return true;
        }
        zAc4 = mobileConfigUnsafeContext.Ac4(36321258522297774L);
        zAc42 = mobileConfigUnsafeContext.Ac4(36321258522363311L);
        zAc43 = mobileConfigUnsafeContext.Ac4(36321258522428848L);
        zAc44 = mobileConfigUnsafeContext.Ac4(36321258522494385L);
        if (zAc4) {
            String strA012 = C19510oB.A01();
            if (!zAc4) {
            }
            if (!zAc42) {
            }
            if (!zAc43) {
            }
            if (zAc44) {
                return false;
            }
            if (map != null) {
            }
            return true;
        }
        return false;
    }
}

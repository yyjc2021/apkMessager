package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.callinfo.gen.CallInfoObserver;
import com.facebook.rsys.callinfo.gen.CallInfoReadCallback;
import com.facebook.rsys.callinfo.gen.CallInfoStore;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.rsys.callinfo.gen.UserProfilesReadCallback;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.8O7 */
/* loaded from: classes5.dex */
public final class C8O7 extends CallInfoStore {
    public final C273418w A00;
    public final FbUserSession A01;

    @NeverInline
    public C8O7(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273518x.A00(66506);
    }

    public static final UserProfile A00(User user) {
        PicSquareUrlWithSize picSquareUrlWithSizeA00;
        PicSquare picSquareA04 = user.A04();
        String str = (picSquareA04 == null || (picSquareUrlWithSizeA00 = picSquareA04.A00(240)) == null) ? null : picSquareUrlWithSizeA00.url;
        String str2 = user.A17;
        C24750yX.A0C(str2);
        String strA00 = C5Q9.A00(str2);
        Name name = user.A0a;
        String str3 = name.firstName;
        String strA002 = str3 != null ? C5Q9.A00(str3) : null;
        String str4 = name.displayName;
        String strA003 = str4 != null ? C5Q9.A00(str4) : null;
        String strA004 = str != null ? C5Q9.A00(str) : null;
        boolean zEquals = "call_guest".equals(user.A1Z);
        C2MA c2maA02 = user.A02();
        C24750yX.A0C(c2maA02);
        int iOrdinal = c2maA02.ordinal();
        int i = 1;
        if (iOrdinal == 0) {
            i = 0;
        } else if (iOrdinal != 1) {
            i = 2;
        }
        C1CR c1cr = user.A0X;
        C24750yX.A0C(c1cr);
        int iOrdinal2 = c1cr.ordinal();
        int i2 = 1;
        if (iOrdinal2 != 0) {
            if (iOrdinal2 != 1) {
                i2 = 5;
                if (iOrdinal2 != 2) {
                    i2 = 4;
                    if (iOrdinal2 != 5) {
                        i2 = 10;
                        if (iOrdinal2 != 6) {
                            i2 = 0;
                        }
                    }
                }
            } else {
                i2 = 7;
            }
        }
        String str5 = user.A1O;
        return new UserProfile(3, strA00, null, null, strA002, strA003, strA004, null, Long.MAX_VALUE, zEquals, i, i2, str5 != null ? C5Q9.A00(str5) : null, user.A1m, false, 0, (int) user.A0N, user.A0O);
    }

    @Override // com.facebook.rsys.callinfo.gen.CallInfoStore
    public void readCallInfo(String str, boolean z, CallInfoReadCallback callInfoReadCallback) {
    }

    @Override // com.facebook.rsys.callinfo.gen.CallInfoStore
    public void readUserProfiles(ArrayList arrayList, String str, UserProfilesReadCallback userProfilesReadCallback) {
        C24750yX.A0G(arrayList, 0);
        C24750yX.A0G(userProfilesReadCallback, 2);
        C78353kW c78353kW = C78343kV.A03;
        StringBuilder sb = new StringBuilder();
        sb.append("Fetch user profiles for IDs: ");
        sb.append(arrayList);
        c78353kW.A05("OrcaCallInfoStore", sb.toString(), new Object[0]);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            User userA00 = ((C8BU) this.A00.A00.get()).A00(this.A01, new UserKey(EnumC27841Bf.FACEBOOK, (String) it.next()));
            if (userA00 != null) {
                arrayList2.add(userA00);
            }
        }
        ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((User) it2.next()).A17);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Fetched from cache User models for IDs: ");
        sb2.append(arrayList3);
        c78353kW.A05("OrcaCallInfoStore", sb2.toString(), new Object[0]);
        ArrayList arrayList4 = new ArrayList(AnonymousClass177.A1Q(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList4.add(A00((User) it3.next()));
        }
        userProfilesReadCallback.complete(new ArrayList(arrayList4));
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            if (!arrayList3.contains(next)) {
                arrayList5.add(next);
            }
        }
        if (arrayList5.isEmpty()) {
            return;
        }
        C8BU c8bu = (C8BU) this.A00.A00.get();
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList5);
        C24750yX.A0C(immutableListCopyOf);
        C1E6.A0E(new C190818yd(5, arrayList5, this, userProfilesReadCallback), c8bu.A01(fbUserSession, immutableListCopyOf), C1E5.A01);
    }

    @Override // com.facebook.rsys.callinfo.gen.CallInfoStore
    public void registerObserver(CallInfoObserver callInfoObserver) {
    }

    @Override // com.facebook.rsys.callinfo.gen.CallInfoStore
    public void unregisterObserver(CallInfoObserver callInfoObserver) {
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.8JU */
/* loaded from: classes5.dex */
public final class C8JU {
    public UserKey A00;
    public Integer A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final Map A0A;
    public final Map A0B;
    public final Set A0C;
    public final Set A0D;
    public final Set A0E;
    public final C4I1 A0F;

    public C8JU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 68218);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65714);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 66827);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A04 = C273318u.A01(contextA002, 66826);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A09 = C273318u.A00(101073);
        this.A0A = new HashMap();
        this.A0E = new HashSet();
        this.A0D = new HashSet();
        this.A0B = new HashMap();
        this.A01 = C0RG.A0C;
        this.A0C = new HashSet();
        C191368zZ c191368zZ = new C191368zZ(this, 7);
        this.A0F = c191368zZ;
        ((C8BY) this.A03.A00.get()).A0i(c191368zZ, null);
    }

    private final boolean A00() {
        return (((Boolean) ((C8I6) this.A08.A00.get()).A02.BMe(C8I6.A05[2])).booleanValue() || this.A0B.isEmpty() || !((C180958fI) C273418w.A0D(this.A09)).A02()) ? false : true;
    }

    public ImmutableMap A01() {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (this.A00 != null) {
            Context contextA00 = FbInjector.A00();
            C2BR c2brA0L = AbstractC165617oR.A0L(this.A04);
            FbUserSession fbUserSession = this.A02;
            C24750yX.A0F(contextA00);
            UserKey userKey = this.A00;
            if (userKey == null) {
                throw AnonymousClass001.A0O();
            }
            c2brA0L.A00(contextA00, fbUserSession, userKey).A01(new C21189ABt(this, mapA0w, 1));
        }
        return AbstractC165607oQ.A0y(mapA0w);
    }

    public void A02(boolean z) {
        ((C8I6) C273418w.A0D(this.A08)).A02.D61(Boolean.valueOf(z), C8I6.A05[2]);
    }

    public boolean A03() {
        char c;
        Integer num;
        String str;
        C114305Yu c114305Yu = (C114305Yu) this.A05.A00.get();
        ImmutableList immutableListAdI = ((C4FH) this.A06.A00.get()).AdI();
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(immutableListAdI, 10));
        Iterator<E> it = immutableListAdI.iterator();
        while (it.hasNext()) {
            arrayList.add(new UserKey(EnumC27841Bf.FACEBOOK, ((C8MC) it.next()).A03.A03));
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        C24750yX.A0C(immutableListCopyOf);
        c114305Yu.A00(immutableListCopyOf).A01(new U9W() { // from class: X.8JV
            @Override // p000X.U9W
            public void CXo(C2C1 c2c1) {
                Capabilities capabilities;
                C4GG it2 = c2c1.A02.iterator();
                C24750yX.A0C(it2);
                while (it2.hasNext()) {
                    User user = (User) it2.next();
                    C8JU c8ju = this.A00;
                    Map map = c8ju.A0A;
                    UserKey userKey = user.A0n;
                    if (!map.containsKey(userKey) && user.A02() != C2MA.NOT_BLOCKED) {
                        map.put(userKey, user.A0a);
                    }
                    Map map2 = c8ju.A0B;
                    if (!map2.containsKey(userKey) && (capabilities = user.A0r) != null && capabilities.A00(66)) {
                        map2.put(userKey, user.A0a);
                    }
                }
            }

            @Override // p000X.U9W
            public void onFailure(Throwable th) {
                AbstractC165647oU.A1H(th);
            }
        });
        C0M4 c0m4 = this.A08.A00;
        InterfaceC23460v8 interfaceC23460v8 = ((C8I6) c0m4.get()).A04;
        C0K8[] c0k8Arr = C8I6.A05;
        if (((Boolean) interfaceC23460v8.BMe(c0k8Arr[1])).booleanValue()) {
            return false;
        }
        Map map = this.A0A;
        if (map.isEmpty() && (!map.isEmpty() || !A00())) {
            return false;
        }
        if (!map.isEmpty()) {
            num = C0RG.A00;
        } else {
            if (!A00()) {
                c = 0;
                C78343kV.A03.A09("SafetyWarningControllerImpl", "Initial warning type not set", new Object[0]);
                ((C8I6) c0m4.get()).A03.D61(true, c0k8Arr[c]);
                return true;
            }
            num = C0RG.A01;
        }
        Integer num2 = this.A01;
        this.A01 = num;
        C78353kW c78353kW = C78343kV.A03;
        switch (num2.intValue()) {
            case 0:
                str = "BLOCK";
                break;
            case 1:
                str = "RESTRICT";
                break;
            default:
                str = "UNDEFINED";
                break;
        }
        String str2 = num.intValue() != 0 ? "RESTRICT" : "BLOCK";
        c = 0;
        c78353kW.A05("SafetyWarningControllerImpl", AbstractC10760Rg.A0x("warningType changed from ", str, " to ", str2), new Object[0]);
        ((C8I6) c0m4.get()).A03.D61(true, c0k8Arr[c]);
        return true;
    }
}
